package com.example.baritoneui;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class BaritoneUI implements ClientModInitializer {
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        // 注册按键绑定 (默认按 P 键打开 GUI)
        openGuiKey = new KeyBinding(
                "key.baritoneui.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                "category.baritoneui.main"
        );

        // 注册按键事件
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new BaritoneScreen(Text.literal("Baritone UI")));
            }
        });

        System.out.println("Baritone UI mod 已加载！按 P 键打开 GUI。");
    }
}
