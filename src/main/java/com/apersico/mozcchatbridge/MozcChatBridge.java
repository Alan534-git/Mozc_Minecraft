package com.apersico.mozcchatbridge;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.apersico.mozcchatbridge.client.ClientBootstrap;
import com.apersico.mozcchatbridge.config.ClientConfig;

@Mod(MozcChatBridge.MOD_ID)
public class MozcChatBridge {
    public static final String MOD_ID = "mozcchatbridge";

    public MozcChatBridge() {
        // Register config
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
        
        // Register event listeners
        FMLJavaModLoadingContext.get().getModEventBus().addListener(ClientBootstrap::onClientSetup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(ClientBootstrap::onRegisterKeys);
    }
}
