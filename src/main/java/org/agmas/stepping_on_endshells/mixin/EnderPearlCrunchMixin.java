package org.agmas.stepping_on_endshells.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.agmas.stepping_on_endshells.init.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(StonecutterBlock.class)
public class EnderPearlCrunchMixin {
    //? if >=1.21.1 {
	@Inject(at = @At("HEAD"), method = "useWithoutItem", cancellable = true)
	private void breakEnderPearl(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
	//? } else {
    /*@Inject(at = @At("HEAD"), method = "use", cancellable = true)
    private void breakEnderPearl(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
        *///? }

        if (!level.isClientSide()) {
            //? if >=1.21.1 {
            ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);
             //? } else {
            /*ItemStack stack = player.getItemInHand(interactionHand);
            *///? }
            ServerLevel sl = (ServerLevel) level;
            //? if >1.16.5
            if (stack.is(Items.ENDER_PEARL)) {
            //? if <=1.16.5
            //if (stack.getItem().equals(Items.ENDER_PEARL)) {
                stack.shrink(1);
                sl.playSound(null,blockPos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS,1f,1f);
                sl.addFreshEntity(new ItemEntity(level,blockPos.getX()+0.5f,blockPos.getY()+0.75f,blockPos.getZ()+0.5f,ModItems.ENDER_YOLK.getDefaultInstance()
                        //? if >1.16.5
                        ,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f
                ));
                player.addItem(ModItems.CRACKED_ENDER_PEARL.getDefaultInstance());
                sl.addFreshEntity(new ItemEntity(level,blockPos.getX()+0.5f ,blockPos.getY()+0.75f,blockPos.getZ()+0.5f,ModItems.ENDER_PEARL_NUGGET.getDefaultInstance()
                        //? if >1.16.5
                        ,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f
                ));

                ItemStack enderEssence = ModItems.ENDER_ESSENCE.getDefaultInstance();
                enderEssence.grow(new Random().nextInt(8)+1);
                sl.addFreshEntity(new ItemEntity(level,blockPos.getX()+0.5f,blockPos.getY()+0.75f,blockPos.getZ()+0.5f,enderEssence
                        //? if >1.16.5
                        ,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f,(level.getRandom().nextFloat()-0.5f)*0.3f
                ));

                cir.setReturnValue(InteractionResult.SUCCESS);
                cir.cancel();
            }
        }
    }
}