package net.beecraft.client.renderer.sprout;

import net.beecraft.entity.SproutRarity;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

public class SproutRenderState extends EntityRenderState {
    public int health;
    public int maxHealth;
    public int timer;
    public float rotation;
    public SproutRarity rarity;
}