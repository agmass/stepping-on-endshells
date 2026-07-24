package org.agmas.client.datagen;

//? if >=26.1 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
*///? } else {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
 //? }
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
//? if <=1.20.1 {
/*import net.minecraft.data.recipes.FinishedRecipe;
 *///? }
import net.minecraft.data.recipes.RecipeCategory;
//? if >=1.20.4 {
import net.minecraft.data.recipes.RecipeOutput;
//? }
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
//?if >=26.3 {
/*import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.advancements.Advancement;
*///? }
import org.agmas.init.ModBlocks;
import org.agmas.init.ModItems;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;

public class ModRecipeProvider extends FabricRecipeProvider {

    //? if >=26.1 {
    /*public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        *///? } else {
        public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
         //? }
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
    /*@Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipeOutput1, BootstrapContext<Advancement> bootstrapContext1) {
        return new RecipeProvider(recipeOutput1,bootstrapContext1) {
            *///? } else if >=1.21.4 {
    /*@Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
    *///? }
            @Override
            //? if >=1.21.4 {
            /*public void buildRecipes() {
                *///? } else if >=1.20.4 {
                public void buildRecipes(RecipeOutput recipeOutput) {
                 //? } else {
                /*public void buildRecipes(Consumer<FinishedRecipe> recipeOutput) {
                 *///? }

                //?if >=26.3 {
                /*RecipeOutput recipeOutput = (RecipeOutput) recipeOutput1;
                *///? }

                shaped(RecipeCategory.COMBAT, ModItems.FAKE_ENDER_PEARL)
                        .pattern("EEE")
                        .pattern("EEE")
                        .pattern("EEE")
                        .define('E', ModItems.ENDER_PEARL_NUGGET)
                        .unlockedBy("has_ingredient", has(ModItems.ENDER_PEARL_NUGGET))
                        .save(recipeOutput);

                shaped(RecipeCategory.COMBAT, ModBlocks.ENDERSTONE)
                        .pattern("EEE")
                        .pattern("EEE")
                        .pattern("EEE")
                        .define('E', ModItems.ENDER_ESSENCE)
                        .unlockedBy("has_ingredient", has(ModItems.ENDER_ESSENCE))
                        .save(recipeOutput);

                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ENDER_YOLK),
                        RecipeCategory.FOOD,
                        //? if >=26.1 {
                        /*CookingBookCategory.FOOD,
                        *///? }
                        ModItems.SCRAMBLED_ENDER_PEARL,
                        0.1f,
                        200
                ).unlockedBy("has_ingredient", has(ModItems.ENDER_YOLK)).save(recipeOutput);

                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.ENDER_ESSENCE),
                        RecipeCategory.FOOD,
                        //? if >=26.1 {
                        /*CookingBookCategory.FOOD,
                        *///? }
                        Items.STICK,
                        0.1f,
                        200
                ).unlockedBy("has_ingredient", has(ModItems.ENDER_ESSENCE)).save(recipeOutput);
            }

            //? if >=1.21.4 {
        /*};
    }
    *///? }

}
