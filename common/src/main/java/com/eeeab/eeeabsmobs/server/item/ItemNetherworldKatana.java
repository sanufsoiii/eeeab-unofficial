package com.eeeab.eeeabsmobs.server.item;

import com.eeeab.eeeabsmobs.server.handler.ModConfigHandler;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;


//1.21.1中SwordItem不再有(Tier,int,float,Properties)构造函数，攻击伤害/攻速改由
//Properties携带的ATTRIBUTE_MODIFIERS数据组件提供；数值现在来自Netherworld Katana配置段。
public class ItemNetherworldKatana extends SwordItem implements ConfigurableItem, IUnbreakableItem {
    private ItemAttributeModifiers defaultModifiers;

    public ItemNetherworldKatana(Tier tier, Properties properties) {
        super(tier, properties.component(DataComponents.ATTRIBUTE_MODIFIERS, buildDefaultAttributes()));
        this.defaultModifiers = this.creatAttributesFromConfig();
    }

    // initializeClient(NeoForge-only client-extension callback) removed - BEWLR rendering for this
    // item is now wired directly in ClientProxy via Fabric API's BuiltinItemRendererRegistry.

    private static ItemAttributeModifiers buildDefaultAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, ModConfigHandler.COMMON.items.netherworldKatana.attackDamage.get() - 1D, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, ModConfigHandler.COMMON.items.netherworldKatana.attackSpeed.get() - 4D, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @Override
    public ItemAttributeModifiers creatAttributesFromConfig() {
        return buildDefaultAttributes();
    }

    @Override
    public void refreshAttributesFromConfig() {
        this.defaultModifiers = this.creatAttributesFromConfig();
    }

    @Override
    public boolean canBreakItem() {
        return false;
    }
}
