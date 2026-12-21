package com.mccpvptl.tiertagger;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;

/**
 * Builds the "[icon TIER] Name" text used on nametags and the tab list.
 * The icon is one character drawn in its own font (see
 * assets/mccpvptiertagger/font/icons.json); everything else uses the
 * normal font.
 */
public final class TagBuilder {

    private static final FontDescription ICON_FONT =
            new FontDescription.Resource(Identifier.fromNamespaceAndPath("mccpvptiertagger", "icons"));

    private TagBuilder() {
    }

    /** Returns the original name unchanged if the player has no tier. */
    public static Component apply(String username, Component original) {
        if (original == null) return null;

        TierEntry entry = TierManager.INSTANCE.getEntry(username);
        if (entry == null) return original;

        String tier = entry.tier().toUpperCase();
        String icon = Gamemodes.iconFor(entry.gamemode());

        MutableComponent tag = Component.empty();
        tag.append(Component.literal("[").withStyle(ChatFormatting.DARK_GRAY));

        if (icon != null) {
            tag.append(Component.literal(icon).withStyle(Style.EMPTY.withFont(ICON_FONT)));
            tag.append(Component.literal(" "));
        } else {
            String gamemode = Gamemodes.labelFor(entry.gamemode());
            if (!gamemode.isEmpty()) {
                tag.append(Component.literal(gamemode + " ").withStyle(ChatFormatting.GRAY));
            }
        }

        tag.append(Component.literal(tier).withStyle(TierColors.colorFor(tier)));
        tag.append(Component.literal("] ").withStyle(ChatFormatting.DARK_GRAY));

        return tag.append(original);
    }
}
