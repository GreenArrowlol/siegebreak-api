package cc.arrowtan.siegebreak.api;

import cc.arrowtan.siegebreak.api.arena.IArena;
import cc.arrowtan.siegebreak.api.game.IGame;
import cc.arrowtan.siegebreak.api.stats.IStatsAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.List;

/**
 * Main entry point of the Siegebreak API.
 * <p>
 * Addons should obtain an instance via {@link #get()}, or look it up themselves
 * through Bukkit's {@code ServicesManager}.
 * </p>
 *
 * @author zArrowTan
 * @since 1.0
 */
public interface SiegebreakAPI {

    /**
     * Convenience accessor. Looks up the Siegebreak API service from Bukkit.
     *
     * @return the active SiegebreakAPI instance, or null if Siegebreak isn't loaded yet.
     */
    static SiegebreakAPI get() {
        RegisteredServiceProvider<SiegebreakAPI> rsp =
                Bukkit.getServicesManager().getRegistration(SiegebreakAPI.class);
        return rsp == null ? null : rsp.getProvider();
    }

    /**
     * @return all games currently registered (one per arena).
     */
    List<IGame> getGames();

    /**
     * @param arenaName arena name (case-sensitive).
     * @return matching game, or null.
     */
    IGame getGame(String arenaName);

    /**
     * @return game the player is currently in, or null.
     */
    IGame getGame(Player player);

    /**
     * @return all loaded arenas.
     */
    List<IArena> getArenas();

    /**
     * @param name arena name.
     * @return arena, or null if not found.
     */
    IArena getArena(String name);

    /**
     * @return the stats API for reading persisted player statistics.
     */
    IStatsAPI getStats();
}
