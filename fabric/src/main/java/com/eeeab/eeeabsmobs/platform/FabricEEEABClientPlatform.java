package com.eeeab.eeeabsmobs.platform;

import com.eeeab.eeeabsmobs.EEEABMobs;
import com.eeeab.eeeabsmobs.client.render.BossBarTexReloadListener;
import com.eeeab.eeeabsmobs.client.render.util.ModArmorStackRenderProperties;
import com.eeeab.eeeabsmobs.server.handler.ClientEventHandler;
import com.eeeab.eeeabsmobs.server.init.ItemInit;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.phys.Vec3;

final class FabricEEEABClientPlatform {

    private FabricEEEABClientPlatform() {}

    static void registerItemRenderers() {
        ModArmorStackRenderProperties armorRenderer = new ModArmorStackRenderProperties();
        ArmorRenderer.register(armorRenderer,
                ItemInit.GHOST_WARRIOR_HELMET.get(), ItemInit.GHOST_WARRIOR_CHESTPLATE.get(),
                ItemInit.GHOST_WARRIOR_LEGGINGS.get(), ItemInit.GHOST_WARRIOR_BOOTS.get());
    }

    static void registerWorldRender() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            PoseStack poseStack = context.matrices();
            poseStack.pushPose();
            Vec3 camera = context.worldState().cameraRenderState.pos;
            poseStack.translate(-camera.x, -camera.y, -camera.z);
            ClientEventHandler.renderWorld(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false), poseStack, Minecraft.getInstance().renderBuffers().bufferSource());
            poseStack.popPose();
        });
    }

    static void registerClientReloadListener() {
        ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloader(
                Identifier.fromNamespaceAndPath(EEEABMobs.MOD_ID, "boss_bar_textures"), new BossBarTexReloadListener());
    }
}
