package com.hbm.items.gear;

import com.hbm.capability.HbmCapability;
import com.hbm.util.I18nUtil;
import com.hbm.capability.HbmCapability.IHBMData;
import com.hbm.handler.ArmorUtil;
import com.hbm.handler.threading.PacketThreading;
import com.hbm.inventory.fluid.FluidType;
import com.hbm.items.armor.JetpackFueledBase;
import com.hbm.lib.HBMSoundHandler;
import com.hbm.packet.toclient.AuxParticlePacketNT;
import com.hbm.particle.helper.HbmEffectNT;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry.TargetPoint;

import java.util.List;

public class JetpackBreak extends JetpackFueledBase {

	public JetpackBreak(FluidType fuel, int maxFuel, String s) {
		super(fuel, maxFuel, s);
	}

	@Override
	public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
		return "hbm:textures/armor/JetPackBlue.png";
	}

	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn){
		tooltip.add(I18nUtil.resolveKey("tooltip.regular_jetpack_that_will_automatically_hover_mid_air"));
		tooltip.add(I18nUtil.resolveKey("tooltip.sneaking_will_stop_hover_mode"));
	tooltip.add(I18nUtil.resolveKey("tooltip.hover_mode_will_consume_less_fuel_and_increase_air_mobility"));
		super.addInformation(stack, worldIn, tooltip, flagIn);
	}
	
	public void onArmorTick(World world, EntityPlayer player, ItemStack stack) {
		IHBMData props = HbmCapability.getData(player);
		if(!world.isRemote) {

			if(getFuel(stack) > 0 && (props.isJetpackActive() || (!player.onGround && !player.isSneaking() && props.getEnableBackpack()))) {

				NBTTagCompound data = new NBTTagCompound();
				data.setInteger("player", player.getEntityId());
                PacketThreading.createAllAroundThreadedPacket(new AuxParticlePacketNT(HbmEffectNT.Jetpack, data, player.posX, player.posY, player.posZ), new TargetPoint(world.provider.getDimension(), player.posX, player.posY, player.posZ, 100));
			}
		}
		if(getFuel(stack) > 0) {

			if(props.isJetpackActive()) {
				player.fallDistance = 0;

				if(player.motionY < 0.4D)
					player.motionY += 0.1D;

				world.playSound(null, player.posX, player.posY, player.posZ, HBMSoundHandler.flamethrowerShoot, SoundCategory.PLAYERS, 0.25F, 1.5F);
				this.useUpFuel(player, stack, 5);

			} else if(!player.isSneaking() && !player.onGround && props.getEnableBackpack()) {
				player.fallDistance = 0;

				if(player.motionY < -1)
					player.motionY += 0.2D;

				else if(player.motionY < -0.1)
					player.motionY += 0.1D;
				
				else if(player.motionY < 0)
					player.motionY = 0;

				world.playSound(null, player.posX, player.posY, player.posZ, HBMSoundHandler.flamethrowerShoot, SoundCategory.PLAYERS, 0.25F, 1.5F);
				this.useUpFuel(player, stack, 10);
			}

			ArmorUtil.resetFlightTime(player);
		}
	}
}
