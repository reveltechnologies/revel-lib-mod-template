package com.example.revelmod;

import com.example.revelmod.registry.ModBlocks;
import com.example.revelmod.registry.ModItems;
import com.example.revelmod.registry.ModRecipes;
import com.reveltechnologies.revel_lib.api.RevelLibMod;

public class ExampleRevelMod implements RevelLibMod {
    public static final String MOD_ID = "example_revel_mod";

    @Override
    public void onInitialize() {
        ModItems.register();
        ModBlocks.register();
        ModRecipes.register();
    }
}
