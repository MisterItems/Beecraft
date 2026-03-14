package net.beecraft.client.config;

import net.beecraft.client.config.value.ConfigBoolean;
import net.beecraft.client.config.value.ConfigFloat;
import net.beecraft.client.config.value.ConfigHex;

public class BeecraftConfig extends AbstractConfig {
    public ConfigFloat beeScale = floatValue("bee_scale", 1.0F);
    public ConfigBoolean otherTokenNames = booleanValue("other_token_names", true);
    public ConfigBoolean translucentTokenNames = booleanValue("translucent_token_names", true);
    public ConfigHex tokenRingColor = hexValue("token_ring_color", 0x00000000);
    public ConfigBoolean invisibleHoneyBackdrop = booleanValue("invisible_honey_backdrop", false);
}
