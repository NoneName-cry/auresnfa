package com.example.superenchants;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(SuperEnchants.ID)
public class SuperEnchants {
    public static final String ID = "superenchants";
    private static final Set<UUID> BUSY = new HashSet<>();

    public SuperEnchants() {
        MinecraftForge.EVENT_BUS.addListener(SuperEnchants::onBreak);
        ExpertCommand.register();
        MagnetEnchant.register();
    }

    private static void onBreak(BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (player.isShiftKeyDown() || BUSY.contains(player.getUUID())) return;

        ItemStack tool = player.getMainHandItem();
        BlockPos origin = event.getPos();
        BlockState state = event.getState();
        List<BlockPos> targets = new ArrayList<>();

        if (has(level, tool, "excavator_6x6") && state.is(BlockTags.MINEABLE_WITH_PICKAXE)) {
            targets = square(player, origin, -2, 3);
        } else if (has(level, tool, "excavator_3x3") && state.is(BlockTags.MINEABLE_WITH_PICKAXE)) {
            targets = square(player, origin, -1, 1);
        } else if (has(level, tool, "shovel_3x3") && state.is(BlockTags.MINEABLE_WITH_SHOVEL)) {
            targets = square(player, origin, -1, 1);
        } else if (has(level, tool, "vein_miner") && state.is(Tags.Blocks.ORES)) {
            targets = connected(level, origin, state, 64);
        } else if (has(level, tool, "lumberjack") && state.is(BlockTags.LOGS)) {
            targets = connected(level, origin, state, 128);
        }
        if (targets.isEmpty()) return;

        BUSY.add(player.getUUID());
        try {
            for (BlockPos pos : targets) {
                if (player.getMainHandItem() != tool || tool.isEmpty()) break;
                BlockState target = level.getBlockState(pos);
                if (target.isAir() || target.getDestroySpeed(level, pos) < 0.0F || !tool.isCorrectToolForDrops(target)) continue;
                player.gameMode.destroyBlock(pos);
            }
        } finally {
            BUSY.remove(player.getUUID());
        }
    }

    static boolean has(Level level, ItemStack tool, String name) {
        ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(ID, name));
        return level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolder(key)
                .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, tool) > 0)
                .orElse(false);
    }

    private static List<BlockPos> square(ServerPlayer player, BlockPos origin, int from, int to) {
        HitResult hit = player.pick(player.blockInteractionRange() + 1.0, 1.0F, false);
        Direction face = hit instanceof BlockHitResult bhr ? bhr.getDirection() : Direction.UP;
        List<BlockPos> result = new ArrayList<>();
        for (int a = from; a <= to; a++) {
            for (int b = from; b <= to; b++) {
                BlockPos pos = switch (face.getAxis()) {
                    case X -> origin.offset(0, a, b);
                    case Y -> origin.offset(a, 0, b);
                    case Z -> origin.offset(a, b, 0);
                };
                if (!pos.equals(origin)) result.add(pos);
            }
        }
        return result;
    }

    private static List<BlockPos> connected(ServerLevel level, BlockPos origin, BlockState state, int limit) {
        List<BlockPos> result = new ArrayList<>();
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(origin);
        seen.add(origin);
        while (!queue.isEmpty() && result.size() < limit) {
            BlockPos current = queue.poll();
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {
                        BlockPos next = current.offset(x, y, z);
                        if (result.size() >= limit || !seen.add(next)) continue;
                        if (!level.getBlockState(next).is(state.getBlock())) continue;
                        result.add(next);
                        queue.add(next);
                    }
                }
            }
        }
        return result;
    }
}
