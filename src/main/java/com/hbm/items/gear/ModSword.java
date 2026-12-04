package com.hbm.items.gear;

import com.hbm.items.ModItems;
import com.hbm.util.I18nUtil;
import com.hbm.main.MainRegistry;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.world.World;

import java.util.List;

public class ModSword extends ItemSword {

	public ModSword(ToolMaterial t, String s){
		super(t);
		this.setTranslationKey(s);
		this.setRegistryName(s);
		this.setCreativeTab(MainRegistry.controlTab);
		ModItems.ALL_ITEMS.add(this);
	}

	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
		if(this == ModItems.saw)
			tooltip.add(I18nUtil.resolveKey("tooltip.prepare_for_your_examination"));
		if(this == ModItems.bat)
			tooltip.add(I18nUtil.resolveKey("tooltip.do_you_like_hurting_other_people"));
		if(this == ModItems.bat_nail)
			tooltip.add(I18nUtil.resolveKey("tooltip.or_is_it_a_classic"));
		if(this == ModItems.golf_club)
			tooltip.add(I18nUtil.resolveKey("tooltip.property_of_miami_beach_golf_club"));
		if(this == ModItems.pipe_rusty)
			tooltip.add(I18nUtil.resolveKey("tooltip.ouch_ouch_ouch"));
		if(this == ModItems.pipe_lead)
			tooltip.add(I18nUtil.resolveKey("tooltip.manually_override_anything_by_smashing_it_with_this_pipe"));
			//list.add("I'm going to attempt a manual override on this wall.");
		if(this == ModItems.reer_graar) {
			tooltip.add(I18nUtil.resolveKey("tooltip.call_now"));
			tooltip.add("555-10-3728-ZX7-INFINITE");
		}
	}
}
