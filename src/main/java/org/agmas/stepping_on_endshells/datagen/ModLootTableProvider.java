package org.agmas.stepping_on_endshells.datagen;

//? if >1.16.5 {
//? if >=26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
//? } else if >1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
*///? } else =1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
*///? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTablesProvider;
*///? }

//? if >1.18 {
import net.minecraft.core.HolderLookup;
//? }
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
//? if <26.3
//import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
//? if >=26.3
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.agmas.stepping_on_endshells.init.ModBlocks;
import org.agmas.stepping_on_endshells.init.ModItems;
import java.util.concurrent.CompletableFuture;


//? if >=26.1 {
public class ModLootTableProvider extends FabricBlockLootSubProvider {
//?} else if >1.17 {
/*public class ModLootTableProvider extends FabricBlockLootTableProvider {
    *///? } else {
    /*public class ModLootTableProvider extends FabricBlockLootTablesProvider {
    *///? }

    //? if >=26.1 {
    public ModLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
     //? } else if >1.18 {
    /*public ModLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    *///? } else {
    /*public ModLootTableProvider(FabricDataGenerator output) {
    *///? }
        //? if <1.21.1 {
        /*super(output);
        *///?} else {
        super(output, registriesFuture);
         //? }
    }

    @Override
    //? if >1.18 {
    public void generate() {
    //? } else {
    /*public void generateBlockLootTables() {
    *///? }
        add(ModBlocks.ENDERSTONE, LootTable.lootTable().withPool(applyExplosionCondition(ModItems.ENDER_ESSENCE, LootPool.lootPool()
                //? if <26.3
                //.setRolls(UniformGenerator.between(1,9))
                //? if >=26.3
                .setRolls(ContextIntProviders.between(1,9))
                .add(LootItem.lootTableItem(ModItems.ENDER_ESSENCE))))
        );

    }

}
//? }