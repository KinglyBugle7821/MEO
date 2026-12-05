package net.numerikal.meo.command;


import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOWindCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {

                    dispatcher.register(
                            Commands.literal("wind_dir")
                                    .then(Commands.argument(
                                            "direction", IntegerArgumentType.integer(0, 359))
                                            .executes(context -> {
                                                int direction = IntegerArgumentType.getInteger(
                                                        context, "direction"
                                                );

                                                ServerLevel level = context.getSource().getLevel();
                                                level.setAttached(MEOAttachments.WIND_DIRECTION, direction);
                                                context.getSource().sendSuccess(
                                                        () -> Component.literal(
                                                                "Wind direction set to " + direction + "°"
                                                        ),
                                                        true
                                                );
                                                return 1;
                                            })
                                    )
                    );
                    dispatcher.register(
                            Commands.literal("wind_str")
                                    .then(Commands.argument(
                                                    "strength", FloatArgumentType.floatArg(0, 1))
                                            .executes(context -> {
                                                float strength = FloatArgumentType.getFloat(
                                                        context, "strength"
                                                );

                                                ServerLevel level = context.getSource().getLevel();
                                                level.setAttached(MEOAttachments.WIND_STRENGTH, strength);
                                                context.getSource().sendSuccess(
                                                        () -> Component.literal(
                                                                "Wind strength set to " + strength + "°"
                                                        ),
                                                        true
                                                );
                                                return 1;
                                            })
                                    )
                    );
                }
        );
    }
}
