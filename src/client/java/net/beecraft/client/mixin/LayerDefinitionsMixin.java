package net.beecraft.client.mixin;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.layer.ParaphernaliaModelSet;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@Mixin(LayerDefinitions.class)
public abstract class LayerDefinitionsMixin {
    @Unique
    private static final CubeDeformation BELT_DEFORMATION = new CubeDeformation(1.1F);
    @Unique
    private static final CubeDeformation GLOVES_DEFORMATION = new CubeDeformation(0.5F);

    @Inject(method = "createRoots", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ArmorModelSet;putFrom(Lnet/minecraft/client/renderer/entity/ArmorModelSet;Lcom/google/common/collect/ImmutableMap$Builder;)V", ordinal = 0), slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/client/model/geom/ModelLayers;PLAYER_ARMOR:Lnet/minecraft/client/renderer/entity/ArmorModelSet;", ordinal = 0, opcode = Opcodes.GETSTATIC)))
    private static void createBeecraft(CallbackInfoReturnable<Map<ModelLayerLocation, LayerDefinition>> cir, @Local(ordinal = 0) ImmutableMap.Builder<ModelLayerLocation, LayerDefinition> builder) {
        ParaphernaliaModelSet<LayerDefinition> paraphernaliaModelSet = createParaphernaliaMeshSet(BELT_DEFORMATION, GLOVES_DEFORMATION)
                .map(meshDefinition -> LayerDefinition.create(meshDefinition, 64, 32));
        ModModelLayers.PLAYER_PARAPHERNALIA.putFrom(paraphernaliaModelSet, builder);
    }

    @Unique
    private static ParaphernaliaModelSet<MeshDefinition> createParaphernaliaMeshSet(CubeDeformation beltDeformation, CubeDeformation glovesDeformation) {
        return createParaphernaliaMeshSet(HumanoidModel::createBaseArmorMesh, beltDeformation, glovesDeformation).map(meshDefinition -> {
            PartDefinition partDefinition = meshDefinition.getRoot();
            PartDefinition partDefinition2 = partDefinition.getChild("left_arm");
            PartDefinition partDefinition3 = partDefinition.getChild("right_arm");
            partDefinition2.addOrReplaceChild("left_sleeve", CubeListBuilder.create(), PartPose.ZERO);
            partDefinition3.addOrReplaceChild("right_sleeve", CubeListBuilder.create(), PartPose.ZERO);
            PartDefinition partDefinition4 = partDefinition.getChild("left_leg");
            PartDefinition partDefinition5 = partDefinition.getChild("right_leg");
            partDefinition4.addOrReplaceChild("left_pants", CubeListBuilder.create(), PartPose.ZERO);
            partDefinition5.addOrReplaceChild("right_pants", CubeListBuilder.create(), PartPose.ZERO);
            PartDefinition partDefinition6 = partDefinition.getChild("body");
            partDefinition6.addOrReplaceChild("jacket", CubeListBuilder.create(), PartPose.ZERO);
            return meshDefinition;
        });
    }

    @Unique
    private static ParaphernaliaModelSet<MeshDefinition> createParaphernaliaMeshSet(Function<CubeDeformation, MeshDefinition> meshCreator, CubeDeformation beltDeformation, CubeDeformation glovesDeformation) {
        MeshDefinition belt = meshCreator.apply(beltDeformation);
        belt.getRoot().retainExactParts(Set.of("body", "left_leg", "right_leg"));
        MeshDefinition gloves = meshCreator.apply(glovesDeformation);
        gloves.getRoot().retainExactParts(Set.of("left_arm", "right_arm"));
        return new ParaphernaliaModelSet<>(belt, gloves);
    }
}
