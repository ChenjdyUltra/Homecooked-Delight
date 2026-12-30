package com.chenjdy.homecooked_delight.init;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import com.chenjdy.homecooked_delight.effect.LuweiEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, HomecookedDelight.MODID);

    public static final DeferredHolder<MobEffect, LuweiEffect> LUWEI = EFFECTS.register("luwei", LuweiEffect::new);
}