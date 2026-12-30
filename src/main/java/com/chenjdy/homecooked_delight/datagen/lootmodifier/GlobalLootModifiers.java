package com.chenjdy.homecooked_delight.datagen.lootmodifier;

import com.chenjdy.homecooked_delight.HomecookedDelight;
import net.minecraft.advancements.critereon.EntityEquipmentPredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import vectorwing.farmersdelight.common.loot.modifier.FDAddTableLootModifier;
import java.util.concurrent.CompletableFuture;

public class GlobalLootModifiers extends GlobalLootModifierProvider {

    private static final TagKey<Item> KNIVES = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("farmersdelight", "tools/knives"));

    public GlobalLootModifiers(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, HomecookedDelight.MODID);
    }

    @Override
    protected void start() {
        this.add("pork_belly_from_pig", new FDAddTableLootModifier(new LootItemCondition[]{
                //killedWithKnife(),
                entityIs(EntityType.PIG),
                LootItemRandomChanceCondition.randomChance(0.5F).build()
        }, bonusTable("pork_belly_from_pig")));

        this.add("chicken_wing_from_chicken", new FDAddTableLootModifier(new LootItemCondition[]{
                //killedWithKnife(),
                entityIs(EntityType.CHICKEN),
                LootItemRandomChanceCondition.randomChance(0.5F).build()
        }, bonusTable("chicken_wing_from_chicken")));
    }

    private static LootItemCondition killedWithKnife() {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER,
                        EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment()
                                .mainhand(ItemPredicate.Builder.item().of(KNIVES)))).build();
    }

    private static LootItemCondition entityIs(EntityType<?> type) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                EntityPredicate.Builder.entity().of(type)).build();
    }

    private static ResourceKey<LootTable> bonusTable(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, HomecookedDelight.id("loot_modifiers/" + name));
    }
}