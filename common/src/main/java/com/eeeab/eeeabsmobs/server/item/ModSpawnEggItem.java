package com.eeeab.eeeabsmobs.server.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.CustomData;

import java.util.function.Supplier;

public class ModSpawnEggItem extends SpawnEggItem {
    private final Supplier<? extends EntityType<? extends Mob>> entityTypeSupplier;

    public ModSpawnEggItem(Supplier<? extends EntityType<? extends Mob>> typeSupplier, int backgroundColor, int highlightColor, Properties properties) {
        super(null, backgroundColor, highlightColor, properties);
        this.entityTypeSupplier = typeSupplier;
    }

    @Override
    public EntityType<?> getType(ItemStack stack) {
        if (stack != null) {
            CustomData customData = stack.getOrDefault(DataComponents.ENTITY_DATA, CustomData.EMPTY);
            if (!customData.isEmpty()) {
                EntityType<?> type = customData.read(BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("id")).result().orElse(null);
                if (type != null) {
                    return type;
                }
            }
        }
        try {
            return this.entityTypeSupplier.get();
        } catch (Throwable t) {
            return null;
        }
    }

    @Override
    public FeatureFlagSet requiredFeatures() {
        try {
            EntityType<?> type = this.entityTypeSupplier.get();
            if (type != null) {
                return type.requiredFeatures();
            }
        } catch (Throwable ignored) {
        }
        return FeatureFlagSet.of();
    }
}
