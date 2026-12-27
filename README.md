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

## Testing in a Loader Client

Launch Minecraft directly with the matching Revel Lib release JAR and your built mod JAR staged into `run/mods/`:

```bash
./gradlew runclient neoforge 1.21.1
./gradlew runclient forge 1.20.1
./gradlew runclient fabric 1.21.1
```

Argument order is flexible (`./gradlew runclient 1.21.1 neoforge` or `-Ploader=neoforge -Pmc=1.21.1`). To build only the universal JAR:

```bash
./gradlew buildCommon
```

## Revel Lib Links

- **Repository:** [reveltechnologies/Revel-Lib](https://github.com/reveltechnologies/Revel-Lib)
- **Wiki (Docs):** [Revel Lib Wiki](https://github.com/reveltechnologies/Revel-Lib/wiki)
- **Packages:** [GitHub Packages](https://github.com/reveltechnologies/Revel-Lib/packages/3471382)
- **Modrinth:** [modrinth.com/mod/revel-lib](https://modrinth.com/mod/revel-lib)
- **CurseForge:** [curseforge.com/minecraft/mc-mods/revel-lib](https://www.curseforge.com/minecraft/mc-mods/revel-lib)
- **Issues:** [GitHub Issues](https://github.com/reveltechnologies/Revel-Lib/issues)
- **Discord:** [Join our Discord](https://discord.gg/WE4vFTRwcV)
