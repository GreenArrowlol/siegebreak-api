package cc.arrowtan.siegebreak.api.stats;

import org.bukkit.entity.Player;

/**
 * Interface for accessing player statistics in the Siegebreak game.
 *
 * @author zArrowTan
 * @since 1.0
 */
public interface IStatsAPI {

    /**
     * Get the total number of kills for a player.
     *
     * @param player Player object or player UUID
     * @return number of kills
     */
    int getTotalKills(Player player);

    /**
     * Get the total number of deaths for a player.
     *
     * @param player Player object or player UUID
     * @return number of deaths
     */
    int getTotalDeaths(Player player);

    /**
     * Get the total number of wins for a player.
     *
     * @param player Player object or player UUID
     * @return number of wins
     */
    int getTotalWins(Player player);

    /**
     * Get the total number of games played by a player.
     *
     * @param player Player object or player UUID
     * @return number of games played
     */
    int getTotalGamesPlayed(Player player);

    /**
     * Get the kill/death ratio for a player.
     *
     * @param player Player object or player UUID
     * @return kill/death ratio
     */
    double getKillDeathRatio(Player player);

    /**
     * Get the win rate percentage for a player.
     *
     * @param player Player object or player UUID
     * @return win rate percentage
     */
    double getWinRate(Player player);

}
