package studio.fantasyit.tour_guide.event;


import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.server.level.ServerPlayer;
import studio.fantasyit.tour_guide.api.TourManager;
import studio.fantasyit.tour_guide.data.TourData;

public class RegisterCommandEvent {

    public static void onRegisterCommand() {
        CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> {
                    dispatcher.register(Commands.literal("tour_guide")
                            .then(Commands.literal("start")
                                    .then(Commands.argument("id", new ResourceLocationArgument())
                                            .executes(t -> {
                                                ServerPlayer player = t.getSource().getPlayerOrException();
                                                if (TourManager.start(player, ResourceLocationArgument.getId(t, "id")))
                                                    return 1;
                                                return 0;
                                            })
                                    )
                            )
                            .then(Commands.literal("stop")
                                    .executes(t -> {
                                        TourManager.stop(t.getSource().getPlayerOrException());
                                        return 1;
                                    })
                            )
                            .then(Commands.literal("check")
                                    .executes(t -> {
                                        TourData tourData = TourManager.get(t.getSource().getPlayerOrException());
                                        if (tourData == null)
                                            return 0;
                                        tourData.doneAndTryNextStep();
                                        return 1;
                                    })
                            )
                            .then(Commands.literal("skip")
                                    .executes(t -> {
                                        TourData tourData = TourManager.get(t.getSource().getPlayerOrException());
                                        if (tourData == null)
                                            return 0;
                                        tourData.skipAndTryNextStep();
                                        return 1;
                                    })
                            ));
                }
        );
    }

}
