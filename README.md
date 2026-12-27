# Revel Lib Mod Template

A ready-to-use, pure Java 17 starter template for building a multi-version, cross-loader Minecraft mod powered by **[Revel Lib](https://github.com/reveltechnologies/Revel-Lib)**.

## What's Included

- **`ServiceLoader` entrypoint** (`ExampleRevelMod` implementing `RevelLibMod`)
- **Items & Creative Tab** (`ModItems`): Example ingot & wrench items plus a sorted creative tab
- **Block & Block Entity** (`ModBlocks`): Custom block with `BlockBehavior.onUse`, `BlockEntityTypeSettings`, and a `BlockEntityInstance` with `tickServer` and `DataTag` persistence
- **Recipes** (`ModRecipes`): Shaped crafting and smelting `RecipeSpec` registrations
- **Loader Metadata**: `META-INF/neoforge.mods.toml`, `META-INF/mods.toml`, and `fabric.mod.json`
- **CI Workflow**: `.github/workflows/build.yml`

## Quick Start

1. Click **Use this template** on GitHub to create your own repository (or clone this repo).
2. Update `mod_id`, `mod_name`, `mod_group_id`, and `mod_authors` in `gradle.properties`.
3. Rename the package `com.example.revelmod`, update `src/main/resources/META-INF/services/com.reveltechnologies.revel_lib.api.RevelLibMod`, and rename `assets/example_revel_mod/`.
4. Configure GitHub Packages credentials (`gpr.user` / `gpr.key` in `~/.gradle/gradle.properties`, or `GITHUB_ACTOR` / `GITHUB_TOKEN`).
5. Build:
   ```bash
   ./gradlew build
   ```

The universal JAR is output to `build/libs/<mod_id>-<version>-common.jar`.

## Documentation

- [Revel Lib Wiki](https://github.com/reveltechnologies/Revel-Lib/wiki)
