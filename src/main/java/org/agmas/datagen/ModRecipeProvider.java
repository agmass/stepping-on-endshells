package org.agmas.datagen;

//? if >1.16.5 {
//? if >=26.1 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? } else >1.18 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
 *///? } else {
/*import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
*///? }

//? if >1.17
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
//? if >1.18 {
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.core.HolderLookup;
//? }
//? if <=1.20.1 {
/*
import net.minecraft.data.recipes.FinishedRecipe;
 *///? }
//? if >=1.20.4 {
import net.minecraft.data.recipes.RecipeOutput;
//? }
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
//? if <=1.17 {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipesProvider;
*///? }
//? if >=26.1 {
import net.minecraft.world.item.crafting.CookingBookCategory;
//? }
import net.minecraft.world.item.crafting.Ingredient;
//?if >=26.3 {
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.advancements.Advancement;
//? }
import org.agmas.init.ModBlocks;
import org.agmas.init.ModItems;

import net.minecraft.data.recipes.RecipeProvider;
import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;


import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;
//? if >1.17 {
public class ModRecipeProvider extends FabricRecipeProvider {
//? } else {
/*public class ModRecipeProvider extends FabricRecipesProvider {
*///? }

    //? if >=26.1 {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
     //? } else if >1.18 {
    /*public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
     *///? } else {
    /*public ModRecipeProvider(FabricDataGenerator output) {
        *///? }
        //? if <1.21.1 {
        /*super(output);
        *///?} else {
        super(output, registriesFuture);
         //? }
    }

    public String getName() {
        return "Stepping On Endshells Recipes";
    }



    //? if >=26.3 {
    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipeOutput1, BootstrapContext<Advancement> bootstrapContext1) {
        return new RecipeProvider(recipeOutput1,bootstrapContext1) {
            //? } else if >=1.21.4 {
    /*@Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
        return new RecipeProvider(provider, output) {
    *///? }
            @Override
            //? if >=1.21.4 {
            public void buildRecipes() {
                //? } else if >=1.20.4 {
                /*public void buildRecipes(RecipeOutput output) {
                 *///? } else if >1.18 {
                /*public void buildRecipes(Consumer<FinishedRecipe> output) {
                *///? } else {
                /*public void generateRecipes(Consumer<FinishedRecipe> output) {
                *///? }



                //? if >1.18 {
                shaped(RecipeCategory.COMBAT, ModItems.FAKE_ENDER_PEARL)
                //? } else {
                /*shaped(ModItems.FAKE_ENDER_PEARL)
                *///? }
                        .pattern("EEE")
                        .pattern("EEE")
                        .pattern("EEE")
                        .define('E', ModItems.ENDER_PEARL_NUGGET)
                        .unlockedBy("has_ingredient", has(ModItems.ENDER_PEARL_NUGGET))
                        .save(output);

                //? if >1.18 {
                shaped(RecipeCategory.COMBAT, ModBlocks.ENDERSTONE)
                 //? } else {
                /*shaped(ModBlocks.ENDERSTONE)
                *///? }
                        .pattern("EEE")
                        .pattern("EEE")
                        .pattern("EEE")
                        .define('E', ModItems.ENDER_ESSENCE)
                        .unlockedBy("has_ingredient", has(ModItems.ENDER_ESSENCE))
                        .save(output);

                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ENDER_YOLK),
                        //? if >1.18 {
                        RecipeCategory.FOOD,
                        //? }
                        //? if >=26.1 {
                        CookingBookCategory.FOOD,
                        //? }
                        ModItems.SCRAMBLED_ENDER_PEARL,
                        0.1f,
                        200
                ).unlockedBy("has_ingredient", has(ModItems.ENDER_YOLK)).save(output);

                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ENDER_ESSENCE),
                        //? if >1.18 {
                        RecipeCategory.FOOD,
                         //? }
                        //? if >=26.1 {
                        CookingBookCategory.FOOD,
                        //? }
                        Items.STICK,
                        0.1f,
                        200
                ).unlockedBy("has_ingredient", has(ModItems.ENDER_ESSENCE)).save(output);
            }

            //? if >=1.21.4 {
        };
    }
    //? }

}

//? }