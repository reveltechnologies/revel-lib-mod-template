package com.example.revelmod.registry;

import com.example.revelmod.ExampleRevelMod;
import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.InteractionResult;
import com.reveltechnologies.revel_lib.api.RegistryService;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.block.BlockBehavior;
import com.reveltechnologies.revel_lib.api.block.BlockSettings;
import com.reveltechnologies.revel_lib.api.block.BlockUseContext;
import com.reveltechnologies.revel_lib.api.blockentity.BlockEntityInstance;
import com.reveltechnologies.revel_lib.api.blockentity.BlockEntityTypeSettings;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;

public final class ModBlocks {
    public static final ResourceId EXAMPLE_MACHINE = ResourceId.of(ExampleRevelMod.MOD_ID, "example_machine");

    private ModBlocks() {
    }

    public static void register() {
        RegistryService registry = RegistryService.INSTANCE;

        registry.registerBlockEntity(EXAMPLE_MACHINE, BlockEntityTypeSettings.builder(ExampleMachineBE::new)
                .validBlocks(EXAMPLE_MACHINE)
                .tickServer(true)
                .build());

        registry.registerBlock(EXAMPLE_MACHINE, BlockSettings.builder()
                .strength(2.5f, 4.0f)
                .requiresCorrectToolForDrops()
                .dropsSelf()
                .blockEntity(EXAMPLE_MACHINE)
                .behavior(new BlockBehavior() {
                    @Override
                    public InteractionResult onUse(BlockUseContext context) {
                        if (!context.world().isClientSide()) {
                            context.world().getBlockEntity(context.pos()).ifPresent(be -> {
                                if (be instanceof ExampleMachineBE machine) {
                                    machine.toggle();
                                    context.world().markDirty(context.pos());
                                    context.world().syncBlockEntity(context.pos());
                                }
                            });
                        }
                        return InteractionResult.SUCCESS;
                    }
                })
                .creativeTab(ModItems.MAIN_TAB)
                .build());
    }

    public static final class ExampleMachineBE implements BlockEntityInstance {
        private static final String TAG_ACTIVE = "active";
        private static final String TAG_TICKS = "ticks";

        private boolean active;
        private int ticks;

        public void toggle() {
            this.active = !this.active;
        }

        @Override
        public void tickServer(WorldAccess world, BlockPos pos) {
            if (!active) {
                return;
            }
            ticks++;
            if (ticks >= 100) {
                ticks = 0;
                world.markDirty(pos);
            }
        }

        @Override
        public void save(DataTag tag) {
            tag.putBoolean(TAG_ACTIVE, active);
            tag.putInt(TAG_TICKS, ticks);
        }

        @Override
        public void load(DataTag tag) {
            this.active = tag.getBoolean(TAG_ACTIVE, false);
            this.ticks = tag.getInt(TAG_TICKS, 0);
        }
    }
}
