package cc.kickbyte.announces.util;

import lombok.experimental.UtilityClass;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@UtilityClass
public class Text {
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    public Component colorize(String text, CommandSender sender, TagResolver resolver) {
        if (text == null) {return Component.empty();}
        text = placeholders(text, sender);
        return MINI_MESSAGE.deserialize(text, resolver);
    }

    public Component colorize(String text, CommandSender sender) {
        return colorize(text, sender, TagResolver.empty());
    }
    public Component colorize(String text) {
        return colorize(text, null);
    }

    public Component colorize(Component text, CommandSender sender) {
        return colorize(LegacyComponentSerializer.legacySection().serialize(text), sender);
    }

    public Component colorize(Component text) {
        return colorize(text, null);
    }

    public String placeholders(String text, CommandSender sender) {
        if (sender instanceof Player player && Utils.PLACEHOLDER_API) {
            return PlaceholderAPI.setPlaceholders(player, text);
        }
        return text;
    }
}
