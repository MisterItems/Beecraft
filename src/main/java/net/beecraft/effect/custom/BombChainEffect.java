package net.beecraft.effect.custom;

import net.beecraft.block.BreakSource;
import net.beecraft.block.TokenType;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.particle.type.BoomParticleOptions;
import net.beecraft.util.PatternUtils;
import net.beecraft.util.PollenModification;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BombChainEffect extends MobEffect {
    public BombChainEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static final PollenModification[] I_II = PatternUtils.readModificationPattern(new BlockPos(1, 0, 1),
            "2|3|2",
            "3|3|3",
            "2|3|2"
    );
    public static final PollenModification[] III_V = PatternUtils.readModificationPattern(new BlockPos(2, 0, 2),
            " | |2| | ",
            " |3|4|3| ",
            "2|4|4|4|2",
            " |3|4|3| ",
            " | |2| | "
    );
    public static final PollenModification[] VI_VII = PatternUtils.readModificationPattern(new BlockPos(2, 0, 2),
            " |3|4|3| ",
            "3|4|4|4|3",
            "4|4|4|4|4",
            "3|4|4|4|3",
            " |3|4|3| "
    );
    public static final PollenModification[] VIII_IX = PatternUtils.readModificationPattern(new BlockPos(2, 0, 2),
            "5|5|5|5|5",
            "5|5|5|5|5",
            "5|5|5|5|5",
            "5|5|5|5|5",
            "5|5|5|5|5"
    );
    public static final PollenModification[] X = PatternUtils.readModificationPattern(new BlockPos(3, 0, 3),
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5",
            "5|5|5|5|5|5|5"
    );

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity livingEntity, int amplifier) {
        if (!livingEntity.level().isClientSide() && livingEntity instanceof ServerPlayer player) {
            PollenModification[] positions = switch (amplifier) {
                case 0, 1 -> I_II;
                case 2, 3, 4 -> III_V;
                case 5, 6 -> VI_VII;
                case 7, 8 -> VIII_IX;
                default -> X;
            };

            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.4F, 0.5F, serverLevel.random.nextLong());
            player.connection.send(soundPacket);

            BlockPos pos = TokenType.findFirstPollenBelow(serverLevel, livingEntity.blockPosition(), 8);
            if (pos == null) pos = livingEntity.blockPosition();
            BlockPos.MutableBlockPos cursor = pos.mutable();
            serverLevel.sendParticles(new BoomParticleOptions(1.0F + amplifier * 0.2F),
                    pos.getX() + 0.5, pos.getY() + 1.25, pos.getZ() + 0.5,
                    1, 0, 0, 0, 1);
            for (PollenModification destroyPos : positions) {
                BlockPos offset = destroyPos.pos();
                int layers = destroyPos.layers();
                cursor.setWithOffset(pos, offset);
                for (int i = 0; i < layers; i++) CollectorItem.breakPollen(serverLevel, player, cursor, BreakSource.BOMB);
//                TokenType.spawnBombParticle(serverLevel, cursor.above());
            }
        }
        livingEntity.removeEffect(ModMobEffects.BOMB_CHAIN);
        return super.applyEffectTick(serverLevel, livingEntity, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int durationLeft, int amplifier) {
        return durationLeft == 1 || amplifier >= 9;
    }
}
