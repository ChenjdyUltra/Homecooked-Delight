package com.chenjdy.homecooked_delight.item;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.init.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class MooncakeItem extends ConsumableItem {

    private static final ResourceKey<DamageType> TOOTH_BROKEN = ResourceKey.create(Registries.DAMAGE_TYPE,
            HomecookedDelight.id("tooth_broken"));

    public MooncakeItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 128;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        Holder<DamageType> damageType = level.registryAccess()
                .registryOrThrow(Registries.DAMAGE_TYPE)
                .getHolderOrThrow(TOOTH_BROKEN);
        consumer.hurt(new DamageSource(damageType), 10.0F);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity consumer) {
        ItemStack result = super.finishUsingItem(stack, level, consumer);
        ItemStack tooth = new ItemStack(ModItems.TOOTH.get());
        if (stack.isEmpty()) {
            return tooth;
        }
        if (consumer instanceof Player player && !player.getAbilities().instabuild) {
            if (!player.getInventory().add(tooth)) {
                player.drop(tooth, false);
            }
        }
        return result;
    }
}