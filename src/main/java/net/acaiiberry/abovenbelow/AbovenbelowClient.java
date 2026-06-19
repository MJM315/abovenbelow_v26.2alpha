package net.acaiiberry.abovenbelow;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.particle.FallingStormParticle;
import net.acaiiberry.abovenbelow.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.particle.DripParticle;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.particle.SuspendedParticle;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.WaterloggedTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.List;

public class AbovenbelowClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.PURPLE_WILDFLOWERS);
        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.PURPLE_PETALS,ModBlocks.BLUE_PETALS,ModBlocks.WHITE_PETALS);

        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.CRABGRASS);


        BlockColorRegistry.register(List.of(BlockTintSources.foliage()), ModBlocks.PAPAYA_LEAVES);
        BlockColorRegistry.register(List.of(BlockTintSources.foliage()), ModBlocks.FLOWERING_VINES);

        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()),ModBlocks.WEEDS);
        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.GRASSY_SAND);
        BlockColorRegistry.register(List.of(BlockTintSources.grass(),new BlockTintSource() {
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                float s = 0.4f;
                float b = 0.9f;

                Color foliage = Color.getHSBColor((float)((100d+(130d*(Math.sin((pos.getX()/0.1d+pos.getY()/0.3d+pos.getZ()/0.5d)))))/360d),s,b);
                return foliage.getRGB();
            }

            @Override
            public int color(BlockState state) {
                return 0xFFFFDAB9; // Color code in hex format
            }
        }),ModBlocks.SKY_GRASS_BLOCK);
        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.SKY_GRASS_SHORT);
        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.SKY_GRASS_TALL);



        BlockColorRegistry.register(List.of(BlockTintSources.grass(),BlockTintSources.grass()), ModBlocks.RED_GRASSY_SAND);
        BlockColorRegistry.register(List.of(BlockTintSources.grass()),Blocks.GRASS_BLOCK);













        ParticleProviderRegistry.getInstance().register(ModParticles.ANTISPIRAL_LEAVES, FallingLeavesParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.END_PARTICLE, FallingLeavesParticle.CherryProvider::new);

        ParticleProviderRegistry.getInstance().register(ModParticles.WISTERIA_LEAVES, FallingLeavesParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.BLUE_WISTERIA_LEAVES, FallingLeavesParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.WHITE_WISTERIA_LEAVES, FallingLeavesParticle.CherryProvider::new);

        ParticleProviderRegistry.getInstance().register(ModParticles.INVERTED_LEAVES, FallingLeavesParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.ORANGE_MAPLE_LEAVES, FallingLeavesParticle.PaleOakProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.YELLOW_MAPLE_LEAVES, FallingLeavesParticle.PaleOakProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.GREEN_MAPLE_LEAVES, FallingLeavesParticle.PaleOakProvider::new);


        ParticleProviderRegistry.getInstance().register(ModParticles.BLIZZARD_PARTICLE, FallingStormParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.SANDSTORM_PARTICLE, FallingStormParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.SANGRITE_PARTICLE, FallingStormParticle.CherryProvider::new);



        ParticleProviderRegistry.getInstance().register(ModParticles.FALLING_INVERTED_BLOSSOM, DripParticle.SporeBlossomFallProvider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.INVERTED_SPORES_AIR, SuspendedParticle.SporeBlossomAirProvider::new);

        BlockColorRegistry.register(List.of(new BlockTintSource() {
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                float s = 0.2f;
                float b = 0.9f;

                Color foliage = Color.getHSBColor((float)((100d+(130d*(Math.sin((pos.getX()/50d+pos.getY()/50d+pos.getZ()/50d)))))/360d),s,b);
                return foliage.getRGB();
            }

            @Override
            public int color(BlockState state) {
                return 0xFFFFDAB9; // Color code in hex format
            }
        }), ModBlocks.FROSTED_PINE_LEAVES);
        BlockColorRegistry.register(List.of(new BlockTintSource() {
            public boolean coldCondition(BlockPos blockPos,BlockAndTintGetter level, BlockState state) {
                BlockPos pos = blockPos.below();
                return (level.getBlockState(pos).is(ModBlocks.CRYOGENIC_END_STONE));
            }
            public boolean warmCondition(BlockPos blockPos,BlockAndTintGetter level, BlockState state) {
                BlockPos pos = blockPos.below();
                return (level.getBlockState(pos).is(ModBlocks.THERMAL_END_STONE));
            }
            public boolean purpleCondition(BlockPos blockPos,BlockAndTintGetter level, BlockState state) {
                BlockPos pos = blockPos.below();
                return (level.getBlockState(pos).is(ModBlocks.OBSIDIAN_DUST));
            }
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                if(warmCondition(pos, level, state)) {
                    Color spikes = Color.getHSBColor(0.06f,0.7f,1);
                    return spikes.getRGB();


                } else if(coldCondition(pos, level, state)) {
                    Color spikes = Color.getHSBColor(0.52f,0.7f,1);
                    return spikes.getRGB();


                } else if(purpleCondition(pos, level, state)) {
                    Color spikes = Color.getHSBColor(0.74f,0.9f,1);
                    return spikes.getRGB();


                }else {
                    Color spikes = Color.getHSBColor(1f,0,1);
                    return spikes.getRGB();

                }

            }

            @Override
            public int color(BlockState state) {
                return 0xFFFFDAB9; // Color code in hex format
            }
        }), ModBlocks.END_STONE_SPIKES);

        BlockColorRegistry.register(List.of(new BlockTintSource() {
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                float s = 0.6f;
                float b = 0.9f;

                Color foliage = Color.getHSBColor((float)((100d+(130d*(Math.sin((pos.getX()/50d+pos.getY()/50d+pos.getZ()/50d)))))/360d),s,b);
                return foliage.getRGB();
            }

            @Override
            public int color(BlockState state) {
                return 0xFFFFDAB9; // Color code in hex format
            }
        }), ModBlocks.STARDUST_BLOCK);

        BlockColorRegistry.register(List.of(new BlockTintSource() {
            public boolean condition(BlockPos blockPos,BlockAndTintGetter level, BlockState state) {
                return (level.getFluidState(blockPos).is(Fluids.WATER));
            }
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                Color sand = Color.getHSBColor(1f,0,1);
                BlockPos blockPos;
                BlockPos blockPos2;
                BlockPos blockPos3;
                BlockPos blockPos4;
                BlockPos blockPos5;
                float waterColor = 1;



                for (Direction direction : Direction.Plane.HORIZONTAL) {
                        blockPos = pos.relative(direction);
                        blockPos2 = pos.relative(direction.getClockWise());
                        blockPos3 = pos.relative(direction,2);
                        blockPos4 = pos.relative(direction.getClockWise()).relative(direction);
                        blockPos5 = pos.relative(direction.getClockWise(),2);






                        if (condition(blockPos,level,state)||condition(blockPos.above(),level,state)||condition(blockPos.below(),level,state)) {
                            if(waterColor>0.7f){
                                waterColor = 0.7f;
                            }
                        } else if (condition(blockPos2,level,state)||condition(blockPos2.above(),level,state)||condition(blockPos2.below(),level,state)) {
                            if(waterColor>0.7f){
                                waterColor = 0.7f;
                            }
                        } else if (condition(blockPos3,level,state)||condition(blockPos3.above(),level,state)||condition(blockPos3.below(),level,state)) {
                            if(waterColor>0.85f){
                                waterColor = 0.85f;
                            }
                        } else if (condition(blockPos4,level,state)||condition(blockPos4.above(),level,state)||condition(blockPos4.below(),level,state)) {
                            if(waterColor>0.85f){
                                waterColor = 0.85f;
                            }
                        } else if (condition(blockPos5,level,state)||condition(blockPos5.above(),level,state)||condition(blockPos5.below(),level,state)) {
                            if(waterColor>0.85f){
                                waterColor = 0.85f;
                            }
                        }
                    sand = Color.getHSBColor(1f, 0, waterColor);

                }



                return sand.getRGB();
            }

            @Override
            public int color(BlockState state) {
                return 0xFFFFDAB9; // Color code in hex format
            }
        }), Blocks.SAND,Blocks.RED_SAND,ModBlocks.AQUAMARINE_SAND,ModBlocks.SKY_SAND,Blocks.MUD,Blocks.CLAY);




    }
}