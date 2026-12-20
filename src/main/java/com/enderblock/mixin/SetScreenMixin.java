package com.enderblock.mixin;

import com.enderblock.EnderBlockClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class SetScreenMixin {
    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void enderblock$blockOpen(Screen screen, CallbackInfo ci) {
        if (EnderBlockClient.locked && EnderBlockClient.isEnderChest(screen)) {
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if (player != null) {
                player.sendMessage(Text.literal("Ender chest is locked"), true);
                player.closeHandledScreen();
            }
            ci.cancel();
        }
    }
}
