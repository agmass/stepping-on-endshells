package org.agmas.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.agmas.client.datagen.ModLanguageProvider;
import org.agmas.client.datagen.ModLootTableProvider;
import org.agmas.client.datagen.ModModelProvider;
import org.agmas.client.datagen.ModRecipeProvider;

public class SteppingOnEndshellsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		//? if >1.18 {
		/*FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		*///? } else {
		FabricDataGenerator pack = fabricDataGenerator;
		//? }

		pack.addProvider(ModLanguageProvider::new);
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModLootTableProvider::new);
	}
}
