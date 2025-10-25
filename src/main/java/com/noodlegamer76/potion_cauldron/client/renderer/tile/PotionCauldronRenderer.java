package com.noodlegamer76.potion_cauldron.client.renderer.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.noodlegamer76.potion_cauldron.tile.PotionCauldronEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.block.LayeredCauldronBlock;

public class PotionCauldronRenderer implements BlockEntityRenderer<PotionCauldronEntity> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.withDefaultNamespace("block/water_still");

    public PotionCauldronRenderer(BlockEntityRendererProvider.Context ctx) {
    }

    @Override
    public void render(PotionCauldronEntity entity, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer,
                       int packedLight, int packedOverlay) {

        int level = entity.getBlockState().getValue(LayeredCauldronBlock.LEVEL);
        if (level <= 0) return;

        float[] levelHeights = {0f, 9f / 16f, 12f / 16f, 15f / 16f};
        float height = levelHeights[level];

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                .apply(TEXTURE);

        float u0 = sprite.getU0();
        float v0 = sprite.getV0();
        float u1 = sprite.getU1();
        float v1 = sprite.getV1();

        VertexConsumer vc = buffer.getBuffer(RenderType.translucent());

        poseStack.pushPose();
        poseStack.translate(0, height, 0);

        int color = 0xFFFFFFFF;
        if (entity.getPotion() != null) {
            color = PotionUtils.getColor(entity.getPotion());
            color = (0xFF << 24) | color;
        }

        putQuad(vc, poseStack,
                0.0625f, 0.9375f, 0.0625f, 0.9375f,
                0.0f, u0, v0, u1, v1, color, packedLight, packedOverlay);

        putQuadFlipped(vc, poseStack,
                0.0625f, 0.9375f, 0.0625f, 0.9375f,
                0.0f, u0, v0, u1, v1, color, packedLight, packedOverlay);


        poseStack.popPose();
    }

    private static void putQuad(VertexConsumer vc, PoseStack stack,
                                float x0, float x1, float z0, float z1,
                                float y, float u0, float v0, float u1, float v1,
                                int color,
                                int light, int overlay) {

        var pose = stack.last().pose();
        var normal = stack.last().normal();

        vc.vertex(pose, x0, y, z0).color(color).uv(u0, v0).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, 1, 0).endVertex();
        vc.vertex(pose, x1, y, z0).color(color).uv(u1, v0).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, 1, 0).endVertex();
        vc.vertex(pose, x1, y, z1).color(color).uv(u1, v1).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, 1, 0).endVertex();
        vc.vertex(pose, x0, y, z1).color(color).uv(u0, v1).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, 1, 0).endVertex();
    }

    private static void putQuadFlipped(VertexConsumer vc, PoseStack stack,
                                       float x0, float x1, float z0, float z1,
                                       float y, float u0, float v0, float u1, float v1,
                                       int color,
                                       int light, int overlay) {

        var pose = stack.last().pose();
        var normal = stack.last().normal();

        vc.vertex(pose, x0, y, z0).color(color).uv(u0, v0).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, -1, 0).endVertex();
        vc.vertex(pose, x0, y, z1).color(color).uv(u0, v1).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, -1, 0).endVertex();
        vc.vertex(pose, x1, y, z1).color(color).uv(u1, v1).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, -1, 0).endVertex();
        vc.vertex(pose, x1, y, z0).color(color).uv(u1, v0).overlayCoords(overlay)
                .uv2(light).normal(normal, 0, -1, 0).endVertex();
    }

}
