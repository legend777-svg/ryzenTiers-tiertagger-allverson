package com.mccpvptl.tiertagger;

import net.minecraft.ChatFormatting;

import java.util.Locale;

public final class TierColors {

    private TierColors() {
    }

    /**
     * Picks a color for a tier string such as "HT1", "MT3" or "LT5".
     * MT (mid) tiers use the same color as the HT tier with the same number.
     */
    public static ChatFormatting colorFor(String tier) {
        if (tier == null) return ChatFormatting.GRAY;

        String t = tier.toUpperCase(Locale.ROOT);
        if (t.length() < 3) return ChatFormatting.GRAY;

        char level = t.charAt(0);   // H, M or L
        char number = t.charAt(2);  // 1..6

        if (level == 'L') {
            return switch (number) {
                case '1' -> ChatFormatting.DARK_AQUA;
                case '2' -> ChatFormatting.GREEN;
                case '3' -> ChatFormatting.DARK_GREEN;
                case '4' -> ChatFormatting.BLUE;
                case '5' -> ChatFormatting.DARK_BLUE;
                default -> ChatFormatting.DARK_GRAY;
            };
        }

        if (level == 'H' || level == 'M') {
            return switch (number) {
                case '1' -> ChatFormatting.DARK_RED;
                case '2' -> ChatFormatting.RED;
                case '3' -> ChatFormatting.GOLD;
                case '4' -> ChatFormatting.YELLOW;
                case '5' -> ChatFormatting.LIGHT_PURPLE;
                default -> ChatFormatting.DARK_GRAY;
            };
        }

        return ChatFormatting.GRAY;
    }
}
