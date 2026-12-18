package com.hbm.items.food;

import com.hbm.config.VersatileConfig;
import com.hbm.util.I18nUtil;
import com.hbm.items.ModItems;
import com.hbm.main.MainRegistry;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

import java.util.List;

public class ItemCanteen extends Item {

	public ItemCanteen(int cooldown, String s) {
		this.setTranslationKey(s);
		this.setRegistryName(s);
		this.setMaxDamage(cooldown);
		
		ModItems.ALL_ITEMS.add(this);
	}
	
	@Override
	public void onUpdate(ItemStack stack, World worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
		if (stack.getItemDamage() > 0 && entityIn.ticksExisted % 20 == 0)
			stack.setItemDamage(stack.getItemDamage() - 1);
	}
	
	@Override
	public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {
		stack.setItemDamage(stack.getMaxDamage());

		if (this == ModItems.canteen_13) {
			entityLiving.heal(5F);
		}
		if (this == ModItems.canteen_vodka) {
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 10 * 20, 0));
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 30 * 20, 2));
		}
		if (this == ModItems.canteen_fab) {
			entityLiving.heal(10F);
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 15 * 20, 0));
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 60 * 20, 2));
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 60 * 20, 2));
			entityLiving.addPotionEffect(new PotionEffect(MobEffects.SPEED, 60 * 20, 1));
		}

		VersatileConfig.applyPotionSickness(entityLiving, 5);
		
		return stack;
	}
	
	@Override
	public int getMaxItemUseDuration(ItemStack stack) {
		return 10;
	}
	
	@Override
	public EnumAction getItemUseAction(ItemStack stack) {
		return EnumAction.DRINK;
	}
	
	@Override
	public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
		if(VersatileConfig.hasPotionSickness(playerIn))
			return super.onItemRightClick(worldIn, playerIn, handIn);
		if(playerIn.getHeldItem(handIn).getItemDamage() == 0 && !VersatileConfig.hasPotionSickness(playerIn))
			playerIn.setActiveHand(handIn);
		return super.onItemRightClick(worldIn, playerIn, handIn);
	}
	
	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
		if(this == ModItems.canteen_13)
    	{
			tooltip.add(I18nUtil.resolveKey("tooltip.cooldown_1_minute"));
			tooltip.add(I18nUtil.resolveKey("tooltip.restores_2_5_hearts"));
			tooltip.add("");
			
    		if(MainRegistry.polaroidID == 11)
			tooltip.add(I18nUtil.resolveKey("tooltip.you_sip_a_sip_from_your_trusty_vault_13_sippp"));
    		else
			tooltip.add(I18nUtil.resolveKey("tooltip.you_take_a_sip_from_your_trusty_vault_13_canteen"));
    	}
    	if(this == ModItems.canteen_vodka)
    	{
		tooltip.add(I18nUtil.resolveKey("tooltip.cooldown_3_minutes"));
		tooltip.add(I18nUtil.resolveKey("tooltip.nausea_i_for_10_seconds"));
			tooltip.add(I18nUtil.resolveKey("tooltip.strength_iii_for_30_seconds"));
			tooltip.add("");
			
    		if(MainRegistry.polaroidID == 11)
    			//list.add("Why sipp when you can succ?");
			tooltip.add(I18nUtil.resolveKey("tooltip.time_to_get_hammered_sickled"));
    		else
			tooltip.add(I18nUtil.resolveKey("tooltip.smells_like_disinfectant_tastes_like_disinfectant"));
    	}
    	if(this == ModItems.canteen_fab)
    	{
		tooltip.add(I18nUtil.resolveKey("tooltip.cooldown_2_minutes"));
		tooltip.add(I18nUtil.resolveKey("tooltip.engages_the_fab_drive"));
    	}
	}
}
