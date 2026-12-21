package com.serilum.barebackhorseriding.mixin;

import com.serilum.barebackhorseriding.util.Util;
import net.minecraft.client.model.CamelModel;
import net.minecraft.world.entity.animal.camel.Camel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = CamelModel.class, priority = 1001)
public class CamelModelMixin {
	@ModifyVariable(method = "toggleInvisibleParts(Lnet/minecraft/world/entity/animal/camel/Camel;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/camel/Camel;isVehicle()Z"))
	private boolean bl_toggleInvisibleParts(boolean bl, Camel camel) {
		if (Util.hideSaddleModel(camel)) {
			return false;
		}

		return bl;
	}
}
