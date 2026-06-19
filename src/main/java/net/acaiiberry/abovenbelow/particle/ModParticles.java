package net.acaiiberry.abovenbelow.particle;


import net.acaiiberry.abovenbelow.Abovenbelow;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModParticles {

    public static final SimpleParticleType FALLING_INVERTED_BLOSSOM =
            registerParticle("falling_inverted_blossom", FabricParticleTypes.simple());
    public static final SimpleParticleType INVERTED_SPORES_AIR =
            registerParticle("inverted_spores_air", FabricParticleTypes.simple());
    public static final SimpleParticleType ANTISPIRAL_LEAVES =
            registerParticle("antispiral_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType INVERTED_LEAVES =
            registerParticle("inverted_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType ORANGE_MAPLE_LEAVES =
            registerParticle("orange_maple_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType YELLOW_MAPLE_LEAVES =
            registerParticle("yellow_maple_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType GREEN_MAPLE_LEAVES =
            registerParticle("green_maple_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType WISTERIA_LEAVES =
            registerParticle("wisteria_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType BLUE_WISTERIA_LEAVES =
            registerParticle("blue_wisteria_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType WHITE_WISTERIA_LEAVES =
            registerParticle("white_wisteria_leaves", FabricParticleTypes.simple());
    public static final SimpleParticleType SANDSTORM_PARTICLE =
            registerParticle("sandstorm", FabricParticleTypes.simple());
    public static final SimpleParticleType BLIZZARD_PARTICLE =
            registerParticle("blizzard", FabricParticleTypes.simple());
    public static final SimpleParticleType SANGRITE_PARTICLE =
            registerParticle("sangrite_particle", FabricParticleTypes.simple());
    public static final SimpleParticleType END_PARTICLE =
            registerParticle("end_particle", FabricParticleTypes.simple());


    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name), particleType);
    }
    public static void registerParticles() {
        Abovenbelow.LOGGER.info("Registering Particles for " + Abovenbelow.MOD_ID);
    }
}
