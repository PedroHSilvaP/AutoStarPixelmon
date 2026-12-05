
package com.example.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {

    public static final String MODID = "examplemod";

    public ExampleMod() {
    }

    @EventBusSubscriber(
        modid = MODID,
        value = Dist.CLIENT
    )
    public static class ClientEvents {

        private static boolean attempted = false;

        @SubscribeEvent
        public static void onScreenOpening(ScreenEvent.Opening event) {

            if (attempted ||
                !(event.getNewScreen() instanceof TitleScreen)) {
                return;
            }

            attempted = true;

            Minecraft minecraft = Minecraft.getInstance();
            TitleScreen titleScreen = (TitleScreen) event.getNewScreen();

            minecraft.execute(() -> {

                ServerData server = new ServerData(
                    "StarPixelmon",
                    "jogar.starspixelmon.com.br",
                    ServerData.Type.OTHER
                );

                ConnectScreen.startConnecting(
                    titleScreen,
                    minecraft,
                    ServerAddress.parseString("jogar.starspixelmon.com.br"),
                    server,
                    false,
                    null
                );
            });
        }
    }
}
