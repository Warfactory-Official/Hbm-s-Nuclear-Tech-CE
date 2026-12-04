package com.hbm.items.tool;

import com.hbm.handler.pollution.PollutionHandler;
import com.hbm.handler.pollution.PollutionHandler.PollutionData;
import com.hbm.handler.pollution.PollutionHandler.PollutionType;
import com.hbm.items.ItemBakedBase;
import com.hbm.packet.PacketDispatcher;
import com.hbm.util.I18nUtil;

import com.hbm.packet.toclient.PlayerInformPacketLegacy;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public class ItemPollutionDetector extends ItemBakedBase {
    public ItemPollutionDetector(String s) {
        super(s);
    }
    @Override
    public void onUpdate(ItemStack stack, World worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        if (!(entityIn instanceof EntityPlayerMP) || worldIn.getTotalWorldTime() % 10 != 0) {
            return;
        }
        PollutionData data = PollutionHandler.getPollutionData(worldIn, entityIn.getPosition());
        if (data == null) {
            data = new PollutionData();
        }

        float soot = ((int) (data.pollution[PollutionType.SOOT.ordinal()] * 100)) / 100F;
        float poison = ((int) (data.pollution[PollutionType.POISON.ordinal()] * 100)) / 100F;
        float heavymetal = ((int) (data.pollution[PollutionType.HEAVYMETAL.ordinal()] * 100)) / 100F;
        float fallout = ((int) (data.pollution[PollutionType.FALLOUT.ordinal()] * 100)) / 100F;

        PacketDispatcher.wrapper.sendTo(new PlayerInformPacketLegacy(new TextComponentTranslation("item.pollution_detector.soot", soot).setStyle(new net.minecraft.util.text.Style().setColor(TextFormatting.YELLOW)), 100, 4000), (EntityPlayerMP) entityIn);
        PacketDispatcher.wrapper.sendTo(new PlayerInformPacketLegacy(new TextComponentTranslation("item.pollution_detector.poison", poison).setStyle(new net.minecraft.util.text.Style().setColor(TextFormatting.YELLOW)), 101, 4000), (EntityPlayerMP) entityIn);
        PacketDispatcher.wrapper.sendTo(new PlayerInformPacketLegacy(new TextComponentTranslation("item.pollution_detector.heavy_metal", heavymetal).setStyle(new net.minecraft.util.text.Style().setColor(TextFormatting.YELLOW)), 102, 4000), (EntityPlayerMP) entityIn);
        PacketDispatcher.wrapper.sendTo(new PlayerInformPacketLegacy(new TextComponentTranslation("item.pollution_detector.fallout", fallout).setStyle(new net.minecraft.util.text.Style().setColor(TextFormatting.YELLOW)), 103, 4000), (EntityPlayerMP) entityIn);
    }
}
