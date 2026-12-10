package org.agmas.stepping_on_endshells.datagen;

//? if >=1.18 {
//? if >=26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? } else if >1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
*///? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
*///? }
//? if >=1.21.4 {
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
//? } else {
/*import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.*;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
*///? }
import org.agmas.stepping_on_endshells.init.ModBlocks;
import org.agmas.stepping_on_endshells.init.ModItems;


public class ModModelProvider extends FabricModelProvider {

    //? if >=26.1 {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }
    //? } else if >1.18 {
    /*public ModModelProvider(FabricDataOutput output) {
        super(output);
    }
    *///? } else {
    /*public ModModelProvider(FabricDataGenerator output) {
        super(output);
    }
    *///? }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.ENDERSTONE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {

        itemModelGenerator.generateFlatItem(ModItems.ENDER_PEARL_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.CRACKED_ENDER_PEARL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ENDER_YOLK, ModelTemplates.FLAT_ITEM);;
        itemModelGenerator.generateFlatItem(ModItems.ENDER_ESSENCE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.SCRAMBLED_ENDER_PEARL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.FAKE_ENDER_PEARL, ModelTemplates.FLAT_ITEM);

    }
}
//? }
