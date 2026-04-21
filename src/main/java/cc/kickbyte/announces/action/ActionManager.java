package cc.kickbyte.announces.action;

import cc.kickbyte.announces.AmazingAnnounces;
import cc.kickbyte.announces.action.impl.*;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.stream.Collectors;

public class ActionManager {

    private static final Object2ObjectOpenHashMap<String, Action> actions = new Object2ObjectOpenHashMap<>();

    public static final char PREFIX_START_CHAR = '[';
    public static final char PREFIX_STOP_CHAR = ']';

    private final AmazingAnnounces plugin;

    public ActionManager(AmazingAnnounces plugin) {
        this.plugin = plugin;

        register("message", new MessageAction());
        register("title", new TitleAction());
        register("sound", new SoundAction());
        register("actionbar", new ActionbarAction());
        register("console", new ConsoleAction(plugin));
        register("player", new PlayerAction(plugin));
    }

    public void register(String actionName, Action action) {
        actions.put(actionName, action);
    }

    public CompiledAction compile(String context) {
        int startIndex = context.indexOf(PREFIX_START_CHAR);
        int endIndex = context.indexOf(PREFIX_STOP_CHAR);

        String prefix = "message";
        String startContext = context;
        if (startIndex == 0 && endIndex > 0) {
            prefix = context.substring(startIndex + 1, endIndex).toLowerCase();
            context = context.substring(endIndex + 1).trim();
        }

        Action action = actions.getOrDefault(prefix, actions.get("message"));
        if (action == null) {
            plugin.getLogger().warning("Действие [" + prefix + "] не найдено ("+startContext+")");
            plugin.getLogger().info("Доступные действия: " + getFormattedActionsList(", "));
        }
        return new CompiledAction(action, context);
    }

    public void run(List<CompiledAction> actions, Player player) {
        for (CompiledAction action : actions) {
            action.execute(player);
        }
    }

    public String getFormattedActionsList(String seperator) {
        return actions.keySet().stream()
                .sorted()
                .collect(Collectors.joining(seperator));
    }

}
