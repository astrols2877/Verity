package com.astrols.verityastral;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = VerityAstral.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class VerityCommands {
    private VerityCommands() {}

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        var root = Commands.literal("verity")
            .requires(source -> source.hasPermission(2));

        root.then(Commands.literal("set")
            .then(Commands.argument("player", EntityArgument.player())
                .then(Commands.literal("верити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.VERITY.asItem(), "Верити")))
                .then(Commands.literal("каваити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.KAWAI.asItem(), "Каваити")))
                .then(Commands.literal("обманывати").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.OBMAN.asItem(), "Обманывати")))
                .then(Commands.literal("жестокостити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.ZHEST.asItem(), "Жестокостити")))
                .then(Commands.literal("фрикити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.FREAK.asItem(), "Фрикити")))
                .then(Commands.literal("геити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.GEITY.asItem(), "Геити")))
                .then(Commands.literal("любовити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.LUBOV.asItem(), "Любовити")))
                .then(Commands.literal("моггити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.MOGITY.asItem(), "Моггити")))
                .then(Commands.literal("пузатити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.PUZAT.asItem(), "Пузатити")))
                .then(Commands.literal("вопросити").executes(ctx -> setHeld(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.VOPROS.asItem(), "Вопросити")))
            ));

        root.then(Commands.literal("give")
            .then(Commands.argument("player", EntityArgument.player())
                .then(Commands.literal("верити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.VERITY.asItem(), "Верити")))
                .then(Commands.literal("каваити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.KAWAI.asItem(), "Каваити")))
                .then(Commands.literal("обманывати").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.OBMAN.asItem(), "Обманывати")))
                .then(Commands.literal("жестокостити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.ZHEST.asItem(), "Жестокостити")))
                .then(Commands.literal("фрикити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.FREAK.asItem(), "Фрикити")))
                .then(Commands.literal("геити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.GEITY.asItem(), "Геити")))
                .then(Commands.literal("любовити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.LUBOV.asItem(), "Любовити")))
                .then(Commands.literal("моггити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.MOGITY.asItem(), "Моггити")))
                .then(Commands.literal("пузатити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.PUZAT.asItem(), "Пузатити")))
                .then(Commands.literal("вопросити").executes(ctx -> give(ctx.getSource(), EntityArgument.getPlayer(ctx, "player"), VerityAstral.VOPROS.asItem(), "Вопросити")))
            ));

        dispatcher.register(root);
    }

    private static int setHeld(CommandSourceStack source, Player target, net.minecraft.world.item.Item item, String name) {
        target.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(item));
        source.sendSuccess(() -> Component.literal("В руке игрока " + target.getName().getString() + " установлен предмет " + name + "."), true);
        return 1;
    }

    private static int give(CommandSourceStack source, Player target, net.minecraft.world.item.Item item, String name) {
        ItemStack stack = new ItemStack(item);
        if (!target.getInventory().add(stack)) {
            target.drop(stack, false);
        }
        source.sendSuccess(() -> Component.literal("Игроку " + target.getName().getString() + " выдан блок " + name + "."), true);
        return 1;
    }
}
