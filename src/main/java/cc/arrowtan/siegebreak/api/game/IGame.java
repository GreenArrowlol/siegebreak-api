package cc.arrowtan.siegebreak.api.game;

import cc.arrowtan.siegebreak.api.arena.IArena;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.List;

/**
 * Represents a single game instance running on an arena.
 *
 * @author zArrowTan
 * @since 1.0
 */
public interface IGame {

    /**
     * @return true if player is in this game.
     */
    boolean isPlaying(Player player);

    /**
     * @return maximum players allowed.
     */
    int getMaxPlayers();

    /**
     * @return minimum players required to start.
     */
    int getMinPlayers();

    /**
     * Adds player to this game.
     * @return true on success.
     */
    boolean addPlayer(Player player);

    /**
     * Adds player as spectator.
     * @return true on success.
     */
    boolean addSpectator(Player player);

    /**
     * Removes player from this game.
     * @return true on success.
     */
    boolean removePlayer(Player player);

    /**
     * Removes spectator from this game.
     * @return true on success.
     */
    boolean removeSpectator(Player player);

    /**
     * Allows player to rejoin if previously disconnected.
     * @return true on success.
     */
    boolean rejoin(Player player);

    /**
     * @return player's team, or null if not in this game.
     */
    ITeam getPlayerTeam(Player player);

    /**
     * Sets a player's team.
     */
    void setPlayerTeam(Player player, ITeam team);

    /**
     * @return arena name.
     */
    String getArenaName();

    /**
     * @return arena object.
     */
    IArena getArena();

    /**
     * Broadcasts a message to all players in this game.
     */
    void broadcastMessage(String message);

    /**
     * Starts the game if min-player count met.
     * @return true on success.
     */
    boolean startGame();

    /**
     * Ends the game.
     */
    void endGame(ITeam winningTeam, String reason);

    /**
     * @return current game state.
     */
    IGameState getGameState();

    /**
     * @return immutable view of current players.
     */
    List<Player> getPlayers();

    /**
     * @return king entity, or null if not yet spawned.
     * @since 1.1
     */
    LivingEntity getKing();

    /**
     * @return seconds left in active game.
     * @since 1.1
     */
    int getTimeRemaining();

    /**
     * @return seconds until game starts (only meaningful during STARTING).
     * @since 1.1
     */
    int getCountdown();

    /**
     * @return kills recorded for player in this game.
     * @since 1.1
     */
    int getPlayerKills(Player player);

    /**
     * @return deaths recorded for player in this game.
     * @since 1.1
     */
    int getPlayerDeaths(Player player);

    /**
     * @return true if player currently has spawn invincibility.
     * @since 1.1
     */
    boolean hasSpawnInvincibility(Player player);
}
