package cc.kickbyte.announces.action;

import org.bukkit.entity.Player;

public record CompiledAction(Action action, String context) {
    public void execute(Player player) {
        action.run(context, player);
    }
}
