package cc.arrowtan.siegebreak.api.arena;

import cc.arrowtan.siegebreak.api.game.ITeam;
import org.bukkit.World;
import org.bukkit.entity.Player;

/**
 * Interface representing an arena in the Siegebreak game.
 *
 * @author zArrowTan
 * @since 1.0
 */
public interface IArena {

    /**
     * Gets the maximum number of players allowed in this arena.
     *
     * @return maximum number of players
     */
    int getMaxPlayers();

    /**
     * Gets the minimum number of players required to start a game in this arena.
     *
     * @return minimum number of players
     */
    int getMinPlayers();

    /**
     * Gets the world associated with this arena.
     *
     * @return World object representing the arena's world
     */
    World getWorld();

    /**
     * Gets the name of the arena.
     *
     * @return name of the arena
     */
    String getName();

    /**
     * Checks if the arena is fully set up and ready for games.
     *
     * @return true if the arena is complete, false otherwise
     */
    boolean isComplete();

    /**
     * Checks if the arena is currently enabled for use.
     *
     * @return true if the arena is enabled, false otherwise
     */
    boolean isEnabled();

    /**
     * Sets whether the arena is enabled or disabled.
     *
     * @param enabled true to enable the arena, false to disable
     */
    void setEnabled(boolean enabled);

}
