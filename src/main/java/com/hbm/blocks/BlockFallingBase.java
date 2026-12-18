package com.hbm.blocks;

import com.hbm.main.MainRegistry;
import com.hbm.util.I18nUtil;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.util.List;

public class BlockFallingBase extends BlockFalling {
	
	public BlockFallingBase(Material m, String s, SoundType type){
		super(m);
		this.setTranslationKey(s);
		this.setRegistryName(s);
		this.setCreativeTab(MainRegistry.controlTab);
		this.setHarvestLevel("shovel", 0);
		this.setSoundType(type);
		ModBlocks.ALL_BLOCKS.add(this);
	}
	
	@Override
	public void addInformation(ItemStack stack, World player, List<String> tooltip, ITooltipFlag advanced) {
		if(this == ModBlocks.gravel_diamond){
			tooltip.add(I18nUtil.resolveKey("tooltip.there_is_some_kind_of_joke_here"));
			tooltip.add(I18nUtil.resolveKey("tooltip.but_i_can_t_quite_tell_what_it_is"));
			tooltip.add("");
			tooltip.add(I18nUtil.resolveKey("tooltip.update_2020_07_04"));
			tooltip.add(I18nUtil.resolveKey("tooltip.we_deny_any_implications_of_a_joke_on"));
			tooltip.add(I18nUtil.resolveKey("tooltip.the_basis_that_it_was_so_severely_unfunny"));
			tooltip.add(I18nUtil.resolveKey("tooltip.that_people_started_stabbing_their_eyes_out"));
			tooltip.add("");
			tooltip.add(I18nUtil.resolveKey("tooltip.update_2020_17_04"));
			tooltip.add(I18nUtil.resolveKey("tooltip.as_it_turns_out_diamond_gravel_was"));
			tooltip.add(I18nUtil.resolveKey("tooltip.never_really_a_thing_rendering_what_might"));
			tooltip.add(I18nUtil.resolveKey("tooltip.have_been_a_joke_as_totally_nonsensical"));
			tooltip.add(I18nUtil.resolveKey("tooltip.we_apologize_for_getting_your_hopes_up_with"));
			tooltip.add(I18nUtil.resolveKey("tooltip.this_non_joke_that_hasn_t_been_made"));
			tooltip.add("");
			tooltip.add(I18nUtil.resolveKey("tooltip.i_added_an_item_for_a_joke_that_isn_t_even_here_what_am_i_stupid"));
		}

		if(this == ModBlocks.sand_boron){
			tooltip.add(I18nUtil.resolveKey("tooltip.used_to_reduce_reactivity_and_increase_cooldown_in_destroyed_rbm"));
		}
	}
	
}
