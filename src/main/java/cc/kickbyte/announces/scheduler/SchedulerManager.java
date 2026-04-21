package cc.kickbyte.announces.scheduler;

import cc.kickbyte.announces.AmazingAnnounces;
import cc.kickbyte.announces.action.CompiledAction;
import cc.kickbyte.announces.config.MainConfig;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;

import java.util.ArrayList;
import java.util.List;

public class SchedulerManager {
    private static final Int2ObjectOpenHashMap<Scheduler> schedulers = new Int2ObjectOpenHashMap<>();
    private final AmazingAnnounces plugin;

    public SchedulerManager(AmazingAnnounces plugin) {
        this.plugin = plugin;
        loadSchedulers(MainConfig.schedulers);
    }

    public void loadSchedulers(ConfigurationSection section) {
        if (section == null) {
            plugin.getLogger().warning("Schedulers section is null in config!");
            return;
        }

        schedulers.clear();
        stopSchedulers();

        for (String key : section.getKeys(false)) {
            ConfigurationSection sec = section.getConfigurationSection(key);
            if (!sec.getBoolean("enabled", true)) continue;

            List<List<CompiledAction>> actions = new ArrayList<>();
            ConfigurationSection actionsSection = sec.getConfigurationSection("actions");
            actionsSection.getKeys(false).forEach(action -> {
                List<String> lines = actionsSection.getStringList(action);
                List<CompiledAction> actionList = new ArrayList<>();
                for (String line : lines) {
                    actionList.add(plugin.getActionManager().compile(line));
                }
                actions.add(actionList);
            });

            Scheduler scheduler = new Scheduler(
                    sec.getInt("interval"), actions
            );

            schedulers.put(startScheduler(scheduler), scheduler);
        }

        plugin.getLogger().info("Registered " + schedulers.size() + " schedulers.");
    }

    public int startScheduler(Scheduler scheduler) {
        return plugin.getServer().getScheduler().runTaskTimerAsynchronously(plugin, ()->{

            List<CompiledAction> actions = scheduler.getRandomActions();
            Bukkit.getOnlinePlayers()
                    .forEach(player -> plugin.getActionManager().run(actions, player));

        }, 20L, scheduler.interval() * 20L).getTaskId();
    }

    public void stopSchedulers() {
        plugin.getServer().getScheduler().cancelTasks(plugin);
        plugin.getLogger().info("Cancelled active tasks.");
    }

    public int getSchedulersCount() {
        return schedulers.size();
    }

}
