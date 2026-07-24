package org.agmas;

import net.fabricmc.api.ModInitializer;

//? if >=1.21.11 {
/*import net.minecraft.resources.Identifier;
*///?} else {
import net.minecraft.resources.ResourceLocation;
//? }
import org.agmas.init.ModBlocks;
import org.agmas.init.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SteppingOnEndshells implements ModInitializer {
	public static final String MOD_ID = "stepping-on-endshells";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.init();
		ModBlocks.init();
	}

	//? if >=1.21.11 {
	/*public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
	*///?} else if >=1.21.4 {
	/*public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
	*///? } else {
	public static ResourceLocation id(String path) {
		return ResourceLocation.tryParse(MOD_ID+":"+path);
	}
	//? }
}
