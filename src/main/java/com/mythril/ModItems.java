package com.mythril;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;

public final class ModItems {
	private ModItems() {}

	public static final Item RAW_MYTHRIL = register("raw_mythril", new Item(new Item.Settings()));
	public static final Item MYTHRIL_INGOT = register("mythril_ingot", new Item(new Item.Settings()));

	public static final Item MYTHRIL_PICKAXE = register("mythril_pickaxe",
			new VeinPickaxeItem(ModToolMaterial.MYTHRIL, new Item.Settings()
					.rarity(Rarity.RARE)
					.attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.MYTHRIL, 1.0f, -2.8f))));

	public static final Item MYTHRIL_SWORD = register("mythril_sword",
			new SwordItem(ModToolMaterial.MYTHRIL, new Item.Settings()
					.rarity(Rarity.RARE)
					.attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.MYTHRIL, 3, -2.4f))));

	public static final Item LIGHTNING_STAFF = register("lightning_staff",
			new LightningStaffItem(new Item.Settings().maxCount(1).maxDamage(250).rarity(Rarity.EPIC)));

	public static final Item BLINK_ROD = register("blink_rod",
			new BlinkRodItem(new Item.Settings().maxCount(1).maxDamage(300).rarity(Rarity.EPIC)));

	public static final ItemGroup GROUP = Registry.register(Registries.ITEM_GROUP, MythrilMod.id("main"),
			FabricItemGroup.builder()
					.icon(() -> new ItemStack(MYTHRIL_INGOT))
					.displayName(Text.translatable("itemGroup.mythril"))
					.entries((ctx, entries) -> {
						entries.add(ModBlocks.MYTHRIL_ORE);
						entries.add(ModBlocks.DEEPSLATE_MYTHRIL_ORE);
						entries.add(ModBlocks.MYTHRIL_BLOCK);
						entries.add(RAW_MYTHRIL);
						entries.add(MYTHRIL_INGOT);
						entries.add(MYTHRIL_PICKAXE);
						entries.add(MYTHRIL_SWORD);
						entries.add(LIGHTNING_STAFF);
						entries.add(BLINK_ROD);
					})
					.build());

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, MythrilMod.id(name), item);
	}

	public static void init() {}
}
