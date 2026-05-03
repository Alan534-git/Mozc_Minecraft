package com.apersico.mozcchatbridge.config;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.ForgeConfigSpec;

@Mod.EventBusSubscriber(modid = "mozcchatbridge", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.BooleanValue DEBUG_LOGGING;

    static {
        BUILDER.comment("Mozc Chat Bridge Configuration").push("general");

        ENABLED = BUILDER
            .comment("Enable the romaji-to-hiragana converter in chat")
            .define("enabled", true);

        DEBUG_LOGGING = BUILDER
            .comment("Enable debug logging")
            .define("debugLogging", false);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
