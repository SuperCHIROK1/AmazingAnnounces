package cc.kickbyte.announces.action.impl;

import cc.kickbyte.announces.action.Action;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.bukkit.entity.Player;

public class SoundAction implements Action {
    @Override
    public void run(String data, Player player) {
        String[] args = data.split(";");
        float volume = 1.0F;
        float pitch = 1.0F;
        if (args.length > 1) {
            volume = Float.parseFloat(args[1]);
            pitch = Float.parseFloat(args[2]);
        }
        player.playSound(Sound.sound(Key.key(args[0]), Sound.Source.PLAYER, volume, pitch));
    }
}
