package org.bernardo.o6svender;

import org.bernardo.o6svender.commands.VenderCMD;
import org.bernardo.o6svender.db.DatabaseSetup;
import org.bernardo.o6svender.hooks.EconomyHook;
import org.bernardo.o6svender.menus.SellMenu;
import org.bernardo.o6svender.utils.ConfigUtil;
import org.bernardo.o6svender.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class O6SVender extends JavaPlugin {

    public static O6SVender main;

    public ConsoleCommandSender console = Bukkit.getConsoleSender();
    public PluginManager pluginManager = Bukkit.getPluginManager();

    private ConfigUtil config;
    private EconomyHook economyHook;
    private SellMenu sellMenu;

    @Override
    public void onEnable() {
        console.sendMessage(ChatColor.GREEN + "O6SVender v" + getDescription().getVersion());

        saveDefaultConfig();

        config = new ConfigUtil(this, "config.yml");
        MessageUtil.initialize(this);

        getLogger().info("Configuracoes carregadas!");

        economyHook = new EconomyHook(this);
        sellMenu = new SellMenu(this);

        getLogger().info("Managers inicializados!");

        getCommand("vender").setExecutor(new VenderCMD(this));

        pluginManager.registerEvents(new SellMenu(this), this);

        Bukkit.getScheduler().runTaskLater(this, () -> {
            economyHook.setupEconomy();
            if (!economyHook.isHooked()) {
                getLogger().warning("AVISO: Nenhum plugin de economia encontrado!");
                getLogger().warning("O plugin funcionara em modo TESTE.");
            } else {
                getLogger().info("Economia conectada com sucesso!");
                getLogger().info("Sistema: " + economyHook.getEconomyName());
            }
        }, 100L);

        console.sendMessage(ChatColor.GREEN + "O6SVender ativado com sucesso!");

        super.onEnable();
    }

    @Override
    public void onDisable() {
        HandlerList.unregisterAll();

        console.sendMessage(ChatColor.RED + "O6SVender desligado com sucesso!");

        super.onDisable();
    }

    @Override
    public void onLoad() {
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        DatabaseSetup.initializeDatabase();

        main = this;

        super.onLoad();
    }

    public static O6SVender getInstance() {
        return main;
    }

    public ConfigUtil getConfiguration() {
        return config;
    }

    public EconomyHook getEconomyHook() {
        return economyHook;
    }

    public SellMenu getSellMenu() {
        return sellMenu;
    }

}
