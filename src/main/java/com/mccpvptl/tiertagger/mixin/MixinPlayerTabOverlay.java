package com.mccpvptl.tiertagger.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mccpvptl.tiertagger.TagBuilder;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Adds the tier tag to names in the player (tab) list. */
@Mixin(PlayerTabOverlay.class)
public class MixinPlayerTabOverlay {
    @ModifyReturnValue(method = "getNameForDisplay", at = @At("RETURN"))
    public Component mccpvptl$addTier(Component original, PlayerInfo entry) {
        return TagBuilder.apply(entry.getProfile().name(), original);
    }
}
