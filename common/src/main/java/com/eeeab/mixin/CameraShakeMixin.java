package com.eeeab.mixin;

import com.eeeab.eeeabsmobs.server.entity.effect.EntityCameraShake;
import com.eeeab.eeeabsmobs.server.handler.ModConfigHandler;
import com.eeeab.eeeabsmobs.server.init.EffectInit;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraShakeMixin {

    @Shadow
    private float xRot;

    @Shadow
    private float yRot;

    @Shadow
    protected abstract void setRotation(float yRot, float xRot);

    @Inject(method = "setup", at = @At("TAIL"))
    private void eeeabmobs$applyCameraShake(BlockGetter level, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.isPaused() || !ModConfigHandler.CLIENT.enableCameraShake.get()) {
            return;
        }
        float ticksExistedDelta = player.tickCount + partialTick;
        float shakeAmplitude = 0.0f;
        for (EntityCameraShake cameraShake : player.level().getEntitiesOfClass(EntityCameraShake.class, player.getBoundingBox().inflate(20, 20, 20))) {
            if (cameraShake.distanceTo(player) < cameraShake.getRadius()) {
                shakeAmplitude += cameraShake.getShakeAmount(player, partialTick);
            }
        }
        if (shakeAmplitude > 1.0f) {
            shakeAmplitude = 1.0f;
        }
        if (player.hasEffect(EffectInit.STUN_EFFECT.holder())) {
            shakeAmplitude = 0.01f;
        }
        if (shakeAmplitude > 0.0f) {
            float dPitch = (float) (shakeAmplitude * Math.cos(ticksExistedDelta * 3 + 2) * 25);
            float dYaw = (float) (shakeAmplitude * Math.cos(ticksExistedDelta * 5 + 1) * 25);
            this.setRotation(this.yRot + dYaw, this.xRot + dPitch);
        }
    }
}
