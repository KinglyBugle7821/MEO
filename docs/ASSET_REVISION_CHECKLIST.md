# Texture and model revision checklist

Use this as a review checklist for revising the current mod assets. Paths are grouped by resource type and folder. Check each item as it is reviewed or revised.

## Scan results

- Textures found: **131**.
- JSON models found: **340** (50 resource models, 290 generated models).
- Missing direct references from model JSON: **0**.
- Missing custom mob effect icons: **4** (`bleeding`, `fever`, `infection`, `dehydration`). The registered effects use the conventional `textures/mob_effect/<effect>.png` paths; only `freezing.png` and `overheating.png` currently exist.
- Missing models referenced by the mod's blockstates: **0**.
- Textures not directly referenced in model JSON: **21**. These include GUI, armor, HUD, and effect assets that may be loaded by code; verify them before removing or replacing.
- Generated models should normally be revised through their data-generation source, then regenerated.

## Assets to add

Add these four icons while keeping all existing textures:

- [ ] `src/main/resources/assets/meo/textures/mob_effect/bleeding.png`
- [ ] `src/main/resources/assets/meo/textures/mob_effect/fever.png`
- [ ] `src/main/resources/assets/meo/textures/mob_effect/infection.png`
- [ ] `src/main/resources/assets/meo/textures/mob_effect/dehydration.png`

No model additions are indicated by current blockstate or item-model references. Mob effect icons are textures and do not need model JSON files.

## Textures

### Resources / textures/block (17)

- [ ] `src/main/resources/assets/meo/textures/block/breaking_deepslate_stage_1.png`
- [ ] `src/main/resources/assets/meo/textures/block/breaking_deepslate_stage_2.png`
- [ ] `src/main/resources/assets/meo/textures/block/breaking_stone_stage_1.png`
- [ ] `src/main/resources/assets/meo/textures/block/breaking_stone_stage_2.png`
- [ ] `src/main/resources/assets/meo/textures/block/grass_sheaf.png`
- [ ] `src/main/resources/assets/meo/textures/block/loose_dirt.png`
- [ ] `src/main/resources/assets/meo/textures/block/reed.png`
- [ ] `src/main/resources/assets/meo/textures/block/tall_reed_bottom.png`
- [ ] `src/main/resources/assets/meo/textures/block/tall_reed_top.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_carrot_stage0.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_carrot_stage1.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_carrot_stage2.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_carrot_stage3.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_potato_stage0.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_potato_stage1.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_potato_stage2.png`
- [ ] `src/main/resources/assets/meo/textures/block/wild_potato_stage3.png`

### Resources / textures/entity/equipment/humanoid (1)

- [ ] `src/main/resources/assets/meo/textures/entity/equipment/humanoid/steel.png` ? verify code usage

### Resources / textures/entity/equipment/humanoid_baby (1)

- [ ] `src/main/resources/assets/meo/textures/entity/equipment/humanoid_baby/steel.png` ? verify code usage

### Resources / textures/entity/equipment/humanoid_leggings (1)

- [ ] `src/main/resources/assets/meo/textures/entity/equipment/humanoid_leggings/steel.png` ? verify code usage

### Resources / textures/gui/container (4)

- [ ] `src/main/resources/assets/meo/textures/gui/container/drying_gui.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/container/grilling_gui.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/container/knapping_gui.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/container/stump_gui.png` ? verify code usage

### Resources / textures/gui/sprites/hud (9)

- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/energy_bar.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/energy_bar_empty.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/fatigue_bar.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/fatigue_bar_empty.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/knapping_bar.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/nutrition_bar.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/thermometer.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/thermometer_arrow.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/gui/sprites/hud/thirst_bar.png` ? verify code usage

### Resources / textures/item (93)

- [ ] `src/main/resources/assets/meo/textures/item/acacia_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/acacia_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/andesite_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/bandage.png`
- [ ] `src/main/resources/assets/meo/textures/item/basalt_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/birch_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/birch_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/blackstone_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/calcite_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/campfire_base.png`
- [ ] `src/main/resources/assets/meo/textures/item/cherry_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/cherry_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/cinnabar_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/clay_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/clay_lump.png`
- [ ] `src/main/resources/assets/meo/textures/item/crimson_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/crimson_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/dark_oak_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/dark_oak_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/diorite_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/dirt_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/dried_grass_sheaf.png`
- [ ] `src/main/resources/assets/meo/textures/item/dried_leather.png`
- [ ] `src/main/resources/assets/meo/textures/item/dripstone_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/end_stone_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/fallen_branch.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_arrowhead.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_flake.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_hatchet.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_hatchet_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_hoe.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_hoe_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_knife.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_knife_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_nodule.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_pick.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_pick_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_scraper.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_spade.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_spade_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_spear.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_spear_head.png`
- [ ] `src/main/resources/assets/meo/textures/item/flint_spear_in_hand.png`
- [ ] `src/main/resources/assets/meo/textures/item/granite_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/grass_sheaf.png`
- [ ] `src/main/resources/assets/meo/textures/item/gravel_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/jungle_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/jungle_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/leather_strip.png`
- [ ] `src/main/resources/assets/meo/textures/item/loose_stone.png`
- [ ] `src/main/resources/assets/meo/textures/item/mangrove_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/mangrove_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/mud_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/netherrack_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/oak_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/oak_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/obsidian_shard.png`
- [ ] `src/main/resources/assets/meo/textures/item/pale_oak_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/pale_oak_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/pebble.png`
- [ ] `src/main/resources/assets/meo/textures/item/red_sand_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/red_sandstone_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/reed.png`
- [ ] `src/main/resources/assets/meo/textures/item/reed_bundle.png`
- [ ] `src/main/resources/assets/meo/textures/item/rock.png`
- [ ] `src/main/resources/assets/meo/textures/item/rope.png`
- [ ] `src/main/resources/assets/meo/textures/item/sand_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/sandstone_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/soul_clump.png`
- [ ] `src/main/resources/assets/meo/textures/item/spruce_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/spruce_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_axe.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_boots.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_chestplate.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_helmet.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_hoe.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_ingot.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_leggings.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_pickaxe.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_shovel.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_spear.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_spear_in_hand.png`
- [ ] `src/main/resources/assets/meo/textures/item/steel_sword.png`
- [ ] `src/main/resources/assets/meo/textures/item/sulfur_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/tall_reed.png`
- [ ] `src/main/resources/assets/meo/textures/item/tuff_chunk.png`
- [ ] `src/main/resources/assets/meo/textures/item/twine.png`
- [ ] `src/main/resources/assets/meo/textures/item/warped_bark.png`
- [ ] `src/main/resources/assets/meo/textures/item/warped_wood_chip.png`
- [ ] `src/main/resources/assets/meo/textures/item/water_pouch.png`
- [ ] `src/main/resources/assets/meo/textures/item/wild_carrot.png`
- [ ] `src/main/resources/assets/meo/textures/item/wild_potato.png`
- [ ] `src/main/resources/assets/meo/textures/item/wooden_stake.png`

### Resources / textures/misc (3)

- [ ] `src/main/resources/assets/meo/textures/misc/freezing_outline.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/misc/neutral.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/misc/overheat_outline.png` ? verify code usage

### Resources / textures/mob_effect (2)

- [ ] `src/main/resources/assets/meo/textures/mob_effect/freezing.png` ? verify code usage
- [ ] `src/main/resources/assets/meo/textures/mob_effect/overheating.png` ? verify code usage

## Models

### Generated / models/block (203)

- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/acacia_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/birch_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_acacia_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_birch_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_cherry_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stem_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stem_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stem_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_crimson_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_dark_oak_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_deepslate_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_deepslate_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_jungle_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_mangrove_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_oak_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_pale_oak_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_log_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_log_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_log_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_spruce_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_stone_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_stone_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stem_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stem_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stem_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stump_stage_1.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stump_stage_2.json`
- [ ] `src/main/generated/assets/meo/models/block/breaking_warped_stump_stage_3.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/cherry_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/crimson_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/dark_oak_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/jungle_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/loose_dirt.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/mangrove_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/oak_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/pale_oak_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/reed.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/spruce_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/tall_reed_bottom.json`
- [ ] `src/main/generated/assets/meo/models/block/tall_reed_top.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_frame_l.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_frame_r.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_frame_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_thatch_l.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_thatch_r.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_roof_frame_thatch_rl.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_stump.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_wall_frame_frame.json`
- [ ] `src/main/generated/assets/meo/models/block/warped_wall_frame_thatch.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_carrot_stage0.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_carrot_stage1.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_carrot_stage2.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_carrot_stage3.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_potato_stage0.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_potato_stage1.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_potato_stage2.json`
- [ ] `src/main/generated/assets/meo/models/block/wild_potato_stage3.json`

### Generated / models/item (87)

- [ ] `src/main/generated/assets/meo/models/item/acacia_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/acacia_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/andesite_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/bandage.json`
- [ ] `src/main/generated/assets/meo/models/item/basalt_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/birch_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/birch_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/blackstone_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/calcite_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/cherry_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/cherry_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/cinnabar_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/clay_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/clay_lump.json`
- [ ] `src/main/generated/assets/meo/models/item/crimson_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/crimson_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/dark_oak_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/dark_oak_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/diorite_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/dirt_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/dried_grass_sheaf.json`
- [ ] `src/main/generated/assets/meo/models/item/dried_leather.json`
- [ ] `src/main/generated/assets/meo/models/item/dripstone_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/end_stone_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_arrowhead.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_flake.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_hatchet.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_hatchet_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_hoe.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_hoe_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_knife.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_knife_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_pick.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_pick_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_scraper.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_spade.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_spade_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_spear.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_spear_head.json`
- [ ] `src/main/generated/assets/meo/models/item/flint_spear_in_hand.json`
- [ ] `src/main/generated/assets/meo/models/item/granite_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/gravel_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/jungle_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/jungle_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/leather_strip.json`
- [ ] `src/main/generated/assets/meo/models/item/mangrove_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/mangrove_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/mud_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/netherrack_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/oak_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/oak_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/obsidian_shard.json`
- [ ] `src/main/generated/assets/meo/models/item/pale_oak_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/pale_oak_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/pebble.json`
- [ ] `src/main/generated/assets/meo/models/item/red_sand_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/red_sandstone_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/reed.json`
- [ ] `src/main/generated/assets/meo/models/item/reed_bundle.json`
- [ ] `src/main/generated/assets/meo/models/item/rock.json`
- [ ] `src/main/generated/assets/meo/models/item/sand_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/sandstone_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/soul_clump.json`
- [ ] `src/main/generated/assets/meo/models/item/spruce_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/spruce_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_axe.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_boots.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_chestplate.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_helmet.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_hoe.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_ingot.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_leggings.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_pickaxe.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_shovel.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_spear.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_spear_in_hand.json`
- [ ] `src/main/generated/assets/meo/models/item/steel_sword.json`
- [ ] `src/main/generated/assets/meo/models/item/sulfur_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/tall_reed.json`
- [ ] `src/main/generated/assets/meo/models/item/tuff_chunk.json`
- [ ] `src/main/generated/assets/meo/models/item/twine.json`
- [ ] `src/main/generated/assets/meo/models/item/warped_bark.json`
- [ ] `src/main/generated/assets/meo/models/item/warped_wood_chip.json`
- [ ] `src/main/generated/assets/meo/models/item/water_pouch.json`
- [ ] `src/main/generated/assets/meo/models/item/wild_carrot.json`
- [ ] `src/main/generated/assets/meo/models/item/wild_potato.json`
- [ ] `src/main/generated/assets/meo/models/item/wooden_stake.json`

### Resources / models/block (44)

- [ ] `src/main/resources/assets/meo/models/block/breaking_log_stage_1.json`
- [ ] `src/main/resources/assets/meo/models/block/breaking_log_stage_2.json`
- [ ] `src/main/resources/assets/meo/models/block/breaking_log_stage_3.json`
- [ ] `src/main/resources/assets/meo/models/block/breaking_stump_stage_1.json`
- [ ] `src/main/resources/assets/meo/models/block/breaking_stump_stage_2.json`
- [ ] `src/main/resources/assets/meo/models/block/breaking_stump_stage_3.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_base_0.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_base_1.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_base_2.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_base_3.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_burnt_0.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_burnt_1.json`
- [ ] `../src/main/resources/assets/meo/models/block/campfire_medium_0.json`
- [ ] `../src/main/resources/assets/meo/models/block/campfire_medium_1.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_unlit_0.json`
- [ ] `src/main/resources/assets/meo/models/block/campfire_unlit_1.json`
- [ ] `src/main/resources/assets/meo/models/block/dried_grass_sheaf.json`
- [ ] `src/main/resources/assets/meo/models/block/drying_tray.json`
- [ ] `src/main/resources/assets/meo/models/block/fallen_branch.json`
- [ ] `src/main/resources/assets/meo/models/block/flint_nodule.json`
- [ ] `src/main/resources/assets/meo/models/block/grass_sheaf.json`
- [ ] `src/main/resources/assets/meo/models/block/loose_stone.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_filled.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_filled_l.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_filled_r.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_filled_rl.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_l.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_r.json`
- [ ] `src/main/resources/assets/meo/models/block/roof_frame_rl.json`
- [ ] `src/main/resources/assets/meo/models/block/rope_dot.json`
- [ ] `src/main/resources/assets/meo/models/block/rope_half.json`
- [ ] `src/main/resources/assets/meo/models/block/stump.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_1.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_2.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_3.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_4.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_5.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_6.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_7.json`
- [ ] `src/main/resources/assets/meo/models/block/thatch_block_8.json`
- [ ] `src/main/resources/assets/meo/models/block/wall_frame.json`
- [ ] `src/main/resources/assets/meo/models/block/wall_frame_filled.json`
- [ ] `src/main/resources/assets/meo/models/block/work_stump.json`

### Resources / models/item (6)

- [ ] `src/main/resources/assets/meo/models/item/campfire_base.json`
- [ ] `src/main/resources/assets/meo/models/item/fallen_branch.json`
- [ ] `src/main/resources/assets/meo/models/item/flint_nodule.json`
- [ ] `src/main/resources/assets/meo/models/item/grass_sheaf.json`
- [ ] `src/main/resources/assets/meo/models/item/loose_stone.json`
- [ ] `src/main/resources/assets/meo/models/item/rope.json`

## Vanilla textures used by block models

These 61 vanilla textures are referenced by the block models, including textures inherited through parent models. They already come from Minecraft; this is a reference list, not a list of files to add to the mod.

### Planks (11)

- `minecraft:block/acacia_planks`
- `minecraft:block/birch_planks`
- `minecraft:block/cherry_planks`
- `minecraft:block/crimson_planks`
- `minecraft:block/dark_oak_planks`
- `minecraft:block/jungle_planks`
- `minecraft:block/mangrove_planks`
- `minecraft:block/oak_planks`
- `minecraft:block/pale_oak_planks`
- `minecraft:block/spruce_planks`
- `minecraft:block/warped_planks`

### Log and stem sides (22)

- `minecraft:block/acacia_log`
- `minecraft:block/birch_log`
- `minecraft:block/cherry_log`
- `minecraft:block/crimson_stem`
- `minecraft:block/dark_oak_log`
- `minecraft:block/jungle_log`
- `minecraft:block/mangrove_log`
- `minecraft:block/oak_log`
- `minecraft:block/pale_oak_log`
- `minecraft:block/spruce_log`
- `minecraft:block/warped_stem`
- `minecraft:block/stripped_acacia_log`
- `minecraft:block/stripped_birch_log`
- `minecraft:block/stripped_cherry_log`
- `minecraft:block/stripped_crimson_stem`
- `minecraft:block/stripped_dark_oak_log`
- `minecraft:block/stripped_jungle_log`
- `minecraft:block/stripped_mangrove_log`
- `minecraft:block/stripped_oak_log`
- `minecraft:block/stripped_pale_oak_log`
- `minecraft:block/stripped_spruce_log`
- `minecraft:block/stripped_warped_stem`

### Log and stem tops (22)

- `minecraft:block/acacia_log_top`
- `minecraft:block/birch_log_top`
- `minecraft:block/cherry_log_top`
- `minecraft:block/crimson_stem_top`
- `minecraft:block/dark_oak_log_top`
- `minecraft:block/jungle_log_top`
- `minecraft:block/mangrove_log_top`
- `minecraft:block/oak_log_top`
- `minecraft:block/pale_oak_log_top`
- `minecraft:block/spruce_log_top`
- `minecraft:block/warped_stem_top`
- `minecraft:block/stripped_acacia_log_top`
- `minecraft:block/stripped_birch_log_top`
- `minecraft:block/stripped_cherry_log_top`
- `minecraft:block/stripped_crimson_stem_top`
- `minecraft:block/stripped_dark_oak_log_top`
- `minecraft:block/stripped_jungle_log_top`
- `minecraft:block/stripped_mangrove_log_top`
- `minecraft:block/stripped_oak_log_top`
- `minecraft:block/stripped_pale_oak_log_top`
- `minecraft:block/stripped_spruce_log_top`
- `minecraft:block/stripped_warped_stem_top`

### Other blocks (6)

- `minecraft:block/campfire_fire`
- `minecraft:block/coal_block`
- `minecraft:block/gravel`
- `minecraft:block/hay_block_side`
- `minecraft:block/hay_block_top`
- `minecraft:block/stone`
