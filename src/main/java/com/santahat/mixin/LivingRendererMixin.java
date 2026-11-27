
package com.santahat.mixin;

import com.santahat.SantaHat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingRendererMixin {

    @Inject(
        method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
            ordinal = 0
        )
    )
    private void santahat$submit(
        LivingEntityRenderState state,
        PoseStack pose,
        SubmitNodeCollector collector,
        CameraRenderState camera,
        CallbackInfo ci
    ) {
        if (!SantaHat.enabled
            || !(state instanceof AvatarRenderState)
            || state.isInvisible) return;

        LivingEntityRenderer<?, ?, ?> renderer =
            (LivingEntityRenderer<?, ?, ?>)(Object)this;

        if (!(renderer.getModel() instanceof HeadedModel headed)) return;

        pose.pushPose();

        headed.getHead().translateAndRotate(pose);

        ModelPart hat = com.santahat.HatGeometry.create(
            state.ageInTicks,
            state.walkAnimationSpeed
        );

        collector.submitModelPart(
            hat,
            pose,
            RenderTypes.entityCutout(
                Identifier.fromNamespaceAndPath(
                    "santahat", "textures/hat.png"
                )
            ),
            state.lightCoords,
            OverlayTexture.NO_OVERLAY,
            null,
            -1,
            0
        );

        pose.popPose();
    }
}
