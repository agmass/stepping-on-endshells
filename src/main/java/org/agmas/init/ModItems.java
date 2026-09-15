package org.agmas.init;

//? if >=26.1 {
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//? } else if >1.18 {

/*import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
 *///? }
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;
import net.minecraft.core.Registry;
//? if >1.18 {
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
//? }
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
//? if >=1.21.4 {
import net.minecraft.world.item.component.Consumables;
//? } else {
/*import net.minecraft.world.item.ChorusFruitItem;
*///? }
import net.minecraft.world.item.SnowballItem;
import org.agmas.SteppingOnEndshells;

import java.util.function.Function;

public class ModItems {

    public static final Item ENDER_YOLK = register("ender_yolk",
            //? if >=1.21.4 {
            Item::new
            //? } else {
            /*ChorusFruitItem::new
             *///? }
            , new Item.Properties()
                    //? if <=1.18 {
                    /*.tab(CreativeModeTab.TAB_FOOD)
                    *///? }
                    .food(
            //? if >=1.21.4 {
            new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(0.1f).build(), Consumables.CHORUS_FRUIT)
             //? } else if >=1.21.1 {
            /*new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(0.1f).build())
            *///? } else {
            /*new FoodProperties.Builder().alwaysEat().nutrition(1).saturationMod(0.1f).build())
             *///? }
    );
    public static final Item SCRAMBLED_ENDER_PEARL = register("scrambled_ender_pearl",
            //? if >=1.21.4 {
            Item::new
             //? } else {
            /*ChorusFruitItem::new
            *///? }
            , new Item.Properties()
                    //? if <=1.18 {
                    /*.tab(CreativeModeTab.TAB_FOOD)
                    *///? }
                    .food(
            //? if >=1.21.4 {
            new FoodProperties.Builder().alwaysEdible().nutrition(6).saturationModifier(0.5f).build(), Consumables.CHORUS_FRUIT)
            //? } else if >=1.21.1 {
            /*new FoodProperties.Builder().alwaysEdible().nutrition(6).saturationModifier(0.5f).build())
            *///? } else {
            /*new FoodProperties.Builder().alwaysEat().nutrition(6).saturationMod(0.5f).build())
            *///? }
    );

    public static final Item CRACKED_ENDER_PEARL = register("cracked_ender_pearl", Item::new, new Item.Properties()
        //? if <=1.18 {
                    /*.tab(CreativeModeTab.TAB_MATERIALS)
        *///? }
    );
    public static final Item ENDER_PEARL_NUGGET = register("ender_pearl_nugget", Item::new, new Item.Properties()
        //? if <=1.18 {
            /*.tab(CreativeModeTab.TAB_MATERIALS)
        *///? }
    );
    public static final Item FAKE_ENDER_PEARL = register("fake_ender_pearl", SnowballItem::new, new Item.Properties()
        //? if <=1.18 {
            /*.tab(CreativeModeTab.TAB_TOOLS)
        *///? }
    );
    public static final Item ENDER_ESSENCE = register("ender_essence", Item::new, new Item.Properties()
        //? if <=1.18 {
            /*.tab(CreativeModeTab.TAB_MATERIALS)
        *///? }
    );


    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {

        //? if >1.18 {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, SteppingOnEndshells.id(name));
        //? }

        T item = itemFactory.apply(settings
                //? if >=1.21.4 {
                .setId(itemKey)
                //? }
        );


        //? if >1.18 {
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
        //? } else {
        /*return Registry.register(Registry.ITEM, SteppingOnEndshells.id(name), item);

        *///? }

    }

    public static void init() {

        //? if >1.18 {

        //? if >=26.1 {
        
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
        //? } else {
        /*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
         *///? }
        .register((creativeTab) -> {
            creativeTab.accept(ENDER_ESSENCE);
            creativeTab.accept(ENDER_PEARL_NUGGET);
            creativeTab.accept(CRACKED_ENDER_PEARL);
        });


        //? if >=26.1 {
        
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
        //? } else {
        /*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS)
        *///? }
        .register((creativeTab) -> {
            creativeTab.accept(ENDER_YOLK);
            creativeTab.accept(SCRAMBLED_ENDER_PEARL);
        });



        //? if >=26.1 {
        
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS)
        //? } else {
        /*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
                *///? }
                .register((creativeTab) -> {
                    creativeTab.accept(ModBlocks.ENDERSTONE);
                });

        //? if >=26.1 {
        
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
        //? } else {
        /*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
        *///? }
        .register((creativeTab) -> {
            creativeTab.accept(FAKE_ENDER_PEARL);
        });

        //? }
    }
}
