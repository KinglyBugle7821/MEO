package net.numerikal.meo.registry.block;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.CharcoalPileBlock;
import net.numerikal.meo.block.StorageJarBlock;
import net.numerikal.meo.block.entity.*;

public class MEOBlockEntities {
    public static final BlockEntityType<GrassSheafBlockEntity> GRASS_SHEAF_BLOCK_ENTITY =
            register("grass_sheaf", GrassSheafBlockEntity::new, MEOBlocks.GRASS_SHEAF);
    public static final BlockEntityType<CampfireBlockEntity> CAMPFIRE_BLOCK_ENTITY =
            register("campfire", CampfireBlockEntity::new, MEOBlocks.CAMPFIRE);
    public static final BlockEntityType<DryingTrayBlockEntity> DRYING_TRAY_BLOCK_ENTITY =
            register("drying_tray", DryingTrayBlockEntity::new, MEOBlocks.DRYING_TRAY);
    public static final BlockEntityType<StumpBlockEntity> STUMP_BLOCK_ENTITY =
            register("stump", StumpBlockEntity::new,
                    MEOBlocks.OAK_STUMP,
                    MEOBlocks.SPRUCE_STUMP,
                    MEOBlocks.BIRCH_STUMP,
                    MEOBlocks.JUNGLE_STUMP,
                    MEOBlocks.ACACIA_STUMP,
                    MEOBlocks.DARK_OAK_STUMP,
                    MEOBlocks.MANGROVE_STUMP,
                    MEOBlocks.CHERRY_STUMP,
                    MEOBlocks.PALE_OAK_STUMP,
                    MEOBlocks.CRIMSON_STUMP,
                    MEOBlocks.WARPED_STUMP
                    );
    public static final BlockEntityType<StoneBeddingBlockEntity> STONE_BEDDING_BLOCK_ENTITY =
            register("stone_bedding", StoneBeddingBlockEntity::new, MEOBlocks.STONE_BEDDING);
    public static final BlockEntityType<CookingPotBlockEntity> COOKING_POT_BLOCK_ENTITY =
            register("cooking_pot", CookingPotBlockEntity::new, MEOBlocks.CLAY_COOKING_POT);
    public static final BlockEntityType<JugBlockEntity> JUG_BLOCK_ENTITY =
            register("jug", JugBlockEntity::new, MEOBlocks.CLAY_JUG);
    public static final BlockEntityType<BowlBlockEntity> BOWL_BLOCK_ENTITY =
            register("bowl", BowlBlockEntity::new, MEOBlocks.CLAY_BOWL);
    public static final BlockEntityType<WovenBasketBlockEntity> WOVEN_BASKET_BLOCK_ENTITY =
            register("woven_basket", WovenBasketBlockEntity::new, MEOBlocks.WOVEN_BASKET);
    public static final BlockEntityType<CarpenterBenchBlockEntity> CARPENTER_BENCH_BLOCK_ENTITY =
            register("carpenter_bench", CarpenterBenchBlockEntity::new, MEOBlocks.CARPENTER_BENCH);
    public static final BlockEntityType<WoodenBucketBlockEntity> WOODEN_BUCKET_BLOCK_ENTITY =
            register("wooden_bucket", WoodenBucketBlockEntity::new, MEOBlocks.WOODEN_BUCKET);
    public static final BlockEntityType<CompostBinBlockEntity> COMPOST_BIN_BLOCK_ENTITY =
            register("compost_bin", CompostBinBlockEntity::new, MEOBlocks.COMPOST_BIN);
    public static final BlockEntityType<CharcoalPileBlockEntity> CHARCOAL_PILE_BLOCK_ENTITY =
            register("charcoal_pile", CharcoalPileBlockEntity::new, MEOBlocks.CHARCOAL_PILE);
    public static final BlockEntityType<CrateBlockEntity> CRATE_BLOCK_ENTITY =
            register("crate", CrateBlockEntity::new, MEOBlocks.WOODEN_CRATE);
    public static final BlockEntityType<StorageJarBlockEntity> STORAGE_JAR_BLOCK_ENTITY =
            register("storage_jar", StorageJarBlockEntity::new, MEOBlocks.CLAY_STORAGE_JAR);
    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = MEO.id(name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }
    public static void initialize(){}
}
