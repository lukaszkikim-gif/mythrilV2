package com.mythril;

import java.util.function.Supplier;

import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

public enum ModToolMaterial implements ToolMaterial {
	// Better than diamond, a little below netherite damage, great enchantability
	MYTHRIL(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1900, 9.5f, 3.5f, 22,
			() -> Ingredient.ofItems(ModItems.MYTHRIL_INGOT));

	private final TagKey<Block> inverseTag;
	private final int durability;
	private final float speed;
	private final float damage;
	private final int enchantability;
	private final Supplier<Ingredient> repair;

	ModToolMaterial(TagKey<Block> inverseTag, int durability, float speed, float damage, int enchantability,
			Supplier<Ingredient> repair) {
		this.inverseTag = inverseTag;
		this.durability = durability;
		this.speed = speed;
		this.damage = damage;
		this.enchantability = enchantability;
		this.repair = repair;
	}

	@Override public int getDurability() { return durability; }
	@Override public float getMiningSpeedMultiplier() { return speed; }
	@Override public float getAttackDamage() { return damage; }
	@Override public TagKey<Block> getInverseTag() { return inverseTag; }
	@Override public int getEnchantability() { return enchantability; }
	@Override public Ingredient getRepairIngredient() { return repair.get(); }
}
