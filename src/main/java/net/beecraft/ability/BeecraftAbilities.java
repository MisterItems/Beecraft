package net.beecraft.ability;

import net.beecraft.Beecraft;
import net.beecraft.ability.charm.BiofilmAbility;
import net.beecraft.ability.charm.JiygasAbility;
import net.beecraft.ability.charm.SteelcasementAbility;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityReference;
import org.joml.Vector2i;

public class BeecraftAbilities {
    public static final ResourceKey<Registry<BeecraftAbilityType<?>>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(Beecraft.id("beecraft_abilities"));
    public static final MappedRegistry<BeecraftAbilityType<?>> REGISTRY = FabricRegistryBuilder
            .createSimple(REGISTRY_KEY)
            .attribute(RegistryAttribute.OPTIONAL)
            .buildAndRegister();

    public static final BeecraftAbilityType<?> STEELCASEMENT_CORE = register("steelcasement_core",
            new BeecraftAbilityType<>(
                    SteelcasementAbility.CODEC,
                    player -> new SteelcasementAbility(
                            EntityReference.of(player),
                            player.blockPosition(),
                            400
                    )
            )
    );

    public static final BeecraftAbilityType<?> JIYGAS_INTELLECTUAL = register("jiygas_intellectual",
            new BeecraftAbilityType<>(
                    JiygasAbility.CODEC,
                    player -> new JiygasAbility(
                            EntityReference.of(player),
                            new Vector2i(player.getRandom().nextInt(), player.getRandom().nextInt()),
                            player.blockPosition(),
                            400
                    )
            )
    );

    public static final BeecraftAbilityType<?> BIOFILM_NUCLEOTIDE = register("biofilm_nucleotide",
            new BeecraftAbilityType<>(
                    BiofilmAbility.CODEC,
                    player -> new BiofilmAbility(
                            EntityReference.of(player),
                            player.blockPosition(),
                            30
                    )
            )
    );

    private static BeecraftAbilityType<?> register(String name, BeecraftAbilityType<?> recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }
}
