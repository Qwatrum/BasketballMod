package de.qwatrum.basketball.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NetBlock extends Block {

    private static final VoxelShape SHAPE1 = Block.box(0, 0, 0, 16, 16, 1);
    private static final VoxelShape SHAPE2 = Block.box(0, 0, 0, 1, 16, 16);
    private static final VoxelShape SHAPE3 = Block.box(0, 0, 15, 16, 16, 16);
    private static final VoxelShape SHAPE4 = Block.box(15, 0, 0, 16, 16, 16);
    private static final VoxelShape SHAPE12 = Shapes.or(SHAPE1, SHAPE2);
    private static final VoxelShape SHAPE34 = Shapes.or(SHAPE3, SHAPE4);
    public static final VoxelShape SHAPE = Shapes.or(SHAPE12, SHAPE34);


    public NetBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext collisionContext) {
        return SHAPE;
    }
}
