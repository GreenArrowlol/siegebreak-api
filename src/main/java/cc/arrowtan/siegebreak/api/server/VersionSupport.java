package cc.arrowtan.siegebreak.api.server;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public abstract class VersionSupport {

    private final Plugin plugin;

    public VersionSupport(Plugin plugin) {
        this.plugin = plugin;
    }

    public abstract void sendTitle(Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut);

    public abstract void disableAI(LivingEntity entity);

    public abstract void setEntityHealth(LivingEntity entity, double health);

}
