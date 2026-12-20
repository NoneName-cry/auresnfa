package com.example.superenchants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;

/**
 * Forge 1.21.1 has no "block drops" event, so a block break with a Magnet tool is remembered for the
 * current tick, and items / XP orbs that spawn next to that block go straight to the player.
 */
public final class MagnetEnchant {
    private record Mark(ServerPlayer player, ServerLevel level, BlockPos pos, long tick) {}

    private static final List<Mark> MARKS = new ArrayList<>();

    private MagnetEnchant() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, false, BlockEvent.BreakEvent.class, MagnetEnchant::onBreak);
        MinecraftForge.EVENT_BUS.addListener(MagnetEnchant::onSpawn);
    }

    private static void onBreak(BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!SuperEnchants.has(level, player.getMainHandItem(), "magnet")) return;
        long now = level.getGameTime();
        MARKS.removeIf(m -> m.tick() < now - 1);
        MARKS.add(new Mark(player, level, event.getPos().immutable(), now));
    }

    private static void onSpawn(EntityJoinLevelEvent event) {
        if (MARKS.isEmpty() || event.getLevel().isClientSide()) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        boolean item = event.getEntity() instanceof ItemEntity;
        boolean orb = event.getEntity() instanceof ExperienceOrb;
        if (!item && !orb) return;

        long now = level.getGameTime();
        Iterator<Mark> it = MARKS.iterator();
        while (it.hasNext()) {
            Mark mark = it.next();
            if (mark.tick() < now - 1) { it.remove(); continue; }
            if (mark.level() != level || !mark.player().isAlive()) continue;
            if (event.getEntity().position().distanceToSqr(Vec3.atCenterOf(mark.pos())) > 2.25) continue;

            if (event.getEntity() instanceof ItemEntity drop) {
                ItemStack stack = drop.getItem();
                mark.player().getInventory().add(stack);
                if (stack.isEmpty()) {
                    event.setCanceled(true);
                } else {
                    drop.setItem(stack);
                }
            } else if (event.getEntity() instanceof ExperienceOrb xp) {
                mark.player().giveExperiencePoints(xp.getValue());
                event.setCanceled(true);
            }
            return;
        }
    }
}
