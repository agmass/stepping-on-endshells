package org.agmas;

import net.fabricmc.api.ModInitializer;

//? if >=1.21.11 {
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.resources.ResourceLocation;
*///? }
import org.agmas.init.ModBlocks;
import org.agmas.init.ModItems;

public class SteppingOnEndshells implements ModInitializer {
	public static final String MOD_ID = "stepping-on-endshells";

	@Override
	public void onInitialize() {
		ModItems.init();
		ModBlocks.init();
	}

	//? if >=1.21.11 {
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
	//?} else if >=1.21.4 {
	/*public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
	*///? } else if >1.16.5 {
	/*public static ResourceLocation id(String path) {
		return ResourceLocation.tryParse(MOD_ID+":"+path);
	}*/
	//? } else {
	/*public static ResourceLocation id(String path) {
		return ResourceLocation.of(MOD_ID+":"+path,':');
	}

	*///? }
}
