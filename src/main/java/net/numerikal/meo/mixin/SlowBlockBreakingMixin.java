package net.numerikal.meo.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.numerikal.meo.data.SlowBlockBreakingData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(Blocks.class)
public class SlowBlockBreakingMixin {

	@Unique private static final float WOOD_HARDNESS = 6.0f;
	@Unique private static final float WOOD_RESISTANCE = 2.0f;
	@Unique private static final float PROCESSED_WOOD_HARDNESS = 5.0f;
	@Unique private static final float PROCESSED_WOOD_RESISTANCE = 1.5f;

	@Unique private static final float TOUGH_STONE_HARDNESS = 9.0f;
	@Unique private static final float STURDY_STONE_HARDNESS = 7.0f;
	@Unique private static final float FRAGILE_STONE_HARDNESS = 6.0f;
	@Unique private static final float STONE_RESISTANCE = 6.0f;

	@Unique private static final float SOIL_HARDNESS = 1.5f;
	@Unique private static final float SOIL_RESISTANCE = 0.5f;

	@Inject(method = "register(Lnet/minecraft/resources/ResourceKey;Ljava/util/function/Function;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;", at = @At("HEAD"))
	private static void modifyStrength(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, CallbackInfoReturnable<Block> cir){
		if (SlowBlockBreakingData.LOGS.contains(id)) properties.strength(WOOD_HARDNESS, WOOD_RESISTANCE).requiresCorrectToolForDrops();
		if (SlowBlockBreakingData.PROCESSED_WOOD.contains(id)) properties.strength(PROCESSED_WOOD_HARDNESS, PROCESSED_WOOD_RESISTANCE).requiresCorrectToolForDrops();

		if (SlowBlockBreakingData.FRAGILE_STONE_BLOCKS.contains(id)) properties.strength(FRAGILE_STONE_HARDNESS, STONE_RESISTANCE);
		if (SlowBlockBreakingData.STURDY_STONE_BLOCKS.contains(id)) properties.strength(STURDY_STONE_HARDNESS, STONE_RESISTANCE);
		if (SlowBlockBreakingData.TOUGH_STONE_BLOCKS.contains(id)) properties.strength(TOUGH_STONE_HARDNESS, STONE_RESISTANCE);

		if (SlowBlockBreakingData.DIRTY_BLOCKS.contains(id)) properties.strength(SOIL_HARDNESS, SOIL_RESISTANCE);
	}
}