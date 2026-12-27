package com.example.revelmod.registry;

import com.example.revelmod.ExampleRevelMod;
import com.reveltechnologies.revel_lib.api.ItemSettings;
import com.reveltechnologies.revel_lib.api.RegistryService;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.item.CreativeTabSettings;

public final class ModItems {
    public static final ResourceId MAIN_TAB = ResourceId.of(ExampleRevelMod.MOD_ID, "main");
    public static final ResourceId EXAMPLE_INGOT = ResourceId.of(ExampleRevelMod.MOD_ID, "example_ingot");
    public static final ResourceId EXAMPLE_WRENCH = ResourceId.of(ExampleRevelMod.MOD_ID, "example_wrench");

    private ModItems() {
    }

    public static void register() {
        RegistryService registry = RegistryService.INSTANCE;

        registry.registerItem(EXAMPLE_INGOT, ItemSettings.builder()
                .flatIcon(EXAMPLE_INGOT)
                .build());

        registry.registerItem(EXAMPLE_WRENCH, ItemSettings.builder()
                .maxStackSize(1)
                .handheldIcon(EXAMPLE_WRENCH)
                .build());

        registry.registerCreativeTab(MAIN_TAB, CreativeTabSettings.builder(
                        "itemGroup." + ExampleRevelMod.MOD_ID + ".main",
                        EXAMPLE_INGOT)
                .addEntry(EXAMPLE_INGOT, 10)
                .addEntry(EXAMPLE_WRENCH, 20)
                .addEntry(ModBlocks.EXAMPLE_MACHINE, 30)
                .build());
    }
}
