package com.example.superenchants;

import java.util.Iterator;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

/**
 * Магнит: добытые блоки (и опыт) сразу попадают в инвентарь игрока.
 * Если инвентарь полон, остаток выпадает на землю как обычно.
 */
public final class MagnetEnchant {
    private MagnetEnchant() {}

    public static void register() {
        NeoForge.EVENT_BUS.addListener(MagnetEnchant::onDrops);
    }

    private static void onDrops(BlockDropsEvent event) {
        if (!(event.getBreaker() instanceof ServerPlayer player)) return;
        if (!SuperEnchants.has(event.getLevel(), event.getTool(), "magnet")) return;

        Iterator<ItemEntity> it = event.getDrops().iterator();
        while (it.hasNext()) {
            ItemEntity drop = it.next();
            ItemStack stack = drop.getItem();
            player.getInventory().add(stack); // уменьшает stack на то, что поместилось
            if (stack.isEmpty()) {
                it.remove();
            } else {
                drop.setItem(stack);
            }
        }

        int xp = event.getDroppedExperience();
        if (xp > 0) {
            player.giveExperiencePoints(xp);
            event.setDroppedExperience(0);
        }
    }
}
