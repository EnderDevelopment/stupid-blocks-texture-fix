package com.example.stupidblocks;

import net.fabricmc.api.ModInitializer;

public class StupidblocksMod implements ModInitializer {
    public static final String MOD_ID = "stupidblocks";

    @Override
    public void onInitialize() {
        ModBlocks.init();
    }
}
