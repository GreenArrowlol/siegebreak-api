package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerJoinGameEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private Player player;
    private boolean spectator;
    private IGame game;

    /**
     * Called when a player joins a game.
     *
     * @param player The player who joined the game.
     * @param spectator Whether the player is joining as a spectator.
     * @param game The game the player joined.
     */
    public PlayerJoinGameEvent(Player player, boolean spectator, IGame game) {
        this.player = player;
        this.spectator = spectator;
        this.game = game;
    }

    /**
     * Get the game the player joined.
     *
     * @return The game the player joined.
     */
    public IGame getGame() {
        return game;
    }

    /**
     * Get the player who joined the game.
     *
     * @return The player who joined the game.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Check if the player joined as a spectator.
     *
     * @return True if the player joined as a spectator, false otherwise.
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
