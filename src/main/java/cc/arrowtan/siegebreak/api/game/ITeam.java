package cc.arrowtan.siegebreak.api.game;

import org.bukkit.ChatColor;

public enum ITeam {
    ATTACKERS(ChatColor.RED + "Attackers", ChatColor.RED),
    DEFENDERS(ChatColor.BLUE + "Defenders", ChatColor.BLUE),
    SPECTATORS(ChatColor.GRAY + "Spectators", ChatColor.GRAY),
    AWAITING_ASSIGNMENT("", ChatColor.WHITE);

    private final String displayName;
    private final ChatColor color;

    ITeam(String displayName, ChatColor color) {
        this.displayName = displayName;
        this.color = color;
    }

    public String getDisplayName() {
        return displayName;
    }

    public ChatColor getColor() {
        return color;
    }
}