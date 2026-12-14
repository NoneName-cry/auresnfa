package com.jaderpg;

import java.util.Map;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class ModMaterials {
    public static final TagKey<Item> REPAIRS_JADE = TagKey.create(Registries.ITEM,
            Identifier.fromNamespaceAndPath(JadeContent.MODID, "repairs_jade_gear"));

    /** Sword: netherite has +4 bonus (7 total with the sword base). Jade: +7 => 10 damage in total. */
    public static final ToolMaterial JADE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 100.0F, 7.0F, 20, REPAIRS_JADE);

    /** Destruction sword: a bit stronger than the plain jade sword. */
    public static final ToolMaterial DESTRUCTION = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4000, 8.0F, 9.0F, 25, REPAIRS_JADE);

    public static final ResourceKey<EquipmentAsset> JADE_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID,
            Identifier.fromNamespaceAndPath(JadeContent.MODID, "jade"));

    /** Netherite is 3/8/6/3, jade is +2 on every piece: 5/10/8/5. */
    public static final ArmorMaterial JADE_ARMOR = new ArmorMaterial(
            45,
            Map.of(ArmorType.BOOTS, 5, ArmorType.LEGGINGS, 8, ArmorType.CHESTPLATE, 10, ArmorType.HELMET, 5,
                    ArmorType.BODY, 11),
            20,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            3.5F,
            0.1F,
            REPAIRS_JADE,
            JADE_ASSET);
}
