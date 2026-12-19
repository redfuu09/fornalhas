package com.redfu.fornalhas;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.Set;

public class FornalhasMod implements ModInitializer {
    public static final String MOD_ID = "fornalhas";
    public static final Block[] FURNACES = new Block[6];
    public static final Item[] FURNACE_ITEMS = new Item[6];
    public static BlockEntityType<FornalhaBlockEntity> FURNACE_TYPE;
    public static MenuType<FornalhaMenu> FURNACE_MENU;
    public static final net.minecraft.sounds.SoundEvent[] BURN_SOUNDS = new net.minecraft.sounds.SoundEvent[6];
    // velocidade x vanilla (200 ticks): cobre 2, ferro 4, ouro 8, diamante 16, netherite 32, celeste instantanea
    public static final int[] SPEED = {2, 4, 8, 16, 32, 200};

    @Override
    public void onInitialize() {
        String[] soundNames = {"burn_copper", "burn_iron", "burn_gold", "burn_diamond", "burn_netherite", "burn_celestial"};
        for (int tier = 0; tier < 6; tier++) {
            Identifier soundId = Identifier.fromNamespaceAndPath(MOD_ID, soundNames[tier]);
            BURN_SOUNDS[tier] = Registry.register(BuiltInRegistries.SOUND_EVENT, soundId,
                    net.minecraft.sounds.SoundEvent.createVariableRangeEvent(soundId));
        }
        String[] names = {"copper_furnace", "iron_furnace", "gold_furnace",
                "diamond_furnace", "netherite_furnace", "celestial_furnace"};
        for (int tier = 0; tier < 6; tier++) {
            ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            Block block = new FornalhaBlock(tier, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE).strength(3.5f).requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(FornalhaBlock.LIT) ? 13 : 0)
                    .setId(blockKey));
            Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
            FURNACES[tier] = block;
            ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            Item item = new BlockItem(block, new Item.Properties().setId(itemKey));
            Registry.register(BuiltInRegistries.ITEM, itemKey, item);
            FURNACE_ITEMS[tier] = item;
        }
        ResourceKey<BlockEntityType<?>> typeKey = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "fornalha"));
        FURNACE_TYPE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, typeKey,
                new BlockEntityType<>(FornalhaBlockEntity::new, Set.of(FURNACES)));
        ResourceKey<MenuType<?>> menuKey = ResourceKey.create(Registries.MENU,
                Identifier.fromNamespaceAndPath(MOD_ID, "fornalha"));
        FURNACE_MENU = Registry.register(BuiltInRegistries.MENU, menuKey,
                new ExtendedMenuType<>(FornalhaMenu::new, net.minecraft.network.codec.ByteBufCodecs.VAR_INT));
        ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(MOD_ID, "fornalhas"));
        CreativeModeTab tab = FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.fornalhas.fornalhas"))
                .icon(() -> new ItemStack(FURNACE_ITEMS[5]))
                .build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey, tab);
        CreativeModeTabEvents.modifyOutputEvent(tabKey).register(output -> {
            for (Item item : FURNACE_ITEMS) output.accept(item);
        });
    }
}
