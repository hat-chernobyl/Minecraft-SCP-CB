package net.lanna.scp.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SlideDoorold extends DoorBlock {
    private static final int ANIMATION_TICKS = 25; // Time it takes to fully open/close
    private float openProgress = 0.0f; // 0 = fully closed, 1 = fully open

    public static final EnumProperty<DoorHingeSide> HINGE = BlockStateProperties.DOOR_HINGE;
    protected static final VoxelShape EAST = Block.box(0.0D, 0.0D, 7.0D, 16.0D, 16.0D, 9.0D);
    protected static final VoxelShape NORTH = Block.box(7.0D, 0.0D, 0.0D, 9.0D, 16.0D, 16.0D);

    public SlideDoorold(Properties properties, BlockSetType type) {
        super(properties, type);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(OPEN, false)
                .setValue(HINGE, DoorHingeSide.LEFT)
                .setValue(POWERED, false)
                .setValue(HALF, DoubleBlockHalf.LOWER));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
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

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (openProgress >= 1.0f) {
            return Shapes.empty(); // No collision when fully open
        }

        float progress = openProgress;
        double slideDistance = progress * 8.0D; // Matches shape movement

        // For all directions, return the collision for both halves
        VoxelShape leftHalf;
        VoxelShape rightHalf;

        switch (state.getValue(FACING)) {
            case NORTH:
                leftHalf = Block.box(0.0D - slideDistance, 0.0D, 7.0D, 8.0D - slideDistance, 16.0D, 9.0D); // Left half
                rightHalf = Block.box(8.0D + slideDistance, 0.0D, 7.0D, 16.0D + slideDistance, 16.0D, 9.0D); // Right half
                return Shapes.or(leftHalf, rightHalf); // Combine both halves
            case SOUTH:
                leftHalf = Block.box(0.0D - slideDistance, 0.0D, 7.0D, 8.0D - slideDistance, 16.0D, 9.0D); // Left half
                rightHalf = Block.box(8.0D + slideDistance, 0.0D, 7.0D, 16.0D + slideDistance, 16.0D, 9.0D); // Right half
                return Shapes.or(leftHalf, rightHalf); // Combine both halves
            case EAST:
                leftHalf = Block.box(7.0D, 0.0D, 0.0D - slideDistance, 9.0D, 16.0D, 8.0D - slideDistance); // Left half
                rightHalf = Block.box(7.0D, 0.0D, 8.0D + slideDistance, 9.0D, 16.0D, 16.0D + slideDistance); // Right half
                return Shapes.or(leftHalf, rightHalf); // Combine both halves
            case WEST:
            default:
                leftHalf = Block.box(7.0D, 0.0D, 0.0D - slideDistance, 9.0D, 16.0D, 8.0D - slideDistance); // Left half
                rightHalf = Block.box(7.0D, 0.0D, 8.0D + slideDistance, 9.0D, 16.0D, 16.0D + slideDistance); // Right half
                return Shapes.or(leftHalf, rightHalf); // Combine both halves
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!world.isClientSide) {
            boolean isOpen = state.getValue(OPEN);
            world.setBlock(pos, state.setValue(OPEN, !isOpen), 2);
            world.scheduleTick(pos, this, 1); // Start animation
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        boolean isOpen = state.getValue(OPEN);

        if (isOpen && openProgress < 1.0f) {
            openProgress += 1.0f / ANIMATION_TICKS; // Move gradually
            world.scheduleTick(pos, this, 1); // Schedule next animation frame
        } else if (!isOpen && openProgress > 0.0f) {
            openProgress -= 1.0f / ANIMATION_TICKS;
            world.scheduleTick(pos, this, 1);
        }
    }
}