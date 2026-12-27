package com.example.revelmod.registry;

import com.example.revelmod.ExampleRevelMod;
import com.reveltechnologies.revel_lib.api.RegistryService;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.resource.RecipeSpec;

import java.util.List;
import java.util.Map;

public final class ModRecipes {
    private ModRecipes() {
    }

    public static void register() {
        RegistryService registry = RegistryService.INSTANCE;
        String modId = ExampleRevelMod.MOD_ID;

        registry.registerRecipe(RecipeSpec.shaped(
                ResourceId.of(modId, "example_wrench"),
                ModItems.EXAMPLE_WRENCH,
                List.of(
                        "I I",
                        " I ",
                        " I "
                ),
                Map.of('I', RecipeSpec.Ingredient.item(ModItems.EXAMPLE_INGOT))
        ));

        registry.registerRecipe(RecipeSpec.smelting(
                ResourceId.of(modId, "example_ingot_from_smelting"),
                RecipeSpec.Ingredient.item(ResourceId.minecraft("iron_ingot")),
                ModItems.EXAMPLE_INGOT,
                0.7f,
                200
        ));
    }
}
