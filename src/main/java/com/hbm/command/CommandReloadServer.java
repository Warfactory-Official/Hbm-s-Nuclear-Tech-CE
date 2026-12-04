package com.hbm.command;

import java.util.HashMap;

import com.hbm.config.RunningConfig.ConfigWrapper;
import com.hbm.config.ServerConfig;

import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import org.jetbrains.annotations.NotNull;

public class CommandReloadServer extends CommandReloadConfig {

    @Override
    public @NotNull String getName() {
        return "ntmserver";
    }

    @Override
    public @NotNull String getUsage(@NotNull ICommandSender sender) {
        return "/ntmserver help";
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
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_help", "ntmserver"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_simple", "ntmserver", "list"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_simple", "ntmserver", "reload"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_arg", "ntmserver", "get", "<name>"));
            sender.sendMessage(new TextComponentTranslation("command.hbm.reload.usage_arg", "ntmserver", "set", "<name> <value>"));
        }
    }

    @Override public HashMap<String, ConfigWrapper> getConfigMap() { return ServerConfig.configMap; }
    @Override public void refresh() { ServerConfig.refresh(); }
    @Override public void reload() { ServerConfig.reload(); }
    @Override public String getTitle() { return "SERVER VARIABLES:"; }
}
