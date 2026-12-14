package com.jaderpg;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(JadeContent.MODID);

    public static final DeferredBlock<Block> JADE_ORE = BLOCKS.registerBlock("jade_ore", Block::new,
            props -> props.strength(30.0F, 1200.0F).requiresCorrectToolForDrops()
                    .sound(SoundType.ANCIENT_DEBRIS));

    public static final DeferredBlock<Block> JADE_BLOCK = BLOCKS.registerBlock("jade_block", Block::new,
            props -> props.strength(50.0F, 1200.0F).requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE_BLOCK));
}
