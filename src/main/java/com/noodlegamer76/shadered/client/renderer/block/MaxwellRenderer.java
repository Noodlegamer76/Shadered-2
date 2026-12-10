package com.noodlegamer76.shadered.client.renderer.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.noodlegamer76.shadered.world.tile.MaxwellEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class MaxwellRenderer implements BlockEntityRenderer<MaxwellEntity> {
    public MaxwellRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(MaxwellEntity pBlockEntity, float pPartialTick, PoseStack poseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {

    }
}
