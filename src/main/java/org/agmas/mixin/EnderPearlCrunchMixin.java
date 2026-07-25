package org.agmas.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.agmas.init.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(StonecutterBlock.class)
public class EnderPearlCrunchMixin {
	//? if >=1.21.1 {
	/*@Inject(at = @At("HEAD"), method = "useWithoutItem", cancellable = true)
	private void breakEnderPearl(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
	*///? } else {
	@Inject(at = @At("HEAD"), method = "use", cancellable = true)
	private void breakEnderPearl(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
	//? }

		//? if >=1.21.1 {
		/*ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);
		 *///? } else {
		ItemStack stack = player.getItemInHand(interactionHand);
		//? }
		if (stack.is(Items.ENDER_PEARL)) {
			stack.shrink(1);
			player.addItem(ModItems.CRACKED_ENDER_PEARL.getDefaultInstance());
			player.addItem(ModItems.ENDER_YOLK.getDefaultInstance());
			player.addItem(ModItems.ENDER_PEARL_NUGGET.getDefaultInstance());
			player.addItem(ModItems.ENDER_ESSENCE.getDefaultInstance().copyWithCount(new Random().nextInt(1,9)));
			cir.setReturnValue(InteractionResult.SUCCESS);
			cir.cancel();
		}
	}
}