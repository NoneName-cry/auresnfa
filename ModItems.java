package com.jaderpg;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JadeContent.MODID);

    public static final DeferredItem<Item> RAW_JADE = ITEMS.registerSimpleItem("raw_jade");
    public static final DeferredItem<Item> JADE_INGOT = ITEMS.registerSimpleItem("jade_ingot");

    public static final DeferredItem<BlockItem> JADE_ORE_ITEM = ITEMS.registerSimpleBlockItem("jade_ore", ModBlocks.JADE_ORE);
    public static final DeferredItem<BlockItem> JADE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("jade_block", ModBlocks.JADE_BLOCK);

    public static final DeferredItem<Item> JADE_SWORD = ITEMS.registerItem("jade_sword", Item::new,
            props -> props.sword(ModMaterials.JADE, 3.0F, -2.4F).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_PICKAXE = ITEMS.registerItem("jade_pickaxe", Item::new,
            props -> props.pickaxe(ModMaterials.JADE, 1.0F, -2.8F).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_AXE = ITEMS.registerItem("jade_axe", Item::new,
            props -> props.axe(ModMaterials.JADE, 5.0F, -3.0F).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_SHOVEL = ITEMS.registerItem("jade_shovel", Item::new,
            props -> props.shovel(ModMaterials.JADE, 1.5F, -3.0F).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_HOE = ITEMS.registerItem("jade_hoe", Item::new,
            props -> props.hoe(ModMaterials.JADE, -4.0F, 0.0F).rarity(Rarity.RARE));

    public static final DeferredItem<Item> DESTRUCTION_SWORD = ITEMS.registerItem("destruction_sword", Item::new,
            props -> props.sword(ModMaterials.DESTRUCTION, 4.0F, -2.4F).rarity(Rarity.EPIC));

    public static final DeferredItem<Item> JADE_HELMET = ITEMS.registerItem("jade_helmet", Item::new,
            props -> props.humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.HELMET).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_CHESTPLATE = ITEMS.registerItem("jade_chestplate", Item::new,
            props -> props.humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.CHESTPLATE).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_LEGGINGS = ITEMS.registerItem("jade_leggings", Item::new,
            props -> props.humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.LEGGINGS).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_BOOTS = ITEMS.registerItem("jade_boots", Item::new,
            props -> props.humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.BOOTS).rarity(Rarity.RARE));
}
