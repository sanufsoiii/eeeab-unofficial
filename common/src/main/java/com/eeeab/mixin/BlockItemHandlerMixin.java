package com.eeeab.mixin;

import com.eeeab.eeeabsmobs.server.init.EffectInit;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class BlockItemHandlerMixin {

    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void eeeabmobs$cancelStunnedPlace(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Player player = context.getPlayer();
        if (player != null && player.hasEffect(EffectInit.STUN_EFFECT.holder())) {
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }
}
