package net.happyspeed.thrivingblocks.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.*;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class SturdyMultifaceVineBlock extends Block {
    private static final float AABB_OFFSET = 1.0F;
    private static final VoxelShape UP_AABB = Block.box(0.0, 15.0, 0.0, 16.0, 16.0, 16.0);
    private static final VoxelShape DOWN_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    private static final VoxelShape WEST_AABB = Block.box(0.0, 0.0, 0.0, 1.0, 16.0, 16.0);
    private static final VoxelShape EAST_AABB = Block.box(15.0, 0.0, 0.0, 16.0, 16.0, 16.0);
    private static final VoxelShape NORTH_AABB = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 1.0);
    private static final VoxelShape SOUTH_AABB = Block.box(0.0, 0.0, 15.0, 16.0, 16.0, 16.0);
    private static final Map<Direction, BooleanProperty> PROPERTY_BY_DIRECTION;
    private static final Map<Direction, VoxelShape> SHAPE_BY_DIRECTION;
    protected static final Direction[] DIRECTIONS;
    private final ImmutableMap<BlockState, VoxelShape> shapesCache;
    private final boolean canRotate;
    private final boolean canMirrorX;
    private final boolean canMirrorZ;

    public SturdyMultifaceVineBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(getDefaultMultifaceState(this.stateDefinition));
        this.shapesCache = this.getShapeForEachState(SturdyMultifaceVineBlock::calculateMultifaceShape);
        this.canRotate = Plane.HORIZONTAL.stream().allMatch(this::isFaceSupported);
        this.canMirrorX = Plane.HORIZONTAL.stream().filter(Axis.X).filter(this::isFaceSupported).count() % 2L == 0L;
        this.canMirrorZ = Plane.HORIZONTAL.stream().filter(Axis.Z).filter(this::isFaceSupported).count() % 2L == 0L;
    }

    public static Set<Direction> availableFaces(BlockState state) {
        if (!(state.getBlock() instanceof net.minecraft.world.level.block.MultifaceBlock)) {
            return Set.of();
        } else {
            Set<Direction> set = EnumSet.noneOf(Direction.class);
            Direction[] var2 = Direction.values();
            int var3 = var2.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                Direction direction = var2[var4];
                if (hasFace(state, direction)) {
                    set.add(direction);
                }
            }

            return set;
        }
    }

    public static Set<Direction> unpack(byte packedDirections) {
        Set<Direction> set = EnumSet.noneOf(Direction.class);
        Direction[] var2 = Direction.values();
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if ((packedDirections & (byte)(1 << direction.ordinal())) > 0) {
                set.add(direction);
            }
        }

        return set;
    }

    public static byte pack(Collection<Direction> directions) {
        byte b0 = 0;

        Direction direction;
        for(Iterator var2 = directions.iterator(); var2.hasNext(); b0 = (byte)(b0 | 1 << direction.ordinal())) {
            direction = (Direction)var2.next();
        }

        return b0;
    }

    protected boolean isFaceSupported(Direction face) {
        return true;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        Direction[] var2 = DIRECTIONS;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if (this.isFaceSupported(direction)) {
                builder.add(new Property[]{getFaceProperty(direction)});
            }
        }

    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!hasAnyFace(state)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            return hasFace(state, direction) && !canAttachTo(level, direction, neighborPos, neighborState) ? removeFace(state, getFaceProperty(direction)) : state;
        }
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (VoxelShape)this.shapesCache.get(state);
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {

        return true;
    }

    protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        return hasAnyVacantFace(state);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        BlockState blockstate = level.getBlockState(blockpos);
        return (BlockState)Arrays.stream(context.getNearestLookingDirections()).map((p_153865_) -> {
            return this.getStateForPlacement(blockstate, level, blockpos, p_153865_);
        }).filter(Objects::nonNull).findFirst().orElse(null);
    }

    public boolean isValidStateForPlacement(BlockGetter level, BlockState state, BlockPos pos, Direction direction) {
        if (!this.isFaceSupported(direction) || state.is(this) && hasFace(state, direction)) {
            return false;
        } else {
            BlockPos blockpos = pos.relative(direction);
            return canAttachTo(level, direction, blockpos, level.getBlockState(blockpos));
        }
    }

    @Nullable
    public BlockState getStateForPlacement(BlockState currentState, BlockGetter level, BlockPos pos, Direction lookingDirection) {
        if (!this.isValidStateForPlacement(level, currentState, pos, lookingDirection)) {
            return null;
        } else {
            BlockState blockstate;
            if (currentState.is(this)) {
                blockstate = currentState;
            } else if (this.isWaterloggable() && currentState.getFluidState().isSourceOfType(Fluids.WATER)) {
                blockstate = (BlockState)this.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true);
            } else {
                blockstate = this.defaultBlockState();
            }

            return (BlockState)blockstate.setValue(getFaceProperty(lookingDirection), true);
        }
    }

    protected BlockState rotate(BlockState state, Rotation rotation) {
        BlockState var10000;
        if (!this.canRotate) {
            var10000 = state;
        } else {
            Objects.requireNonNull(rotation);
            var10000 = this.mapDirections(state, rotation::rotate);
        }

        return var10000;
    }

    protected BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.FRONT_BACK && !this.canMirrorX) {
            return state;
        } else {
            BlockState var10000;
            if (mirror == Mirror.LEFT_RIGHT && !this.canMirrorZ) {
                var10000 = state;
            } else {
                Objects.requireNonNull(mirror);
                var10000 = this.mapDirections(state, mirror::mirror);
            }

            return var10000;
        }
    }

    private BlockState mapDirections(BlockState state, Function<Direction, Direction> directionalFunction) {
        BlockState blockstate = state;
        Direction[] var4 = DIRECTIONS;
        int var5 = var4.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            Direction direction = var4[var6];
            if (this.isFaceSupported(direction)) {
                blockstate = (BlockState)blockstate.setValue(getFaceProperty((Direction)directionalFunction.apply(direction)), (Boolean)state.getValue(getFaceProperty(direction)));
            }
        }

        return blockstate;
    }

    public static boolean hasFace(BlockState state, Direction direction) {
        BooleanProperty booleanproperty = getFaceProperty(direction);
        return state.hasProperty(booleanproperty) && (Boolean)state.getValue(booleanproperty);
    }

    public static boolean canAttachTo(BlockGetter level, Direction direction, BlockPos pos, BlockState state) {
        return true;
    }

    private boolean isWaterloggable() {
        return this.stateDefinition.getProperties().contains(BlockStateProperties.WATERLOGGED);
    }

    private static BlockState removeFace(BlockState state, BooleanProperty faceProp) {
        BlockState blockstate = (BlockState)state.setValue(faceProp, false);
        return hasAnyFace(blockstate) ? blockstate : Blocks.AIR.defaultBlockState();
    }

    public static BooleanProperty getFaceProperty(Direction direction) {
        return (BooleanProperty)PROPERTY_BY_DIRECTION.get(direction);
    }

    private static BlockState getDefaultMultifaceState(StateDefinition<Block, BlockState> stateDefinition) {
        BlockState blockstate = (BlockState)stateDefinition.any();
        Iterator var2 = PROPERTY_BY_DIRECTION.values().iterator();

        while(var2.hasNext()) {
            BooleanProperty booleanproperty = (BooleanProperty)var2.next();
            if (blockstate.hasProperty(booleanproperty)) {
                blockstate = (BlockState)blockstate.setValue(booleanproperty, false);
            }
        }

        return blockstate;
    }

    private static VoxelShape calculateMultifaceShape(BlockState state) {
        VoxelShape voxelshape = Shapes.empty();
        Direction[] var2 = DIRECTIONS;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if (hasFace(state, direction)) {
                voxelshape = Shapes.or(voxelshape, (VoxelShape)SHAPE_BY_DIRECTION.get(direction));
            }
        }

        return voxelshape.isEmpty() ? Shapes.block() : voxelshape;
    }

    protected static boolean hasAnyFace(BlockState state) {
        return Arrays.stream(DIRECTIONS).anyMatch((p_221583_) -> {
            return hasFace(state, p_221583_);
        });
    }

    private static boolean hasAnyVacantFace(BlockState state) {
        return Arrays.stream(DIRECTIONS).anyMatch((p_221580_) -> {
            return !hasFace(state, p_221580_);
        });
    }

    static {
        PROPERTY_BY_DIRECTION = PipeBlock.PROPERTY_BY_DIRECTION;
        SHAPE_BY_DIRECTION = (Map)Util.make(Maps.newEnumMap(Direction.class), (p_153923_) -> {
            p_153923_.put(Direction.NORTH, NORTH_AABB);
            p_153923_.put(Direction.EAST, EAST_AABB);
            p_153923_.put(Direction.SOUTH, SOUTH_AABB);
            p_153923_.put(Direction.WEST, WEST_AABB);
            p_153923_.put(Direction.UP, UP_AABB);
            p_153923_.put(Direction.DOWN, DOWN_AABB);
        });
        DIRECTIONS = Direction.values();
    }
}

