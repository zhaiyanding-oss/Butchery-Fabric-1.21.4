package net.mcreator.butchery.block;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.mcreator.butchery.ButcheryFabric;
import net.mcreator.butchery.block.entity.BleedingCarcassBlockEntity;
import net.mcreator.butchery.compat.FarmersDelightCompat;
import net.mcreator.butchery.fluid.BloodSystem;
import net.mcreator.butchery.init.ButcheryModBlocks;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryWildlife;
import net.mcreator.butchery.init.ButcheryFish;
import net.mcreator.butchery.init.ButcheryAmphibious;
import net.mcreator.butchery.init.ButcheryCompanions;
import net.mcreator.butchery.init.ButcheryHostiles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Rabbit;
import net.mcreator.butchery.block.entity.DrainedchickencarcassBlockEntity;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

public final class LivestockButchering {
    private static final TagKey<Item> CLEAVERS = TagKey.create(Registries.ITEM, id("c", "cleaver"));
    private static final TagKey<Item> FORGE_CLEAVERS = TagKey.create(Registries.ITEM, id("forge", "cleaver"));

    private static final TagKey<Item> SKINNING_KNIVES = TagKey.create(Registries.ITEM, id("c", "skinning_knives"));
    private static final TagKey<Item> FORGE_SKINNING_KNIVES = TagKey.create(Registries.ITEM, id("forge", "skinning_knives"));
    private static final TagKey<Item> HAMMERS = TagKey.create(Registries.ITEM, id("c", "hammer"));
    private static final TagKey<Item> FORGE_HAMMERS = TagKey.create(Registries.ITEM, id("forge", "hammer"));
    private static final TagKey<Block> SPIDER_HEADS = TagKey.create(Registries.BLOCK, id("butchery", "spider_head"));

    private record Livestock(String key, String cutKey, String deathLoot, Block carcass, Block drained, Item brokenMeat) {
        private Livestock(String key, Block carcass, Block drained, Item brokenMeat) {
            this(key, key, key + "_carcass_loot", carcass, drained, brokenMeat);
        }

        private Livestock(String key, String cutKey, ButcheryWildlife.Parts parts, Item brokenMeat) {
            this(key, cutKey, key + "_carcass_loot", parts.raw(), parts.drained(), brokenMeat);
        }

        private static Livestock horse(String color, ButcheryWildlife.Parts parts) {
            return new Livestock(color + "_horse", "horse", "regular_" + color + "_carcass_loot",
                parts.raw(), parts.drained(), ButcheryModItems.RAW_HORSE_MEAT);
        }

        private IntegerProperty stage(Block block) {
            return (IntegerProperty) block.getStateDefinition().getProperty("blockstate");
        }

        private BlockState hanging(Block block, BlockState hook) {
            int hangingStage = this == TURTLE && block == drained ? 17 : 1;
            return block.defaultBlockState().setValue(stage(block), hangingStage)
                .setValue(HookBlock.FACING, hook.getValue(HookBlock.FACING));
        }
    }

    private static final Livestock COW = new Livestock("cow", ButcheryModBlocks.COW_CARCASS,
        ButcheryModBlocks.DRAINED_COW_CARCASS, Items.BEEF);
    private static final Livestock PIG = new Livestock("pig", ButcheryModBlocks.PIG_CARCASS,
        ButcheryModBlocks.DRAINED_PIG_CARCASS, Items.PORKCHOP);
    // Butchery 4.9 drops porkchop when a partially cut sheep carcass is broken.
    private static final Livestock SHEEP = new Livestock("sheep", ButcheryModBlocks.SHEEP_CARCASS,
        ButcheryModBlocks.DRAINED_SHEEP_CARCASS, Items.PORKCHOP);
    private static final Livestock CHICKEN = new Livestock("chicken", ButcheryModBlocks.CHICKEN_CARCASS,
        ButcheryModBlocks.DRAINED_CHICKEN_CARCASS, Items.CHICKEN);
    private static final Livestock RABBIT = new Livestock("rabbit", ButcheryModBlocks.RABBIT_CARCASS,
        ButcheryModBlocks.DRAINED_RABBIT_CARCASS, Items.PORKCHOP);
    private static final Livestock GOAT = new Livestock("goat", "goat", ButcheryWildlife.GOAT, Items.MUTTON);
    private static final Livestock CAMEL = new Livestock("camel", "camel", ButcheryWildlife.CAMEL, Items.BEEF);
    private static final Livestock DONKEY = new Livestock("donkey", "donkey", ButcheryWildlife.DONKEY, ButcheryModItems.RAW_DONKEY_STEAK);
    private static final Livestock MULE = new Livestock("mule", "mule", ButcheryWildlife.MULE, ButcheryModItems.RAW_MULE_STEAK);
    private static final Livestock RED_MOOSHROOM = new Livestock("redmooshroom", "redmooshroom", ButcheryWildlife.RED_MOOSHROOM, Items.BEEF);
    private static final Livestock BROWN_MOOSHROOM = new Livestock("brownmooshroom", "brownmooshroom", ButcheryWildlife.BROWN_MOOSHROOM, Items.BEEF);
    private static final Livestock CREAMY_LLAMA = new Livestock("creamy_llama", "llama", ButcheryWildlife.CREAMY_LLAMA, ButcheryModItems.RAW_LLAMA_STEAK);
    private static final Livestock WHITE_LLAMA = new Livestock("white_llama", "llama", ButcheryWildlife.WHITE_LLAMA, ButcheryModItems.RAW_LLAMA_STEAK);
    private static final Livestock BROWN_LLAMA = new Livestock("brown_llama", "llama", ButcheryWildlife.BROWN_LLAMA, ButcheryModItems.RAW_LLAMA_STEAK);
    private static final Livestock GRAY_LLAMA = new Livestock("gray_llama", "llama", ButcheryWildlife.GRAY_LLAMA, ButcheryModItems.RAW_LLAMA_STEAK);
    private static final Livestock BLACK_HORSE = Livestock.horse("black", ButcheryWildlife.BLACK_HORSE);
    private static final Livestock BROWN_HORSE = Livestock.horse("brown", ButcheryWildlife.BROWN_HORSE);
    private static final Livestock CHESTNUT_HORSE = Livestock.horse("chestnut", ButcheryWildlife.CHESTNUT_HORSE);
    private static final Livestock CREAMY_HORSE = Livestock.horse("creamy", ButcheryWildlife.CREAMY_HORSE);
    private static final Livestock DARK_BROWN_HORSE = Livestock.horse("dark_brown", ButcheryWildlife.DARK_BROWN_HORSE);
    private static final Livestock GRAY_HORSE = Livestock.horse("gray", ButcheryWildlife.GRAY_HORSE);
    private static final Livestock WHITE_HORSE = Livestock.horse("white", ButcheryWildlife.WHITE_HORSE);
    private static final Livestock FOX = new Livestock("fox", "fox", ButcheryWildlife.FOX, ButcheryModItems.RAW_FOX_MEAT);
    private static final Livestock SNOW_FOX = new Livestock("snow_fox", "fox", ButcheryWildlife.SNOW_FOX, ButcheryModItems.RAW_FOX_MEAT);
    private static final Livestock DOLPHIN = new Livestock("dolphin", "dolphin", ButcheryWildlife.DOLPHIN, ButcheryModItems.RAW_DOLPHIN_MEAT);
    private static final Livestock HOGLIN = new Livestock("hoglin", "hoglin", ButcheryWildlife.HOGLIN, ButcheryModItems.RAW_HOGLIN_CHUNK);
    private static final Livestock OCELOT = new Livestock("ocelot", "ocelot", ButcheryWildlife.OCELOT, ButcheryModItems.RAW_OCELOT_MEAT);
    private static final Livestock PANDA = new Livestock("panda", "panda", ButcheryWildlife.PANDA, ButcheryModItems.RAW_MULE_STEAK);
    private static final Livestock POLAR_BEAR = new Livestock("polar_bear", "polar_bear_carcass", ButcheryWildlife.POLAR_BEAR, ButcheryModItems.RAW_POLAR_BEAR_MEAT);
    private static final Livestock WOLF = new Livestock("wolf", "wolf", ButcheryWildlife.WOLF, ButcheryModItems.RAW_WOLF_MEAT);
    private static final Livestock ZOGLIN = new Livestock("zoglin", "zoglin", ButcheryWildlife.ZOGLIN, Items.ROTTEN_FLESH);
    private static final Livestock ZOMBIE_HORSE = new Livestock("zombie_horse", "zombie_horse", ButcheryWildlife.ZOMBIE_HORSE, Items.ROTTEN_FLESH);
    private static final Livestock BAT = new Livestock("bat", "bat", ButcheryWildlife.BAT, Items.BEEF);
    private static final Livestock PINK_AXOLOTL = new Livestock("pink_axolotl", "pink", ButcheryAmphibious.PINK_AXOLOTL, ButcheryModItems.RAW_PINK_AXOLOTL_FILLET);
    private static final Livestock BLUE_AXOLOTL = new Livestock("blue_axolotl", "blue", ButcheryAmphibious.BLUE_AXOLOTL, ButcheryModItems.RAW_BLUE_AXOLOTL_FILLET);
    private static final Livestock CYAN_AXOLOTL = new Livestock("cyan_axolotl", "cyan", ButcheryAmphibious.CYAN_AXOLOTL, ButcheryModItems.RAW_CYAN_AXOLOTL_FILLET);
    private static final Livestock GOLD_AXOLOTL = new Livestock("gold_axolotl", "gold", ButcheryAmphibious.GOLD_AXOLOTL, ButcheryModItems.RAW_GOLD_AXOLOTL_FILLET);
    private static final Livestock BROWN_AXOLOTL = new Livestock("brown_axolotl", "brown", ButcheryAmphibious.BROWN_AXOLOTL, ButcheryModItems.RAW_BROWN_AXOLOTL_FILLET);
    private static final Livestock GRAY_FROG = frog("gray", ButcheryAmphibious.GRAY_FROG, ButcheryModItems.RAW_GRAY_FROG_LEG);
    private static final Livestock GREEN_FROG = frog("green", ButcheryAmphibious.GREEN_FROG, ButcheryModItems.RAW_GREEN_FROG_LEG);
    private static final Livestock ORANGE_FROG = frog("orange", ButcheryAmphibious.ORANGE_FROG, ButcheryModItems.RAW_ORANGE_FROG_LEG);
    private static final Livestock TURTLE = new Livestock("turtle", "turtle", ButcheryAmphibious.TURTLE, ButcheryModItems.RAW_TURTLE_MEAT);
    private static final Livestock CREEPER = new Livestock("creeper", "creeper", ButcheryHostiles.CREEPER, ButcheryModItems.RAW_CREEPER_STEAK);
    private static final Map<String, Livestock> CATS = ButcheryCompanions.CATS.entrySet().stream()
        .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, entry -> {
            String loot = entry.getKey().equals("british_shorthair") ? "bshorthair" : entry.getKey();
            return new Livestock(loot + "_cat", "skinned_cat", loot + "_carcass_loot",
                entry.getValue().raw(), entry.getValue().drained(), ButcheryModItems.RAW_CAT_MEAT);
        }));
    private static final List<Livestock> LIVESTOCK = Stream.concat(List.of(COW, PIG, SHEEP, CHICKEN, RABBIT, GOAT, CAMEL, DONKEY, MULE,
        RED_MOOSHROOM, BROWN_MOOSHROOM, CREAMY_LLAMA, WHITE_LLAMA, BROWN_LLAMA, GRAY_LLAMA,
        BLACK_HORSE, BROWN_HORSE, CHESTNUT_HORSE, CREAMY_HORSE, DARK_BROWN_HORSE, GRAY_HORSE, WHITE_HORSE, FOX, SNOW_FOX,
        DOLPHIN, HOGLIN, OCELOT, PANDA, POLAR_BEAR, WOLF, ZOGLIN, ZOMBIE_HORSE, BAT,
        PINK_AXOLOTL, BLUE_AXOLOTL, CYAN_AXOLOTL, GOLD_AXOLOTL, BROWN_AXOLOTL, GRAY_FROG, GREEN_FROG, ORANGE_FROG, TURTLE, CREEPER)
        .stream(), CATS.values().stream()).toList();

    private static Livestock frog(String color, ButcheryWildlife.Parts parts, Item meat) {
        String key = color + "_frog";
        return new Livestock(key, key, key + "_loot", parts.raw(), parts.drained(), meat);
    }

    private static boolean isFrog(Livestock species) {
        return species != null && species.drained() instanceof AnimalPartsBlock.DrainedFrog;
    }

    private static final ResourceKey<Enchantment> BUTCHERS_TOUCH =
        ResourceKey.create(Registries.ENCHANTMENT, id("butchery", "butcherstouch"));

    private record Cut(int nextState, boolean skinning, String meat, String organs) {}

    private static Cut cutForState(Livestock species, int state) {
        if (species.drained() instanceof AnimalPartsBlock.DrainedCat) {
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 3 : 2, false, species.key() + "_head_drop", null);
                default -> new Cut(state == 2 ? 1 : 4, true, species.key() + "_skin_drop", null);
            };
        }
        if (species.drained() instanceof AnimalPartsBlock.DrainedAxolotl) {
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 5 : 2, false, species.key() + "_head_drop", null);
                case 2, 5 -> new Cut(state + 1, false, species.cutKey() + "_cut_1_drop", "organs_drop_1");
                case 3, 6 -> new Cut(state + 1, false, species.cutKey() + "_cut_2_drop", "organs_drop_2");
                default -> new Cut(-1, false, species.cutKey() + "_cut_3_drop", "organs_drop_3");
            };
        }
        if (species == TURTLE) {
            if (state == 0 || state == 17) return new Cut(state == 0 ? 9 : 1, false, "turtle_head_drop", null);
            int cut = state >= 9 ? state - 9 : state - 1;
            String loot = cut == 0 ? "turtle_leg_drop" : "turtle_cut_" + cut + "_drop";
            return new Cut(cut == 7 ? -1 : state + 1, false, loot, null);
        }
        if (isFrog(species)) {
            return switch (state) {
                case 2, 3 -> new Cut(state + 1, true, species.cutKey() + "_cut_" + (state - 1) + "_drop", null);
                case 4 -> new Cut(5, true, null, null);
                case 5 -> new Cut(6, true, "frog_heart_drop", null);
                case 6 -> new Cut(-1, true, "organs_drop_1_frog", "organs_drop_2");
                default -> throw new IllegalArgumentException("Frog is not on a tray: " + state);
            };
        }
        if (species == ZOMBIE_HORSE) {
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 5 : 2, false, "zombie_horse_head_drop", null);
                case 2, 5 -> new Cut(state + 1, false, "zombie_horse_cut_1_drop", "rotten_organ_drop_1");
                case 3, 6 -> new Cut(state + 1, false, "zombie_horse_cut_2_drop", "rotten_organ_drop_2");
                default -> new Cut(-1, false, "zombie_horse_cut_3_drop", "rotten_organ_drop_3");
            };
        }
        if (species == CHICKEN) {
            return switch (state) {
                case 0 -> new Cut(5, false, "chicken_head_drop", null);
                case 1 -> new Cut(2, false, "chicken_head_drop", null);
                case 2, 5 -> new Cut(state + 1, true, "chicken_plucking", null);
                case 3 -> new Cut(4, false, "chicken_cut_2_drop", "organs_drop_2");
                case 4 -> new Cut(-1, false, "chicken_cut_3_drop", "organs_drop_3");
                case 6 -> new Cut(7, false, "chicken_cut_1_drop", "organs_drop_1");
                case 7 -> new Cut(8, false, "chicken_cut_2_drop", "organs_drop_2");
                case 8 -> new Cut(-1, false, "chicken_cut_3_drop", "organs_drop_3");
                default -> throw new IllegalArgumentException("Unknown chicken carcass state: " + state);
            };
        }
        String organs = species == ZOGLIN ? "rotten_organ_drop_" : "organs_drop_";
        return switch (state) {
            case 0 -> new Cut(6, false, species.key() + "_head_drop", null);
            case 1 -> new Cut(2, false, species.key() + "_head_drop", null);
            case 6 -> new Cut(7, true, species.key() + "_skin_drop", null);
            case 2 -> new Cut(3, true, species.key() + "_skin_drop", null);
            case 7 -> new Cut(8, false, species.cutKey() + "_cut_1_drop", organs + 1);
            // The original hanging branch resolves its first meat table in the minecraft namespace.
            case 3 -> new Cut(4, false, species == COW ? null : species.cutKey() + "_cut_1_drop", species == BAT ? null : organs + 1);
            case 8 -> new Cut(9, false, species.cutKey() + "_cut_2_drop", organs + 2);
            case 4 -> new Cut(5, false, species.cutKey() + "_cut_2_drop", organs + 2);
            case 5, 9 -> new Cut(-1, false, species.cutKey() + "_cut_3_drop", organs + 3);
            default -> throw new IllegalArgumentException("Unknown carcass state: " + state);
        };
    }

    public static void initialize() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator()) return InteractionResult.PASS;
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            ItemStack stack = player.getItemInHand(hand);
            if (state.is(ButcheryAmphibious.METAL_TRAY) && stack.getItem() instanceof BlockItem item
                    && item.getBlock() instanceof AnimalPartsBlock.DrainedFrog) {
                if (level instanceof ServerLevel server && level.mayInteract(player, pos)
                        && server.setBlockAndUpdate(pos, item.getBlock().defaultBlockState()
                            .setValue(AnimalPartsBlock.FACING, state.getValue(AnimalPartsBlock.FACING))
                            .setValue(AnimalPartsBlock.FROG_STAGE, 2))) {
                    stack.consume(1, player);
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_PLACE, SoundSource.BLOCKS);
                }
                return InteractionResult.SUCCESS;
            }
            if (state.is(ButcheryModBlocks.HOOK) || state.is(ButcheryModBlocks.ROPE)) {
                if (stack.getItem() instanceof BlockItem item && item.getBlock() instanceof ArthropodCarcassBlock arthropod) {
                    if (arthropod.canHang()) {
                        return hangCarcass(player, level, pos, state, stack, arthropod.hanging(state.getValue(HookBlock.FACING)));
                    }
                    if (level instanceof ServerLevel) player.displayClientMessage(net.minecraft.network.chat.Component.translatableWithFallback(
                        "message.butchery.arthropod.too_small", "This creature is too small to hang. Place it on the ground."), true);
                    return InteractionResult.SUCCESS;
                }
                if (stack.getItem() instanceof BlockItem item && item.getBlock() instanceof FishCarcassBlock fish) {
                    return hangCarcass(player, level, pos, state, stack, fish.hanging(state.getValue(HookBlock.FACING)));
                }
                if (stack.is(ButcheryCompanions.SKINNED_CAT.asItem())) {
                    return hangCarcass(player, level, pos, state, stack, skinnedCatState(state, 1));
                }
                Livestock species = LIVESTOCK.stream()
                    .filter(candidate -> stack.is(candidate.carcass().asItem()) || stack.is(candidate.drained().asItem()))
                    .findFirst().orElse(null);
                if (species == null) return InteractionResult.PASS;
                Block block = stack.is(species.carcass().asItem()) ? species.carcass() : species.drained();
                return hangCarcass(player, level, pos, state, stack, species.hanging(block, state));
            }
            if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
            if (state.getBlock() instanceof ArthropodCarcassBlock arthropod) {
                return arthropod.interact(level, pos, state, player, stack);
            }
            if (state.is(SPIDER_HEADS) && (stack.is(HAMMERS) || stack.is(FORGE_HAMMERS))) {
                if (level instanceof ServerLevel server && level.mayInteract(player, pos) && server.destroyBlock(pos, false)) {
                    drop(server, pos, "spider_eyes_drop");
                    stack.hurtAndBreak(1, player, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
                    server.playSound(null, pos, SoundEvents.SNIFFER_EGG_CRACK, SoundSource.BLOCKS);
                }
                return InteractionResult.SUCCESS;
            }
            if (state.getBlock() instanceof FishCarcassBlock fish) {
                return fish.interact(level, pos, state, player, stack);
            }
            if (state.is(ButcheryCompanions.SKINNED_CAT) && isCleaver(stack)) {
                if (level instanceof ServerLevel server && level.mayInteract(player, pos)) {
                    cutSkinnedCat(server, pos, state, player, stack);
                }
                return InteractionResult.SUCCESS;
            }
            Livestock species = livestockForBlock(state);
            if (species == null) return InteractionResult.PASS;
            if (state.is(species.drained())) {
                int stage = state.getValue(species.stage(species.drained()));
                if (isFrog(species) && stage < 2) {
                    if (!isCleaver(stack)) return InteractionResult.PASS;
                    if (!level.isClientSide()) player.displayClientMessage(net.minecraft.network.chat.Component.translatableWithFallback(
                        "message.butchery.frog.needs_tray", "Place the carcass on a metal tray."), true);
                    return InteractionResult.SUCCESS;
                }
                Cut cut = cutForState(species, stage);
                boolean canCut = cut.skinning() ? stack.is(SKINNING_KNIVES) || stack.is(FORGE_SKINNING_KNIVES) : isCleaver(stack);
                if (!canCut) return InteractionResult.PASS;
                if (level instanceof ServerLevel server) {
                    boolean stageComplete = true;
                    if (species == CHICKEN && cut.skinning()
                        && server.getBlockEntity(pos) instanceof DrainedchickencarcassBlockEntity chicken) {
                        stageComplete = chicken.pluck();
                        server.sendParticles(ButcheryFabric.FEATHERS, pos.getX() + 0.5, pos.getY() + 0.5,
                            pos.getZ() + 0.5, 16, 0.3, 0.3, 0.3, 0.2);
                    }
                    if (species.drained() instanceof AnimalPartsBlock.DrainedCat && cut.skinning()) {
                        server.setBlockAndUpdate(pos, skinnedCatState(state, cut.nextState()));
                    } else if (isFrog(species) && cut.nextState() < 0) {
                        server.setBlockAndUpdate(pos, ButcheryAmphibious.METAL_TRAY.defaultBlockState()
                            .setValue(AnimalPartsBlock.FACING, state.getValue(AnimalPartsBlock.FACING)));
                    } else if (cut.nextState() < 0) {
                        if (server.removeBlock(pos, false)) releaseRope(server, pos, state, species);
                    } else if (stageComplete) {
                        server.setBlockAndUpdate(pos, state.setValue(species.stage(species.drained()), cut.nextState()));
                    }
                    stack.hurtAndBreak(1, player, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
                    server.levelEvent(2001, pos, Block.getId(state));
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.NEUTRAL, 1, 1);
                    int looting = stage <= 1 ? 0 : enchantmentLevel(server, stack, Enchantments.LOOTING);
                    if (species == CHICKEN && state.getValue(species.stage(species.drained())) == 4) {
                        dropCutLoot(server, pos, FarmersDelightCompat.chickenLoot("chicken_cut_1_drop"), looting);
                    }
                    String meat = species == CHICKEN ? FarmersDelightCompat.chickenLoot(cut.meat()) : cut.meat();
                    dropCutLoot(server, pos, meat, looting);
                    dropCutLoot(server, pos, cut.organs(), looting);
                    if (isFrog(species) && stage == 6) {
                        dropCutLoot(server, pos, "organs_drop_3", looting);
                    }
                }
                return InteractionResult.SUCCESS;
            }
            if (state.is(species.carcass()) && isCleaver(stack)) {
                if (state.getValue(species.stage(species.carcass())) != 1) return InteractionResult.PASS;
                if (level instanceof ServerLevel server
                    && server.getBlockEntity(pos) instanceof BleedingCarcassBlockEntity carcass
                    && carcass.bleedingTicks() == 0) {
                    carcass.setBleedingTicks(bleedDuration(species));
                    BloodSystem.collect(server, pos, collectionDepth(species), infected(species));
                    server.scheduleTick(pos, state.getBlock(), 40);
                    server.playSound(null, pos, SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.NEUTRAL, 1, 1);
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.NEUTRAL, 1, 1);
                    server.sendParticles(ButcheryFabric.BLOOD_PARTICLE, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 7, 0.15, 0.25, 0.15, 0);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });

        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, entity) -> {
            if (state.is(ButcheryModBlocks.HOOK)) {
                Block.popResource(level, pos, new ItemStack(ButcheryModBlocks.HOOK));
            } else if (state.getBlock() instanceof ArthropodCarcassBlock arthropod) {
                if (!player.getAbilities().instabuild) arthropod.dropBroken(level, pos, state);
            } else if (state.getBlock() instanceof FishCarcassBlock.Squid squid) {
                if (!player.getAbilities().instabuild) squid.dropBroken(level, pos, state);
            } else if (state.is(ButcheryCompanions.SKINNED_CAT)) {
                int stage = state.getValue(AnimalPartsBlock.SKINNED_CAT_STAGE);
                if (stage >= 1 && stage <= 3) releaseRope(level, pos);
            } else {
                Livestock species = livestockForBlock(state);
                if (species != null) {
                    releaseRope(level, pos, state, species);
                    if (player.getAbilities().instabuild) return;
                    dropBrokenCarcass(level, pos, state, species);
                }
            }
        });
    }

    private static BlockState skinnedCatState(BlockState previous, int stage) {
        return ButcheryCompanions.SKINNED_CAT.defaultBlockState()
            .setValue(AnimalPartsBlock.FACING, previous.getValue(AnimalPartsBlock.FACING))
            .setValue(AnimalPartsBlock.SKINNED_CAT_STAGE, stage);
    }

    private static void cutSkinnedCat(ServerLevel level, BlockPos pos, BlockState state, Player player, ItemStack tool) {
        int stage = state.getValue(AnimalPartsBlock.SKINNED_CAT_STAGE);
        boolean hanging = stage >= 1 && stage <= 3;
        int cut = hanging ? stage : Math.max(1, stage - 3);
        boolean changed;
        if (cut == 3) {
            changed = level.removeBlock(pos, false);
            if (changed && hanging) releaseRope(level, pos);
        } else {
            changed = level.setBlockAndUpdate(pos, skinnedCatState(state, stage == 0 ? 5 : stage + 1));
        }
        if (!changed) return;
        int looting = enchantmentLevel(level, tool, Enchantments.LOOTING);
        dropCutLoot(level, pos, "skinned_cat_cut_" + cut + "_drop", looting);
        dropCutLoot(level, pos, "organs_drop_" + cut, looting);
        tool.hurtAndBreak(1, player, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
        level.levelEvent(2001, pos, Block.getId(state));
        level.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.NEUTRAL, 1, 1);
    }

    private static void dropBrokenCarcass(Level level, BlockPos pos, BlockState state, Livestock species) {
        if (!state.is(species.drained())) {
            Block.popResource(level, pos, new ItemStack(state.getBlock()));
            return;
        }
        int stage = state.getValue(species.stage(species.drained()));
        if (species.drained() instanceof AnimalPartsBlock.DrainedCat && stage > 1) return;
        if (isFrog(species) && stage >= 2) {
            Block.popResource(level, pos, new ItemStack(ButcheryAmphibious.METAL_TRAY));
            if (stage == 2) Block.popResource(level, pos, new ItemStack(species.drained()));
            return;
        }
        if (species == TURTLE && (stage == 8 || stage == 16)) {
            Block.popResource(level, pos, new ItemStack(ButcheryAmphibious.EMPTY_TURTLE_SHELL));
        } else {
            Item drop = stage <= 1 || (species == TURTLE && stage == 17)
                ? species.drained().asItem() : species.brokenMeat();
            Block.popResource(level, pos, new ItemStack(drop));
        }
    }

    private static InteractionResult hangCarcass(Player player, Level level, BlockPos pos, BlockState support,
            ItemStack stack, BlockState hanging) {
        boolean rope = support.is(ButcheryModBlocks.ROPE);
        int ropeStage = rope ? support.getValue(RopeBlock.BLOCKSTATE) : 0;
        if (ropeStage == 3 || ropeStage == 7 || !level.isEmptyBlock(pos.below())) {
            return InteractionResult.FAIL;
        }
        if (!level.isClientSide() && level.setBlockAndUpdate(pos.below(), hanging)) {
            stack.consume(1, player);
            if (rope) {
                level.setBlockAndUpdate(pos, support.setValue(RopeBlock.BLOCKSTATE, ropeStage + 1));
                var sound = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(id("butchery", "rope"));
                level.playSound(null, pos, sound, SoundSource.NEUTRAL, 0.5F, 1);
            } else {
                level.playSound(null, pos, SoundEvents.CHAIN_HIT, SoundSource.NEUTRAL, 1, 1);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static void releaseRope(net.minecraft.world.level.Level level, BlockPos pos, BlockState carcass, Livestock species) {
        int stage = carcass.getValue(species.stage(carcass.getBlock()));
        int lastHangingCut = species == TURTLE ? 8
            : species == CHICKEN || species == ZOMBIE_HORSE || species.drained() instanceof AnimalPartsBlock.DrainedAxolotl ? 4
            : species.drained() instanceof AnimalPartsBlock.DrainedCat ? 2
            : isFrog(species) ? 1 : 5;
        if ((stage < 1 || stage > lastHangingCut) && !(species == TURTLE && stage == 17)) return;
        releaseRope(level, pos);
    }

    static void releaseRope(net.minecraft.world.level.Level level, BlockPos pos) {
        BlockPos above = pos.above();
        BlockState rope = level.getBlockState(above);
        if (!rope.is(ButcheryModBlocks.ROPE)) return;
        int ropeStage = rope.getValue(RopeBlock.BLOCKSTATE);
        if (ropeStage != 0 && ropeStage != 4) level.setBlockAndUpdate(above, rope.setValue(RopeBlock.BLOCKSTATE, ropeStage - 1));
    }

    private static Livestock livestockForBlock(BlockState state) {
        for (Livestock species : LIVESTOCK) {
            if (state.is(species.carcass()) || state.is(species.drained())) return species;
        }
        return null;
    }

    public static void finishBleeding(BlockState state, ServerLevel level, BlockPos pos) {
        if (AcidProcessing.tick(state, level, pos)) return;
        Livestock species = livestockForBlock(state);
        if (species == null || !(level.getBlockEntity(pos) instanceof BleedingCarcassBlockEntity carcass)
            || !state.is(species.carcass()) || carcass.bleedingTicks() == 0
            || state.getValue(species.stage(species.carcass())) != 1) {
            return;
        }
        boolean firstTick = carcass.bleedingTicks() == bleedDuration(species);
        if (firstTick) {
            BloodSystem.placePuddle(level, pos);
            carcass.setBleedingTicks(carcass.bleedingTicks() - 40);
            level.scheduleTick(pos, state.getBlock(), 5);
            return;
        }
        int elapsed = carcass.bleedingTicks() % 45 == 5 ? 5 : 45;
        int remaining = Math.max(0, carcass.bleedingTicks() - elapsed);
        carcass.setBleedingTicks(remaining);
        if (remaining == 0) {
            level.setBlockAndUpdate(pos, species.hanging(species.drained(), state));
        } else {
            BloodSystem.collect(level, pos, collectionDepth(species), infected(species));
            level.sendParticles(ButcheryFabric.BLOOD_PARTICLE, pos.getX() + 0.5,
                pos.getY() - 0.6, pos.getZ() + 0.5, 1, 0, 0.1, 0, 0.1);
            level.scheduleTick(pos, state.getBlock(), 45);
        }
    }

    private static int bleedDuration(Livestock species) {
        return species == CHICKEN || species == OCELOT || species == BAT
            || species.drained() instanceof AnimalPartsBlock.DrainedCat ? 225 : 900;
    }

    private static boolean infected(Livestock species) {
        return species == ZOGLIN || species == ZOMBIE_HORSE;
    }

    private static int collectionDepth(Livestock species) {
        return bleedDuration(species) == 225 ? 5 : 16;
    }
    public static boolean dropCarcass(ServerLevel level, LivingEntity victim, net.minecraft.world.entity.Entity attacker) {
        if (victim.isBaby() || !(attacker instanceof LivingEntity living)) return false;
        Livestock species = livestockForVictim(victim);
        boolean skeletonHorse = victim.getType() == EntityType.SKELETON_HORSE;
        FishCarcassBlock fish = species == null && !skeletonHorse ? ButcheryFish.forVictim(victim) : null;
        ArthropodCarcassBlock arthropod = species == null && fish == null && !skeletonHorse
            ? ButcheryHostiles.forVictim(victim.getType()) : null;
        if (species == null && !skeletonHorse && fish == null && arthropod == null) return false;
        ItemStack weapon = living.getMainHandItem();
        if (!(attacker instanceof Animal) && !(attacker instanceof Monster)
            && !isCleaver(weapon) && enchantmentLevel(level, weapon, BUTCHERS_TOUCH) == 0) {
            return false;
        }
        if (fish != null) {
            victim.spawnAtLocation(level, new ItemStack(fish));
            return true;
        }
        String loot = skeletonHorse ? "skeleton_horse_carcass_loot" : arthropod != null ? arthropod.deathLoot() : species.deathLoot();
        var table = ResourceKey.create(Registries.LOOT_TABLE, id("butchery", "blocks/" + loot));
        for (ItemStack stack : level.getServer().reloadableRegistries().getLootTable(table)
                .getRandomItems(new LootParams.Builder(level).create(LootContextParamSets.EMPTY))) {
            victim.spawnAtLocation(level, stack);
        }
        return true;
    }

    private static Livestock livestockForVictim(LivingEntity victim) {
        if (ButcheryHostiles.isCreeper(victim.getType())) return CREEPER;
        if (victim instanceof Cat cat) {
            return cat.getVariant().unwrapKey().map(key -> CATS.get(key.location().getPath())).orElse(null);
        }
        if (victim instanceof Axolotl axolotl) {
            return switch (axolotl.getVariant()) {
                case LUCY -> PINK_AXOLOTL;
                case WILD -> BROWN_AXOLOTL;
                case GOLD -> GOLD_AXOLOTL;
                case CYAN -> CYAN_AXOLOTL;
                case BLUE -> BLUE_AXOLOTL;
            };
        }
        if (victim instanceof Frog frog) {
            String variant = frog.getVariant().unwrapKey().map(key -> key.location().getPath()).orElse("");
            return switch (variant) {
                case "cold", "cold_frog" -> GREEN_FROG;
                case "warm", "warm_frog" -> GRAY_FROG;
                default -> ORANGE_FROG;
            };
        }
        if (victim.getType() == EntityType.TURTLE) return TURTLE;
        if (victim instanceof Horse horse) {
            return switch (horse.getVariant()) {
                case BLACK -> BLACK_HORSE;
                case BROWN -> BROWN_HORSE;
                case CHESTNUT -> CHESTNUT_HORSE;
                case CREAMY -> CREAMY_HORSE;
                case DARK_BROWN -> DARK_BROWN_HORSE;
                case GRAY -> GRAY_HORSE;
                case WHITE -> WHITE_HORSE;
            };
        }
        if (victim instanceof Fox fox) return fox.getVariant() == Fox.Variant.SNOW ? SNOW_FOX : FOX;
        if (victim instanceof MushroomCow mooshroom) {
            return mooshroom.getVariant() == MushroomCow.Variant.BROWN ? BROWN_MOOSHROOM : RED_MOOSHROOM;
        }
        if (victim instanceof Llama llama) {
            return switch (llama.getVariant()) {
                case CREAMY -> CREAMY_LLAMA;
                case WHITE -> WHITE_LLAMA;
                case BROWN -> BROWN_LLAMA;
                case GRAY -> GRAY_LLAMA;
            };
        }
        if (victim.getType() == EntityType.GOAT) return GOAT;
        if (victim.getType() == EntityType.CAMEL) return CAMEL;
        if (victim.getType() == EntityType.DONKEY) return DONKEY;
        if (victim.getType() == EntityType.MULE) return MULE;
        if (victim.getType() == EntityType.DOLPHIN) return DOLPHIN;
        if (victim.getType() == EntityType.HOGLIN) return HOGLIN;
        if (victim.getType() == EntityType.OCELOT) return OCELOT;
        if (victim.getType() == EntityType.PANDA) return PANDA;
        if (victim.getType() == EntityType.POLAR_BEAR) return POLAR_BEAR;
        if (victim.getType() == EntityType.WOLF) return WOLF;
        if (victim.getType() == EntityType.ZOGLIN) return ZOGLIN;
        if (victim.getType() == EntityType.ZOMBIE_HORSE) return ZOMBIE_HORSE;
        if (victim.getType() == EntityType.BAT) return BAT;
        if (victim instanceof Cow) return COW;
        if (victim instanceof Pig) return PIG;
        if (victim instanceof Sheep) return SHEEP;
        if (victim instanceof Chicken) return CHICKEN;
        if (victim instanceof Rabbit) return RABBIT;
        return null;
    }
    static int enchantmentLevel(ServerLevel level, ItemStack tool, ResourceKey<Enchantment> key) {
        return level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key)
            .map(holder -> net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(holder, tool))
            .orElse(0);
    }

    static void dropCutLoot(ServerLevel level, BlockPos pos, String name, int looting) {
        if (name == null) return;
        drop(level, pos, name);
        if (looting >= 1 && looting <= 3) {
            for (int roll = 0; roll < (int) Mth.nextDouble(level.getRandom(), 0, looting); roll++) {
                drop(level, pos, name);
            }
        }
    }

    static void drop(ServerLevel level, BlockPos pos, String name) {
        if (name == null) return;
        var table = ResourceKey.create(Registries.LOOT_TABLE, id("butchery", "blocks/" + name));
        for (ItemStack stack : level.getServer().reloadableRegistries().getLootTable(table)
                .getRandomItems(new LootParams.Builder(level).create(LootContextParamSets.EMPTY))) {
            Block.popResource(level, pos, stack);
        }
    }

    static boolean isCleaver(ItemStack stack) {
        return stack.is(CLEAVERS) || stack.is(FORGE_CLEAVERS);
    }

    private static ResourceLocation id(String namespace, String path) {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }
}








