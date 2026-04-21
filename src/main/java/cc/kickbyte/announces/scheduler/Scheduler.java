package cc.kickbyte.announces.scheduler;

import cc.kickbyte.announces.action.CompiledAction;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public record Scheduler(
        int interval,
        List<List<CompiledAction>> actions
) {
    public List<CompiledAction> getRandomActions() {
        if (actions == null || actions.isEmpty()) {
            return null;
        }
        return actions.get(ThreadLocalRandom.current().nextInt(actions.size()));
    }
}
