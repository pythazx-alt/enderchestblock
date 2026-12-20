package com.enderblock;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;

public class EnderBlockClient implements ClientModInitializer {
    /** true = the ender chest cannot be opened */
    public static boolean locked = true;

    public static boolean isEnderChest(Screen screen) {
        if (!(screen instanceof GenericContainerScreen)) return false;
        Text title = screen.getTitle();
        if (title.getContent() instanceof TranslatableTextContent t
                && t.getKey().equals("container.enderchest")) return true;
        return title.getString().toLowerCase().contains("ender chest");
    }

    private static Text label() {
        return Text.literal(locked ? "Ender Chest: LOCKED" : "Ender Chest: UNLOCKED");
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof InventoryScreen)) return;
            int x = width / 2 - 60;
            int y = Math.max(2, (height - 166) / 2 - 24);
            ButtonWidget button = ButtonWidget.builder(label(), b -> {
                locked = !locked;
                b.setMessage(label());
            }).dimensions(x, y, 120, 20).build();
            Screens.getButtons(screen).add(button);
        });
    }
}
