package com.serilum.barebackhorseriding.mixin;

import com.serilum.barebackhorseriding.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractHorse.class, priority = 1001)
public class AbstractHorseMixin {
	@Inject(method = "isSaddled()Z", at = @At(value = "HEAD"), cancellable = true)
	public void isSaddled(CallbackInfoReturnable<Boolean> cir) {
		AbstractHorse abstractHorse = (AbstractHorse)(Object)this;
		if (abstractHorse.isTamed() && abstractHorse.isVehicle() && abstractHorse.getPassengers().size() > 0) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;", at = @At(value = "HEAD"), cancellable = true)
	public void mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
		if (Util.isRiddenByAMob((AbstractHorse)(Object)this)) {
			cir.setReturnValue(InteractionResult.PASS);
		}
	}
}
