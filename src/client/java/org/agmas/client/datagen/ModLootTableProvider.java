package org.agmas.client.datagen;

//? if >=26.1 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
*///? } else if >1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
*///? } else {
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
//? }

//? if >1.18 {
/*import net.minecraft.core.HolderLookup;
*///? }
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import org.agmas.init.ModBlocks;
import org.agmas.init.ModItems;

import java.util.concurrent.CompletableFuture;

//? if >=26.1 {
/*public class ModLootTableProvider extends FabricBlockLootSubProvider {
*///?} else {
public class ModLootTableProvider extends FabricBlockLootTableProvider {
    //? }
    //? if >=26.1 {
    /*public ModLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
     *///? } else if >1.18 {
    /*public ModLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    *///? } else {
    public ModLootTableProvider(FabricDataGenerator output) {
    //? }
        //? if <1.21.1 {
        super(output);
        //?} else {
        /*super(output, registriesFuture);
         *///? }
    }

    @Override
    //? if >1.18 {
    /*public void generate() {
    *///? } else {
    public void generateBlockLootTables() {
    //? }
        add(ModBlocks.ENDERSTONE, LootTable.lootTable().withPool(applyExplosionCondition(ModItems.ENDER_ESSENCE, LootPool.lootPool()
                .setRolls(UniformGenerator.between(1,9))
                .add(LootItem.lootTableItem(ModItems.ENDER_ESSENCE))))
        );

    }

}