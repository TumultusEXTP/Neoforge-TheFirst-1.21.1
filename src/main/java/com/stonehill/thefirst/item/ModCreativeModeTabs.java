package com.stonehill.thefirst.item;

import com.stonehill.thefirst.TheFirst;
import com.stonehill.thefirst.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheFirst.MODID);

    public static final Supplier<CreativeModeTab> INCONTINUITY_TAB = CREATIVE_MODE_TAB.register("the_first_incontinuity_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.INCONTINUITOUS_BLOCK))
                    .title(Component.translatable("creativetab.oiprotoikosmoi.the_first_incontinuity_tab"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.INCONTINUITOUS_BLOCK);
                        output.accept(ModBlocks.UNSTABLE_INCONTINUITY_BLOCK);
                        output.accept(ModBlocks.NIHIL_BLOCK);

                        output.accept(ModItems.DISMAL_HELMET);
                        output.accept(ModItems.DISMAL_CHESTPLATE);
                        output.accept(ModItems.DISMAL_LEGGINGS);
                        output.accept(ModItems.DISMAL_BOOTS);

                        output.accept(ModItems.INCONTINUITOUS_SWORD);
                        output.accept(ModItems.INCONTINUITOUS_AXE);
                        output.accept(ModItems.INCONTINUITOUS_PICKAXE);
                        output.accept(ModItems.INCONTINUITOUS_SHOVEL);
                        output.accept(ModItems.INCONTINUITOUS_HOE);

                        output.accept(ModItems.INCONTINUITOUS_BLOOM);
                        output.accept(ModItems.NIHIL_BUCKET);

                        output.accept(ModItems.INCONTINUITOUS_SHARD);
                        output.accept(ModItems.NIHILITY);

                    }).build());

    /*

    !!!! REMOVE THE FOLLOWING CREATIVE TABS WHEN DONE WITH TUTORIAL !!!!

     */

    public static final Supplier<CreativeModeTab> BISMUTH_ITEMS_TAB = CREATIVE_MODE_TAB.register("bismuth_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BISMUTH.get()))
                    .title(Component.translatable("creativetab.oiprotoikosmoi.bismuth_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BISMUTH);
                        output.accept(ModItems.RAW_BISMUTH);
                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.RADISH);
                        output.accept(ModItems.RADISH_SEEDS);
                        output.accept(ModItems.GOJI_BERRIES);
                        output.accept(ModItems.FROSTFIRE_ICE);
                        output.accept(ModItems.STARLIGHT_ASHES);

                        output.accept(ModItems.BISMUTH_SWORD);
                        output.accept(ModItems.BISMUTH_AXE);
                        output.accept(ModItems.BISMUTH_PICKAXE);
                        output.accept(ModItems.BISMUTH_SHOVEL);
                        output.accept(ModItems.BISMUTH_HOE);
                        output.accept(ModItems.BISMUTH_HAMMER);

                        output.accept(ModItems.BISMUTH_HELMET);
                        output.accept(ModItems.BISMUTH_CHESTPLATE);
                        output.accept(ModItems.BISMUTH_LEGGINGS);
                        output.accept(ModItems.BISMUTH_BOOTS);
                        output.accept(ModItems.BISMUTH_HORSE_ARMOR);

                        output.accept(ModItems.KAUPEN_SMITHING_TEMPLATE);

                        output.accept(ModItems.KAUPEN_BOW);

                        output.accept(ModItems.BAR_BRAWL_MUSIC_DISC);
                    }).build());

    public static final Supplier<CreativeModeTab> BISMUTH_BLOCK_TAB = CREATIVE_MODE_TAB.register("bismuth_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BISMUTH_BLOCK))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TheFirst.MODID, "bismuth_items_tab"))
                    .title(Component.translatable("creativetab.oiprotoikosmoi.bismuth_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BISMUTH_BLOCK);
                        output.accept(ModBlocks.BISMUTH_ORE);
                        output.accept(ModBlocks.DEEPSLATE_BISMUTH_ORE);

                        output.accept(ModBlocks.BISMUTH_STAIRS);
                        output.accept(ModBlocks.BISMUTH_SLAB);

                        output.accept(ModBlocks.BISMUTH_PRESSURE_PLATE);
                        output.accept(ModBlocks.BISMUTH_BUTTON);

                        output.accept(ModBlocks.BISMUTH_FENCE);
                        output.accept(ModBlocks.BISMUTH_FENCE_GATE);
                        output.accept(ModBlocks.BISMUTH_WALL);

                        output.accept(ModBlocks.BISMUTH_DOOR);
                        output.accept(ModBlocks.BISMUTH_TRAPDOOR);

                        output.accept(ModBlocks.MAGIC_BLOCK);

                        output.accept(ModBlocks.BISMUTH_LAMP);
                    }).build());

    public static  void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
