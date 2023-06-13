package woowz.bloodeye.client.renderer;

import woowz.bloodeye.entity.MushketEntity;
import woowz.bloodeye.client.model.Modelmushket_ammo_entity;

import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import com.mojang.math.Vector3f;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class MushketRenderer extends EntityRenderer<MushketEntity> {
	private static final ResourceLocation texture = new ResourceLocation("blood_eye:textures/entities/mushket_ammo_entity.png");
	private final Modelmushket_ammo_entity model;

	public MushketRenderer(EntityRendererProvider.Context context) {
		super(context);
		model = new Modelmushket_ammo_entity(context.bakeLayer(Modelmushket_ammo_entity.LAYER_LOCATION));
	}

	@Override
	public void render(MushketEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
		VertexConsumer vb = bufferIn.getBuffer(RenderType.entityCutout(this.getTextureLocation(entityIn)));
		poseStack.pushPose();
		poseStack.mulPose(Vector3f.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
		poseStack.mulPose(Vector3f.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
		model.renderToBuffer(poseStack, vb, packedLightIn, OverlayTexture.NO_OVERLAY, 1, 1, 1, 0.0625f);
		poseStack.popPose();
		super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
	}

	@Override
	public ResourceLocation getTextureLocation(MushketEntity entity) {
		return texture;
	}
}
