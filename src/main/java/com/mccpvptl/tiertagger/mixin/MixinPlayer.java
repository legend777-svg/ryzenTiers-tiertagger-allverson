package com.mccpvptl.tiertagger.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mccpvptl.tiertagger.TagBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Adds the tier tag to a player's display name (this is what the nametag shows). */
@Mixin(Player.class)
public class MixinPlayer {
    @ModifyReturnValue(method = "getDisplayName", at = @At("RETURN"))
    public Component mccpvptl$addTier(Component original) {
        Player self = (Player) (Object) this;
        return TagBuilder.apply(self.getScoreboardName(), original);
    }
}
