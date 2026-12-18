package com.hbm.items.special;

import com.hbm.config.GeneralConfig;
import com.hbm.config.WeaponConfig;
import com.hbm.entity.effect.EntityBlackHole;
import com.hbm.entity.effect.EntityRagingVortex;
import com.hbm.entity.effect.EntityVortex;
import com.hbm.explosion.ExplosionChaos;
import com.hbm.explosion.ExplosionLarge;
import com.hbm.interfaces.IBomb;
import com.hbm.items.ModItems;
import com.hbm.lib.HBMSoundHandler;
import com.hbm.main.MainRegistry;
import com.hbm.util.I18nUtil;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import org.apache.logging.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ItemDrop extends Item {

	public ItemDrop(String s) {
		this.setTranslationKey(s);
		this.setRegistryName(s);

		ModItems.ALL_ITEMS.add(this);
	}

	@Override
	public boolean onEntityItemUpdate(@NotNull EntityItem entityItem) {
        if (this == ModItems.beta) {
            entityItem.setDead();
            return true;
        }

        ItemStack stack = entityItem.getItem();
		@Nullable
		EntityPlayerMP thrower = null;
		if(!entityItem.world.isRemote)
			thrower = entityItem.world.getMinecraftServer().getPlayerList().getPlayerByUsername(entityItem.getThrower());
        if(stack.getItem() == ModItems.detonator_deadman) {
            if(!entityItem.world.isRemote) {

                if(stack.getTagCompound() != null) {

                    int x = stack.getTagCompound().getInteger("x");
                    int y = stack.getTagCompound().getInteger("y");
                    int z = stack.getTagCompound().getInteger("z");

                    if(entityItem.world.getBlockState(new BlockPos(x, y, z)).getBlock() instanceof IBomb) {
                        if(!entityItem.world.isRemote) {
                            ((IBomb) entityItem.world.getBlockState(new BlockPos(x, y, z)).getBlock()).explode(entityItem.world, new BlockPos(x, y, z), thrower);

                            if(GeneralConfig.enableExtendedLogging)
                                MainRegistry.logger.log(Level.INFO, "[DET] Tried to detonate block at " + x + " / " + y + " / " + z + " by dead man's switch!");
                        }
                    }
                }

                entityItem.world.createExplosion(entityItem, entityItem.posX, entityItem.posY, entityItem.posZ, 0.0F, true);
                entityItem.setDead();
            }
        }
        if(stack.getItem() == ModItems.detonator_de) {
            if(!entityItem.world.isRemote && WeaponConfig.dropDead) {
                entityItem.world.createExplosion(entityItem, entityItem.posX, entityItem.posY, entityItem.posZ, 15.0F, true);

                if(GeneralConfig.enableExtendedLogging)
                    MainRegistry.logger.log(Level.INFO, "[DET] Detonated dead man's explosive at " + ((int) entityItem.posX) + " / " + ((int) entityItem.posY) + " / " + ((int) entityItem.posZ) + "!");
            }

            entityItem.setDead();
        }

        if(entityItem.onGround || entityItem.isBurning()) {

            if(stack.getItem() == ModItems.pellet_antimatter && WeaponConfig.dropCell) {
                if(!entityItem.world.isRemote) {
                    ExplosionLarge.explodeFire(entityItem.world, thrower, entityItem.posX, entityItem.posY, entityItem.posZ, 100, true, true, true);
                }
            }
            if(stack.getItem() == ModItems.singularity && WeaponConfig.dropSing) {
                if(!entityItem.world.isRemote) {

                    EntityVortex bl = new EntityVortex(entityItem.world, 1.5F);
                    bl.posX = entityItem.posX;
                    bl.posY = entityItem.posY;
                    bl.posZ = entityItem.posZ;
                    entityItem.world.spawnEntity(bl);
                }
            }
            if(stack.getItem() == ModItems.singularity_counter_resonant && WeaponConfig.dropSing) {
                if(!entityItem.world.isRemote) {

                    EntityVortex bl = new EntityVortex(entityItem.world, 2.5F);
                    bl.posX = entityItem.posX;
                    bl.posY = entityItem.posY;
                    bl.posZ = entityItem.posZ;
                    entityItem.world.spawnEntity(bl);
                }
            }
            if(stack.getItem() == ModItems.singularity_super_heated && WeaponConfig.dropSing) {
                if(!entityItem.world.isRemote) {

                    EntityVortex bl = new EntityVortex(entityItem.world, 2.5F);
                    bl.posX = entityItem.posX;
                    bl.posY = entityItem.posY;
                    bl.posZ = entityItem.posZ;
                    entityItem.world.spawnEntity(bl);
                }
            }
            if(stack.getItem() == ModItems.black_hole && WeaponConfig.dropSing) {
                if(!entityItem.world.isRemote) {

                    EntityBlackHole bl = new EntityBlackHole(entityItem.world, 1.5F);
                    bl.posX = entityItem.posX;
                    bl.posY = entityItem.posY;
                    bl.posZ = entityItem.posZ;
                    entityItem.world.spawnEntity(bl);
                }
            }
            if (stack.getItem() == ModItems.singularity_spark && WeaponConfig.dropSing) {
                if (!entityItem.world.isRemote) {
                EntityRagingVortex bl = new EntityRagingVortex(entityItem.world, 3.5F);
                bl.posX = entityItem.posX ;
                bl.posY = entityItem.posY ;
                bl.posZ = entityItem.posZ ;
                entityItem.world.spawnEntity(bl);
                }
            }
            if (stack.getItem() == ModItems.capsule_xen && WeaponConfig.dropCrys) {
                if (!entityItem.world.isRemote) {
                    ExplosionChaos.floater(entityItem.world, thrower, (int)entityItem.posX, (int)entityItem.posY, (int)entityItem.posZ, 3, 8);
                    ExplosionChaos.move(entityItem.world, (int)entityItem.posX, (int)entityItem.posY, (int)entityItem.posZ, 3, 0, 8, 0);
                }
            }
            if (stack.getItem() == ModItems.crystal_xen && WeaponConfig.dropCrys) {
                if (!entityItem.world.isRemote) {
                    ExplosionChaos.floater(entityItem.world, thrower, (int)entityItem.posX, (int)entityItem.posY, (int)entityItem.posZ, 25, 75);
                    ExplosionChaos.move(entityItem.world, (int)entityItem.posX, (int)entityItem.posY, (int)entityItem.posZ, 25, 0, 75, 0);
                }
            }

            entityItem.setDead();
            return true;
        }

        return false;
	}

	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
		if(this == ModItems.pellet_antimatter) {
			tooltip.add(I18nUtil.resolveKey("tooltip.very_heavy_antimatter_cluster"));
			tooltip.add(I18nUtil.resolveKey("tooltip.gets_rid_of_black_holes"));
		}
		if(this == ModItems.singularity) {
			tooltip.add(I18nUtil.resolveKey("tooltip.you_may_be_asking"));
			tooltip.add(I18nUtil.resolveKey("tooltip.but_hbm_a_manifold_with_an_undefined"));
			tooltip.add(I18nUtil.resolveKey("tooltip.state_of_spacetime_how_is_this_possible"));
			tooltip.add(I18nUtil.resolveKey("tooltip.long_answer_short"));
			tooltip.add(I18nUtil.resolveKey("tooltip.i_have_no_idea"));
		}
		if(this == ModItems.singularity_counter_resonant) {
			tooltip.add(I18nUtil.resolveKey("tooltip.nullifies_resonance_of_objects_in"));
			tooltip.add(I18nUtil.resolveKey("tooltip.non_euclidean_space_creates_variable"));
			tooltip.add(I18nUtil.resolveKey("tooltip.gravity_well_spontaneously_spawns"));
			tooltip.add(I18nUtil.resolveKey("tooltip.tesseracts_if_a_tesseract_happens_to"));
			tooltip.add(I18nUtil.resolveKey("tooltip.appear_near_you_do_not_look_directly"));
			tooltip.add(I18nUtil.resolveKey("tooltip.at_it"));
		}
		if(this == ModItems.singularity_super_heated) {
			tooltip.add(I18nUtil.resolveKey("tooltip.continuously_heats_up_matter_by"));
			tooltip.add(I18nUtil.resolveKey("tooltip.resonating_every_planck_second"));
			tooltip.add(I18nUtil.resolveKey("tooltip.tends_to_catch_fire_or_to_create"));
			tooltip.add(I18nUtil.resolveKey("tooltip.small_plamsa_arcs_not_edible"));
		}
		if(this == ModItems.black_hole) {
			tooltip.add(I18nUtil.resolveKey("tooltip.contains_a_regular_singularity"));
			tooltip.add(I18nUtil.resolveKey("tooltip.in_the_center_large_enough_to"));
			tooltip.add(I18nUtil.resolveKey("tooltip.stay_stable_it_s_not_the_end"));
			tooltip.add(I18nUtil.resolveKey("tooltip.of_the_world_as_we_know_it"));
			tooltip.add(I18nUtil.resolveKey("tooltip.and_i_don_t_feel_fine"));
		}
		if(this == ModItems.detonator_deadman) {
			tooltip.add(I18nUtil.resolveKey("tooltip.shift_right_click_to_set_position"));
			tooltip.add(I18nUtil.resolveKey("tooltip.drop_to_detonate"));
			if(stack.getTagCompound() == null) {
				tooltip.add(I18nUtil.resolveKey("tooltip.no_position_set"));
			} else {
				tooltip.add(I18nUtil.resolveKey("tooltip.detonator.position", stack.getTagCompound().getInteger("x"), stack.getTagCompound().getInteger("y"), stack.getTagCompound().getInteger("z")));
			}
		}
		if(this == ModItems.detonator_de) {
			tooltip.add(I18nUtil.resolveKey("tooltip.explodes_when_dropped"));
		}
		tooltip.add(TextFormatting.RED + "[" + I18nUtil.resolveKey("trait.drop") + "]");
	}

	@Override
	public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
		ItemStack stack = player.getHeldItem(hand);
		if(this != ModItems.detonator_deadman) {
			return super.onItemUse(player, world, pos, hand, facing, hitX, hitY, hitZ);
		}

		if(stack.getTagCompound() == null) {
			stack.setTagCompound(new NBTTagCompound());
		}

		if(player.isSneaking()) {
			stack.getTagCompound().setInteger("x", pos.getX());
			stack.getTagCompound().setInteger("y", pos.getY());
			stack.getTagCompound().setInteger("z", pos.getZ());

			if(world.isRemote) {
				player.sendMessage(new TextComponentTranslation("chat.posset"));
			}

			world.playSound(null, player.posX, player.posY, player.posZ, HBMSoundHandler.techBoop, SoundCategory.PLAYERS, 2.0F, 1.0F);

			return EnumActionResult.SUCCESS;
		}

		return EnumActionResult.PASS;
	}
}
