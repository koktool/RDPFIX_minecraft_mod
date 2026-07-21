package com.toolpr.rdpfix.forge;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.toolpr.rdpfix.RdpFixCommon;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(RdpFixCommon.MOD_ID)
public class RdpFixForge {
    public RdpFixForge() {
        RdpFixCommon.init();
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(LiteralArgumentBuilder.<CommandSourceStack>literal("rdpfix")
            .executes(context -> {
                RdpFixCommon.rdpFixEnabled = !RdpFixCommon.rdpFixEnabled;
                context.getSource().sendSuccess(() -> Component.literal("RDP Fix Mode: " + (RdpFixCommon.rdpFixEnabled ? "ON" : "OFF")), false);
                return Command.SINGLE_SUCCESS;
            }));
    }
}
