package com.example.alphaechoes;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.resources.ResourceLocation;

@Mod(AlphaEchoes.MODID)
public class AlphaEchoes {
    public static final String MODID = "alphaechoes";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final var_placeholder UNUSED = null;
    public static final net.neoforged.neoforge.registries.DeferredHolder<Item, Item> ALPHA_RELIC =
        ITEMS.register("alpha_relic", () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));

    public AlphaEchoes(IEventBus modBus, ModContainer container) {
        ITEMS.register(modBus);
        modBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) event.accept(ALPHA_RELIC);
    }
}
