package com.example.stupidblocks;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    public static final Block SILLY_BLOCK = registerWithItem("silly_block",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(1.0f, 3.0f)
                    .sound(SoundType.SLIME_BLOCK)));

    public static final Block DUMB_BLOCK = registerWithItem("dumb_block",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .strength(1.0f, 3.0f)
                    .sound(SoundType.GRASS)));

    public static final Block IDIOT_BLOCK = registerWithItem("idiot_block",
            new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(1.0f, 3.0f)
                    .sound(SoundType.AMETHYST)));

    private ModBlocks() {
    }

    private static Block registerWithItem(String name, Block block) {
        ResourceKey<Block> blockKey =
                ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StupidblocksMod.MOD_ID, name));
        Block registered = Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(StupidblocksMod.MOD_ID, name));
        Item item = new BlockItem(registered, new Item.Properties().setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return registered;
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(SILLY_BLOCK.asItem());
            output.accept(DUMB_BLOCK.asItem());
            output.accept(IDIOT_BLOCK.asItem());
        });
    }
}
