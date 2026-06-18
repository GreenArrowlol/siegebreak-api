package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import cc.arrowtan.siegebreak.api.game.ITeam;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired when a Siegebreak player respawns inside an active game.
 * Renamed from PlayerRespawnEvent to avoid collision with Bukkit's PlayerRespawnEvent.
 *
 * @since 1.1
 */
public class SBPlayerRespawnEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final IGame game;
    private final ITeam team;

    public SBPlayerRespawnEvent(Player player, IGame game, ITeam team) {
        this.player = player;
        this.game = game;
        this.team = team;
    }

    public IGame getGame() {
        return game;
    }

    public Player getPlayer() {
        return player;
    }

    public ITeam getTeam() {
        return team;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
