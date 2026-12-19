package com.redfu.fornalhas.client;

import com.redfu.fornalhas.FornalhaMenu;
import com.redfu.fornalhas.FornalhasMod;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

import java.lang.reflect.Method;

public class FornalhasClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerScreen();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private void registerScreen() {
        try {
            Class<?> constructorClass = null;
            for (Class<?> inner : MenuScreens.class.getDeclaredClasses()) {
                if (inner.getSimpleName().equals("ScreenConstructor")) constructorClass = inner;
            }
            Object constructor = java.lang.reflect.Proxy.newProxyInstance(
                    getClass().getClassLoader(), new Class<?>[]{constructorClass},
                    (proxy, method, args) -> new FornalhaScreen(
                            (FornalhaMenu) args[0],
                            (net.minecraft.world.entity.player.Inventory) args[1],
                            (net.minecraft.network.chat.Component) args[2]));
            Method register = MenuScreens.class.getDeclaredMethod("register",
                    net.minecraft.world.inventory.MenuType.class, constructorClass);
            register.setAccessible(true);
            register.invoke(null, FornalhasMod.FURNACE_MENU, constructor);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao registrar tela do Fornalhas", e);
        }
    }
}
