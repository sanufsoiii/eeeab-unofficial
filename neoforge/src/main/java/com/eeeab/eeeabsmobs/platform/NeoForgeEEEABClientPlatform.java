package com.eeeab.eeeabsmobs.platform;

import com.eeeab.eeeabsmobs.EEEABMobs;
import com.eeeab.eeeabsmobs.client.model.util.ModItemModels;
import com.eeeab.eeeabsmobs.client.particle.*;
import com.eeeab.eeeabsmobs.client.particle.lib.AdvancedBlockParticle;
import com.eeeab.eeeabsmobs.client.particle.lib.AdvancedParticleBase;
import com.eeeab.eeeabsmobs.client.particle.lib.ParticleRibbon;
import com.eeeab.eeeabsmobs.client.render.BossBarTexReloadListener;
import com.eeeab.eeeabsmobs.client.render.util.ModArmorStackRenderProperties;
import com.eeeab.eeeabsmobs.client.render.util.ModItemStackRenderProperties;
import com.eeeab.eeeabsmobs.server.handler.ClientEventHandler;
import com.eeeab.eeeabsmobs.server.init.ItemInit;
import com.eeeab.eeeabsmobs.server.init.MenuInit;
import com.eeeab.eeeabsmobs.server.init.ParticleInit;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;

final class NeoForgeEEEABClientPlatform {

    private NeoForgeEEEABClientPlatform() {}

    static ModelResourceLocation getModelHandId(String item) {
        return ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "item/" + item + "_in_hand"));
    }

    static void registerSpecialModels(IEventBus modBus) {
        if (modBus != null) {
            modBus.addListener((ModelEvent.RegisterAdditional event) -> {
                for (String item : ModItemModels.HAND_MODEL_ITEMS) {
                    event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "item/" + item + "_in_hand")));
                }
            });
        }
    }

    static void registerItemRenderers(IEventBus modBus) {
        if (modBus != null) {
            modBus.addListener((RegisterClientExtensionsEvent event) -> {
                event.registerItem(new ModItemStackRenderProperties(),
                        ItemInit.THE_NETHERWORLD_KATANA.get(),
                        ItemInit.GUARDIAN_AXE.get(),
                        ItemInit.BUSTER_GAUNTLET.get()
                );
                event.registerItem(new ModArmorStackRenderProperties(),
                        ItemInit.GHOST_WARRIOR_HELMET.get(),
                        ItemInit.GHOST_WARRIOR_CHESTPLATE.get(),
                        ItemInit.GHOST_WARRIOR_LEGGINGS.get(),
                        ItemInit.GHOST_WARRIOR_BOOTS.get()
                );
            });
        }
    }

    static void registerMenuScreens(IEventBus modBus) {
        if (modBus != null) {
            modBus.addListener((RegisterMenuScreensEvent event) ->
                    event.register(MenuInit.ANIMATION_CONTROLLER.get(), com.eeeab.animate.client.gui.AnimationControllerScreen::new));
        }
    }

    static void registerWorldRender() {
        NeoForge.EVENT_BUS.addListener((RenderLevelStageEvent event) -> {
            if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
                PoseStack poseStack = event.getPoseStack();
                poseStack.pushPose();
                Vec3 camera = event.getCamera().getPosition();
                poseStack.translate(-camera.x, -camera.y, -camera.z);
                ClientEventHandler.renderWorld(
                        event.getPartialTick().getGameTimeDeltaPartialTick(false),
                        poseStack,
                        Minecraft.getInstance().renderBuffers().bufferSource()
                );
                poseStack.popPose();
            }
        });
    }

    static void registerClientReloadListener(IEventBus modBus) {
        if (modBus != null) {
            modBus.addListener((RegisterClientReloadListenersEvent event) ->
                    event.registerReloadListener(new BossBarTexReloadListener())
            );
        }
    }

    static void registerParticleProviders(IEventBus modBus) {
        if (modBus != null) {
            modBus.addListener((RegisterParticleProvidersEvent event) -> {
                event.registerSpriteSet(ParticleInit.SPELL_CASTING.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.ADV_ORB.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.GLOW.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.ADV_RING.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.ADV_RING2.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.ADV_RING3.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.CRIMSON.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.CRIMSON_EYE.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.STRIP_SOUL_FIRE.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.CROSS_FLASH.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.VORTEX.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.CRIT_RING.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.THUMP_RING.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.PUNCTURED_AIR_RING.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.SURGE.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.SPARK.get(), AdvancedParticleBase.Factory::new);
                event.registerSpriteSet(ParticleInit.FLAT_RIBBON.get(), ParticleRibbon.Factory::new);
                event.registerSpriteSet(ParticleInit.BLOCK.get(), AdvancedBlockParticle.Factory::new);
                event.registerSpriteSet(ParticleInit.DUST.get(), ParticleDust.Factory::new);
                event.registerSpriteSet(ParticleInit.ORB.get(), ParticleOrb.Factory::new);
                event.registerSpriteSet(ParticleInit.GUARDIAN_SPARK.get(), ParticleGuardianSpark.Factory::new);
                event.registerSpriteSet(ParticleInit.HIT_CUT.get(), ParticleHitCut.Factory::new);
                event.registerSpriteSet(ParticleInit.POISON.get(), ParticlePoison.Factory::new);
                event.registerSpriteSet(ParticleInit.WARLOCK_HEAL.get(), FlameParticle.Provider::new);
                event.registerSpriteSet(ParticleInit.IMMORTAL_EXPLOSION.get(), ParticleImmortalExplosion.Factory::new);
                event.registerSpriteSet(ParticleInit.BLAZE_EXPLOSION.get(), ParticleLastingExplosion.Factory::new);
                event.registerSpriteSet(ParticleInit.VOLT_EXPLOSION.get(), ParticleLastingExplosion.Factory::new);
                event.registerSpriteSet(ParticleInit.RING.get(), ParticleRing.Factory::new);
                event.registerSpriteSet(ParticleInit.BIG_RING.get(), ParticleRing.Factory::new);
                event.registerSpriteSet(ParticleInit.RADIAL_OPACITY_RING.get(), ParticleRing.Factory::new);
                event.registerSpecial(ParticleInit.BLAZE_EXPLOSION_EMITTER.get(), new ParticleBlazeExplosionSeed.Factory());
                event.registerSpecial(ParticleInit.VOLT_EXPLOSION_EMITTER.get(), new ParticleVoltExplosionSeed.Factory());
                event.registerSpecial(ParticleInit.CUSTOM_BLOCK.get(), new TerrainParticle.Provider());
                EEEABMobs.LOGGER.info("[EEEABMobs-NeoForge] Registered 33 custom particle providers");
            });
        }
    }
}
