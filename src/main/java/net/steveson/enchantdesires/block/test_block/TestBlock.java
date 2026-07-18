package net.steveson.enchantdesires.block.test_block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StructureVoidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TestBlock extends Block {
//    public static final MapCodec<TestBlock> CODEC = simpleCodec(TestBlock::new);
//    private static final double SIZE = 5.0;

    protected static final VoxelShape ALL_INSET_4_AABB = Block.box(4.0, 4.0, 4.0, 12.0, 12.0, 12.0);
    protected static final VoxelShape SLAB_BOTTOM_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
    protected static final VoxelShape SLAB_TOP_AABB = Block.box(0.0, 8.0, 0.0, 16.0, 16.0, 16.0);
    protected static final VoxelShape HEAD_FLOOR_AABB = Block.box(4.0, 0.0, 4.0, 12.0, 8.0, 12.0);
    //Honey is large enough to not be affected
    protected static final VoxelShape HONEY_SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 15.0, 15.0);


//    @Override
//    public MapCodec<TestBlock> codec() {
//        return CODEC;
//    }

    public TestBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
//        return super.getShape(state, level, pos, context);
//        return ALL_INSET_4_AABB;
//        return SLAB_BOTTOM_AABB;
//        return SLAB_TOP_AABB;
        return HEAD_FLOOR_AABB;
//        return Shapes.block();
//        return context.equals(CollisionContext.empty()) ? Block.box((double)4.0F, (double)4.0F, (double)4.0F, (double)12.0F, (double)12.0F, (double)12.0F) : super.getShape(state, level, pos, context);
    }

//    @Override
//    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
////        return super.getCollisionShape(state, level, pos, context);
////        return context.equals(CollisionContext.empty()) ? Block.box(4.0, 4.0, 4.0, 12.0, 12.0, 12.0F) : super.getShape(state, level, pos, context);
//        return HEAD_FLOOR_AABB;
////        return HONEY_SHAPE;
////        return context.equals(CollisionContext.empty()) ? Block.box(4, 4, 4, 12, 12, 12) : super.getShape(state, level, pos, context);
//    }

//    @Override
//    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
//        return super.getVisualShape(state, level, pos, context);
//        return Shapes.block();
//    }




//Doesn't do anything
//    @Override
//    protected boolean canBeReplaced(BlockState state, Fluid fluid) {
//        return false;
//    }
}
