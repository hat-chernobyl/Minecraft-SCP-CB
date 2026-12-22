package net.lanna.scp.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.client.event.sound.SoundEvent;
import net.minecraftforge.common.ToolAction;
import org.jetbrains.annotations.Nullable;

public class SCPButton extends ButtonBlock {
    public static final BooleanProperty POWERED;
    protected static final VoxelShape CEILING_AABB_X;
    protected static final VoxelShape CEILING_AABB_Z;
    protected static final VoxelShape FLOOR_AABB_X;
    protected static final VoxelShape FLOOR_AABB_Z;
    protected static final VoxelShape NORTH_AABB;
    protected static final VoxelShape SOUTH_AABB;
    protected static final VoxelShape WEST_AABB;
    protected static final VoxelShape EAST_AABB;
    protected static final VoxelShape PRESSED_CEILING_AABB_X;
    protected static final VoxelShape PRESSED_CEILING_AABB_Z;
    protected static final VoxelShape PRESSED_FLOOR_AABB_X;
    protected static final VoxelShape PRESSED_FLOOR_AABB_Z;
    protected static final VoxelShape PRESSED_NORTH_AABB;
    protected static final VoxelShape PRESSED_SOUTH_AABB;
    protected static final VoxelShape PRESSED_WEST_AABB;
    protected static final VoxelShape PRESSED_EAST_AABB;

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ToolAction toolAction, boolean simulate) {
        return super.getToolModifiedState(state, context, toolAction, simulate);
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        Direction $$4 = (Direction)pState.getValue(FACING);
        boolean $$5 = (Boolean)pState.getValue(POWERED);
        switch ((AttachFace)pState.getValue(FACE)) {
            case FLOOR:
                if ($$4.getAxis() == Direction.Axis.X) {
                    return $$5 ? PRESSED_FLOOR_AABB_X : FLOOR_AABB_X;
                }

                return $$5 ? PRESSED_FLOOR_AABB_Z : FLOOR_AABB_Z;
            case WALL:
                VoxelShape var10000;
                switch ($$4) {
                    case EAST:
                        var10000 = $$5 ? PRESSED_EAST_AABB : EAST_AABB;
                        break;
                    case WEST:
                        var10000 = $$5 ? PRESSED_WEST_AABB : WEST_AABB;
                        break;
                    case SOUTH:
                        var10000 = $$5 ? PRESSED_SOUTH_AABB : SOUTH_AABB;
                        break;
                    case NORTH:
                    case UP:
                    case DOWN:
                        var10000 = $$5 ? PRESSED_NORTH_AABB : NORTH_AABB;
                        break;
                    default:
                        throw new IncompatibleClassChangeError();
                }

                return var10000;
            case CEILING:
            default:
                if ($$4.getAxis() == Direction.Axis.X) {
                    return $$5 ? PRESSED_CEILING_AABB_X : CEILING_AABB_X;
                } else {
                    return $$5 ? PRESSED_CEILING_AABB_Z : CEILING_AABB_Z;
                }
        }

    }

    public SCPButton(Properties pProperties, BlockSetType pType, int pTicksToStayPressed, boolean pArrowsCanPress) {
        super(pProperties, pType, pTicksToStayPressed, pArrowsCanPress);
    }
    
    static {
        POWERED = BlockStateProperties.POWERED;
        CEILING_AABB_X = Block.box(0.0, 2.0, 0.0, 16.0, 16.0, 16.0);
        CEILING_AABB_Z = Block.box(0.0, 2.0, 0.0, 16.0, 16.0, 16.0);
        FLOOR_AABB_X = Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);
        FLOOR_AABB_Z = Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);
        NORTH_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
        SOUTH_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
        WEST_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
        EAST_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
        PRESSED_CEILING_AABB_X = Block.box(4.0, 14.0, 5.0, 12.0, 16.0, 11.0);
        PRESSED_CEILING_AABB_Z = Block.box(5.0, 14.0, 4.0, 11.0, 16.0, 12.0);
        PRESSED_FLOOR_AABB_X = Block.box(4.0, 0.0, 5.0, 12.0, 2.0, 11.0);
        PRESSED_FLOOR_AABB_Z = Block.box(5.0, 0.0, 4.0, 11.0, 2.0, 12.0);
        PRESSED_NORTH_AABB = Block.box(5.0, 4.0, 14.0, 11.0, 12.0, 16.0);
        PRESSED_SOUTH_AABB = Block.box(5.0, 4.0, 0.0, 11.0, 12.0, 2.0);
        PRESSED_WEST_AABB = Block.box(14.0, 4.0, 5.0, 16.0, 12.0, 11.0);
        PRESSED_EAST_AABB = Block.box(0.0, 4.0, 5.0, 2.0, 12.0, 11.0);
    }

}