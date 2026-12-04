package com.hbm.command;

import java.util.HashMap;

import com.hbm.config.ClientConfig;
import com.hbm.config.RunningConfig.ConfigWrapper;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.ClientCommandHandler;
import org.jetbrains.annotations.NotNull;

public class CommandReloadClient extends CommandReloadConfig {

    public static void register() {
        if(FMLCommonHandler.instance().getSide() != Side.CLIENT) return;
        ClientCommandHandler.instance.registerCommand(new CommandReloadClient());
    }

    @Override
    public @NotNull String getName() {
        return "ntmclient";
    }

    @Override
    public @NotNull String getUsage(@NotNull ICommandSender sender) {
        return "/ntmclient help";
    }

    @Override
    public boolean checkPermission(@NotNull MinecraftServer server, @NotNull ICommandSender sender) {
        return true;
    }

    @Override public void help(ICommandSender sender, String[] args) {
        if(args.length >= 2) {
            String command = args[1];
            if("help".equals(command)) sender.sendMessage(new TextComponentTranslation("command.hbm.reload.help"));
            if("list".equals(command)) sender.sendMessage(new TextComponentTranslation("command.hbm.reload.list"));
            if("reload".equals(command)) sender.sendMessage(new TextComponentTranslation("command.hbm.reload.reload"));
            if("get".equals(command)) sender.sendMessage(new TextComponentTranslation("command.hbm.reload.get"));
            if("set".equals(command)) sender.sendMessage(new TextComponentTranslation("command.hbm.reload.set"));
        } else {
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_help", "ntmclient"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_simple", "ntmclient", "list"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_simple", "ntmclient", "reload"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_arg", "ntmclient", "get", "<name>"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_arg", "ntmclient", "set", "<name> <value>"));
        }
    }

    @Override public HashMap<String, ConfigWrapper> getConfigMap() { return ClientConfig.configMap; }
    @Override public void refresh() { ClientConfig.refresh(); }
    @Override public void reload() { ClientConfig.reload(); }
    @Override public String getTitle() { return "CLIENT VARIABLES:"; }
}
