package cc.kickbyte.announces.config;

import cc.kickbyte.announces.util.Text;
import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

@UtilityClass
public final class MainConfig {

    public boolean usePlaceholderAPI = false;
    public Component noPermissionMessage = Component.text(
                    "<yellow>[✖] <red>You do not have the required permissions to perform this action. Please notify the server administrators."
    );
    public Component reloadedMessage = Component.text(
                    "<yellow>[✔] <green>Plugin services and configurations have been successfully reloaded. You can find all the details of the reload steps in the console."
    );
    public ConfigurationSection schedulers;

    public void init(FileConfiguration config) {
        usePlaceholderAPI = config.getBoolean("use_placeholderapi");

        String noPermissionMessageKey = "messages.no_permission";
        if (config.contains(noPermissionMessageKey)) {
            noPermissionMessage = Text.colorize(config.getString(noPermissionMessageKey));
        }

        String reloadedMessageKey = "messages.reloaded";
        if (config.contains(reloadedMessageKey)) {
            reloadedMessage = Text.colorize(config.getString(reloadedMessageKey));
        }

        schedulers = config.getConfigurationSection("schedulers");
    }

}
