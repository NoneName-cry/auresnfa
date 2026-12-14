package com.jaderpg;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JadeContent.MODID);

    public static final DeferredItem<Item> RAW_JADE = ITEMS.registerItem("raw_jade", Item::new, new Item.Properties());
    public static final DeferredItem<Item> JADE_INGOT = ITEMS.registerItem("jade_ingot", Item::new, new Item.Properties());

    public static final DeferredItem<Item> JADE_ORE_ITEM = ITEMS.registerSimpleBlockItem("jade_ore", ModBlocks.JADE_ORE);
    public static final DeferredItem<Item> JADE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("jade_block", ModBlocks.JADE_BLOCK);

    public static final DeferredItem<Item> JADE_SWORD = ITEMS.registerItem("jade_sword", Item::new,
            new Item.Properties().sword(ModMaterials.JADE, 3.0F, -2.4F).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_PICKAXE = ITEMS.registerItem("jade_pickaxe", Item::new,
            new Item.Properties().pickaxe(ModMaterials.JADE, 1.0F, -2.8F).rarity(Rarity.RARE));
    public static final DeferredItem<AxeItem> JADE_AXE = ITEMS.registerItem("jade_axe",
            props -> new AxeItem(ModMaterials.JADE, 5.0F, -3.0F, props), new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<ShovelItem> JADE_SHOVEL = ITEMS.registerItem("jade_shovel",
            props -> new ShovelItem(ModMaterials.JADE, 1.5F, -3.0F, props), new Item.Properties().rarity(Rarity.RARE));
    public static final DeferredItem<HoeItem> JADE_HOE = ITEMS.registerItem("jade_hoe",
            props -> new HoeItem(ModMaterials.JADE, -4.0F, 0.0F, props), new Item.Properties().rarity(Rarity.RARE));

    public static final DeferredItem<Item> DESTRUCTION_SWORD = ITEMS.registerItem("destruction_sword", Item::new,
            new Item.Properties().sword(ModMaterials.DESTRUCTION, 4.0F, -2.4F).rarity(Rarity.EPIC));

    public static final DeferredItem<Item> JADE_HELMET = ITEMS.registerItem("jade_helmet", Item::new,
            new Item.Properties().humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.HELMET).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_CHESTPLATE = ITEMS.registerItem("jade_chestplate", Item::new,
            new Item.Properties().humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.CHESTPLATE).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_LEGGINGS = ITEMS.registerItem("jade_leggings", Item::new,
            new Item.Properties().humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.LEGGINGS).rarity(Rarity.RARE));
    public static final DeferredItem<Item> JADE_BOOTS = ITEMS.registerItem("jade_boots", Item::new,
            new Item.Properties().humanoidArmor(ModMaterials.JADE_ARMOR, ArmorType.BOOTS).rarity(Rarity.RARE));
}
