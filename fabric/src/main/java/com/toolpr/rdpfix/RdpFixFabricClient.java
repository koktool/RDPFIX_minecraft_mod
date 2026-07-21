package com.toolpr.rdpfix;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class RdpFixFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Register client command to toggle RDP fix
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("rdpfix")
                .executes(context -> {
                    RdpFixCommon.rdpFixEnabled = !RdpFixCommon.rdpFixEnabled;
                    context.getSource().sendFeedback(Component.literal("RDP Fix Mode: " + (RdpFixCommon.rdpFixEnabled ? "ON" : "OFF")));
                    return 1;
                }));
        });
    }
}
