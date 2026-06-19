package net.acaiiberry.abovenbelow.datagen;



import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

import static net.minecraft.tags.BlockTags.*;


public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }
    public static final TagKey<Block> DARKSHROOM_PLANTABLE_BLOCKS= TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, "darkshroom_plantable_blocks"));

    @Override

    protected void addTags(HolderLookup.Provider registries) {


        valueLookupBuilder(OVERWORLD_CARVER_REPLACEABLES)
                .add(Blocks.DIRT_PATH)

                .add(Blocks.END_STONE)
                .add(ModBlocks.THERMAL_END_STONE)
                .add(ModBlocks.CRYOGENIC_END_STONE)

                .add(Blocks.END_STONE)
                .add(ModBlocks.INVERTED_NYLIUM)
                .add(ModBlocks.RED_ALGAL_END_STONE)
                .add(ModBlocks.CRYSTAL_MOSS);
        valueLookupBuilder(SUPPORTS_CHORUS_PLANT)
                .add(ModBlocks.ENIGMITE)
                .add(ModBlocks.VERDECITE)


                .add(ModBlocks.INVERTED_NYLIUM)
                .add(ModBlocks.OBSIDIAN_DUST)

                .add(ModBlocks.CRYSTAL_MOSS)
                .add(ModBlocks.RED_ALGAL_END_STONE)

                .add(ModBlocks.CRYOGENIC_END_STONE)
                .add(ModBlocks.THERMAL_END_STONE)

                .add(ModBlocks.POROUS_END_STONE);
        valueLookupBuilder(SUPPORTS_CHORUS_FLOWER)
                .add(ModBlocks.ENIGMITE)
                .add(ModBlocks.VERDECITE)
                .add(ModBlocks.INVERTED_NYLIUM)
                .add(ModBlocks.OBSIDIAN_DUST)

                .add(ModBlocks.RED_ALGAL_END_STONE)
                .add(ModBlocks.CRYSTAL_MOSS)
                .add(ModBlocks.CRYOGENIC_END_STONE)
                .add(ModBlocks.THERMAL_END_STONE)
                .add(ModBlocks.POROUS_END_STONE);


        valueLookupBuilder(REPLACEABLE)
                .add(ModBlocks.WEEDS)
                .add(ModBlocks.CRABGRASS)
                .add(ModBlocks.DESERT_BUSH)
                .add(ModBlocks.SUCCULENT)



                .add(ModBlocks.DAFFODIL)
                .add(ModBlocks.ASIATIC_LILY)
                .add(ModBlocks.SHORT_FROZEN_GRASS)
                .add(Blocks.WILDFLOWERS)
                .add(ModBlocks.PURPLE_WILDFLOWERS)
                .add(ModBlocks.PURPLE_PETALS)
                .add(ModBlocks.BLUE_PETALS)
                .add(Blocks.CACTUS)

                .add(Blocks.SUGAR_CANE)


                .add(ModBlocks.WHITE_PETALS)
                .add(Blocks.PINK_PETALS)


                .add(ModBlocks.TALL_FROZEN_GRASS);
        valueLookupBuilder(DARKSHROOM_PLANTABLE_BLOCKS)
                .add(Blocks.SCULK)
                .add(Blocks.SCULK_CATALYST)
                .add(ModBlocks.ANCIENT_SCULK)
                .add(Blocks.DEEPSLATE)
                .addTag(BlockTags.BASE_STONE_OVERWORLD)
                .add(Blocks.COBBLED_DEEPSLATE)
                .setReplace(true);
        valueLookupBuilder(LEAVES)
                .add(ModBlocks.ANTISPIRAL_LEAVES)
                .add(ModBlocks.MAGENTRA_LEAVES)
                .add(ModBlocks.PURPLE_MAGENTRA_LEAVES)


                .add(ModBlocks.ASPEN_LEAVES)
                .add(ModBlocks.CYPRESS_LEAVES)
                .add(ModBlocks.BLUE_WISTERIA_LEAVES)
                .add(ModBlocks.FROSTED_PINE_LEAVES)
                .add(ModBlocks.INVERTED_LEAVES)
                .add(ModBlocks.GOLDEN_OAK_LEAVES)
                .add(ModBlocks.MEGABLOCK_LEAVES)
                .add(ModBlocks.ORANGE_MAPLE_LEAVES)
                .add(ModBlocks.YELLOW_MAPLE_LEAVES)

                .add(ModBlocks.GREEN_MAPLE_LEAVES)


                .add(ModBlocks.PURPLE_WISTERIA_LEAVES)
                .add(ModBlocks.PAPAYA_LEAVES)
                .add(ModBlocks.SKYBERRY_LEAVES)
                .add(ModBlocks.WHITE_WISTERIA_LEAVES);


        valueLookupBuilder(BlockTags.FROG_PREFER_JUMP_TO).add(ModBlocks.PINK_WATER_LILY).add(ModBlocks.WHITE_WATER_LILY);
        valueLookupBuilder(BlockTags.SUPPORTS_BIG_DRIPLEAF).add(Blocks.SAND);
        valueLookupBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS).add(ModBlocks.PINK_WATER_LILY).add(ModBlocks.WHITE_WATER_LILY);
        valueLookupBuilder(BlockTags.DRIPSTONE_REPLACEABLE).add(ModBlocks.SHADOWSTONE, Blocks.END_STONE,ModBlocks.INVERTED_NYLIUM,Blocks.BLACKSTONE);

        valueLookupBuilder(BlockTags.BASE_STONE_OVERWORLD).add(ModBlocks.SHADOWSTONE,Blocks.END_STONE,ModBlocks.INVERTED_NYLIUM,Blocks.BLACKSTONE,ModBlocks.VERDECITE,ModBlocks.ENIGMITE,ModBlocks.OBSIDIAN_DUST);

        valueLookupBuilder(BlockTags.INFINIBURN_END).add(ModBlocks.CRYOGENIC_END_STONE);
        valueLookupBuilder(BlockTags.SUPPORTS_DRY_VEGETATION).add(Blocks.GRAVEL);

        valueLookupBuilder(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(ModBlocks.CRYOGENIC_END_STONE);
        valueLookupBuilder(BlockTags.INFINIBURN_END).add(ModBlocks.THERMAL_END_STONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.ICICLE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.END_STONE_PEBBLE);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.ENIGMITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.VERDECITE);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MEGABLOCK_STONE);


        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOLTEN_CORAL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.SHADOWSTONE_STAIRS,
                ModBlocks.SHADOWSTONE_SLAB,
                ModBlocks.SHADOWSTONE_BRICK_SLAB,
                ModBlocks.SHADOWSTONE_BRICKS,
                ModBlocks.SHADOWSTONE_BRICK_STAIRS,
                ModBlocks.CHISELED_SHADOWSTONE,
                ModBlocks.SHADOWSTONE_WALL,
                ModBlocks.SHADOWSTONE_BRICK_WALL,
                ModBlocks.POLISHED_SHADOWSTONE,
                ModBlocks.POLISHED_SHADOWSTONE_STAIRS,
                ModBlocks.POLISHED_SHADOWSTONE_SLAB,
                ModBlocks.POLISHED_SHADOWSTONE_WALL);
        valueLookupBuilder(BlockTags.NYLIUM).add(ModBlocks.PERIWINKLE_NYLIUM);
        valueLookupBuilder(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT).add(ModBlocks.PERIWINKLE_NYLIUM);
        valueLookupBuilder(BlockTags.NYLIUM).add(ModBlocks.BUBBLEGUM_NYLIUM);
        valueLookupBuilder(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT).add(ModBlocks.BUBBLEGUM_NYLIUM);
        valueLookupBuilder(BlockTags.BASE_STONE_OVERWORLD).add(ModBlocks.ANCIENT_SCULK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_SHOVEL).add(ModBlocks.MEGABLOCK_GRASS,ModBlocks.MEGABLOCK_DIRT);



        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOLTEN_CORAL_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.REEDS);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.ANCIENT_SCULK);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.TOXIC_BUBBLES);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.BUBBLEGUM_BIOFILM);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SANGRITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.POINTED_SANGRITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RED_POPSICLE_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BLUE_POPSICLE_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.GREEN_POPSICLE_BLOCK);


        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.PERIWINKLE_NYLIUM);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOLTEN_PEBBLE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.THERMAL_END_STONE_BRICKS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.THERMAL_END_STONE_BRICK_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.THERMAL_END_STONE_BRICK_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.THERMAL_END_STONE_BRICK_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CRYOGENIC_END_STONE_BRICKS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CRYOGENIC_END_STONE_BRICK_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CRYOGENIC_END_STONE_BRICK_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CRYOGENIC_END_STONE_BRICK_WALL);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CRYOGENIC_END_STONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.THERMAL_END_STONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.FLUORITE_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BUDDING_FLUORITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.FLUORITE_CLUSTER);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SMALL_FLUORITE_BUD);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MEDIUM_FLUORITE_BUD);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.LARGE_FLUORITE_BUD);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.STARDUST_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.POROUS_END_STONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.PUMICE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AQUAMARINE_SANDSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.ICE_SPIKE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RHYOLITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RHYOLITE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RHYOLITE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.RHYOLITE_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.POLISHED_RHYOLITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.POLISHED_RHYOLITE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.POLISHED_RHYOLITE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.PEBBLE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SLIMESTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SLIMESLATE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CUT_BISMUTHITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CUT_BISMUTHITE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CUT_BISMUTHITE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CHISELED_BISMUTHITE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_GRATE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.COBBLED_AEROSTONE_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.COBBLED_AEROSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOSSY_COBBLED_AEROSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.COBBLED_AEROSTONE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.COBBLED_AEROSTONE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOSSY_COBBLED_AEROSTONE_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOSSY_COBBLED_AEROSTONE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.MOSSY_COBBLED_AEROSTONE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_BRICKS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CHISELED_AEROSTONE_BRICKS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_BRICK_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_BRICK_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_BRICK_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SKY_SANDSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CUT_SKY_SANDSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.CHISELED_SKY_SANDSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SKY_SANDSTONE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SKY_SANDSTONE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SKY_SANDSTONE_WALL);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SMOOTH_SKY_SANDSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SMOOTH_SKY_SANDSTONE_STAIRS);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SMOOTH_SKY_SANDSTONE_SLAB);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_BUTTON);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.AEROSTONE_PRESSURE_PLATE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_DOOR);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.BISMUTHITE_TRAPDOOR);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.SHADOWSTONE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.END_STONE_SPIKES);
        valueLookupBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.SKYBERRY_WOOD)
                .add(ModBlocks.SKYBERRY_LOG)
                .add(ModBlocks.STRIPPED_SKYBERRY_LOG)
                .add(ModBlocks.STRIPPED_SKYBERRY_WOOD)
                .add(ModBlocks.PAPAYA_WOOD)
                .add(ModBlocks.PAPAYA_LOG)
                .add(ModBlocks.STRIPPED_PAPAYA_LOG)
                .add(ModBlocks.STRIPPED_PAPAYA_WOOD)
                .add(ModBlocks.MEGABLOCK_WOOD)
                .add(ModBlocks.MEGABLOCK_LOG)
                .add(ModBlocks.STRIPPED_MEGABLOCK_LOG)
                .add(ModBlocks.STRIPPED_MEGABLOCK_WOOD)
                .add(ModBlocks.CYPRESS_WOOD)
                .add(ModBlocks.CYPRESS_LOG)
                .add(ModBlocks.STRIPPED_CYPRESS_LOG)
                .add(ModBlocks.STRIPPED_CYPRESS_WOOD)
                .add(ModBlocks.POPSICLE_WOOD)
                .add(ModBlocks.POPSICLE_LOG)
                .add(ModBlocks.STRIPPED_POPSICLE_LOG)
                .add(ModBlocks.STRIPPED_POPSICLE_WOOD)
                .add(ModBlocks.ASPEN_WOOD)
                .add(ModBlocks.ASPEN_LOG)
                .add(ModBlocks.STRIPPED_ASPEN_LOG)
                .add(ModBlocks.STRIPPED_ASPEN_WOOD)
                .add(ModBlocks.GOLDEN_OAK_WOOD)
                .add(ModBlocks.GOLDEN_OAK_LOG)
                .add(ModBlocks.STRIPPED_GOLDEN_OAK_LOG)
                .add(ModBlocks.STRIPPED_GOLDEN_OAK_WOOD)
                .add(ModBlocks.MAPLE_WOOD)
                .add(ModBlocks.MAPLE_LOG)
                .add(ModBlocks.STRIPPED_MAPLE_LOG)
                .add(ModBlocks.STRIPPED_MAPLE_WOOD)
                .add(ModBlocks.MAGENTRA_WOOD)
                .add(ModBlocks.MAGENTRA_LOG)
                .add(ModBlocks.STRIPPED_MAGENTRA_LOG)
                .add(ModBlocks.STRIPPED_MAGENTRA_WOOD)
                .add(ModBlocks.WISTERIA_WOOD)
                .add(ModBlocks.WISTERIA_LOG)
                .add(ModBlocks.STRIPPED_WISTERIA_LOG)
                .add(ModBlocks.STRIPPED_WISTERIA_WOOD)
                .add(ModBlocks.FROSTED_PINE_WOOD)
                .add(ModBlocks.FROSTED_PINE_LOG)
                .add(ModBlocks.STRIPPED_FROSTED_PINE_LOG)
                .add(ModBlocks.STRIPPED_FROSTED_PINE_WOOD)
                .add(ModBlocks.INVERTED_WOOD)
                .add(ModBlocks.INVERTED_LOG)
                .add(ModBlocks.STRIPPED_INVERTED_LOG)
                .add(ModBlocks.STRIPPED_INVERTED_WOOD)
                .add(ModBlocks.ANTISPIRAL_WOOD)
                .add(ModBlocks.ANTISPIRAL_LOG)
                .add(ModBlocks.STRIPPED_ANTISPIRAL_LOG)
                .add(ModBlocks.STRIPPED_ANTISPIRAL_WOOD);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE).add(ModBlocks.DARKSHROOM_BLOCK);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.COBBLED_AEROSTONE_WALL);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.SKY_SANDSTONE_WALL);
        valueLookupBuilder(BlockTags.SAND).add(ModBlocks.GRASSY_SAND);
        valueLookupBuilder(BlockTags.SAND).add(ModBlocks.RED_GRASSY_SAND);
        valueLookupBuilder(BlockTags.DIRT).add(ModBlocks.GRASSY_SAND);
        valueLookupBuilder(BlockTags.DIRT).add(ModBlocks.RED_GRASSY_SAND);
        valueLookupBuilder(BlockTags.DIRT).add(ModBlocks.SKY_GRASS_BLOCK,ModBlocks.SKY_SOIL,ModBlocks.SKY_MYCELIUM);
        valueLookupBuilder(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT).add(ModBlocks.SKY_MYCELIUM);
        valueLookupBuilder(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH).add(ModBlocks.GRASSY_SAND);
        valueLookupBuilder(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH).add(ModBlocks.RED_GRASSY_SAND);
        valueLookupBuilder(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH).add(ModBlocks.GRASSY_SAND);
        valueLookupBuilder(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH).add(ModBlocks.RED_GRASSY_SAND);


        valueLookupBuilder(BlockTags.SAND).add(ModBlocks.AQUAMARINE_SAND);
        valueLookupBuilder(BlockTags.SAND).add(ModBlocks.SKY_SAND);
        valueLookupBuilder(BlockTags.SUPPORT_OVERRIDE_CACTUS_FLOWER).add(ModBlocks.SKY_CACTUS);

        valueLookupBuilder(BlockTags.WALLS)
                .add(ModBlocks.THERMAL_END_STONE_BRICK_WALL)
                .add(ModBlocks.SHADOWSTONE_WALL)
                .add(ModBlocks.SHADOWSTONE_BRICK_WALL)
                .add(ModBlocks.POLISHED_SHADOWSTONE_WALL);


                valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.CRYOGENIC_END_STONE_BRICK_WALL);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.AEROSTONE_BRICK_WALL);
        valueLookupBuilder(BlockTags.DRIPSTONE_REPLACEABLE).add(Blocks.BLACKSTONE,Blocks.SCULK);

        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.RHYOLITE_WALL);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.MOSSY_COBBLED_AEROSTONE_WALL);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.SKYBERRY_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.SKYBERRY_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.PAPAYA_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.PAPAYA_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.MEGABLOCK_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.MEGABLOCK_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.ASPEN_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.ASPEN_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.GOLDEN_OAK_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.GOLDEN_OAK_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.MAPLE_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.MAPLE_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.WISTERIA_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.WISTERIA_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.FROSTED_PINE_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.FROSTED_PINE_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.DARKSHROOM_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.DARKSHROOM_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.OBSIDIAN_MUSHROOM_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.OBSIDIAN_MUSHROOM_FENCE_GATE);
        valueLookupBuilder(BlockTags.WOODEN_FENCES).add(ModBlocks.INVERTED_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.INVERTED_FENCE_GATE);
        valueLookupBuilder(BlockTags.NETHER_CARVER_REPLACEABLES).add(Blocks.BLACK_TERRACOTTA,ModBlocks.PERIWINKLE_NYLIUM,ModBlocks.SANGRITE, Blocks.ORANGE_TERRACOTTA,Blocks.YELLOW_TERRACOTTA,Blocks.RED_TERRACOTTA,Blocks.MAGMA_BLOCK);


    }
}
