package com.hbm.items.food;

import com.hbm.items.ModItems;
import com.hbm.util.I18nUtil;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.util.List;

public class ItemNugget extends ItemFood {

	public ItemNugget(int amount, boolean isWolfFood, String s) {
		super(amount, isWolfFood);
		this.setTranslationKey(s);
		this.setRegistryName(s);
		
		ModItems.ALL_ITEMS.add(this);
	}

	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
		if(this == ModItems.gun_moist_nugget){
			tooltip.add(I18nUtil.resolveKey("tooltip.a_mosin_na_no_wait_it_s"));
			tooltip.add(I18nUtil.resolveKey("tooltip.just_a_moist_nugget"));
		}
	}
	
}
