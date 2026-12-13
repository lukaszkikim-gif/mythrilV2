package com.mythril;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public final class ModBlocks {
	private ModBlocks() {}

	public static final Block MYTHRIL_ORE = register("mythril_ore",
			new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),
					AbstractBlock.Settings.copy(Blocks.DIAMOND_ORE).luminance(s -> 5)));

	public static final Block DEEPSLATE_MYTHRIL_ORE = register("deepslate_mythril_ore",
			new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),
					AbstractBlock.Settings.copy(Blocks.DEEPSLATE_DIAMOND_ORE).luminance(s -> 5)));

	public static final Block MYTHRIL_BLOCK = register("mythril_block",
			new Block(AbstractBlock.Settings.copy(Blocks.DIAMOND_BLOCK)
					.mapColor(MapColor.PURPLE)
					.sounds(BlockSoundGroup.AMETHYST_BLOCK)
					.luminance(s -> 7)));

	private static Block register(String name, Block block) {
		Registry.register(Registries.ITEM, MythrilMod.id(name), new BlockItem(block, new Item.Settings()));
		return Registry.register(Registries.BLOCK, MythrilMod.id(name), block);
	}

	public static void init() {}
}
