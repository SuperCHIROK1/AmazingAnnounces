package cc.kickbyte.announces;

import cc.kickbyte.announces.action.ActionManager;
import cc.kickbyte.announces.command.AnnounceCommand;
import cc.kickbyte.announces.config.MainConfig;
import cc.kickbyte.announces.scheduler.SchedulerManager;
import cc.kickbyte.announces.util.Metrics;
import cc.kickbyte.announces.util.Utils;
import lombok.Getter;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public final class AmazingAnnounces extends JavaPlugin {

    private ActionManager actionManager;
    private SchedulerManager schedulerManager;

    @Override
    public void onEnable() {
        long start = System.currentTimeMillis();
        saveDefaultConfig();
        MainConfig.init(getConfig());
        this.actionManager = new ActionManager(this);
        this.schedulerManager = new SchedulerManager(this);
        getCommand("amazingannounces").setExecutor(new AnnounceCommand(this));
        load();

        Metrics metrics = new Metrics(this, 30890);
        metrics.addCustomChart(new Metrics.SimplePie("schedulers_count",
                () -> String.valueOf(getSchedulerManager().getSchedulersCount())));

        getLogger().info("AmazingAnnounces has been enabled! (" + (System.currentTimeMillis() - start) + "ms)");
    }

    public void setupPlaceholderAPI(PluginManager pm) {
        if (pm.isPluginEnabled("PlaceholderAPI")) {
            Utils.PLACEHOLDER_API = MainConfig.usePlaceholderAPI;
            getLogger().info("PlaceholderAPI successfully hooked!");
        }
    }

    public void load() {
        PluginManager pm = getServer().getPluginManager();
        setupPlaceholderAPI(pm);
    }

    public void reload() {
        getLogger().info("Reloading plugin...");
        long start = System.currentTimeMillis();
        reloadConfig();
        MainConfig.init(getConfig());
        schedulerManager.loadSchedulers(MainConfig.schedulers);
        load();
        getLogger().info("Plugin successfully reloaded! (" + (System.currentTimeMillis() - start) + "ms)");
    }

    @Override
    public void onDisable() {
        schedulerManager.stopSchedulers();
    }

}
