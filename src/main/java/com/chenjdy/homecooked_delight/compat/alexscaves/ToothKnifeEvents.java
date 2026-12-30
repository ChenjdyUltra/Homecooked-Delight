package com.chenjdy.homecooked_delight.compat.alexscaves;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HomecookedDelight.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ToothKnifeEvents {

    private static final ResourceLocation GUM_WORM = ResourceLocation.fromNamespaceAndPath("alexscaves", "gum_worm");
    private static final ResourceLocation SWEET_TOOTH = ResourceLocation.fromNamespaceAndPath("alexscaves", "sweet_tooth");

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event) {
        if (isGumWorm(event.getEntity()) && isTeethBlade(event.getSource().getEntity())) {
            event.setAmount(event.getAmount() * 3.0F);
        }
    }

    @SubscribeEvent
    public static void onDrops(LivingDropsEvent event) {
        if (!isGumWorm(event.getEntity()) || !isTeethBlade(event.getSource().getEntity())) {
            return;
        }
        Item sweetTooth = BuiltInRegistries.ITEM.get(SWEET_TOOTH);
        if (sweetTooth == Items.AIR) {
            return;
        }
        LivingEntity gumWorm = event.getEntity();
        event.getDrops().add(new ItemEntity(gumWorm.level(), gumWorm.getX(), gumWorm.getY(), gumWorm.getZ(),
                new ItemStack(sweetTooth)));
    }

    private static boolean isGumWorm(Entity entity) {
        return GUM_WORM.equals(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()));
    }

    private static boolean isTeethBlade(Entity attacker) {
        return attacker instanceof LivingEntity living
                && living.getMainHandItem().is(ModItems.TEETH_BLADE.get());
    }
}