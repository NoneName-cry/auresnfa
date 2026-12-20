package com.example.superenchants;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public final class ExpertCommand {
    private static final int LEVELS = 15;
    private static final String TAG = "expert_levels";
    private static final int BUTTON_SLOT = 13;

    private ExpertCommand() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(ExpertCommand::onCommands);
        MinecraftForge.EVENT_BUS.addListener(ExpertCommand::onUse);
    }

    private static void onCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("expert").executes(context -> {
            ServerPlayer player = context.getSource().getPlayerOrException();
            open(player);
            return 1;
        }));
    }

    private static void open(ServerPlayer player) {
        SimpleContainer container = new SimpleContainer(27);
        for (int i = 0; i < 27; i++) {
            container.setItem(i, named(Items.PAPER, " "));
        }
        container.setItem(11, named(Items.GLASS_BOTTLE, "Нужна: 1 пустая стеклянная бутылка"));
        container.setItem(15, named(Items.EXPERIENCE_BOTTLE, "Нужно: 15 уровней опыта"));
        container.setItem(BUTTON_SLOT, named(Items.EMERALD, "Создать бутылочку опыта (15 ур.)"));
        player.openMenu(new SimpleMenuProvider(
                (id, inventory, p) -> new ExpertMenu(id, inventory, container),
                Component.literal("Эксперт: бутылочки опыта")));
    }

    private static ItemStack named(Item item, String name) {
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        return stack;
    }

    private static void craft(ServerPlayer player) {
        if (player.experienceLevel < LEVELS) {
            player.sendSystemMessage(Component.literal("Не хватает опыта: нужно 15 уровней."));
            return;
        }
        Inventory inventory = player.getInventory();
        int slot = -1;
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).is(Items.GLASS_BOTTLE)) {
                slot = i;
                break;
            }
        }
        if (slot < 0) {
            player.sendSystemMessage(Component.literal("Нужна пустая стеклянная бутылка."));
            return;
        }
        inventory.getItem(slot).shrink(1);
        player.giveExperienceLevels(-LEVELS);
        ItemStack bottle = new ItemStack(Items.EXPERIENCE_BOTTLE);
        bottle.set(DataComponents.CUSTOM_NAME, Component.literal("Бутылочка опыта (15 ур.)"));
        bottle.set(DataComponents.CUSTOM_DATA, CustomData.EMPTY.update(tag -> tag.putInt(TAG, LEVELS)));
        if (!inventory.add(bottle)) {
            player.level().addFreshEntity(new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(), bottle));
        }
        player.sendSystemMessage(Component.literal("Готово: бутылочка с 15 уровнями получена."));
    }

    private static boolean isExpertBottle(ItemStack stack) {
        if (!stack.is(Items.EXPERIENCE_BOTTLE)) return false;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.contains(TAG);
    }

    private static void onUse(PlayerInteractEvent.RightClickItem event) {
        ItemStack stack = event.getItemStack();
        if (!isExpertBottle(stack)) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (event.getEntity() instanceof ServerPlayer player) {
            stack.shrink(1);
            player.giveExperienceLevels(LEVELS);
        }
    }

    private static final class ExpertMenu extends ChestMenu {
        ExpertMenu(int id, Inventory inventory, SimpleContainer container) {
            super(MenuType.GENERIC_9x3, id, inventory, container, 3);
        }

        @Override
        public void clicked(int slotId, int button, ClickType clickType, Player player) {
            if (slotId == BUTTON_SLOT && player instanceof ServerPlayer serverPlayer) {
                craft(serverPlayer);
            }
        }

        @Override
        public ItemStack quickMoveStack(Player player, int index) {
            return ItemStack.EMPTY;
        }
    }
}
