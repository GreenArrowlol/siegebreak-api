package cc.arrowtan.siegebreak.api.events.arena;

import cc.arrowtan.siegebreak.api.arena.IArena;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ArenaEnableEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private IArena arena;

    /**
     * Called when an arena is enabled.
     *
     * @param arena The arena that was enabled.
     */
    public ArenaEnableEvent(IArena arena) {
        this.arena = arena;
    }

    /**
     * Get the arena that was enabled.
     *
     * @return The arena that was enabled.
     */
    public IArena getArena() {
        return arena;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

}
