package com.mccpvptl.tiertagger;

import java.util.Locale;
import java.util.Map;

/**
 * Maps the gamemode keys your bot uses to the private-use character that
 * displays that gamemode's icon (registered in
 * assets/mccpvptiertagger/font/icons.json).
 */
public final class Gamemodes {

    private Gamemodes() {
    }

    // Edit the right-hand side to change which icon a gamemode uses,
    // or to add a new gamemode (add a matching line to icons.json too).
    private static final Map<String, String> ICONS = Map.ofEntries(
            Map.entry("axe", "\uE000"),
            Map.entry("cart", "\uE001"),
            Map.entry("crystal", "\uE002"),
            Map.entry("diasmp", "\uE004"),
            Map.entry("mace", "\uE005"),
            Map.entry("nethop", "\uE006"),
            Map.entry("pot", "\uE007"),
            Map.entry("smp", "\uE008"),
            Map.entry("spear-mace", "\uE009"),
            Map.entry("sword", "\uE00A"),
            Map.entry("uhc", "\uE00B")
    );

    // Fallback text label, used only if a gamemode has no icon above.
    private static final Map<String, String> LABELS = Map.ofEntries(
            Map.entry("crystal", "Crystal"),
            Map.entry("sword", "Sword"),
            Map.entry("axe", "Axe"),
            Map.entry("mace", "Mace"),
            Map.entry("spear-mace", "Spear Mace"),
            Map.entry("pot", "Pot"),
            Map.entry("nethop", "NethPot"),
            Map.entry("smp", "SMP"),
            Map.entry("diasmp", "DiaSMP"),
            Map.entry("uhc", "UHC"),
            Map.entry("cart", "Cart"),
            Map.entry("diapot", "DiaPot")
    );

    /** Returns the icon character for a gamemode, or null if it has no icon. */
    public static String iconFor(String gamemode) {
        if (gamemode == null) return null;
        return ICONS.get(gamemode.toLowerCase(Locale.ROOT));
    }

    public static String labelFor(String gamemode) {
        if (gamemode == null || gamemode.isBlank()) return "";
        String key = gamemode.toLowerCase(Locale.ROOT);
        String label = LABELS.get(key);
        if (label != null) return label;
        return Character.toUpperCase(key.charAt(0)) + key.substring(1);
    }
}
