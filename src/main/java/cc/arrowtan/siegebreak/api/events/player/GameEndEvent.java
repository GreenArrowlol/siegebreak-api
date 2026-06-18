package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import cc.arrowtan.siegebreak.api.game.ITeam;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final IGame game;
    private final ITeam winningTeam;
    private final String reason;
    private final boolean kingAlive;

    public GameEndEvent(IGame game, ITeam winningTeam, String reason, boolean kingAlive) {
        this.game = game;
        this.winningTeam = winningTeam;
        this.reason = reason;
        this.kingAlive = kingAlive;
    }

    /**
     * Get the game that ended.
     *
     * @return The game that ended.
     */
    public IGame getGame() {
        return game;
    }

    /**
     * Get the team that won the game.
     *
     * @return The team that won the game.
     */
    public ITeam getWinningTeam() {
        return winningTeam;
    }

    /**
     * Get the reason the game ended.
     *
     * @return The reason the game ended.
     */
    public String getReason() {
        return reason;
    }

    /**
     * Check if the king was alive when the game ended.
     *
     * @return True if the king was alive, false otherwise.
     */
    public boolean isKingAlive() {
        return kingAlive;
    }


    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
