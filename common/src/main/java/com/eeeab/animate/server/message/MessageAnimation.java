package com.eeeab.animate.server.message;

import com.eeeab.animate.server.animation.AnimatedEntity;
import com.eeeab.animate.server.animation.Animation;
import com.eeeab.eeeabsmobs.EEEABMobs;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public record MessageAnimation(int entityID, int animationsIndex, int animationTick, boolean resetRotation) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<MessageAnimation> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "animation"));

    public static final StreamCodec<net.minecraft.network.FriendlyByteBuf, MessageAnimation> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, MessageAnimation::entityID,
            ByteBufCodecs.VAR_INT, MessageAnimation::animationsIndex,
            ByteBufCodecs.VAR_INT, MessageAnimation::animationTick,
            ByteBufCodecs.BOOL, MessageAnimation::resetRotation,
            MessageAnimation::new
    );

    public MessageAnimation(int entityID, int animationsIndex) {
        this(entityID, animationsIndex, 0, false);
    }

    @Override
    public CustomPacketPayload.Type<MessageAnimation> type() {
        return TYPE;
    }

    public static void handleClient(MessageAnimation message, Level level) {
        if (level != null) {
            Entity entity = level.getEntity(message.entityID);
            if (entity instanceof AnimatedEntity animatedEntity) {
                if (message.resetRotation) {
                    entity.yRotO = entity.getYRot();
                    if (entity instanceof LivingEntity living) {
                        living.yBodyRotO = living.yBodyRot = living.yHeadRotO = living.yHeadRot;
                    }
                }
                animatedEntity.getAnimationState(AnimatedEntity.NO_ANIMATION).stop();
                if (message.animationsIndex == -1) {
                    animatedEntity.setAnimation(AnimatedEntity.NO_ANIMATION);
                } else if (message.animationsIndex >= 0 && message.animationsIndex < animatedEntity.getAnimations().length) {
                    Animation animation = animatedEntity.getAnimations()[message.animationsIndex];
                    animatedEntity.getAnimationState(animation).start(Math.max(0, entity.tickCount - message.animationTick));
                    animatedEntity.setAnimation(animation);
                }
                animatedEntity.setAnimationTick(message.animationTick);
            }
        }
    }
}
