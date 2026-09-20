package net.beecraft.client.mixin;

import com.mojang.authlib.GameProfile;
import net.beecraft.client.mixingainsboro.ModClientLevelData;
import net.beecraft.item.ModItems;
import net.beecraft.particle.ModParticles;
import net.beecraft.weather.Weather;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin extends AbstractClientPlayer {
    public LocalPlayerMixin(ClientLevel clientLevel, GameProfile gameProfile) {
        super(clientLevel, gameProfile);
    }

    @Inject(method = "tick", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V"))
    private void weatherParticles(CallbackInfo ci) {
        Weather weather = ((ModClientLevelData) level().getLevelData()).beecraft$currentWeather();
        if (weather != null) {
            switch (weather) {
                case BLOSSOMING -> {
                    Vec3 position = position();
                    double x = random.nextDouble() * 2.0 - 1.0;
                    double y = random.nextDouble();
                    double z = random.nextDouble() * 2.0 - 1.0;
                    double len = 5.0;
                    level().addParticle(ParticleTypes.CHERRY_LEAVES, position.x + x * len, position.y + getBbHeight() * 0.5 + y * len, position.z + z * len, 0, 0, 0);
                }
                case POLLEN_CLOUD -> {
                    ItemParticleOption particleOptions = new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(ModItems.POLLEN));
                    Vec3 position = position();
                    for (int i = 0; i < 5; i++) {
                        double x = random.nextDouble() * 2.0 - 1.0;
                        double y = random.nextDouble();
                        double z = random.nextDouble() * 2.0 - 1.0;
                        double len = 5.0;
                        level().addParticle(particleOptions, position.x + x * len, position.y + getBbHeight() * 0.5 + y * len, position.z + z * len, 0.25, 0, 0.25);
                    }
                }
                case SLIME_SMOG -> {
                    BlockParticleOption particleOptions = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SLIME_BLOCK.defaultBlockState());
                    Vec3 position = position();
                    for (int i = 0; i < 2; i++) {
                        double x = random.nextDouble() * 2.0 - 1.0;
                        double y = random.nextDouble();
                        double z = random.nextDouble() * 2.0 - 1.0;
                        double len = 5.0;
                        level().addParticle(particleOptions, position.x + x * len, position.y + getBbHeight() * 0.5 + y * len, position.z + z * len, 0.25, 0, 0.25);
                    }
                }
                case TORNADO_TWISTER -> {
                    Vec3 position = position();
                    if (tickCount % 100 == 0)
                        level().playSound(this, position.x, position.y, position.z, SoundEvents.ELYTRA_FLYING, SoundSource.AMBIENT, 1.0F, 1.0F);
                    for (int i = 0; i < 2; i++) {
                        double a = random.nextDouble() * Math.PI * 2.0;
                        double x = Math.cos(a);
                        double y = (random.nextDouble() - 0.5) * 2.0;
                        double z = Math.sin(a);
                        double x90 = -z;
                        double z90 = x;
                        double len = 2.5 + random.nextDouble();
                        level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, position.x + x * len, position.y + getBbHeight() * 0.5 + y * 2.5, position.z + z * len, x90 * 0.25, 0.1, z90 * 0.25);
                    }
                }
                case MONSOON -> {
                    Vec3 position = position();
                    for (int i = 0; i < 10; i++) {
                        double x = random.nextDouble() * 2.0 - 1.0;
                        double y = random.nextDouble();
                        double z = random.nextDouble() * 2.0 - 1.0;
                        double len = 5.0;
                        level().addParticle(ParticleTypes.FALLING_WATER, position.x + x * len, position.y + 3.0 + y * len, position.z + z * len, 0, 0, 0);
                    }
                }
                case HEATWAVE -> {
                    Vec3 position = position();
                    if (tickCount % 20 == 0) {
                        double x = random.nextDouble() * 2.0 - 1.0;
                        double y = random.nextDouble() * 2.0 - 1.0;
                        double z = random.nextDouble() * 2.0 - 1.0;
                        double len = 5.0;
                        level().addParticle(ParticleTypes.FLAME, position.x + x * len, position.y + getBbHeight() * 0.5 + y * 2.0, position.z + z * len, 0, 0, 0);
                    }
                }
                case CHARGED_CURRENTS -> {
                    Vec3 position = position();
                    double x = random.nextDouble() * 2.0 - 1.0;
                    double y = random.nextDouble() * 2.0 - 1.0;
                    double z = random.nextDouble() * 2.0 - 1.0;
                    double len = 10.0;
                    level().addParticle(ModParticles.PLASMA, position.x + x * len, position.y + getBbHeight() * 0.5 + y * 2.0, position.z + z * len, 0, 0, 0);
                }
                case RAIN -> {
                }
                case BREEZE -> {
                    Vec3 position = position();
                    double x = random.nextDouble() * 2.0 - 1.0;
                    double y = random.nextDouble();
                    double z = random.nextDouble() * 2.0 - 1.0;
                    double len = 5.0;
                    level().addParticle(ParticleTypes.WHITE_ASH, position.x + x * len, position.y + getBbHeight() * 0.5 + y * 2.0, position.z + z * len, 1, 0, 1);
                }
            }
        }
    }
}
