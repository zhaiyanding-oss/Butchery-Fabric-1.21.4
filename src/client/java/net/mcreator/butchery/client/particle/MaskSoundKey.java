package net.mcreator.butchery.client.particle;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.mcreator.butchery.network.MaskSoundRequest;
import net.minecraft.client.KeyMapping;
import net.minecraft.world.entity.EquipmentSlot;
import org.lwjgl.glfw.GLFW;

final class MaskSoundKey {
    private MaskSoundKey() {}

    static void initialize() {
        var binding = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.butchery.mask_sound", GLFW.GLFW_KEY_C, "key.categories.misc"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (binding.consumeClick()) {
                if (client.player != null && client.screen == null
                        && MaskSoundRequest.soundFor(client.player.getItemBySlot(EquipmentSlot.HEAD)) != null) {
                    ClientPlayNetworking.send(MaskSoundRequest.INSTANCE);
                }
            }
        });
    }
}
