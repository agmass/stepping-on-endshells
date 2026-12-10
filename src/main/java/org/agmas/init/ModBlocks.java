package org.agmas.init;

import net.minecraft.core.Registry;
//? if >1.18 {
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
//? }
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
//? if <26.4 {
/*import net.minecraft.world.level.block.SoundType;
*///? } else {
import net.minecraft.world.level.block.sounds.BlockSoundSets;
//?}
import net.minecraft.world.level.block.state.BlockBehaviour;
//? if <=1.19 {
/*import net.minecraft.world.level.material.Material;
*///? }
import org.agmas.SteppingOnEndshells;

import java.util.function.Function;

public class ModBlocks {

    public static final Block ENDERSTONE = register(
            "enderstone",
            Block::new,
            //? if >1.19 {
            BlockBehaviour.Properties.of()
            //? } else {
            /*BlockBehaviour.Properties.of(Material.METAL)
            *///? }
                    //? if >1.16.5 <26.4
                    /*.sound(SoundType.AMETHYST)*/
                    //? if <=1.16.5
                    //.sound(SoundType.GLASS)
                    //? if >=26.4 {
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    //?}

                    .lightLevel((l)->15),
            true
    );

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, boolean shouldRegisterItem) {

        Block block = blockFactory.apply(properties
                //? if >=1.21.4 {
                .setId(keyOfBlock(name))
                //? }
        );

        // Sometimes, you may not want to register an item for the block.
        // Eg: if it's a technical block like `minecraft:moving_piston` or `minecraft:end_gateway`
        if (shouldRegisterItem) {

            BlockItem blockItem = new BlockItem(block, new Item.Properties()
                    //? if <=1.18 {
                    /*.tab(CreativeModeTab.TAB_BUILDING_BLOCKS)
                    *///? }
                    //? if >=1.21.4 {
                    .setId(keyOfItem(name)).useBlockDescriptionPrefix()
                    //? }
                    );

            //? if >1.18 {
            Registry.register(BuiltInRegistries.ITEM, SteppingOnEndshells.id(name), blockItem);
            //? } else {
            /*Registry.register(Registry.ITEM, SteppingOnEndshells.id(name), blockItem);
            *///? }
        }

        //? if >1.18 {
        return Registry.register(BuiltInRegistries.BLOCK, SteppingOnEndshells.id(name), block);
        //? } else {
        /*return Registry.register(Registry.BLOCK, SteppingOnEndshells.id(name), block);
        *///? }
    }

    //? if >=1.21.4 {
    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, SteppingOnEndshells.id( name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, SteppingOnEndshells.id(name));
    }
    //? }

    public static void init() {}
}
