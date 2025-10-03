package com.Frogsty.PastLife.event;


import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.entity.client.DuneCatModel;
import com.Frogsty.PastLife.entity.client.GoldenSpearEntityModel;
import com.Frogsty.PastLife.entity.client.MummyModel;
import com.Frogsty.PastLife.entity.client.ScarabModel;
import com.Frogsty.PastLife.entity.custom.DuneCatEntity;
import com.Frogsty.PastLife.entity.custom.MummyEntity;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PastLife.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(ScarabModel.LAYER_LOCATION, ScarabModel ::createBodyLayer);
        event.registerLayerDefinition(DuneCatModel.LAYER_LOCATION, DuneCatModel::createBodyLayer);
        event.registerLayerDefinition(MummyModel.LAYER_LOCATION, MummyModel::createBodyLayer);
        event.registerLayerDefinition(GoldenSpearEntityModel.LAYER_LOCATION, GoldenSpearEntityModel::createBodyLayer);

    }
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SCARAB.get(), ScarabEntity.createAttributes().build());
        event.put(ModEntities.DUNE_CAT.get(), DuneCatEntity.createAttributes().build());
        event.put(ModEntities.MUMMY.get(), MummyEntity.createAttributes().build());
    }
    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(ModEntities.SCARAB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntities.MUMMY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}
