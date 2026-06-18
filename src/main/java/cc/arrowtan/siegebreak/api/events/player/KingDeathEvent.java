package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class KingDeathEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final IGame game;
    private final Player killer;

    public KingDeathEvent(IGame game, Player killer) {
        this.game = game;
        this.killer = killer;
    }

    /**
     * Get the game in which the king was killed.
     *
     * @return The game in which the king was killed.
     */
    public IGame getGame() {
        return game;
    }

    /**
     * Get the player who killed the king.
     *
     * @return The player who killed the king. May be null if the king died from non-player causes.
     */
    public Player getKiller() {
        return killer;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
