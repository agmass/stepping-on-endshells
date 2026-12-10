package org.agmas.stepping_on_endshells.datagen;

//? if >1.17 {
//? if >=26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? } else if >1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
*///? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
*///? }
//? if >1.18 {
import net.minecraft.core.HolderLookup;
//? }
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import org.agmas.stepping_on_endshells.init.ModBlocks;
import org.agmas.stepping_on_endshells.init.ModItems;
import java.util.concurrent.CompletableFuture;


public class ModLanguageProvider extends FabricLanguageProvider {

    //? if >=26.1 {
    public ModLanguageProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
     //? } else if >=1.21.1 {
    /*public ModLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    *///? } else if >1.18 {
    /*public ModLanguageProvider(FabricDataOutput dataOutput) {
    *///? } else {
    /*public ModLanguageProvider(FabricDataGenerator dataOutput) {
    *///? }
        //? if <1.21.1 {
        /*super(dataOutput);
        *///? }
    }

    @Override
    //? if >=1.21.1 {
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
    //? } else {
    /*public void generateTranslations(TranslationBuilder translationBuilder) {
    *///? }
        translationBuilder.add(ModItems.ENDER_YOLK, "Ender Yolk");
        translationBuilder.add(ModItems.SCRAMBLED_ENDER_PEARL, "Scrambled Ender Pearl");
        translationBuilder.add(ModItems.CRACKED_ENDER_PEARL, "Cracked Ender Pearl");
        translationBuilder.add(ModItems.ENDER_PEARL_NUGGET, "Ender Pearl Nugget");
        translationBuilder.add(ModItems.FAKE_ENDER_PEARL, "\"Ender Pearl\"");
        translationBuilder.add(ModBlocks.ENDERSTONE, "Enderstone");
        translationBuilder.add(ModItems.ENDER_ESSENCE, "Ender Essence");
        translationBuilder.add("item.steppingonendshells.enderstone", "Enderstone");
    }
}
//? }