package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerLeaveGameEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final boolean spectator;
    private final IGame game;

    /**
     * Called when a player leaves a game.
     *
     * @param player The player who left the game.
     * @param spectator Whether the player was a spectator.
     * @param game The game the player left.
     */
    public PlayerLeaveGameEvent(Player player, boolean spectator, IGame game) {
        this.player = player;
        this.spectator = spectator;
        this.game = game;
    }

    /**
     * Get the game the player left.
     *
     * @return The game the player left.
     */
    public IGame getGame() {
        return game;
    }

    /**
     * Get the player who left the game.
     *
     * @return The player who left the game.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Check if the player was a spectator.
     *
     * @return True if the player was a spectator, false otherwise.
     */
    public boolean isSpectator() {
        return spectator;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
