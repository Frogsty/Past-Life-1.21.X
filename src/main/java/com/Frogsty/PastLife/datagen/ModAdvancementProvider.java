package com.Frogsty.PastLife.datagen;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.ModEntities;
import com.Frogsty.PastLife.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends ForgeAdvancementProvider {
    public ModAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> pRegistries, ExistingFileHelper existingFileHelper) {
        super(output, pRegistries, existingFileHelper, List.of(new Managenerator()));
    }

    public static class Managenerator implements AdvancementGenerator{

        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {
            AdvancementHolder root = Advancement.Builder.advancement()
                    .display(ModItems.CHRONICLE_OF_THE_PAST.get(),
                            Component.translatable("Legacy of the Pharaoh"),
                            Component.translatable("From the Past comes a new Life"),
                            ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/gui/advancements/backgrounds/background.png"),
                            AdvancementType.CHALLENGE, true, false, true)
                    .addCriterion("consumed_mana", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CHRONICLE_OF_THE_PAST.get()))
                    .save(saver, ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"mana/root"));

            AdvancementHolder meetScarab = Advancement.Builder.advancement()
                    .parent(root)
                    .display(ModItems.SCARAB.get(),
                            Component.translatable("Bug Collector"),
                            Component.translatable("You caught one... but at what cost?"),
                            null,
                            AdvancementType.TASK, true, true, false
                    )
                    .addCriterion("meet_scarab", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SCARAB.get()))
                    .save(saver, ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"scarab/root"));
            AdvancementHolder walkLikeAnEgyptian = Advancement.Builder.advancement()
                    .parent(root)
                    .display(ModItems.GOLDEN_KHOPESH.get(),
                            Component.translatable("Walk Like an Egyptian"),
                            Component.translatable("Some things just won’t stay buried"),
                            null,
                            AdvancementType.TASK, true, true, false
                    )
                    .addCriterion("walk_like_an_egyptian", PlayerHurtEntityTrigger.TriggerInstance.playerHurtEntity(Optional.of(EntityPredicate.Builder.entity().of(ModEntities.MUMMY.get()).build())))
                    .save(saver, ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"mummy/root"));

        }


    }
}



