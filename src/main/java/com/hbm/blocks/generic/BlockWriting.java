package com.hbm.blocks.generic;

import com.hbm.blocks.BlockBase;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public class BlockWriting extends BlockBase {

	public BlockWriting(Material mat, String s) {
		super(mat, s);
	}

	@Override
	public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ){
		if(world.isRemote) {
			return true;

		} else if(!player.isSneaking()) {

			Style red = new Style().setColor(TextFormatting.RED);
			player.sendMessage(new TextComponentTranslation("block.writing.0").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.1").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.2").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.3").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.4").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.5").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.6").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.7").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.8").setStyle(red));
			player.sendMessage(new TextComponentTranslation("block.writing.9").setStyle(red));
			return true;

		} else {
			return false;
		}
	}

}
