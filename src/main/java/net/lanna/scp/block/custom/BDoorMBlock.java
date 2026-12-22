package net.lanna.scp.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BDoorMBlock extends HorizontalDirectionalBlock {


    protected static final VoxelShape EAST = Block.box(0.0D, 0.0D, 5.0D, 16.0D, 16.0D, 11.0D);
    protected static final VoxelShape NORTH = Block.box(5.0D, 0.0D, 0.0D, 11.0D, 16.0D, 16.0D);

    public BDoorMBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter reader, BlockPos pos, CollisionContext context) {
        switch (state.getValue(FACING)) {

            case NORTH:
                return EAST;

            case SOUTH:
                return EAST;

            case EAST:
                return NORTH;

            default:
            case WEST:
                return NORTH;
        }
    }
}