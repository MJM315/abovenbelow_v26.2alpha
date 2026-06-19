package net.acaiiberry.abovenbelow.block;


import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.custom.*;
import net.acaiiberry.abovenbelow.datagen.ModBlockTagProvider;
import net.acaiiberry.abovenbelow.particle.ModParticles;
import net.acaiiberry.abovenbelow.world.ModConfiguredFeatures;
import net.acaiiberry.abovenbelow.world.tree.ModSaplingGenerators;
import net.minecraft.block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.awt.*;
import java.util.function.Function;

import static net.acaiiberry.abovenbelow.world.ModConfiguredFeatures.*;
import static net.minecraft.world.level.block.Blocks.RED_MUSHROOM;
import static net.minecraft.world.level.block.Blocks.SCULK;
import static net.minecraft.world.level.block.SoundType.SLIME_BLOCK;

public class ModBlocks {

    public static final Block RED_GRASSY_SAND = registerBlock("red_grassy_sand",
            properties -> new GrassySandBlock(new ColorRGBA(11098145),properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND)));
    public static final Block MEGABLOCK_GRASS = registerBlock("megablock_grass",
            properties -> new MegablockGrassBlock(properties.mapColor(MapColor.GRASS).randomTicks().strength(0.6F).sound(SoundType.GRASS)));
    public static final Block MEGABLOCK_DIRT = registerBlock("megablock_dirt",
            properties -> new Block(properties.mapColor(MapColor.DIRT).strength(0.5F).sound(SoundType.GRAVEL)));
    public static final Block MEGABLOCK_DANDELION = registerBlock("megablock_dandelion",
            properties -> new SingleMegablockPlantBlock(properties.mapColor(MapColor.PLANT).strength(0.5F).sound(SoundType.GRASS).noCollision().noOcclusion().dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block MEGABLOCK_ROSE = registerBlock("megablock_rose",
            properties -> new MegablockPlantBlock(properties.mapColor(MapColor.PLANT).strength(0.5F).sound(SoundType.GRASS).noCollision().noOcclusion().dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ)));
    public static final Block PAPAYA = registerBlock("papaya", properties -> new PapayaBlock(properties.mapColor(MapColor.PLANT).randomTicks().strength(0.2F, 3.0F).sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final Block MEGABLOCK_STONE = registerBlock("megablock_stone",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));




    public static final Block GRASSY_SAND = registerBlock("grassy_sand",
            properties -> new GrassySandBlock(new ColorRGBA(14406560),properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block THERMAL_END_STONE = registerBlock("thermal_end_stone",
            properties -> new ThermalEndStoneBlock(properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block ENIGMITE = registerBlock("enigmite",
            properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.TUFF).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block ENDERBERRY_BUSH = registerBlockWithoutBlockItem("enderberry_bush", properties -> new EnderberryBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));


    public static final Block VERDECITE = registerBlock("verdecite",
            properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_LIGHT_GREEN).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.TUFF).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block SUNDAHLIA = registerBlock("sundahlia", properties -> new TallEndPlantBlock(properties.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));



    public static final Block CRYOGENIC_END_STONE = registerBlock("cryogenic_end_stone", properties -> new CryogenicEndStoneBlock(properties.mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block CRYOGENIC_END_STONE_BRICKS = registerBlock("cryogenic_end_stone_bricks",properties ->
            new Block(properties.mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block CRYOGENIC_END_STONE_BRICK_STAIRS = registerBlock("cryogenic_end_stone_brick_stairs", properties -> new StairBlock(ModBlocks.CRYOGENIC_END_STONE.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block CRYOGENIC_END_STONE_BRICK_SLAB = registerBlock("cryogenic_end_stone_brick_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block CRYOGENIC_END_STONE_BRICK_WALL = registerBlock("cryogenic_end_stone_brick_wall", properties -> new WallBlock(properties.mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block THERMAL_END_STONE_BRICKS = registerBlock("thermal_end_stone_bricks",properties ->
            new Block(properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block THERMAL_END_STONE_BRICK_STAIRS = registerBlock("thermal_end_stone_brick_stairs", properties -> new StairBlock(ModBlocks.THERMAL_END_STONE.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block THERMAL_END_STONE_BRICK_SLAB = registerBlock("thermal_end_stone_brick_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block THERMAL_END_STONE_BRICK_WALL = registerBlock("thermal_end_stone_brick_wall", properties -> new WallBlock(properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block ANCIENT_SCULK = registerBlock("ancient_sculk", properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).strength(5F).sound(SoundType.SCULK)));



    public static final Block BUDDING_FLUORITE = registerBlock("budding_fluorite", properties -> new BuddingFluoriteBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final Block FLUORITE_CLUSTER = registerBlock("fluorite_cluster", properties -> new AmethystClusterBlock(7f,3f,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final Block LARGE_FLUORITE_BUD = registerBlock("large_fluorite_bud", properties -> new AmethystClusterBlock(5f,3f,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final Block MEDIUM_FLUORITE_BUD = registerBlock("medium_fluorite_bud", properties -> new AmethystClusterBlock(4f,3f,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final Block SMALL_FLUORITE_BUD = registerBlock("small_fluorite_bud", properties -> new AmethystClusterBlock(3f,4f,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().mapColor(MapColor.COLOR_LIGHT_GREEN)));

    public static final Block MEGABLOCK_LOG = registerBlock("megablock_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_WOOD = registerBlock("megablock_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MEGABLOCK_LOG = registerBlock("stripped_megablock_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MEGABLOCK_WOOD = registerBlock("stripped_megablock_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_PLANKS = registerBlock("megablock_planks", properties -> new Block(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_STAIRS = registerBlock("megablock_stairs", properties -> new StairBlock(ModBlocks.MEGABLOCK_PLANKS.defaultBlockState(), properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_SLAB = registerBlock("megablock_slab", properties -> new SlabBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_FENCE = registerBlock("megablock_fence", properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_FENCE_GATE = registerBlock("megablock_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_DOOR = registerBlock("megablock_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_TRAPDOOR = registerBlock("megablock_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_PRESSURE_PLATE = registerBlock("megablock_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_BUTTON = registerBlock("megablock_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MEGABLOCK_LEAVES = registerBlock("megablock_leaves", properties -> new LeavesBlock(0, properties.mapColor(MapColor.COLOR_LIGHT_GREEN)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)) {
        @Override
        public MapCodec<? extends LeavesBlock> codec() {
            return null;
        }

        @Override
        protected void spawnFallingLeavesParticle(Level level, BlockPos pos, RandomSource random) {

        }
    });
    public static final Block MEGABLOCK_SAPLING = registerBlock("megablock_sapling", properties -> new MegablockSaplingBlock(ModSaplingGenerators.MEGABLOCK,properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final Block PAPAYA_LOG = registerBlock("papaya_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_WOOD = registerBlock("papaya_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_PAPAYA_LOG = registerBlock("stripped_papaya_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_PAPAYA_WOOD = registerBlock("stripped_papaya_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_PLANKS = registerBlock("papaya_planks", properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_STAIRS = registerBlock("papaya_stairs", properties -> new StairBlock(ModBlocks.PAPAYA_PLANKS.defaultBlockState(), properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_SLAB = registerBlock("papaya_slab", properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_FENCE = registerBlock("papaya_fence", properties -> new FenceBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_FENCE_GATE = registerBlock("papaya_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_DOOR = registerBlock("papaya_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_TRAPDOOR = registerBlock("papaya_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_PRESSURE_PLATE = registerBlock("papaya_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_BUTTON = registerBlock("papaya_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PAPAYA_LEAVES = registerBlock("papaya_leaves", properties -> new LeavesBlock(0, properties.mapColor(MapColor.COLOR_LIGHT_GREEN)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)) {
        @Override
        public MapCodec<? extends LeavesBlock> codec() {
            return null;
        }

        @Override
        protected void spawnFallingLeavesParticle(Level level, BlockPos pos, RandomSource random) {

        }
    });
    public static final Block PAPAYA_SAPLING = registerBlock("papaya_sapling", properties -> new SaplingBlock(ModSaplingGenerators.PAPAYA,properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final Block ASPEN_LOG = registerBlock("aspen_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_WOOD = registerBlock("aspen_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_ASPEN_LOG = registerBlock("stripped_aspen_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_ASPEN_WOOD = registerBlock("stripped_aspen_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_PLANKS = registerBlock("aspen_planks", properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_STAIRS = registerBlock("aspen_stairs", properties -> new StairBlock(ModBlocks.ASPEN_PLANKS.defaultBlockState(), properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_SLAB = registerBlock("aspen_slab", properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_FENCE = registerBlock("aspen_fence", properties -> new FenceBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_FENCE_GATE = registerBlock("aspen_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_DOOR = registerBlock("aspen_door", properties -> new DoorBlock(BlockSetType.ACACIA,properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_TRAPDOOR = registerBlock("aspen_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_PRESSURE_PLATE = registerBlock("aspen_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_BUTTON = registerBlock("aspen_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASPEN_LEAVES = registerBlock("aspen_leaves",

            properties -> new UntintedParticleLeavesBlock(0.1f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES,1,1,0), properties.mapColor(MapColor.COLOR_YELLOW)
                    .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
                    .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block ASPEN_SAPLING = registerBlock("aspen_sapling", properties -> new SaplingBlock(ModSaplingGenerators.ASPEN,properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final Block MAGENTRA_LOG = registerBlock("magentra_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_WOOD = registerBlock("magentra_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MAGENTRA_LOG = registerBlock("stripped_magentra_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MAGENTRA_WOOD = registerBlock("stripped_magentra_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_PLANKS = registerBlock("magentra_planks", properties -> new Block(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_STAIRS = registerBlock("magentra_stairs", properties -> new StairBlock(ModBlocks.MAGENTRA_PLANKS.defaultBlockState(), properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_SLAB = registerBlock("magentra_slab", properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_FENCE = registerBlock("magentra_fence", properties -> new FenceBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_FENCE_GATE = registerBlock("magentra_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_DOOR = registerBlock("magentra_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_TRAPDOOR = registerBlock("magentra_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_PRESSURE_PLATE = registerBlock("magentra_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_BUTTON = registerBlock("magentra_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAGENTRA_LEAVES = registerBlock("magentra_leaves", properties -> new UntintedParticleLeavesBlock(0.01f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES,1,0f,0.1f), properties.mapColor(MapColor.COLOR_PINK)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block PURPLE_MAGENTRA_LEAVES = registerBlock("purple_magentra_leaves", properties -> new UntintedParticleLeavesBlock(0.01f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES,1,0f,0.6f), properties.mapColor(MapColor.COLOR_PURPLE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block MAGENTRA_SAPLING = registerBlock("magentra_sapling", properties -> new SkySaplingBlock(ModSaplingGenerators.MAGENTRA,properties.mapColor(MapColor.TERRACOTTA_MAGENTA).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY),ModBlocks.RED_ALGAL_END_STONE));


    public static final Block GOLDEN_OAK_LOG = registerBlock("golden_oak_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_WOOD = registerBlock("golden_oak_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_GOLDEN_OAK_LOG = registerBlock("stripped_golden_oak_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_GOLDEN_OAK_WOOD = registerBlock("stripped_golden_oak_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_PLANKS = registerBlock("golden_oak_planks", properties -> new Block(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_STAIRS = registerBlock("golden_oak_stairs", properties -> new StairBlock(ModBlocks.GOLDEN_OAK_PLANKS.defaultBlockState(), properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_SLAB = registerBlock("golden_oak_slab", properties -> new SlabBlock(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_FENCE = registerBlock("golden_oak_fence", properties -> new FenceBlock(properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_FENCE_GATE = registerBlock("golden_oak_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_DOOR = registerBlock("golden_oak_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_TRAPDOOR = registerBlock("golden_oak_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_PRESSURE_PLATE = registerBlock("golden_oak_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_BUTTON = registerBlock("golden_oak_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_OAK_LEAVES = registerBlock("golden_oak_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES,1,0.7f,0), properties.mapColor(MapColor.GOLD)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block GOLDEN_OAK_SAPLING = registerBlock("golden_oak_sapling", properties -> new SkySaplingBlock(ModSaplingGenerators.GOLDEN_OAK,properties.mapColor(MapColor.GOLD).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY),ModBlocks.SKY_GRASS_BLOCK));
    public static final Block RED_POPSICLE_SAPLING = registerBlock("red_popsicle_sapling", properties -> new PopsicleSaplingBlock(ModSaplingGenerators.RED_POPSICLE,properties.mapColor(MapColor.COLOR_RED).strength(0.5F).sound(SoundType.GLASS).randomTicks().noCollision()));
    public static final Block BLUE_POPSICLE_SAPLING = registerBlock("blue_popsicle_sapling", properties -> new PopsicleSaplingBlock(ModSaplingGenerators.BLUE_POPSICLE,properties.mapColor(MapColor.COLOR_BLUE).strength(0.5F).sound(SoundType.GLASS).randomTicks().noCollision()));

    public static final Block GREEN_POPSICLE_SAPLING = registerBlock("green_popsicle_sapling", properties -> new PopsicleSaplingBlock(ModSaplingGenerators.GREEN_POPSICLE,properties.mapColor(MapColor.COLOR_GREEN).strength(0.5F).sound(SoundType.GLASS).randomTicks().noCollision()));

    public static final Block POPSICLE_LOG = registerBlock("popsicle_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_WOOD = registerBlock("popsicle_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_POPSICLE_LOG = registerBlock("stripped_popsicle_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_POPSICLE_WOOD = registerBlock("stripped_popsicle_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_PLANKS = registerBlock("popsicle_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_STAIRS = registerBlock("popsicle_stairs", properties -> new StairBlock(ModBlocks.POPSICLE_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_SLAB = registerBlock("popsicle_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_FENCE = registerBlock("popsicle_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_FENCE_GATE = registerBlock("popsicle_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_DOOR = registerBlock("popsicle_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_TRAPDOOR = registerBlock("popsicle_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_PRESSURE_PLATE = registerBlock("popsicle_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block POPSICLE_BUTTON = registerBlock("popsicle_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final Block ANTISPIRAL_LOG = registerBlock("antispiral_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_WOOD = registerBlock("antispiral_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block STRIPPED_ANTISPIRAL_LOG = registerBlock("stripped_antispiral_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block STRIPPED_ANTISPIRAL_WOOD = registerBlock("stripped_antispiral_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_PLANKS = registerBlock("antispiral_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_STAIRS = registerBlock("antispiral_stairs", properties -> new StairBlock(ModBlocks.ANTISPIRAL_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_SLAB = registerBlock("antispiral_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_FENCE = registerBlock("antispiral_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_FENCE_GATE = registerBlock("antispiral_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_DOOR = registerBlock("antispiral_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_TRAPDOOR = registerBlock("antispiral_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_PRESSURE_PLATE = registerBlock("antispiral_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_BUTTON = registerBlock("antispiral_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final Block ANTISPIRAL_LEAVES = registerBlock("antispiral_leaves",
            properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.ANTISPIRAL_LEAVES, properties.mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
                    .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block ANTISPIRAL_SAPLING = registerBlock("antispiral_sapling", properties -> new SkySaplingBlock(ModSaplingGenerators.ANTISPIRAL,properties.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY),ModBlocks.SKY_GRASS_BLOCK));
    public static final Block MOLTEN_CORAL = registerBlock("molten_coral", properties -> new NetherShrubBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.CORAL_BLOCK)));
    public static final Block MOLTEN_CORAL_BLOCK = registerBlock("molten_coral_block", properties -> new Block(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.CORAL_BLOCK)));

    public static final Block PERIWINKLE_NYLIUM = registerBlock("periwinkle_nylium", properties -> new CustomNyliumBlock(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.4F).sound(SoundType.NYLIUM).randomTicks()));
    public static final Block BUBBLEGUM_NYLIUM = registerBlock("bubblegum_nylium", properties -> new CustomNyliumBlock(properties.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.4F).sound(SoundType.NYLIUM).randomTicks()));
    public static final Block BUBBLEGUM_BIOFILM = registerBlock("bubblegum_biofilm", properties -> new BubblegumBiofilmBlock(properties.mapColor(MapColor.TERRACOTTA_PINK).friction(0.8F).sound(SoundType.SLIME_BLOCK).noOcclusion()));
    public static final Block TOXIC_BUBBLES = registerBlock("toxic_bubbles", properties -> new ToxicBubbleBlock(properties.mapColor(MapColor.TERRACOTTA_PINK).friction(0.8F).sound(SoundType.SLIME_BLOCK).noOcclusion()));
    public static final Block SLIME_BUBBLE = registerBlock("slime_bubble", properties -> new SlimeBubbleBlock(properties.mapColor(MapColor.GRASS).friction(0.8F).sound(SoundType.SLIME_BLOCK).noOcclusion()));

    public static final Block CYPRESS_LOG = registerBlock("cypress_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_WOOD = registerBlock("cypress_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_CYPRESS_LOG = registerBlock("stripped_cypress_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_CYPRESS_WOOD = registerBlock("stripped_cypress_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_PLANKS = registerBlock("cypress_planks", properties -> new Block(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_STAIRS = registerBlock("cypress_stairs", properties -> new StairBlock(ModBlocks.CYPRESS_PLANKS.defaultBlockState(), properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_SLAB = registerBlock("cypress_slab", properties -> new SlabBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_FENCE = registerBlock("cypress_fence", properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_FENCE_GATE = registerBlock("cypress_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_DOOR = registerBlock("cypress_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_TRAPDOOR = registerBlock("cypress_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_PRESSURE_PLATE = registerBlock("cypress_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_BUTTON = registerBlock("cypress_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30, properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CYPRESS_LEAVES = registerBlock("cypress_leaves", properties -> new LeavesBlock(0.01f, properties.mapColor(MapColor.COLOR_LIGHT_GREEN)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)) {
        @Override
        public MapCodec<? extends LeavesBlock> codec() {
            return null;
        }

        @Override
        protected void spawnFallingLeavesParticle(Level level, BlockPos pos, RandomSource random) {

        }
    });
    public static final Block CYPRESS_SAPLING = registerBlock("cypress_sapling", properties -> new SaplingBlock(ModSaplingGenerators.CYPRESS,properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Block SKYBERRY_LOG = registerBlock("skyberry_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_WOOD = registerBlock("skyberry_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_SKYBERRY_LOG = registerBlock("stripped_skyberry_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_SKYBERRY_WOOD = registerBlock("stripped_skyberry_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_PLANKS = registerBlock("skyberry_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_STAIRS = registerBlock("skyberry_stairs", properties -> new StairBlock(ModBlocks.SKYBERRY_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_SLAB = registerBlock("skyberry_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_FENCE = registerBlock("skyberry_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_FENCE_GATE = registerBlock("skyberry_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_DOOR = registerBlock("skyberry_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_TRAPDOOR = registerBlock("skyberry_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_PRESSURE_PLATE = registerBlock("skyberry_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_BUTTON = registerBlock("skyberry_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30, properties.mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYBERRY_LEAVES = registerBlock("skyberry_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.ANTISPIRAL_LEAVES, properties.mapColor(MapColor.COLOR_PURPLE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block SKYBERRY_SAPLING = registerBlock("skyberry_sapling", properties -> new SkySaplingBlock(ModSaplingGenerators.SKYBERRY,properties.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY),ModBlocks.SKY_GRASS_BLOCK));



    public static final Block INVERTED_LOG = registerBlock("inverted_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_WOOD = registerBlock("inverted_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_INVERTED_LOG = registerBlock("stripped_inverted_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_INVERTED_WOOD = registerBlock("stripped_inverted_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_PLANKS = registerBlock("inverted_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_STAIRS = registerBlock("inverted_stairs", properties -> new StairBlock(ModBlocks.INVERTED_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_SLAB = registerBlock("inverted_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_FENCE = registerBlock("inverted_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_FENCE_GATE = registerBlock("inverted_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_DOOR = registerBlock("inverted_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_TRAPDOOR = registerBlock("inverted_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_PRESSURE_PLATE = registerBlock("inverted_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_BUTTON = registerBlock("inverted_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block INVERTED_LEAVES = registerBlock("inverted_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.INVERTED_LEAVES, properties.mapColor(MapColor.COLOR_PURPLE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block INVERTED_SAPLING = registerBlock("inverted_sapling", properties -> new SkySaplingBlock(ModSaplingGenerators.INVERTED,properties.mapColor(MapColor.COLOR_PINK).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY),ModBlocks.INVERTED_NYLIUM));
    public static final Block INVERTED_NYLIUM = registerBlock("inverted_nylium", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block CRYSTAL_MOSS = registerBlock("crystal_moss", properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));
    public static final Block RED_ALGAL_END_STONE = registerBlock("red_algal_end_stone", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F)));


    public static final Block STARDUST_BLOCK = registerBlock("stardust_block", properties -> new TintedGlassBlock(properties.mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.AMETHYST).randomTicks().noOcclusion().lightLevel((state) -> 15)));
    public static final Block LUCID_CRYSTAL_BLOCK = registerBlock("lucid_crystal_block", properties -> new TintedGlassBlock(properties.mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.AMETHYST).randomTicks().noOcclusion().lightLevel((state) -> 7)));

    public static final Block FLUORITE_BLOCK = registerBlock("fluorite_block", properties -> new AmethystBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block POROUS_END_STONE = registerBlock("porous_end_stone", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 9.0F).noOcclusion()));
    public static final Block END_STONE_SPIKES = registerBlock("end_stone_spikes", properties -> new EndSpikeBlock(properties.mapColor(MapColor.COLOR_BLUE)
            .replaceable()
            .noCollision()
            .instabreak()
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY)));
    public static final Block CRYSTAL_GRASS = registerBlock("crystal_grass", properties -> new EndGrassBlock(properties
            .mapColor(MapColor.COLOR_BLUE)
            .replaceable()
            .noCollision()
            .instabreak()
            .sound(SoundType.GLASS)
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY)));
    public static final Block TAILGRASS = registerBlock("tailgrass", properties -> new EndGrassBlock(properties
            .mapColor(MapColor.COLOR_PINK)
            .replaceable()
            .noCollision()
            .instabreak()
            .sound(SoundType.GLASS)
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY)));
    public static final Block CRYSTAL_FERN = registerBlock("crystal_fern", properties -> new TallEndPlantBlock(properties
            .mapColor(MapColor.COLOR_BLUE)
            .replaceable()
            .noCollision()
            .instabreak()
            .sound(SoundType.GLASS)
            .offsetType(BlockBehaviour.OffsetType.XYZ)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block MAPLE_LOG = registerBlock("maple_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_WOOD = registerBlock("maple_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MAPLE_LOG = registerBlock("stripped_maple_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_MAPLE_WOOD = registerBlock("stripped_maple_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_PLANKS = registerBlock("maple_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_STAIRS = registerBlock("maple_stairs", properties -> new StairBlock(ModBlocks.MAPLE_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_SLAB = registerBlock("maple_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_FENCE = registerBlock("maple_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_FENCE_GATE = registerBlock("maple_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_DOOR = registerBlock("maple_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_TRAPDOOR = registerBlock("maple_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_PRESSURE_PLATE = registerBlock("maple_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MAPLE_BUTTON = registerBlock("maple_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ORANGE_MAPLE_LEAVES = registerBlock("orange_maple_leaves", properties -> new UntintedParticleLeavesBlock(0.05f, ModParticles.ORANGE_MAPLE_LEAVES, properties.mapColor(MapColor.COLOR_ORANGE).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block YELLOW_MAPLE_LEAVES = registerBlock("yellow_maple_leaves", properties -> new UntintedParticleLeavesBlock(0.05f, ModParticles.YELLOW_MAPLE_LEAVES, properties.mapColor(MapColor.COLOR_YELLOW).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));

    public static final Block GREEN_MAPLE_LEAVES = registerBlock("green_maple_leaves", properties -> new UntintedParticleLeavesBlock(0.05f, ModParticles.GREEN_MAPLE_LEAVES, properties.mapColor(MapColor.COLOR_LIGHT_GREEN)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block MAPLE_SAPLING = registerBlock("maple_sapling", properties -> new SaplingBlock(ModSaplingGenerators.MAPLE,properties.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Block WISTERIA_LOG = registerBlock("wisteria_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_WOOD = registerBlock("wisteria_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_WISTERIA_LOG = registerBlock("stripped_wisteria_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STRIPPED_WISTERIA_WOOD = registerBlock("stripped_wisteria_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_PLANKS = registerBlock("wisteria_planks", properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_STAIRS = registerBlock("wisteria_stairs", properties -> new StairBlock(ModBlocks.WISTERIA_PLANKS.defaultBlockState(), properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_SLAB = registerBlock("wisteria_slab", properties -> new SlabBlock(properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_FENCE = registerBlock("wisteria_fence", properties -> new FenceBlock(properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_FENCE_GATE = registerBlock("wisteria_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_DOOR = registerBlock("wisteria_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_TRAPDOOR = registerBlock("wisteria_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_PRESSURE_PLATE = registerBlock("wisteria_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WISTERIA_BUTTON = registerBlock("wisteria_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final Block PURPLE_WISTERIA_LEAVES = registerBlock("purple_wisteria_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.WISTERIA_LEAVES, properties.mapColor(MapColor.COLOR_PURPLE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block WHITE_WISTERIA_LEAVES = registerBlock("white_wisteria_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.WHITE_WISTERIA_LEAVES, properties.mapColor(MapColor.TERRACOTTA_WHITE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block BLUE_WISTERIA_LEAVES = registerBlock("blue_wisteria_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.BLUE_WISTERIA_LEAVES, properties.mapColor(MapColor.COLOR_BLUE)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never)));
    public static final Block WISTERIA_SAPLING = registerBlock("wisteria_sapling", properties -> new SaplingBlock(ModSaplingGenerators.WISTERIA,properties.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Block BLUE_WISTERIA_SAPLING = registerBlock("blue_wisteria_sapling", properties -> new SaplingBlock(ModSaplingGenerators.BLUE_WISTERIA,properties.mapColor(MapColor.COLOR_BLUE).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Block WHITE_WISTERIA_SAPLING = registerBlock("white_wisteria_sapling", properties -> new SaplingBlock(ModSaplingGenerators.WHITE_WISTERIA,properties.mapColor(MapColor.COLOR_GRAY).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final Block FROSTED_PINE_LOG = registerBlock("frosted_pine_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_WOOD = registerBlock("frosted_pine_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block STRIPPED_FROSTED_PINE_LOG = registerBlock("stripped_frosted_pine_log", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block STRIPPED_FROSTED_PINE_WOOD = registerBlock("stripped_frosted_pine_wood", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_PLANKS = registerBlock("frosted_pine_planks", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_STAIRS = registerBlock("frosted_pine_stairs", properties -> new StairBlock(ModBlocks.FROSTED_PINE_PLANKS.defaultBlockState(), properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_SLAB = registerBlock("frosted_pine_slab", properties -> new SlabBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_FENCE = registerBlock("frosted_pine_fence", properties -> new FenceBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_FENCE_GATE = registerBlock("frosted_pine_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_DOOR = registerBlock("frosted_pine_door", properties -> new DoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_TRAPDOOR = registerBlock("frosted_pine_trapdoor", properties -> new TrapDoorBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_PRESSURE_PLATE = registerBlock("frosted_pine_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.ACACIA, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_BUTTON = registerBlock("frosted_pine_button", properties -> new ButtonBlock(BlockSetType.ACACIA, 30,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block FROSTED_PINE_LEAVES = registerBlock("frosted_pine_leaves", properties -> new UntintedParticleLeavesBlock(0.1f, ParticleTypes.SNOWFLAKE,  properties.mapColor(MapColor.COLOR_LIGHT_GRAY)
            .strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot)
            .isSuffocating(Blocks::never).isViewBlocking(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(Blocks::never).lightLevel((state)->4)));
    public static final Block FROSTED_PINE_SAPLING = registerBlock("frosted_pine_sapling", properties -> new SaplingBlock(ModSaplingGenerators.FROSTED_PINE,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));

    public static final Block DARKSHROOM_STEM = registerBlock("darkshroom_stem", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_HYPHAE = registerBlock("darkshroom_hyphae", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block STRIPPED_DARKSHROOM_STEM = registerBlock("stripped_darkshroom_stem", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block STRIPPED_DARKSHROOM_HYPHAE = registerBlock("stripped_darkshroom_hyphae", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_PLANKS = registerBlock("darkshroom_planks", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_STAIRS = registerBlock("darkshroom_stairs", properties -> new StairBlock(ModBlocks.DARKSHROOM_PLANKS.defaultBlockState(), properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_SLAB = registerBlock("darkshroom_slab", properties -> new SlabBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_FENCE = registerBlock("darkshroom_fence", properties -> new FenceBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_FENCE_GATE = registerBlock("darkshroom_fence_gate", properties -> new FenceGateBlock(WoodType.CRIMSON,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_DOOR = registerBlock("darkshroom_door", properties -> new DoorBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noOcclusion()));
    public static final Block DARKSHROOM_TRAPDOOR = registerBlock("darkshroom_trapdoor", properties -> new TrapDoorBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noOcclusion()));
    public static final Block DARKSHROOM_PRESSURE_PLATE = registerBlock("darkshroom_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_BUTTON = registerBlock("darkshroom_button", properties -> new ButtonBlock(BlockSetType.CRIMSON, 30,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARKSHROOM_BLOCK = registerBlock("darkshroom_block", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().lightLevel((state) -> 10)));

    public static final Block DARKSHROOM = registerBlock("darkshroom",properties -> new NetherFungusBlock(HUGE_DARKSHROOM_KEY, SCULK, ModBlockTagProvider.DARKSHROOM_PLANTABLE_BLOCKS,properties.mapColor(MapColor.COLOR_CYAN).instabreak().noCollision().sound(SoundType.SCULK).pushReaction(PushReaction.DESTROY).lightLevel((state) -> 5)));


    public static final Block OBSIDIAN_MUSHROOM_STEM = registerBlock("obsidian_mushroom_stem", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_HYPHAE = registerBlock("obsidian_mushroom_hyphae", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block STRIPPED_OBSIDIAN_MUSHROOM_STEM = registerBlock("stripped_obsidian_mushroom_stem", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block STRIPPED_OBSIDIAN_MUSHROOM_HYPHAE = registerBlock("stripped_obsidian_mushroom_hyphae", properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_PLANKS = registerBlock("obsidian_mushroom_planks", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_STAIRS = registerBlock("obsidian_mushroom_stairs", properties -> new StairBlock(ModBlocks.OBSIDIAN_MUSHROOM_PLANKS.defaultBlockState(), properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_SLAB = registerBlock("obsidian_mushroom_slab", properties -> new SlabBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_FENCE = registerBlock("obsidian_mushroom_fence", properties -> new FenceBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_FENCE_GATE = registerBlock("obsidian_mushroom_fence_gate", properties -> new FenceGateBlock(WoodType.CRIMSON,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_DOOR = registerBlock("obsidian_mushroom_door", properties -> new DoorBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_TRAPDOOR = registerBlock("obsidian_mushroom_trapdoor", properties -> new TrapDoorBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_PRESSURE_PLATE = registerBlock("obsidian_mushroom_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.CRIMSON, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_BUTTON = registerBlock("obsidian_mushroom_button", properties -> new ButtonBlock(BlockSetType.CRIMSON, 30,properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_MUSHROOM_BLOCK = registerBlock("obsidian_mushroom_block", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f)));
    public static final Block OBSIDIAN_SHROOMLIGHT = registerBlock("obsidian_shroomlight", properties -> new Block(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().strength(6f).lightLevel((state) -> 12)));

    public static final Block OBSIDIAN_MUSHROOM = registerBlock("obsidian_mushroom",properties -> new ObsidianMushroomBlock(HUGE_OBSIDIAN_MUSHROOM_KEY, properties.mapColor(MapColor.COLOR_BLUE).noCollision().randomTicks().instabreak().sound(SoundType.SCULK).pushReaction(PushReaction.DESTROY)));

    public static final Block POINTED_SANGRITE = registerBlock("pointed_sangrite",properties ->
            new PointedSangriteBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.SCULK_CATALYST)));
    public static final Block ICE_SPIKE = registerBlock("ice_spike",properties ->
            new IceSpikeBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block ICICLE = registerBlock("icicle",
            properties -> new IcicleBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noOcclusion()));
    public static final Block FLOWERING_VINES = registerBlock("flowering_vines", properties -> new VineBlock(properties.mapColor(MapColor.COLOR_GREEN).replaceable().noCollision().randomTicks().strength(0.2F).sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)));
    public static final Block RED_POPSICLE_BLOCK = registerBlock("red_popsicle_block", properties -> new PopsicleBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.CHIME).friction(0.98F).strength(0.5F).sound(SoundType.GLASS)));
    public static final Block BLUE_POPSICLE_BLOCK = registerBlock("blue_popsicle_block", properties -> new PopsicleBlock(properties.mapColor(MapColor.COLOR_BLUE).instrument(NoteBlockInstrument.CHIME).friction(0.98F).strength(0.5F).sound(SoundType.GLASS)));
    public static final Block GREEN_POPSICLE_BLOCK = registerBlock("green_popsicle_block", properties -> new PopsicleBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.CHIME).friction(0.98F).strength(0.5F).sound(SoundType.GLASS)));

    public static final Block PURPLE_PETALS = registerBlock("purple_petals", properties -> new FlowerBedBlock(properties.mapColor(MapColor.COLOR_PURPLE).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)));
    public static final Block BLUE_PETALS = registerBlock("blue_petals", properties -> new FlowerBedBlock(properties.mapColor(MapColor.COLOR_BLUE).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)));

    public static final Block WHITE_PETALS = registerBlock("white_petals", properties -> new FlowerBedBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)));

    public static final Block WEEDS = registerBlock("weeds", properties -> new FlowerBedBlock(properties.mapColor(MapColor.GRASS).noCollision().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Block CRABGRASS = registerBlock("crabgrass", properties -> new DryVegetationBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noCollision()
            .instabreak()
            .sound(SoundType.GRASS)
            .offsetType(BlockBehaviour.OffsetType.NONE)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block FIBERGRASS = registerBlock("fibergrass", properties -> new EndSpikeBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().offsetType(BlockBehaviour.OffsetType.XYZ)
            .noOcclusion().noCollision()));
    public static final Block INVERTED_GRASS = registerBlock("inverted_grass", properties -> new InvertedGrassBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noOcclusion().noCollision()));


    public static final Block CHORUS_BUDS = registerBlock("chorus_buds", properties -> new EndFlowerbedBlock(properties.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.GRASS).randomTicks().pushReaction(PushReaction.DESTROY).noOcclusion()));
    public static final Block ASPEN_LEAF_LITTER = registerBlock("aspen_leaf_litter", properties -> new FlowerBedBlock(properties.mapColor(MapColor.GRASS).noCollision().sound(SoundType.AZALEA_LEAVES).pushReaction(PushReaction.DESTROY)));
    public static final Block SILVER_MAPLE_LEAF_LITTER = registerBlock("silver_maple_leaf_litter", properties -> new FlowerBedBlock(properties.mapColor(MapColor.GRASS).noCollision().sound(SoundType.AZALEA_LEAVES).pushReaction(PushReaction.DESTROY)));


    public static final Block PURPLE_WILDFLOWERS = registerBlock("purple_wildflowers", properties -> new FlowerBedBlock(properties.mapColor(MapColor.PLANT).noCollision().sound(SoundType.PINK_PETALS).pushReaction(PushReaction.DESTROY)));
    public static final Block SKY_CACTUS = registerBlock("sky_cactus",
            properties -> new SkyCactusBlock(properties.strength(1f).noOcclusion().randomTicks()));
    public static final Block PINK_WATER_LILY = registerBlock("pink_water_lily",
            properties ->new WaterLilyBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block WHITE_WATER_LILY = registerBlock("white_water_lily",
            properties ->new WaterLilyBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block DARK_CACTUS = registerBlock("dark_cactus",
            properties ->new DarkCactusBlock(properties.strength(2f).noOcclusion()));
    public static final Block ASIATIC_LILY = registerBlock("asiatic_lily",
            properties ->new FlowerBlock(
                    MobEffects.SATURATION, 12,
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            ));
    public static final Block POTTED_ASIATIC_LILY = registerBlockWithoutBlockItem("potted_asiatic_lily",
            properties -> new FlowerPotBlock(ASIATIC_LILY, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));
    public static final Block POTTED_ENDERBERRY_BUSH = registerBlockWithoutBlockItem("potted_enderberry_bush",
            properties -> new FlowerPotBlock(ENDERBERRY_BUSH, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));


    public static final Block DAFFODIL = registerBlock("daffodil",
            properties ->new FlowerBlock(
                    MobEffects.STRENGTH, 12,
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            ));
    public static final Block POTTED_DAFFODIL = registerBlockWithoutBlockItem("potted_daffodil",
            properties -> new FlowerPotBlock(DAFFODIL, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));

    public static final Block POTTED_SKY_CACTUS = registerBlockWithoutBlockItem("potted_sky_cactus",
            properties -> new FlowerPotBlock(SKY_CACTUS, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));


    public static final Block CLOUD_BLOCK = registerBlock("cloud_block",properties ->
            new Block(properties.noOcclusion().strength(1f)
                    .requiresCorrectToolForDrops()));

    public static final Block AEROSTONE = registerBlock("aerostone",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block SLIMESTONE = registerBlock("slimestone",properties ->
            new SlimestoneBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block SLIMESLATE = registerBlock("slimeslate",properties ->
            new SlimestoneBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block AEROSTONE_BRICKS = registerBlock("aerostone_bricks",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final Block COBBLED_AEROSTONE = registerBlock("cobbled_aerostone",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block CHISELED_AEROSTONE_BRICKS = registerBlock("chiseled_aerostone_bricks",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));

    public static final Block SHADOWSTONE = registerBlock("shadowstone",properties ->
            new Block(properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_STAIRS = registerBlock("shadowstone_stairs", properties -> new StairBlock(ModBlocks.SHADOWSTONE.defaultBlockState(), properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_SLAB = registerBlock("shadowstone_slab", properties -> new SlabBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_WALL = registerBlock("shadowstone_wall", properties -> new WallBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));

    public static final Block POLISHED_SHADOWSTONE = registerBlock("polished_shadowstone",properties ->
            new Block(properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block POLISHED_SHADOWSTONE_STAIRS = registerBlock("polished_shadowstone_stairs", properties -> new StairBlock(ModBlocks.POLISHED_SHADOWSTONE.defaultBlockState(), properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block POLISHED_SHADOWSTONE_SLAB = registerBlock("polished_shadowstone_slab", properties -> new SlabBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block POLISHED_SHADOWSTONE_WALL = registerBlock("polished_shadowstone_wall", properties -> new WallBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));

    public static final Block SHADOWSTONE_BRICKS = registerBlock("shadowstone_bricks",properties ->
            new Block(properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_BRICK_STAIRS = registerBlock("shadowstone_brick_stairs", properties -> new StairBlock(ModBlocks.SHADOWSTONE_BRICKS.defaultBlockState(), properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_BRICK_SLAB = registerBlock("shadowstone_brick_slab", properties -> new SlabBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block CHISELED_SHADOWSTONE = registerBlock("chiseled_shadowstone",properties ->
            new Block(properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SHADOWSTONE_BRICK_WALL = registerBlock("shadowstone_brick_wall", properties -> new WallBlock(properties.strength(5f)
            .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));


    public static final Block MOSSY_COBBLED_AEROSTONE = registerBlock("mossy_cobbled_aerostone",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block OBSIDIAN_DUST = registerBlock(
            "obsidian_dust",properties ->
            new ColoredFallingBlock(
                    new ColorRGBA(6724056),
                    properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).strength(5F).sound(SoundType.SUSPICIOUS_SAND)
            )
    );
    public static final Block AQUAMARINE_SAND = registerBlock(
            "aquamarine_sand",properties ->
            new ColoredFallingBlock(
                    new ColorRGBA(6724056),
                    properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND)
            )
    );
    public static final Block AQUAMARINE_SANDSTONE = registerBlock(
            "aquamarine_sandstone",properties ->
            new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SKY_SAND = registerBlock(
            "sky_sand",properties ->
            new ColoredFallingBlock(
                    new ColorRGBA(6724056),
                    properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND)
            )
    );

    public static final Block SKY_SANDSTONE = registerBlock(
            "sky_sandstone",properties ->
            new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block CUT_SKY_SANDSTONE = registerBlock(
            "cut_sky_sandstone",properties ->
            new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block CHISELED_SKY_SANDSTONE = registerBlock(
            "chiseled_sky_sandstone",properties ->
            new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_SKY_SANDSTONE = registerBlock(
            "smooth_sky_sandstone",properties ->
            new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block PEBBLE = registerBlock(
            "pebble",properties ->
            new StoneBlock(properties.noOcclusion().strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block END_STONE_PEBBLE = registerBlock(
            "end_stone_pebble",properties ->
            new StoneBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks().noOcclusion()));
    public static final Block INVERTED_BLOSSOM = registerBlock(
            "inverted_blossom",properties ->
            new InvertedBlossomBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block MOLTEN_PEBBLE = registerBlock(
            "molten_pebble",properties ->
            new MoltenStoneBlock(properties.noOcclusion().strength(1.5f)
                    .requiresCorrectToolForDrops().lightLevel((state) -> 1).sound(SoundType.STONE)));



    public static final Block SKYBLOOM = registerBlock(
            "skybloom",
            properties ->new SkyFlowerBlock(
                    MobEffects.LEVITATION, 12,
                    properties
                            .mapColor(MapColor.COLOR_LIGHT_GREEN)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            ));

    public static final Block VIOLET = registerBlock(
            "violet",
            properties ->new FlowerBlock(
                    MobEffects.NIGHT_VISION, 12,
                    properties
                            .mapColor(MapColor.COLOR_PURPLE)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            ));

    public static final Block SANGRITE = registerBlock("sangrite",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.SCULK_CATALYST)));
    public static final Block PUMICE = registerBlock("pumice",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.TUFF)));
    public static final Block RHYOLITE = registerBlock("rhyolite",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block RHYOLITE_STAIRS = registerBlock("rhyolite_stairs", properties -> new StairBlock(ModBlocks.RHYOLITE.defaultBlockState(), properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block RHYOLITE_SLAB = registerBlock("rhyolite_slab", properties -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block RHYOLITE_WALL = registerBlock("rhyolite_wall", properties -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block POLISHED_RHYOLITE = registerBlock("polished_rhyolite",properties ->
            new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block POLISHED_RHYOLITE_STAIRS = registerBlock("polished_rhyolite_stairs", properties -> new StairBlock(ModBlocks.POLISHED_RHYOLITE.defaultBlockState(), properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block POLISHED_RHYOLITE_SLAB = registerBlock("polished_rhyolite_slab", properties -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block POTTED_VIOLET = registerBlockWithoutBlockItem("potted_violet",
            properties -> new FlowerPotBlock(VIOLET, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));
    public static final Block BISMUTHITE_BLOCK = registerBlock("bismuthite_block",properties ->
            new Block(properties.strength(8f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block BISMUTHITE_GRATE = registerBlock("bismuthite_grate",properties ->
            new WeatheringCopperGrateBlock(WeatheringCopper.WeatherState.UNAFFECTED,properties.noOcclusion().strength(8f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER_GRATE)));
    public static final Block BISMUTHITE_STAIRS = registerBlock("bismuthite_stairs", properties -> new StairBlock(ModBlocks.BISMUTHITE_BLOCK.defaultBlockState(), properties.sound(SoundType.COPPER).requiresCorrectToolForDrops().strength(8f)));
    public static final Block BISMUTHITE_SLAB = registerBlock("bismuthite_slab", properties -> new SlabBlock(properties.strength(8f).sound(SoundType.COPPER).requiresCorrectToolForDrops()));
    public static final Block BISMUTHITE_DOOR = registerBlock("bismuthite_door", properties -> new DoorBlock(BlockSetType.IRON, properties.sound(SoundType.COPPER).requiresCorrectToolForDrops().strength(8f).noOcclusion()));
    public static final Block BISMUTHITE_TRAPDOOR = registerBlock("bismuthite_trapdoor", properties -> new TrapDoorBlock(BlockSetType.IRON,properties.strength(8f).sound(SoundType.COPPER).requiresCorrectToolForDrops().noOcclusion()));
    public static final Block CUT_BISMUTHITE = registerBlock("cut_bismuthite",properties ->
            new Block(properties.strength(8f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block CHISELED_BISMUTHITE = registerBlock("chiseled_bismuthite",properties ->
            new GlazedTerracottaBlock(properties.strength(8f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)) {
            });
    public static final Block CUT_BISMUTHITE_STAIRS = registerBlock("cut_bismuthite_stairs", properties -> new StairBlock(ModBlocks.CUT_BISMUTHITE.defaultBlockState(), properties.sound(SoundType.COPPER).requiresCorrectToolForDrops().strength(8f)));
    public static final Block CUT_BISMUTHITE_SLAB = registerBlock("cut_bismuthite_slab", properties -> new SlabBlock(properties.strength(8f).sound(SoundType.COPPER).requiresCorrectToolForDrops()));
    public static final Block AEROSTONE_STAIRS = registerBlock("aerostone_stairs", properties -> new StairBlock(ModBlocks.AEROSTONE.defaultBlockState(), properties.sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops().strength(2f)));
    public static final Block AEROSTONE_SLAB = registerBlock("aerostone_slab", properties -> new SlabBlock(properties.strength(2f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final Block POTTED_SKYBLOOM = registerBlockWithoutBlockItem("potted_skybloom",
            properties -> new FlowerPotBlock(SKYBLOOM, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));
    public static final Block COBBLED_AEROSTONE_STAIRS = registerBlock("cobbled_aerostone_stairs", properties -> new StairBlock(ModBlocks.COBBLED_AEROSTONE.defaultBlockState(), properties.sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops().strength(2f)));
    public static final Block COBBLED_AEROSTONE_SLAB = registerBlock("cobbled_aerostone_slab", properties -> new SlabBlock(properties.strength(2f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final Block AEROSTONE_BUTTON = registerBlock("aerostone_button", properties -> new ButtonBlock(BlockSetType.IRON,20,properties.strength(2f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops().noCollision()));
    public static final Block AEROSTONE_PRESSURE_PLATE = registerBlock("aerostone_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.IRON,properties.sound(SoundType.DEEPSLATE).strength(2f).requiresCorrectToolForDrops()));
    public static final Block COBBLED_AEROSTONE_WALL = registerBlock("cobbled_aerostone_wall", properties -> new WallBlock(properties.sound(SoundType.DEEPSLATE).strength(2f).requiresCorrectToolForDrops()));
    public static final Block MOSSY_COBBLED_AEROSTONE_STAIRS = registerBlock("mossy_cobbled_aerostone_stairs", properties -> new StairBlock(ModBlocks.MOSSY_COBBLED_AEROSTONE.defaultBlockState(), properties.sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops().strength(2f)));
    public static final Block MOSSY_COBBLED_AEROSTONE_SLAB = registerBlock("mossy_cobbled_aerostone_slab", properties -> new SlabBlock(properties.strength(2f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final Block MOSSY_COBBLED_AEROSTONE_WALL = registerBlock("mossy_cobbled_aerostone_wall", properties -> new WallBlock(properties.strength(2f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final Block AEROSTONE_BRICK_STAIRS = registerBlock("aerostone_brick_stairs", properties -> new StairBlock(ModBlocks.AEROSTONE_BRICKS.defaultBlockState(), properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final Block AEROSTONE_BRICK_SLAB = registerBlock("aerostone_brick_slab", properties -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final Block AEROSTONE_BRICK_WALL = registerBlock("aerostone_brick_wall", properties -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_BRICKS)));
    public static final Block SKY_SANDSTONE_STAIRS = registerBlock("sky_sandstone_stairs", properties -> new StairBlock(ModBlocks.SKY_SANDSTONE.defaultBlockState(), properties.strength(1.5f).requiresCorrectToolForDrops()));
    public static final Block SKY_SANDSTONE_SLAB = registerBlock("sky_sandstone_slab", properties -> new SlabBlock(properties.strength(1.5f).requiresCorrectToolForDrops()));
    public static final Block SKY_SANDSTONE_WALL = registerBlock("sky_sandstone_wall", properties -> new WallBlock(properties.strength(1.5f).requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SKY_SANDSTONE_STAIRS = registerBlock("smooth_sky_sandstone_stairs", properties -> new StairBlock(ModBlocks.SMOOTH_SKY_SANDSTONE.defaultBlockState(), properties.strength(1.5f).requiresCorrectToolForDrops()));
    public static final Block SMOOTH_SKY_SANDSTONE_SLAB = registerBlock("smooth_sky_sandstone_slab", properties -> new SlabBlock(properties.strength(1.5f).requiresCorrectToolForDrops()));
    public static final Block SKY_SOIL = registerBlock("sky_soil",properties ->
            new Block(properties.randomTicks().strength(1f)
                    .sound(SoundType.ROOTED_DIRT)));

    public static final Block SKY_GRASS_BLOCK = registerBlock("sky_grass_block",properties ->
            new SkygrassBlock(properties.strength(1f)
                    .randomTicks().sound(SoundType.ROOTED_DIRT)));

    public static final Block SKYSHROOM = registerBlock("skyshroom",properties ->new MushroomBlock(HUGE_SKYSHROOM_KEY, properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND).randomTicks()));
    public static final Block POTTED_SKYSHROOM = registerBlockWithoutBlockItem("potted_skyshroom",
            properties -> new FlowerPotBlock(SKYSHROOM, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));
    public static final Block SKYSHROOM_BLOCK = registerBlock("skyshroom_block",properties ->
            new HugeMushroomBlock(properties.strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE_TILES)));
    public static final Block SKY_MYCELIUM = registerBlock("sky_mycelium",properties ->
            new SkygrassBlock(properties.strength(1f)
                    .randomTicks().sound(SoundType.ROOTED_DIRT)));
    public static final Block SLIME_MOLD = registerBlock(
            "slime_mold",properties ->
            new SlimePlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SLIME_BLOCK)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block SLIME_MOLD_TALL = registerBlock(
            "slime_mold_tall",properties ->
            new TallSlimePlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SLIME_BLOCK)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block REEDS = registerBlock(
            "reeds",properties ->
            new ReedsBlock(
                    properties
                            .mapColor(MapColor.COLOR_LIGHT_GREEN)
                            .instabreak()
                            .noCollision()
                            .randomTicks()
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block REEDS_PLANT = registerBlock(
            "reeds_plant",properties ->
            new ReedsPlantBlock(
                    properties
                            .mapColor(MapColor.COLOR_LIGHT_GREEN)


                            .noCollision()
                            .randomTicks()
                            .instabreak()
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block INVERTED_VINES = registerBlock(
            "inverted_vines",properties ->
            new InvertedVineBlock(
                    properties
                            .mapColor(MapColor.COLOR_PINK)
                            .instabreak()
                            .noCollision()
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block INVERTED_VINES_PLANT = registerBlock(
            "inverted_vines_plant",properties ->
            new InvertedVinePlantBlock(
                    properties
                            .mapColor(MapColor.COLOR_PINK)

                            .noCollision()
                            .instabreak()
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block GILDED_VINES = registerBlock(
            "gilded_vines",properties ->
            new GildedVineBlock(
                    properties
                            .mapColor(MapColor.COLOR_YELLOW)
                            .instabreak()
                            .noCollision()
                            .lightLevel((state) -> 7)
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block GILDED_VINES_PLANT = registerBlock(
            "gilded_vines_plant",properties ->
            new GildedVinePlantBlock(
                    properties
                            .mapColor(MapColor.COLOR_YELLOW)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.WEEPING_VINES)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block SCULK_TENDRIL = registerBlock(
            "sculk_tendril",properties ->
            new SculkTendrilBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLUE)
                            .instabreak()
                            .noCollision()
                            .sound(SoundType.SCULK_VEIN)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block SCULK_TENDRIL_PLANT = registerBlock(
            "sculk_tendril_plant",properties ->
            new SculkTendrilPlantBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLUE)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SCULK_VEIN)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block HANGING_SLIME_MOLD = registerBlock(
            "hanging_slime_mold",properties ->
            new HangingSlimeMoldBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .instabreak()
                            .noCollision()
                            .sound(SLIME_BLOCK)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block HANGING_SLIME_MOLD_PLANT = registerBlock(
            "hanging_slime_mold_plant",properties ->
            new HangingSlimeMoldPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SLIME_BLOCK)
                            .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block SHADOW_FERN = registerBlock(
            "shadow_fern",properties ->
            new ShadowPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block SUCCULENT = registerBlock(
            "succulent",properties ->
            new DryVegetationBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block BUBBLEGUM_GRASS = registerBlock(
            "bubblegum_grass",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.NETHER_SPROUTS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block COILED_GRASS = registerBlock(
            "coiled_grass",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.NETHER_SPROUTS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block DARK_DANDELION = registerBlock(
            "dark_dandelion",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block BUBBLEGUM_SHRUB = registerBlock(
            "bubblegum_shrub",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block CRIMSON_SHRUB = registerBlock(
            "crimson_shrub",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block PERIWINKLE_SHRUB = registerBlock(
            "periwinkle_shrub",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block WARPED_SHRUB = registerBlock(
            "warped_shrub",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block NETHER_SHRUB = registerBlock(
            "nether_shrub",properties ->
            new NetherShrubBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block FROZEN_BUSH = registerBlock(
            "frozen_bush",properties ->
            new FrozenBushBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLUE)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GLASS)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block SHORT_FROZEN_GRASS = registerBlock(
            "short_frozen_grass",properties ->
                    new FrozenBushBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLUE)
                                    .replaceable()
                                    .noCollision()
                                    .instabreak()
                                    .sound(SoundType.GLASS)
                                    .offsetType(BlockBehaviour.OffsetType.XYZ)
                                    .pushReaction(PushReaction.DESTROY)
                    )
    );
    public static final Block TALL_FROZEN_GRASS = registerBlock(
            "tall_frozen_grass",properties ->
                    new FrozenBushBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLUE)
                                    .replaceable()
                                    .noCollision()
                                    .instabreak()
                                    .sound(SoundType.GLASS)
                                    .offsetType(BlockBehaviour.OffsetType.XYZ)
                                    .pushReaction(PushReaction.DESTROY)
                    )
    );
    public static final Block DESERT_BUSH = registerBlock(
            "desert_bush",properties ->
            new DryVegetationBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block POTTED_DESERT_BUSH = registerBlockWithoutBlockItem("potted_desert_bush",
            properties -> new FlowerPotBlock(DESERT_BUSH, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));
    public static final Block SKY_GRASS_SHORT = registerBlock(
            "sky_grass_short",properties ->
            new SkyPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block PERIWINKLE_HYDRANGEA = registerBlock(
            "periwinkle_hydrangea",properties ->
            new TallNetherPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block CRIMSON_HYDRANGEA = registerBlock(
            "crimson_hydrangea",properties ->
            new TallNetherPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block WARPED_HYDRANGEA = registerBlock(
            "warped_hydrangea",properties ->
            new TallNetherPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block SHADOW_FERN_TALL = registerBlock(
            "shadow_fern_tall",properties ->
            new TallShadowPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block GLOWING_CANE = registerBlock(
            "glowing_cane",properties ->
            new GlowingCaneBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.SOUL_SAND)
                            .pushReaction(PushReaction.DESTROY)
                            .lightLevel((state) -> 7)
            )
    );
    public static final Block GLOWING_CAVE_FUNGUS = registerBlock(
            "glowing_cave_fungus",properties ->
            new TreeFungusBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .randomTicks()
                            .pushReaction(PushReaction.DESTROY)
                            .lightLevel((state) -> 7)
            )
    );
    public static final Block TREE_FUNGUS_RED = registerBlock(
            "tree_fungus_red",properties ->
            new TreeFungusBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .randomTicks()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block TREE_FUNGUS_BROWN = registerBlock(
            "tree_fungus_brown",properties ->
            new TreeFungusBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .randomTicks()
                            .sound(SoundType.GRASS)
                            .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block SKY_GRASS_TALL = registerBlock(
            "sky_grass_tall",properties ->
            new TallSkyPlantBlock(
                    properties
                            .mapColor(MapColor.GRASS)
                            .replaceable()
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XYZ)
                            .pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Block POTTED_SUCCULENT = registerBlockWithoutBlockItem("potted_succulent",
            properties -> new FlowerPotBlock(SUCCULENT, properties.mapColor(MapColor.GRASS).noOcclusion()
                    .instabreak().pushReaction(PushReaction.DESTROY)));

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name), function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name)))));
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        Abovenbelow.LOGGER.info("Registering Mod Blocks for " + Abovenbelow.MOD_ID);
    }
}
