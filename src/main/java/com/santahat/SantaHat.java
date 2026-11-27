package com.santahat;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;
public final class SantaHat implements ClientModInitializer {
 public static boolean enabled = true;
 public void onInitializeClient() {
  var category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("santahat", "controls"));
  var key = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.santahat.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, category));
  ClientTickEvents.END_CLIENT_TICK.register(client -> { while (key.consumeClick()) enabled = !enabled; });
 }
}
