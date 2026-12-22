package net.lanna.scp.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Light extends FaceAttachedHorizontalDirectionalBlock {

    protected static final VoxelShape NORTH_AABB = Block.box(4.0, 4.0, 14.0, 12.0, 12.0, 16.0);;
    protected static final VoxelShape SOUTH_AABB = Block.box(4.0, 4.0, 0.0, 12.0, 12.0, 2.0);;
    protected static final VoxelShape WEST_AABB = Block.box(14.0, 4.0, 4.0, 16.0, 12.0, 12.0);;
    protected static final VoxelShape EAST_AABB = Block.box(0.0, 4.0, 4.0, 2.0, 12.0, 12.0);;
    protected static final VoxelShape UP_AABB_Z = Block.box(4.0, 0.0, 4.0, 12.0, 2.0, 12.0);;
    protected static final VoxelShape UP_AABB_X = Block.box(4.0, 0.0, 4.0, 12.0, 2.0, 12.0);;
    protected static final VoxelShape DOWN_AABB_Z = Block.box(4.0, 14.0, 4.0, 12.0, 16.0, 12.0);;
    protected static final VoxelShape DOWN_AABB_X = Block.box(4.0, 14.0, 4.0, 12.0, 16.0, 12.0);;

    public Light(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        switch ((AttachFace)pState.getValue(FACE)) {
            case FLOOR:
                switch (((Direction)pState.getValue(FACING)).getAxis()) {
                    case X:
                        return UP_AABB_X;
                    case Z:
                    default:
                        return UP_AABB_Z;
                }
            case WALL:
                switch ((Direction)pState.getValue(FACING)) {
                    case EAST:
                        return EAST_AABB;
                    case WEST:
                        return WEST_AABB;
                    case SOUTH:
                        return SOUTH_AABB;
                    case NORTH:
                    default:
                        return NORTH_AABB;
                }
            case CEILING:
            default:
                switch (((Direction)pState.getValue(FACING)).getAxis()) {
                    case X:
                        return DOWN_AABB_X;
                    case Z:
                    default:
                        return DOWN_AABB_Z;
                }
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{FACE, FACING});
    }

}
