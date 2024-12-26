package net.misteritems.beecraft.client.renderer.sprout;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.misteritems.beecraft.entity.SproutRarity;

public class SproutRenderState extends EntityRenderState {
    public int health;
    public int maxHealth;
    public int timer;
    public float rotation;
    public SproutRarity rarity;
}