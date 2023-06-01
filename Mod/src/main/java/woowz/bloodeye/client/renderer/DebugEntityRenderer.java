
package woowz.bloodeye.client.renderer;

import woowz.bloodeye.procedures.AlwaysTrueProcedure;
import woowz.bloodeye.entity.DebugEntityEntity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

public class DebugEntityRenderer extends HumanoidMobRenderer<DebugEntityEntity, HumanoidModel<DebugEntityEntity>> {
	public DebugEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR))));
	}

	@Override
	public ResourceLocation getTextureLocation(DebugEntityEntity entity) {
		return new ResourceLocation("blood_eye:textures/entities/null.png");
	}

	@Override
	protected boolean isBodyVisible(DebugEntityEntity _ent) {
		Entity entity = _ent;
		Level world = entity.level;
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		return !AlwaysTrueProcedure.execute();
	}
}
