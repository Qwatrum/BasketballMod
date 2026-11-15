package de.qwatrum.basketball.client.keymapping;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class ModKeyMappings {

    public static final KeyMapping BASKETBALL_KEYMAPPING = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.basketball.shot_key",
                    InputConstants.KEY_B,
                    KeyMapping.Category.MISC)
    );


    public static void registerModKeyMappings() {
        //
    }
}
