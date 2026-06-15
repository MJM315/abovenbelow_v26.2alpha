package net.acaiiberry.abovenbelow;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.item.ModItemGroups;
import net.acaiiberry.abovenbelow.item.ModItems;
import net.acaiiberry.abovenbelow.particle.ModParticles;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Abovenbelow implements ModInitializer {
	public static final String MOD_ID = "abovenbelow";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    @Override
    public void onInitialize() {
        ModItemGroups.registerModCreativeModeTabs();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModParticles.registerParticles();






    }
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

	}
}