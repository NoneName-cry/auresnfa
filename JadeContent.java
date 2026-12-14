package com.jaderpg;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/** Call JadeContent.init(modBus) from the constructor of the main mod class. */
public final class JadeContent {
    public static final String MODID = "superenchants";

    private JadeContent() {}

    public static void init(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        modBus.addListener(JadeContent::addCreative);
        NeoForge.EVENT_BUS.register(new GameEvents());
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.RAW_JADE.get());
            event.accept(ModItems.JADE_INGOT.get());
        } else if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModItems.JADE_ORE_ITEM.get());
        } else if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModItems.JADE_BLOCK_ITEM.get());
        } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.JADE_PICKAXE.get());
            event.accept(ModItems.JADE_AXE.get());
            event.accept(ModItems.JADE_SHOVEL.get());
            event.accept(ModItems.JADE_HOE.get());
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.JADE_SWORD.get());
            event.accept(ModItems.DESTRUCTION_SWORD.get());
            event.accept(ModItems.JADE_HELMET.get());
            event.accept(ModItems.JADE_CHESTPLATE.get());
            event.accept(ModItems.JADE_LEGGINGS.get());
            event.accept(ModItems.JADE_BOOTS.get());
        }
    }
}
