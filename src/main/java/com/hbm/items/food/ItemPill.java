package com.hbm.items.food;

import com.google.common.collect.ImmutableMap;
import com.hbm.util.I18nUtil;
import com.hbm.Tags;
import com.hbm.capability.HbmLivingCapability.EntityHbmProps;
import com.hbm.capability.HbmLivingProps;
import com.hbm.config.VersatileConfig;
import com.hbm.items.ClaimedModelLocationRegistry;
import com.hbm.items.IClaimedModelLocation;
import com.hbm.items.IDynamicModels;
import com.hbm.items.ModItems;
import com.hbm.lib.ModDamageSource;
import com.hbm.potion.HbmPotion;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.hbm.items.ItemEnumMulti.ROOT_PATH;

public class ItemPill extends ItemFood implements IDynamicModels, IClaimedModelLocation {
	String texturePath;
	Random rand = new Random();
	
	public ItemPill(int hunger, String s) {
		super(hunger, false);
		this.setTranslationKey(s);
		this.setRegistryName(s);
		this.setAlwaysEdible();
		this.texturePath = s;
		INSTANCES.add(this);
		
		ModItems.ALL_ITEMS.add(this);
        ClaimedModelLocationRegistry.register(this);
	}

    public ItemPill(int hunger, String s, String texturePath) {
        super(hunger, false);
        this.setTranslationKey(s);
        this.setRegistryName(s);
        this.setAlwaysEdible();
        this.texturePath = texturePath;
        INSTANCES.add(this);

        ModItems.ALL_ITEMS.add(this);
        ClaimedModelLocationRegistry.register(this);
    }
	
	@Override
	protected void onFoodEaten(@NotNull ItemStack stack, World worldIn, @NotNull EntityPlayer player) {
		if (!worldIn.isRemote)
        {
			VersatileConfig.applyPotionSickness(player, 5);
        	if(this == ModItems.pill_iodine) {
        		player.removePotionEffect(MobEffects.BLINDNESS);
        		player.removePotionEffect(MobEffects.NAUSEA);
        		player.removePotionEffect(MobEffects.MINING_FATIGUE);
        		player.removePotionEffect(MobEffects.HUNGER);
        		player.removePotionEffect(MobEffects.SLOWNESS);
        		player.removePotionEffect(MobEffects.POISON);
        		player.removePotionEffect(MobEffects.WEAKNESS);
        		player.removePotionEffect(MobEffects.WITHER);
        		player.removePotionEffect(HbmPotion.radiation);
        	}

        	if(this == ModItems.plan_c) {
        		for(int i = 0; i < 10; i++)
        			player.attackEntityFrom(rand.nextBoolean() ? ModDamageSource.euthanizedSelf : ModDamageSource.euthanizedSelf2, 1000);
        	}

        	if(this == ModItems.pill_red) {
        		player.addPotionEffect(new PotionEffect(HbmPotion.death, 60 * 60 * 20, 0));
        	}

        	if(this == ModItems.radx) {
        		player.addPotionEffect(new PotionEffect(HbmPotion.radx, 3 * 60 * 20, 3));
        	}
        	if(this == ModItems.siox) {
				HbmLivingProps.setAsbestos(player, 0);
				HbmLivingProps.setBlackLung(player, Math.min(HbmLivingProps.getBlackLung(player), EntityHbmProps.maxBlacklung / 5));
			}

			if(this == ModItems.pill_herbal) {
				HbmLivingProps.setAsbestos(player, 0);
				HbmLivingProps.setBlackLung(player, Math.min(HbmLivingProps.getBlackLung(player), EntityHbmProps.maxBlacklung / 5));
				HbmLivingProps.incrementRadiation(player, -100F);
				
				player.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 10 * 20, 0));
				player.addPotionEffect(new PotionEffect(MobEffects.WEAKNESS, 10 * 60 * 20, 2));
				player.addPotionEffect(new PotionEffect(MobEffects.MINING_FATIGUE, 10 * 60 * 20, 2));
				player.addPotionEffect(new PotionEffect(MobEffects.POISON, 5 * 20, 2));
				
				PotionEffect eff = new PotionEffect(HbmPotion.potionsickness, 10 * 60 * 20);
				eff.setCurativeItems(new ArrayList<>());
				player.addPotionEffect(eff);
			}

            if (this == ModItems.xanax) {
                double digamma = HbmLivingProps.getDigamma(player);
                HbmLivingProps.setDigamma(player, Math.max(digamma - 0.5D, 0D));
            }

            if(this == ModItems.chocolate) {
                if(rand.nextInt(25) == 0) {
                    player.attackEntityFrom(ModDamageSource.overdose, 1000); //mlbv: chocolate overdose? seriously?
                }
                player.addPotionEffect(new PotionEffect(MobEffects.HASTE, 60 * 20, 3));
                player.addPotionEffect(new PotionEffect(MobEffects.SPEED, 60 * 20, 3));
                player.addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, 60 * 20, 3));
            }

            if (this == ModItems.fmn) {
                double digamma = HbmLivingProps.getDigamma(player);
                HbmLivingProps.setDigamma(player, Math.min(digamma, 2D));
                player.addPotionEffect(new PotionEffect(MobEffects.BLINDNESS, 60, 0));
            }

            if (this == ModItems.five_htp) {
                HbmLivingProps.setDigamma(player, 0D);
                player.addPotionEffect(new PotionEffect(HbmPotion.stability, 10 * 60 * 20, 0));
            }
        }
	}
	
	@Override
	public void addInformation(@NotNull ItemStack stack, World worldIn, @NotNull List<String> tooltip, @NotNull ITooltipFlag flagIn) {
		if(this == ModItems.pill_iodine) {
			tooltip.add(I18nUtil.resolveKey("tooltip.removes_negative_effects"));
		}
		if(this == ModItems.plan_c) {
			tooltip.add(I18nUtil.resolveKey("tooltip.deadly"));
		}
		if(this == ModItems.radx) {
			tooltip.add(I18nUtil.resolveKey("tooltip.increases_radiation_resistance_by_0_4_for_3_minutes"));
		}
		if(this == ModItems.siox) {
			tooltip.add(I18nUtil.resolveKey("tooltip.reverses_mesothelioma_with_the_power_of_asbestos"));
		}
		if(this == ModItems.pill_herbal) {
			tooltip.add(I18nUtil.resolveKey("tooltip.effective_treatment_against_lung_disease_and_mild_radiation_pois"));
			tooltip.add(I18nUtil.resolveKey("tooltip.comes_with_side_effects"));
		}
		if(this == ModItems.xanax) {
			tooltip.add(I18nUtil.resolveKey("tooltip.removes_500mdrx"));
		}
		if(this == ModItems.fmn) {
			tooltip.add(I18nUtil.resolveKey("tooltip.removes_all_drx_above_2_000mdrx"));
		}
		if(this == ModItems.five_htp) {
			tooltip.add(I18nUtil.resolveKey("tooltip.removes_all_drx_stability_for_10_minutes"));
		}
	}
	
	@Override
	public int getMaxItemUseDuration(@NotNull ItemStack stack) {
		return 10;
	}

	@Override
	public @NotNull ActionResult<ItemStack> onItemRightClick(@NotNull World worldIn, @NotNull EntityPlayer playerIn, @NotNull EnumHand handIn) {
		if(VersatileConfig.hasPotionSickness(playerIn)) return new ActionResult<>(EnumActionResult.FAIL, playerIn.getHeldItem(handIn));
		if (playerIn.capabilities.isCreativeMode) {
			playerIn.setActiveHand(handIn);
			return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
		}

		return super.onItemRightClick(worldIn, playerIn, handIn);
	}

	@Override
	public @NotNull ItemStack onItemUseFinish(@NotNull ItemStack stack, @NotNull World worldIn, @NotNull EntityLivingBase entityLiving) {
		int count = stack.getCount();
		ItemStack result = super.onItemUseFinish(stack, worldIn, entityLiving);

		if (entityLiving instanceof EntityPlayer && ((EntityPlayer) entityLiving).capabilities.isCreativeMode) {
			result.setCount(count);
		}

		return result;
	}

	@Override
	public void bakeModel(ModelBakeEvent event) {
	}


	@Override
	public void registerModel() {
		ModelLoader.setCustomModelResourceLocation(this, 0, new ModelResourceLocation(new ResourceLocation(Tags.MODID, ROOT_PATH + texturePath), "inventory"));
	}

	@Override
	public void registerSprite(TextureMap map) {
		map.registerSprite(new ResourceLocation(Tags.MODID, ROOT_PATH + texturePath));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public boolean ownsModelLocation(ModelResourceLocation location) {
		return IClaimedModelLocation.isInventoryLocation(location, new ResourceLocation(Tags.MODID, ROOT_PATH + texturePath));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IModel loadModel(ModelResourceLocation location) {
		try {
			IModel generated = ModelLoaderRegistry.getModel(new ResourceLocation("item/generated"));
			return generated.retexture(ImmutableMap.of("layer0", new ResourceLocation(Tags.MODID, ROOT_PATH + texturePath).toString()));
		} catch (Exception e) {
			return IClaimedModelLocation.super.loadModel(location);
		}
	}
}
