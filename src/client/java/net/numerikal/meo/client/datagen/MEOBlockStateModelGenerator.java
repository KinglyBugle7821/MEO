package net.numerikal.meo.client.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.RoofFrameBlock;
import net.numerikal.meo.block.WallFrameBlock;
import net.numerikal.meo.block.property.RoofFilling;
import net.numerikal.meo.block.property.RoofAdditionalFrame;
import net.numerikal.meo.block.property.WallFilling;
import net.numerikal.meo.block.BreakingLogBlock;
import net.numerikal.meo.block.BreakingStoneBlock;
import net.numerikal.meo.block.BreakingStumpBlock;

import java.util.Optional;
import java.util.EnumMap;
import java.util.Map;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class MEOBlockStateModelGenerator {
    private static final TextureSlot ROOF_TEXTURE = TextureSlot.create("texture");
    private static final TextureSlot THATCH_TEXTURE = TextureSlot.create("texture1");
    private record RoofModelData(Identifier parentModel, TextureSlot frameTextureSlot,
                                 Optional<TextureSlot> coveringTextureSlot) {
        private ModelTemplate template(String fillingSuffix, String additionalFrameSuffix) {
            Identifier variantParent = additionalFrameSuffix.isEmpty()
                    ? parentModel
                    : Identifier.fromNamespaceAndPath(parentModel.getNamespace(),
                            parentModel.getPath() + additionalFrameSuffix);
            String suffix = fillingSuffix + additionalFrameSuffix;
            return new ModelTemplate(Optional.of(variantParent), Optional.of(suffix),
                    coveringTextureSlot.map(slot -> new TextureSlot[]{frameTextureSlot, slot})
                            .orElseGet(() -> new TextureSlot[]{frameTextureSlot}));
        }
    }

    private static final Map<RoofFilling, RoofModelData> ROOF_MODELS = roofModels();

    private static Map<RoofFilling, RoofModelData> roofModels() {
        Map<RoofFilling, RoofModelData> models = new EnumMap<>(RoofFilling.class);
        models.put(RoofFilling.NONE, new RoofModelData(MEO.id("block/roof_frame"), ROOF_TEXTURE, Optional.empty()));
        models.put(RoofFilling.THATCH, new RoofModelData(MEO.id("block/roof_frame_filled"), ROOF_TEXTURE, Optional.of(THATCH_TEXTURE)));
        return Map.copyOf(models);
    }
    public static final ModelTemplate STUMP = block("stump", TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);

    public static final ModelTemplate BREAKING_LOG_STAGE_1 = block("breaking_log_stage_1", "_stage_1", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate BREAKING_LOG_STAGE_2 = block("breaking_log_stage_2", "_stage_2", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate BREAKING_LOG_STAGE_3 = block("breaking_log_stage_3", "_stage_3", TextureSlot.TOP, TextureSlot.SIDE);

    public static final ModelTemplate BREAKING_STUMP_STAGE_1 = block("breaking_stump_stage_1", "_stage_1", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate BREAKING_STUMP_STAGE_2 = block("breaking_stump_stage_2", "_stage_2", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate BREAKING_STUMP_STAGE_3 = block("breaking_stump_stage_3", "_stage_3", TextureSlot.TOP, TextureSlot.SIDE);

    public static final ModelTemplate BREAKING_STONE_STAGE_1 =
            new ModelTemplate(
                    Optional.of(Identifier.withDefaultNamespace("block/cube_all")),
                    Optional.of("_stage_1"),
                    TextureSlot.ALL
            );

    public static final ModelTemplate BREAKING_STONE_STAGE_2 =
            new ModelTemplate(
                    Optional.of(Identifier.withDefaultNamespace("block/cube_all")),
                    Optional.of("_stage_2"),
                    TextureSlot.ALL
            );

    private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(MEO.id("block/" + parent)), Optional.empty(), requiredTextureKeys);
    }
    private static ModelTemplate block(String parent, String variant, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(MEO.id("block/" + parent)), Optional.of(variant), requiredTextureKeys);
    }
    
    public static void registerRoofFrame(BlockModelGenerators generator, Block frame, String wood) {
        Map<RoofFilling, Map<RoofAdditionalFrame, Identifier>> models = new EnumMap<>(RoofFilling.class);
        for (RoofFilling roofType : RoofFilling.values()) {
            RoofModelData data = ROOF_MODELS.get(roofType);
            if (data == null) throw new IllegalStateException("Missing roof model configuration for " + roofType);

            TextureMapping textures = new TextureMapping().put(data.frameTextureSlot(),
                    new Material(Identifier.withDefaultNamespace("block/" + wood + "_planks")));
            data.coveringTextureSlot().ifPresent(slot -> textures.put(slot,
                    new Material(Identifier.withDefaultNamespace("block/hay_block_side"))));
            Map<RoofAdditionalFrame, Identifier> additionalModels = new EnumMap<>(RoofAdditionalFrame.class);
            String fillingSuffix = roofType == RoofFilling.NONE
                    ? "_frame"
                    : "_" + roofType.getSerializedName();
            for (RoofAdditionalFrame additionalFrame : RoofAdditionalFrame.values()) {
                String suffix = switch (additionalFrame) {
                    case NONE -> "";
                    case LEFT -> "_l";
                    case RIGHT -> "_r";
                    case RIGHT_LEFT -> "_rl";
                };
                additionalModels.put(additionalFrame,
                        data.template(fillingSuffix, suffix).create(frame, textures, generator.modelOutput));
            }
            models.put(roofType, additionalModels);
        }

        var dispatch = PropertyDispatch.initial(HorizontalDirectionalBlock.FACING,
                RoofFrameBlock.ROOF_FRAME_FILLING, RoofFrameBlock.ROOF_ADDITIONAL_FRAME);
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            for (RoofFilling roofType : RoofFilling.values()) {
                for (RoofAdditionalFrame additionalFrame : RoofAdditionalFrame.values()) {
                    dispatch = dispatch.select(direction, roofType, additionalFrame,
                            rotatedVariant(models.get(roofType).get(additionalFrame), direction));
                }
            }
        }
        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(frame).with(dispatch));
        generator.registerSimpleItemModel(frame, models.get(RoofFilling.NONE).get(RoofAdditionalFrame.NONE));
    }

    public static void registerWallFrame(BlockModelGenerators generator, Block frame, String wood) {
        Map<WallFilling, Identifier> models = new EnumMap<>(WallFilling.class);
        for (WallFilling filling : WallFilling.values()) {
            boolean filled = filling != WallFilling.NONE;
            TextureSlot textureSlot = filled ? THATCH_TEXTURE : ROOF_TEXTURE;
            ModelTemplate template = new ModelTemplate(
                    Optional.of(MEO.id(filled ? "block/wall_frame_filled" : "block/wall_frame")),
                    Optional.of(filled ? "_" + filling.getSerializedName() : "_frame"),
                    textureSlot);
            TextureMapping textures = new TextureMapping().put(textureSlot,
                    new Material(Identifier.withDefaultNamespace(
                            filled ? "block/hay_block_side" : "block/" + wood + "_planks")));
            models.put(filling, template.create(frame, textures, generator.modelOutput));
        }

        var dispatch = PropertyDispatch.initial(HorizontalDirectionalBlock.FACING, WallFrameBlock.WALL_FRAME_FILLING);
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            for (WallFilling filling : WallFilling.values()) {
                dispatch = dispatch.select(direction, filling, rotatedVariant(models.get(filling), direction));
            }
        }
        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(frame).with(dispatch));
        generator.registerSimpleItemModel(frame, models.get(WallFilling.NONE));
    }

    private static MultiVariant rotatedVariant(Identifier model, Direction direction) {
        MultiVariant variant = plainVariant(model);
        return switch (direction) {
            case EAST -> variant.with(BlockModelGenerators.Y_ROT_90);
            case SOUTH -> variant.with(BlockModelGenerators.Y_ROT_180);
            case WEST -> variant.with(BlockModelGenerators.Y_ROT_270);
            default -> variant;
        };
    }

    public static TextureMapping blockAndTopForEnds(Block block) {
        return new TextureMapping()
                .put(TextureSlot.TOP, new Material(ModelLocationUtils.getModelLocation(block, "_top")))
                .put(TextureSlot.BOTTOM, new Material(ModelLocationUtils.getModelLocation(block, "_top")))
                .put(TextureSlot.SIDE, new Material(ModelLocationUtils.getModelLocation(block)));
    }
    public static void registerStump(BlockModelGenerators generator, Block stumpBlock, Block strippedLog) {
        Identifier model = STUMP.create(stumpBlock, blockAndTopForEnds(strippedLog), generator.modelOutput);
        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(stumpBlock, plainVariant(model)));
        generator.registerSimpleItemModel(stumpBlock, model);
    }
    public static TextureMapping stonedCubeAll(Block block, int stage) {
        return new TextureMapping().put(
                TextureSlot.ALL,
                new Material(Identifier.fromNamespaceAndPath(
                        MEO.MOD_ID,
                        "block/" + BuiltInRegistries.BLOCK.getKey(block).getPath()
                                + "_stage_" + stage
                ))
        );
    }
    private static BlockModelDefinitionGenerator createBreakingStumpBlockStates(Block breakingStumpBlock, Identifier breakingStumpStage1Id, Identifier breakingStumpStage2Id, Identifier breakingStumpStage3Id) {
        MultiVariant breakingStumpStage1Model = plainVariant(breakingStumpStage1Id);
        MultiVariant breakingStumpStage2Model = plainVariant(breakingStumpStage2Id);
        MultiVariant breakingStumpStage3Model = plainVariant(breakingStumpStage3Id);
        return MultiVariantGenerator.dispatch(breakingStumpBlock)
                .with(PropertyDispatch.initial(BreakingStumpBlock.BREAKING_STAGE)
                        .select(1, breakingStumpStage1Model)
                        .select(2, breakingStumpStage2Model)
                        .select(3, breakingStumpStage3Model)
                );
    }
    private static BlockModelDefinitionGenerator createBreakingLogBlockStates(Block breakingLogBlock, Identifier breakingLogStage1Id, Identifier breakingLogStage2Id, Identifier breakingLogStage3Id) {
        MultiVariant breakingLogStage1Model = plainVariant(breakingLogStage1Id);
        MultiVariant breakingLogStage2Model = plainVariant(breakingLogStage2Id);
        MultiVariant breakingLogStage3Model = plainVariant(breakingLogStage3Id);
        return MultiVariantGenerator.dispatch(breakingLogBlock)
                .with(PropertyDispatch.initial(BreakingLogBlock.AXIS, BreakingLogBlock.BREAKING_STAGE)
                        .select(Direction.Axis.X, 1, breakingLogStage1Model.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.Axis.Y, 1, breakingLogStage1Model)
                        .select(Direction.Axis.Z, 1, breakingLogStage1Model.with(BlockModelGenerators.X_ROT_90))

                        .select(Direction.Axis.X, 2, breakingLogStage2Model.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.Axis.Y, 2, breakingLogStage2Model)
                        .select(Direction.Axis.Z, 2, breakingLogStage2Model.with(BlockModelGenerators.X_ROT_90))

                        .select(Direction.Axis.X, 3, breakingLogStage3Model.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.Axis.Y, 3, breakingLogStage3Model)
                        .select(Direction.Axis.Z, 3, breakingLogStage3Model.with(BlockModelGenerators.X_ROT_90))

                );
    }
    private static BlockModelDefinitionGenerator createBreakingStoneBlockStates(Block breakingStoneBlock, Identifier stage1Id, Identifier stage2Id) {
        MultiVariant stage1Model = plainVariant(stage1Id);
        MultiVariant stage2Model = plainVariant(stage2Id);

        return MultiVariantGenerator.dispatch(breakingStoneBlock)
                .with(PropertyDispatch.initial(BreakingStoneBlock.BREAKING_STAGE)
                        .select(1, stage1Model)
                        .select(2, stage2Model)
                );
    }

    public static void registerBreakingStone(BlockModelGenerators generator, Block breakingStoneBlock) {
        Identifier stage1Model = BREAKING_STONE_STAGE_1.create(breakingStoneBlock, stonedCubeAll(breakingStoneBlock, 1), generator.modelOutput);
        Identifier stage2Model = BREAKING_STONE_STAGE_2.create(breakingStoneBlock, stonedCubeAll(breakingStoneBlock, 2), generator.modelOutput);

        generator.blockStateOutput.accept(createBreakingStoneBlockStates(breakingStoneBlock, stage1Model, stage2Model));
        generator.registerSimpleItemModel(breakingStoneBlock, stage1Model);
    }

    public static void registerBreakingLog(BlockModelGenerators generator, Block breakingLogBlock, TextureMapping textures) {
        Identifier breakingLogStage1Model = BREAKING_LOG_STAGE_1.create(breakingLogBlock, textures, generator.modelOutput);
        Identifier breakingLogStage2Model = BREAKING_LOG_STAGE_2.create(breakingLogBlock, textures, generator.modelOutput);
        Identifier breakingLogStage3Model = BREAKING_LOG_STAGE_3.create(breakingLogBlock, textures, generator.modelOutput);
        generator.blockStateOutput.accept(createBreakingLogBlockStates(breakingLogBlock, breakingLogStage1Model, breakingLogStage2Model, breakingLogStage3Model));

        generator.registerSimpleItemModel(breakingLogBlock, breakingLogStage1Model);
    }
    public static void registerBreakingStump(BlockModelGenerators generator, Block breakingStumpBlock, TextureMapping textures) {
        Identifier breakingStumpStage1Model = BREAKING_STUMP_STAGE_1.create(breakingStumpBlock, textures, generator.modelOutput);
        Identifier breakingStumpStage2Model = BREAKING_STUMP_STAGE_2.create(breakingStumpBlock, textures, generator.modelOutput);
        Identifier breakingStumpStage3Model = BREAKING_STUMP_STAGE_3.create(breakingStumpBlock, textures, generator.modelOutput);
        generator.blockStateOutput.accept(createBreakingStumpBlockStates(breakingStumpBlock, breakingStumpStage1Model, breakingStumpStage2Model, breakingStumpStage3Model));

        generator.registerSimpleItemModel(breakingStumpBlock, breakingStumpStage1Model);
    }
}

