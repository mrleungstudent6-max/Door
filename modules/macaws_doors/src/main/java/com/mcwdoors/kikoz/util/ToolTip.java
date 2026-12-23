package com.mcwdoors.kikoz.util;

import java.util.function.Consumer;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ToolTip extends Item
{
	public ToolTip(Item.Properties properties)
	{
		super(properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag)
	{
		builder.accept(Component.translatable("mcwdoors.crafting.desc").withStyle(ChatFormatting.GRAY));
	}
}
