package com.eeeab.eeeabsmobs.platform;

import com.eeeab.eeeabsmobs.EEEABMobs;
import com.eeeab.eeeabsmobs.client.model.util.ModItemModels;
import com.eeeab.eeeabsmobs.client.particle.*;
import com.eeeab.eeeabsmobs.client.particle.lib.AdvancedBlockParticle;
import com.eeeab.eeeabsmobs.client.particle.lib.AdvancedParticleBase;
import com.eeeab.eeeabsmobs.client.particle.lib.ParticleRibbon;
import com.eeeab.eeeabsmobs.client.render.BossBarTexReloadListener;
import com.eeeab.eeeabsmobs.client.render.util.ModArmorStackRenderProperties;
import com.eeeab.eeeabsmobs.client.render.util.ModItemStackRender;
import com.eeeab.eeeabsmobs.server.handler.ClientEventHandler;
import com.eeeab.eeeabsmobs.server.init.ItemInit;
import com.eeeab.eeeabsmobs.server.init.MenuInit;
import com.eeeab.eeeabsmobs.server.init.ParticleInit;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.phys.Vec3;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

final class FabricEEEABClientPlatform {

    private FabricEEEABClientPlatform() {}

    static ModelResourceLocation getModelHandId(String item) {
        return new ModelResourceLocation(ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "item/" + item + "_in_hand"), "fabric_resource");
    }

    static void registerSpecialModels() {
        ModelLoadingPlugin.register(context -> {
            ResourceLocation[] ids = java.util.Arrays.stream(ModItemModels.HAND_MODEL_ITEMS)
                    .map(item -> ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "item/" + item + "_in_hand"))
                    .toArray(ResourceLocation[]::new);
            context.addModels(ids);
        });
    }

    static void registerItemRenderers() {
        ModItemStackRender bewlr = new ModItemStackRender();
        BuiltinItemRendererRegistry.INSTANCE.register(ItemInit.THE_NETHERWORLD_KATANA.get(), bewlr::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(ItemInit.GUARDIAN_AXE.get(), bewlr::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(ItemInit.BUSTER_GAUNTLET.get(), bewlr::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(ItemInit.IMMORTAL_STAFF.get(), new ModItemModels()::renderByItem);

        ModArmorStackRenderProperties armorRenderer = new ModArmorStackRenderProperties();
        ArmorRenderer.register(armorRenderer,
                ItemInit.GHOST_WARRIOR_HELMET.get(), ItemInit.GHOST_WARRIOR_CHESTPLATE.get(),
                ItemInit.GHOST_WARRIOR_LEGGINGS.get(), ItemInit.GHOST_WARRIOR_BOOTS.get());
    }

    static void registerMenuScreens() {
        MenuScreens.register(MenuInit.ANIMATION_CONTROLLER.get(), com.eeeab.animate.client.gui.AnimationControllerScreen::new);
    }

    static void registerWorldRender() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            PoseStack poseStack = context.matrixStack();
            poseStack.pushPose();
            Vec3 camera = context.camera().getPosition();
            poseStack.translate(-camera.x, -camera.y, -camera.z);
            ClientEventHandler.renderWorld(context.tickCounter().getGameTimeDeltaPartialTick(false), poseStack, Minecraft.getInstance().renderBuffers().bufferSource());
            poseStack.popPose();
        });
    }

    static void registerClientReloadListener() {
        BossBarTexReloadListener delegate = new BossBarTexReloadListener();
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new IdentifiableResourceReloadListener() {
            @Override
            public ResourceLocation getFabricId() {
                return ResourceLocation.fromNamespaceAndPath(EEEABMobs.MOD_ID, "boss_bar_textures");
            }

            @Override
            public CompletableFuture<Void> reload(PreparationBarrier barrier, ResourceManager resourceManager,
                                                  ProfilerFiller prepareProfiler, ProfilerFiller applyProfiler,
                                                  Executor backgroundExecutor, Executor gameExecutor) {
                return delegate.reload(barrier, resourceManager, prepareProfiler, applyProfiler, backgroundExecutor, gameExecutor);
            }
        });
    }

    static void registerParticleProviders() {
        ParticleFactoryRegistry registry = ParticleFactoryRegistry.getInstance();
        registry.register(ParticleInit.SPELL_CASTING.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.ADV_ORB.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.GLOW.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.ADV_RING.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.ADV_RING2.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.ADV_RING3.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.CRIMSON.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.CRIMSON_EYE.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.STRIP_SOUL_FIRE.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.CROSS_FLASH.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.VORTEX.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.CRIT_RING.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.THUMP_RING.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.PUNCTURED_AIR_RING.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.SURGE.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.SPARK.get(), AdvancedParticleBase.Factory::new);
        registry.register(ParticleInit.FLAT_RIBBON.get(), ParticleRibbon.Factory::new);
        registry.register(ParticleInit.BLOCK.get(), AdvancedBlockParticle.Factory::new);
        registry.register(ParticleInit.DUST.get(), ParticleDust.Factory::new);
        registry.register(ParticleInit.ORB.get(), ParticleOrb.Factory::new);
        registry.register(ParticleInit.GUARDIAN_SPARK.get(), ParticleGuardianSpark.Factory::new);
        registry.register(ParticleInit.HIT_CUT.get(), ParticleHitCut.Factory::new);
        registry.register(ParticleInit.POISON.get(), ParticlePoison.Factory::new);
        registry.register(ParticleInit.WARLOCK_HEAL.get(), FlameParticle.Provider::new);
        registry.register(ParticleInit.IMMORTAL_EXPLOSION.get(), ParticleImmortalExplosion.Factory::new);
        registry.register(ParticleInit.BLAZE_EXPLOSION.get(), ParticleLastingExplosion.Factory::new);
        registry.register(ParticleInit.VOLT_EXPLOSION.get(), ParticleLastingExplosion.Factory::new);
        registry.register(ParticleInit.RING.get(), ParticleRing.Factory::new);
        registry.register(ParticleInit.BIG_RING.get(), ParticleRing.Factory::new);
        registry.register(ParticleInit.RADIAL_OPACITY_RING.get(), ParticleRing.Factory::new);
        registry.register(ParticleInit.BLAZE_EXPLOSION_EMITTER.get(), new ParticleBlazeExplosionSeed.Factory());
        registry.register(ParticleInit.VOLT_EXPLOSION_EMITTER.get(), new ParticleVoltExplosionSeed.Factory());
        registry.register(ParticleInit.CUSTOM_BLOCK.get(), new TerrainParticle.Provider());
        EEEABMobs.LOGGER.info("[EEEABMobs-Fabric] Registered 33 custom particle providers");
    }
}
