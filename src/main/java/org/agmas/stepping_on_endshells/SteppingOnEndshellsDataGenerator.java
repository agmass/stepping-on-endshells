package org.agmas.stepping_on_endshells;

//? if >1.16.5 {
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
//? if >=1.18 {

import org.agmas.stepping_on_endshells.datagen.ModModelProvider;
import org.agmas.stepping_on_endshells.datagen.ModLanguageProvider;
//? }
import org.agmas.stepping_on_endshells.datagen.ModLootTableProvider;
import org.agmas.stepping_on_endshells.datagen.ModRecipeProvider;

public class SteppingOnEndshellsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		//? if >1.18 {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		//? } else {
		/*FabricDataGenerator pack = fabricDataGenerator;
		*///? }

		//? if >=1.18 {
		pack.addProvider(ModLanguageProvider::new);
		pack.addProvider(ModModelProvider::new);
		//? }
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModLootTableProvider::new);
	}
}

//? }