package cc.arrowtan.siegebreak.api.events.player;

import cc.arrowtan.siegebreak.api.game.IGame;
import cc.arrowtan.siegebreak.api.game.ITeam;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerKillEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player victim;
    private final Player killer;
    private final IGame game;
    private ITeam victimTeam;
    private ITeam killerTeam;

    /**
     * Called when a player kills another player.
     *
     * @param victim The player who was killed.
     * @param killer The player who killed.
     * @param game The game in which the kill occurred.
     * @param victimTeam The team of the victim.
     * @param killerTeam The team of the killer.
     */
    public PlayerKillEvent(Player victim, Player killer, IGame game, ITeam victimTeam, ITeam killerTeam) {
        this.victim = victim;
        this.killer = killer;
        this.game = game;
        this.victimTeam = victimTeam;
        this.killerTeam = killerTeam;
    }

    /**
     * Get the player who was killed.
     *
     * @return The player who was killed.
     */
    public Player getVictim() {
        return victim;
    }

    /**
     * Get the player who killed.
     *
     * @return The player who killed. May be null if the player died from non-player causes.
     */
    public Player getKiller() {
        return killer;
    }

    /**
     * Get the game in which the kill occurred.
     *
     * @return The game in which the kill occurred.
     */
    public IGame getGame() {
        return game;
    }

    /**
     * Get the team of the victim.
     *
     * @return The team of the victim.
     */
    public ITeam getVictimTeam() {
        return victimTeam;
    }

    /**
     * Get the team of the killer.
     *
     * @return The team of the killer.
     */
    public ITeam getKillerTeam() {
        return killerTeam;
    }

    /**
     * Set the team of the victim.
     *
     * @param team The new team of the victim.
     */
    public void setVictimTeam(ITeam team) {
        game.setPlayerTeam(victim, team);
        this.victimTeam = team;
    }

    /**
     * Set the team of the killer.
     *
     * @param team The new team of the killer.
     */
    public void setKillerTeam(ITeam team) {
        game.setPlayerTeam(killer, team);
        this.killerTeam = team;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
