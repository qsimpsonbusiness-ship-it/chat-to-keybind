package com.example.addon;

import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;

public class ChatTriggerModule extends Module {
    public ChatTriggerModule() {
        super(Categories.Misc, "chat-trigger", "Presses a key when a certain chat message appears.");
    }

    @EventHandler
    private void onChat(ReceiveMessageEvent event) {
        String msg = event.getMessage().getString();

        // Change "FarmReady" to whatever text you want to trigger on
        if (msg.contains("FarmReady")) {
            // Example: press the "use item" key (right click)
            KeyBinding.onKeyPressed(MinecraftClient.getInstance().options.useKey.getDefaultKey().getCode());

            // Or attack key
            // KeyBinding.onKeyPressed(MinecraftClient.getInstance().options.attackKey.getDefaultKey().getCode());
        }
    }
}
