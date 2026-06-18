package cc.arrowtan.siegebreak.api.events.arena;

import cc.arrowtan.siegebreak.api.arena.IArena;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ArenaDisableEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private IArena arena;

    /**
     * Called when an arena is disabled.
     *
     * @param arena The arena that was disabled.
     */
    public ArenaDisableEvent(IArena arena) {
        this.arena = arena;
    }

    /**
     * Get the arena that was disabled.
     *
     * @return The arena that was disabled.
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
