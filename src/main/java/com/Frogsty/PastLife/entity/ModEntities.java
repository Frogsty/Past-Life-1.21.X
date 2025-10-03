package com.Frogsty.PastLife.entity;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.DuneCatEntity;
import com.Frogsty.PastLife.entity.custom.GoldenSpearEntity;
import com.Frogsty.PastLife.entity.custom.MummyEntity;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, PastLife.MOD_ID);

    public static final RegistryObject<EntityType<ScarabEntity>> SCARAB =
            ENTITY_TYPES.register("scarab", ()-> EntityType.Builder.of(ScarabEntity::new, MobCategory.MONSTER)
                    .sized(0.5f, 0.5f).build("scarab"));
    public static final RegistryObject<EntityType<DuneCatEntity>> DUNE_CAT =
            ENTITY_TYPES.register("dune_cat", ()-> EntityType.Builder.of(DuneCatEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 0.5f).build("dune_cat"));
    public static final RegistryObject<EntityType<MummyEntity>> MUMMY =
            ENTITY_TYPES.register("mummy", ()-> EntityType.Builder.of(MummyEntity::new, MobCategory.MONSTER)
                    .sized(1f, 2f).build("mummy"));



    public static final RegistryObject<EntityType<GoldenSpearEntity>> GOLDEN_SPEAR =
            ENTITY_TYPES.register("golden_spear", ()-> EntityType.Builder.<GoldenSpearEntity>of(GoldenSpearEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).build("golden_spear"));




    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SCARAB.get(), ScarabEntity.createAttributes().build());
        event.put(ModEntities.DUNE_CAT.get(), DuneCatEntity.createAttributes().build());
        event.put(ModEntities.MUMMY.get(), MummyEntity.createAttributes().build());
    }

}

