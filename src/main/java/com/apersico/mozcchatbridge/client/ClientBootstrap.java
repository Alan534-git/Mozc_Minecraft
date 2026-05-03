package com.apersico.mozcchatbridge.client;

import com.apersico.mozcchatbridge.MozcChatBridge;
import com.apersico.mozcchatbridge.config.ClientConfig;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = MozcChatBridge.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ClientBootstrap {
    private static final RomajiBridge BRIDGE = new RomajiBridge();
    private static final KeyMapping TOGGLE_KEY = new KeyMapping(
        "key.mozcchatbridge.toggle",
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_F9,
        "category.mozcchatbridge"
    );

    private ClientBootstrap() {
    }

    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(BRIDGE::ensureInitialized);
    }

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_KEY);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onKeyPressed(ScreenEvent.KeyPressed.Pre event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }

        // Handle F9 toggle (works on any screen)
        if (event.getKeyCode() == GLFW.GLFW_KEY_F9) {
            boolean enabled = BRIDGE.toggleEnabled();
            if (minecraft.player != null) {
                minecraft.player.displayClientMessage(
                    Component.translatable(enabled ? "message.mozcchatbridge.enabled" : "message.mozcchatbridge.disabled"),
                    true
                );
            }
            event.setCanceled(true);
            return;
        }

        // Only process chat screen input
        if (!ClientConfig.ENABLED.get() || !BRIDGE.isEnabled()) {
            return;
        }

        Screen screen = event.getScreen();
        if (!(screen instanceof ChatScreen chatScreen)) {
            return;
        }

        // Handle special keys (backspace, enter, etc.)
        if (BRIDGE.handleKey(chatScreen, event.getKeyCode(), event.getScanCode(), event.getModifiers())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onCharTyped(ScreenEvent.CharacterTyped.Pre event) {
        if (!ClientConfig.ENABLED.get() || !BRIDGE.isEnabled()) {
            return;
        }

        Screen screen = event.getScreen();
        if (!(screen instanceof ChatScreen chatScreen)) {
            return;
        }

        if (BRIDGE.handleTypedChar(chatScreen, event.getCodePoint()).consumed()) {
            event.setCanceled(true);
        }
    }
}
