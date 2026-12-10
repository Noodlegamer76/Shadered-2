package com.noodlegamer76.shadered.world.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class MaxwellEntity extends BlockEntity {

    public MaxwellEntity(BlockPos pPos, BlockState pBlockState) {
        super(InitBlockEntities.MAXWELL.get(), pPos, pBlockState);
    }

    @Override
    public AABB getRenderBoundingBox() {
        return super.getRenderBoundingBox().inflate(1);
    }
}
