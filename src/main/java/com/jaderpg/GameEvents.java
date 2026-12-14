package com.jaderpg;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

public class GameEvents {
    private static final int MAX_LOGS = 256;
    private static boolean felling = false;
    private static boolean aoe = false;

    /** Jade axe: one swing fells the whole tree. */
    @SubscribeEvent
    public void onBreak(BreakBlockEvent event) {
        if (felling) return;
        Player player = event.getPlayer();
        if (!(player instanceof ServerPlayer sp) || !(sp.level() instanceof ServerLevel level)) return;
        if (!sp.getMainHandItem().is(ModItems.JADE_AXE.get())) return;
        BlockState start = event.getState();
        if (!start.is(BlockTags.LOGS)) return;

        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(event.getPos());
        seen.add(event.getPos());
        felling = true;
        try {
            while (!queue.isEmpty() && seen.size() <= MAX_LOGS) {
                BlockPos pos = queue.poll();
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            BlockPos next = pos.offset(dx, dy, dz);
                            if (seen.contains(next)) continue;
                            if (level.getBlockState(next).is(BlockTags.LOGS)) {
                                seen.add(next);
                                queue.add(next);
                            }
                        }
                    }
                }
            }
            for (BlockPos pos : seen) {
                if (pos.equals(event.getPos())) continue;
                level.destroyBlock(pos, true, sp);
            }
        } finally {
            felling = false;
        }
    }

    /** Destruction sword: every melee hit also damages mobs around the target. */
    @SubscribeEvent
    public void onDamage(LivingDamageEvent.Post event) {
        if (aoe) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) return;
        if (event.getSource().getDirectEntity() != player) return;
        if (!player.getMainHandItem().is(ModItems.DESTRUCTION_SWORD.get())) return;
        LivingEntity target = event.getEntity();
        if (!(target.level() instanceof ServerLevel level)) return;

        aoe = true;
        try {
            for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class,
                    target.getBoundingBox().inflate(4.0))) {
                if (other == target || other == player) continue;
                other.hurtServer(level, level.damageSources().playerAttack(player), 8.0F);
            }
        } finally {
            aoe = false;
        }
    }
}
