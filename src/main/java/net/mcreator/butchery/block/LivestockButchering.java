package net.mcreator.butchery.block;

import net.mcreator.butchery.config.ButcheryConfig;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.mcreator.butchery.init.ButcheryRemainingCreatures;
import net.mcreator.butchery.init.ButcheryProgress;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ResolvableProfile;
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
import net.mcreator.butchery.init.ButcheryUndead;
import net.mcreator.butchery.init.ButcheryHumanoids;
import net.mcreator.butchery.init.ButcherySkeletons;
import net.mcreator.butchery.init.ButcheryWildHostiles;
import net.mcreator.butchery.init.ButcheryWorkshop;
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
    private static final TagKey<Block> HEADS = headTag("heads");
    private static final TagKey<Block> UNBREAKABLE_HEADS = headTag("unbreakable_heads");
    private static final TagKey<Block> SPIDER_HEADS = headTag("spider_head");
    private static final TagKey<Block> SKULLS = headTag("skulls");
    private static final TagKey<Block> EYELESS_HEADS = headTag("eyeless_head");
    private static final TagKey<Block> SKULLLESS_HEADS = headTag("skullless_head");
    private static final TagKey<Block> ICE_SKULLS = headTag("ice_skull");
    private static final TagKey<Block> WITHER_SKULLS = headTag("wither_skull");
    private static final TagKey<Block> IRON_HEADS = headTag("iron_heads");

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
            int hangingStage = block != drained ? 1 : this == TURTLE ? 17
                : this == STRIDER ? 7 : this == SNIFFER ? 5 : 1;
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
    private static final Livestock VILLAGER = humanoid("villager", "villager", "villager_corpse_loot", ButcheryHumanoids.VILLAGER, ButcheryModItems.RAW_EVOKER_MEAT);
    private static final Livestock ZOMBIE_VILLAGER = humanoid("zombie_villager", "zombie_villager", "zombie_villager_corpse_loot", ButcheryHumanoids.ZOMBIE_VILLAGER, Items.ROTTEN_FLESH);
    private static final Livestock PIGLIN = humanoid("piglin", "piglin", "piglin_corpse_loot", ButcheryHumanoids.PIGLIN, Items.PORKCHOP);
    private static final Livestock PIGLIN_BRUTE = humanoid("piglin_brute", "piglin_brute", "piglin_brute_carcass_loot", ButcheryHumanoids.PIGLIN_BRUTE, Items.PORKCHOP);
    private static final Livestock ZOMBIFIED_PIGLIN = humanoid("zombified_piglin", "zombie_piglin", "zombie_piglin_corpse_loot", ButcheryHumanoids.ZOMBIFIED_PIGLIN, Items.ROTTEN_FLESH);
    private static final Livestock EVOKER = humanoid("evoker", "evoker", "evoker_carcass_loot", ButcheryHumanoids.EVOKER, ButcheryModItems.RAW_EVOKER_MEAT);
    private static final Livestock PILLAGER = humanoid("pillager", "pillager", "pillager_corpse_loot", ButcheryHumanoids.PILLAGER, ButcheryModItems.RAW_PILLAGER_MEAT);
    private static final Livestock VINDICATOR = humanoid("vindicator", "vindicator", "vindicator_corpse_loot", ButcheryHumanoids.VINDICATOR, ButcheryModItems.RAW_VINDICATOR_MEAT);
    private static final Livestock ZOMBIE = new Livestock("zombie", "zombie", ButcheryUndead.ZOMBIE, Items.ROTTEN_FLESH);
    private static final Livestock HUSK = new Livestock("husk", "husk", ButcheryUndead.HUSK, Items.ROTTEN_FLESH);
    private static final Livestock DROWNED = new Livestock("drowned", "drowned", ButcheryUndead.DROWNED, Items.ROTTEN_FLESH);
    private static final Livestock WITCH = humanoid("witch", "witch", "witch_corpse_loot", ButcheryWildHostiles.WITCH, ButcheryModItems.RAW_WITCH_MEAT);
    private static final Livestock GUARDIAN = new Livestock("guardian", "guardian", ButcheryWildHostiles.GUARDIAN, ButcheryModItems.RAW_GUARDIAN_MEAT);
    private static final Livestock PHANTOM = new Livestock("phantom", "phantom", ButcheryWildHostiles.PHANTOM, Items.PHANTOM_MEMBRANE);
    private static final Livestock CREEPER = new Livestock("creeper", "creeper", ButcheryHostiles.CREEPER, ButcheryModItems.RAW_CREEPER_STEAK);
    private static final Livestock STRIDER = new Livestock("strider", "strider", ButcheryRemainingCreatures.STRIDER, ButcheryModItems.RAW_STRIDER_MEAT);
    private static final Livestock SNIFFER = new Livestock("sniffer", "sniffer", ButcheryRemainingCreatures.SNIFFER, ButcheryModItems.RAW_SNIFFER_STEAK);
    private static final Livestock PLAYER = humanoid("player", "player", "player_corpse_loot",
        ButcheryRemainingCreatures.PLAYER, ButcheryModItems.RAWHUMANMEAT);
    private static final List<Cut> PLAYER_GROUND_CUTS = List.of(
        playerCut(11, "head"), playerCut(12, "arm"), playerCut(13, "arm"), playerCut(14, "chest_skin"),
        playerCut(15, "heart"), playerCut(16, "stomach"), playerCut(17, "liver"), playerCut(19, "intestine"),
        playerCut(18, "body"), playerCut(-1, "leg"));
    private static final List<Cut> PLAYER_HANGING_CUTS = List.of(
        playerCut(2, "head"), playerCut(3, "arm"), playerCut(4, "arm"), playerCut(5, "leg"),
        playerCut(6, "leg"), playerCut(7, "chest_skin"), playerCut(8, "heart"), playerCut(9, "stomach"),
        playerCut(10, "liver"), playerCut(20, "intestine"), playerCut(-1, "body"));

    private static Cut playerCut(int next, String part) {
        return new Cut(next, false, "player_" + part + "_drop", null);
    }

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
        PINK_AXOLOTL, BLUE_AXOLOTL, CYAN_AXOLOTL, GOLD_AXOLOTL, BROWN_AXOLOTL, GRAY_FROG, GREEN_FROG, ORANGE_FROG, TURTLE, CREEPER, ZOMBIE, HUSK, DROWNED,
        VILLAGER, ZOMBIE_VILLAGER, PIGLIN, PIGLIN_BRUTE, ZOMBIFIED_PIGLIN, EVOKER, PILLAGER, VINDICATOR, WITCH, GUARDIAN, PHANTOM,
        STRIDER, SNIFFER, PLAYER)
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

    private static Livestock humanoid(String family, String cuts, String deathTable, ButcheryWildlife.Parts parts, Item brokenDrop) {
        return new Livestock(family, cuts, deathTable, parts.raw(), parts.drained(), brokenDrop);
    }

    private record Cut(int nextState, boolean skinning, String meat, String organs) {}

    private static Cut cutForState(Livestock species, int state) {
        if (species == PLAYER) {
            if (state == 0) return PLAYER_GROUND_CUTS.getFirst();
            if (state <= 10 || state == 20) return PLAYER_HANGING_CUTS.get(state == 20 ? 10 : state - 1);
            return PLAYER_GROUND_CUTS.get(state == 18 ? 9 : state == 19 ? 8 : state - 10);
        }
        if (species == SNIFFER) {
            int part = state % 5;
            return switch (part) {
                case 0 -> new Cut(state + 1, false, "sniffer_head_drop", null);
                case 1 -> new Cut(state + 1, true, "sniffer_fur_drop", null);
                default -> new Cut(part == 4 ? -1 : state + 1, false, "sniffer_cut_" + (part - 1) + "_drop",
                    "organs_drop_" + (part - 1));
            };
        }
        if (species == STRIDER) {
            return switch (state) {
                case 0 -> new Cut(4, false, "strider_cut_1_drop", "organs_drop_1");
                case 4 -> new Cut(5, false, "strider_cut_2_drop", "organs_drop_2");
                case 5 -> new Cut(6, false, null, "organs_drop_3");
                case 6 -> new Cut(-1, false, "strider_cut_3_drop", null);
                case 7 -> new Cut(1, false, "strider_cut_1_drop", null);
                case 1 -> new Cut(2, false, "strider_cut_2_drop", "organs_drop_3");
                case 2 -> new Cut(3, false, null, "organs_drop_2");
                default -> new Cut(-1, false, "strider_cut_3_drop", "organs_drop_1");
            };
        }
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
        if (species == PHANTOM) {
            if (state <= 1) return new Cut(state == 0 ? 8 : 2, false, "phantom_head_drop", null);
            if (state == 6 || state == 13) return new Cut(-1, false, "phantom_cut_" + (state == 6 ? 5 : 6) + "_drop", null);
            int cut = state < 8 ? state - 1 : state - 7;
            return new Cut(state + 1, false, "phantom_cut_" + (cut == 5 ? 4 : cut) + "_drop", null);
        }
        if (species == GUARDIAN) {
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 5 : 2, false, "guardian_spike_drop", null);
                case 2, 5 -> new Cut(state + 1, false, "guardian_cut_1_drop", state == 2 ? "organs_drop_1" : null);
                case 3, 6 -> new Cut(state + 1, false, "guardian_cut_2_drop", "organs_drop_2");
                default -> new Cut(-1, false, "guardian_cut_3_drop", "organs_drop_3");
            };
        }
        if (hasClothingStage(species)) {
            String family = species.cutKey();
            String clothing = family + (species == PIGLIN_BRUTE ? "_armor_drop" : "_skin_drop");
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 6 : 2, false, family + "_head_drop", null);
                case 2, 6 -> new Cut(state + 1, true, clothing, null);
                case 3, 7 -> new Cut(state + 1, false, family + "_cut_1_drop", null);
                case 4, 8 -> new Cut(state + 1, false, meatCut(species, 2, state == 4), null);
                default -> new Cut(-1, false, meatCut(species, 3, state == 5), null);
            };
        }
        if (hasFourCutStages(species)) {
            String family = species.cutKey();
            return switch (state) {
                case 0, 1 -> new Cut(state == 0 ? 5 : 2, false, family + "_head_drop", null);
                case 2, 5 -> new Cut(state + 1, false, family + "_cut_1_drop", species == ZOMBIE_HORSE ? "rotten_organ_drop_1" : null);
                case 3, 6 -> new Cut(state + 1, false, meatCut(species, 2, state == 3), species == ZOMBIE_HORSE ? "rotten_organ_drop_2" : null);
                default -> new Cut(-1, false, meatCut(species, 3, state == 4), species == ZOMBIE_HORSE ? "rotten_organ_drop_3" : null);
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

    private static String meatCut(Livestock species, int cut, boolean hanging) {
        String suffix = "_cut_" + cut + "_drop";
        if (hanging && species == PIGLIN) return "piglin_hanging" + suffix;
        if (hanging && species == PIGLIN_BRUTE) return "hanging_piglin_brute" + suffix;
        return species.cutKey() + suffix;
    }

    public static void initialize() {
        ServerLivingEntityEvents.AFTER_DEATH.register((victim, source) -> {
            if (!(victim instanceof ServerPlayer deceased) || !ButcheryConfig.playerCorpsesEnabled()) return;
            ServerLevel level = deceased.serverLevel();
            if (!qualifiesForCarcass(level, source.getEntity())) return;
            ItemStack carcass = new ItemStack(PLAYER.carcass());
            carcass.set(DataComponents.PROFILE, new ResolvableProfile(deceased.getGameProfile()));
            deceased.spawnAtLocation(level, carcass);
        });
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
                var sausage = ButcheryWorkshop.sausageFor(stack.getItem());
                if (sausage != null) return hangSausage(player, level, pos, state, stack, sausage);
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
                BlockState enderman = EndermanCarcassBlock.hanging(stack, state.getValue(HookBlock.FACING));
                if (enderman != null) return hangCarcass(player, level, pos, state, stack, enderman);
                Livestock species = LIVESTOCK.stream()
                    .filter(candidate -> stack.is(candidate.carcass().asItem()) || stack.is(candidate.drained().asItem()))
                    .findFirst().orElse(null);
                if (species == null) return InteractionResult.PASS;
                Block block = stack.is(species.carcass().asItem()) ? species.carcass() : species.drained();
                return hangCarcass(player, level, pos, state, stack, species.hanging(block, state));
            }
            if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
            if (state.getBlock() instanceof FinalCarcassBlock carcass) return carcass.cut(level, pos, state, player, stack);
            if (state.getBlock() instanceof ArthropodCarcassBlock arthropod) {
                return arthropod.interact(level, pos, state, player, stack);
            }
            String headLoot = headBreakdownLoot(state);
            if (headLoot != null && (stack.is(HAMMERS) || stack.is(FORGE_HAMMERS))) {
                if (level instanceof ServerLevel server && level.mayInteract(player, pos) && server.destroyBlock(pos, false)) {
                    Item mask = ButcheryHumanoids.maskFor(state.getBlock());
                    if (mask != null) Block.popResource(server, pos, new ItemStack(mask));
                    drop(server, pos, headLoot);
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
            var enderman = EndermanCarcassBlock.interact(level, pos, state, player, stack);
            if (enderman != InteractionResult.PASS) return enderman;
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
                boolean canCut = cut.skinning() ? isSkinningKnife(stack) : isCleaver(stack);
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
                    ButcheryProgress.award(player, cut.skinning() ? "skininthe_game" : "cut_abovethe_rest");
                    if (cut.nextState() < 0) ButcheryProgress.award(player, "every_part_counts");
                    if (!cut.skinning()) soilApron(player);
                    server.levelEvent(2001, pos, Block.getId(state));
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.NEUTRAL, 1, 1);
                    int looting = stage <= 1 ? 0 : enchantmentLevel(server, stack, Enchantments.LOOTING);
                    if (species == CHICKEN && state.getValue(species.stage(species.drained())) == 4) {
                        dropCutLoot(server, pos, FarmersDelightCompat.chickenLoot("chicken_cut_1_drop"), looting);
                    }
                    String meat = species == CHICKEN ? FarmersDelightCompat.chickenLoot(cut.meat()) : cut.meat();
                    dropCutLoot(server, pos, meat, looting);
                    dropCutLoot(server, pos, cut.organs(), looting);
                    if (species == GUARDIAN && stage == 6) dropCutLoot(server, pos, "organs_drop_1", looting);
                    if (dropsOrgansTogether(species, stage)) {
                        String organs = infected(species) || species == HUSK || species == DROWNED
                            ? "rotten_organ_drop_" : "organs_drop_";
                        for (int organ = 1; organ <= 3; organ++) {
                            dropCutLoot(server, pos, organs + organ, looting);
                        }
                    }
                    if (isFrog(species) && stage == 6) {
                        dropCutLoot(server, pos, "organs_drop_3", looting);
                    }
                }
                return InteractionResult.SUCCESS;
            }
            if (state.is(species.carcass()) && isCleaver(stack)) {
                if (state.getValue(species.stage(species.carcass())) != 1) return InteractionResult.PASS;
                if (level instanceof ServerLevel server
                    && server.mayInteract(player, pos)
                    && server.getBlockEntity(pos) instanceof BleedingCarcassBlockEntity carcass
                    && carcass.bleedingTicks() == 0) {
                    boolean instant = ButcheryConfig.enabled("instant_bleed", false);
                    if (instant) {
                        if (!drain(server, pos, state, species, carcass)) return InteractionResult.FAIL;
                        if (species != HUSK) BloodSystem.placePuddle(server, pos);
                    } else {
                        carcass.setBleedingTicks(bleedDuration(species));
                        server.scheduleTick(pos, state.getBlock(), 40);
                    }
                    ButcheryProgress.award(player, "first_blood");
                    soilApron(player);
                    if (species == HUSK) HuskSandBlock.deposit(server, pos);
                    else BloodSystem.collect(server, pos, collectionDepth(species), infected(species),
                        instant ? 1000 : 50);
                    server.playSound(null, pos, SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.NEUTRAL, 1, 1);
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.NEUTRAL, 1, 1);
                    var particle = species == HUSK ? ButcheryFabric.SANDPARTICLE : ButcheryFabric.BLOOD_PARTICLE;
                    server.sendParticles(particle, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 7, 0.15, 0.25, 0.15, 0);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });

        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, entity) -> {
            EndermanCarcassBlock.broken(level, pos, state, player);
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
                    dropBrokenCarcass(level, pos, state, species, entity);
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

    private static void dropBrokenCarcass(Level level, BlockPos pos, BlockState state, Livestock species,
            net.minecraft.world.level.block.entity.BlockEntity entity) {
        if (species == SNIFFER && state.is(species.carcass())) return;
        if (!state.is(species.drained())) {
            Block.popResource(level, pos, carcassStack(state.getBlock(), entity));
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
            boolean intact = species == SNIFFER ? stage == 0 || stage == 5 : species == STRIDER ? stage == 0 || stage == 7
                : stage <= 1 || species == TURTLE && stage == 17;
            Block.popResource(level, pos, intact ? carcassStack(species.drained(), entity) : new ItemStack(species.brokenMeat()));
        }
    }

    private static ItemStack carcassStack(Block block, net.minecraft.world.level.block.entity.BlockEntity entity) {
        ItemStack stack = new ItemStack(block);
        if (entity instanceof AnimalPartsBlock.CarcassData data && data.profile() != null) {
            stack.set(DataComponents.PROFILE, data.profile());
        }
        return stack;
    }

    private static InteractionResult hangSausage(Player player, Level level, BlockPos supportPos, BlockState support,
            ItemStack stack, WorkshopFixtures.Sausage sausage) {
        BlockPos pos = supportPos.below();
        if (!level.mayInteract(player, pos)) return InteractionResult.FAIL;
        BlockState state = level.getBlockState(pos);
        var stage = WorkshopFixtures.SAUSAGE_STAGE;
        BlockState next;
        if (state.isAir()) {
            next = sausage.defaultBlockState().setValue(AnimalPartsBlock.FACING, support.getValue(HookBlock.FACING));
        } else if (state.is(sausage) && state.getValue(stage) < 2) {
            next = state.setValue(stage, state.getValue(stage) + 1);
        } else {
            return InteractionResult.FAIL;
        }
        if (level instanceof ServerLevel && level.setBlockAndUpdate(pos, next)) {
            stack.consume(1, player);
            level.playSound(null, supportPos, SoundEvents.CHAIN_HIT, SoundSource.NEUTRAL, 0.5F, 1);
        }
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult hangCarcass(Player player, Level level, BlockPos pos, BlockState support,
            ItemStack stack, BlockState hanging) {
        boolean rope = support.is(ButcheryModBlocks.ROPE);
        int ropeStage = rope ? support.getValue(RopeBlock.BLOCKSTATE) : 0;
        if (ropeStage == 3 || ropeStage == 7 || !level.isEmptyBlock(pos.below())) {
            return InteractionResult.FAIL;
        }
        if (!level.isClientSide() && level.setBlockAndUpdate(pos.below(), hanging)) {
            if (level.getBlockEntity(pos.below()) instanceof AnimalPartsBlock.CarcassData data && stack.has(DataComponents.PROFILE)) {
                data.setProfile(stack.get(DataComponents.PROFILE));
            }
            stack.consume(1, player);
            ButcheryProgress.award(player, "hangingaround");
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
        if (species == SNIFFER || species == STRIDER || species == PLAYER) {
            boolean hanging = carcass.is(species.carcass()) ? stage == 1
                : species == SNIFFER ? stage >= 5 : species == STRIDER ? stage == 7 || stage >= 1 && stage <= 3
                : stage == 20 || stage >= 1 && stage <= 10;
            if (hanging) releaseRope(level, pos);
            return;
        }
        int lastHangingCut = species == TURTLE ? 8 : species == PHANTOM ? 6
            : species == CHICKEN || hasFourCutStages(species) || species.drained() instanceof AnimalPartsBlock.DrainedAxolotl ? 4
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

    static ButcheryHint hint(BlockState state) {
        if (state.is(ButcheryCompanions.SKINNED_CAT)) return ButcheryHint.CLEAVER;
        Livestock species = livestockForBlock(state);
        if (species == null) return null;
        int stage = state.getValue(species.stage(state.getBlock()));
        if (state.is(species.carcass())) return stage == 1 ? ButcheryHint.BLEED : ButcheryHint.HANG;
        if (isFrog(species) && stage < 2) return ButcheryHint.TRAY;
        return cutForState(species, stage).skinning() ? ButcheryHint.SKINNING : ButcheryHint.CLEAVER;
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
            if (species != HUSK) BloodSystem.placePuddle(level, pos);
            carcass.setBleedingTicks(carcass.bleedingTicks() - 40);
            level.scheduleTick(pos, state.getBlock(), 5);
            return;
        }
        int elapsed = carcass.bleedingTicks() % 45 == 5 ? 5 : 45;
        int remaining = Math.max(0, carcass.bleedingTicks() - elapsed);
        carcass.setBleedingTicks(remaining);
        if (remaining == 0) {
            drain(level, pos, state, species, carcass);
        } else {
            if (species == HUSK) HuskSandBlock.deposit(level, pos);
            else BloodSystem.collect(level, pos, collectionDepth(species), infected(species));
            var particle = species == HUSK ? ButcheryFabric.SANDPARTICLE : ButcheryFabric.BLOOD_PARTICLE;
            level.sendParticles(particle, pos.getX() + 0.5,
                pos.getY() - 0.6, pos.getZ() + 0.5, 1, 0, 0.1, 0, 0.1);
            level.scheduleTick(pos, state.getBlock(), 45);
        }
    }

    private static boolean drain(ServerLevel level, BlockPos pos, BlockState state, Livestock species,
            BleedingCarcassBlockEntity carcass) {
        ResolvableProfile profile = carcass instanceof AnimalPartsBlock.CarcassData data ? data.profile() : null;
        if (!level.setBlockAndUpdate(pos, species.hanging(species.drained(), state))) return false;
        if (profile != null && level.getBlockEntity(pos) instanceof AnimalPartsBlock.CarcassData data) data.setProfile(profile);
        return true;
    }

    private static int bleedDuration(Livestock species) {
        return species == CHICKEN || species == OCELOT || species == BAT
            || species.drained() instanceof AnimalPartsBlock.DrainedCat ? 225 : 900;
    }

    private static boolean infected(Livestock species) {
        return species == ZOGLIN || species == ZOMBIE_HORSE || species == ZOMBIE
            || species == ZOMBIE_VILLAGER || species == ZOMBIFIED_PIGLIN;
    }

    private static boolean hasFourCutStages(Livestock species) {
        return species == ZOMBIE_HORSE || species.drained() instanceof AnimalPartsBlock.DrainedFourCuts;
    }

    private static boolean hasClothingStage(Livestock species) {
        return species == PIGLIN_BRUTE || species == EVOKER || species == PILLAGER || species == VINDICATOR || species == WITCH;
    }

    private static boolean dropsOrgansTogether(Livestock species, int stage) {
        if (hasClothingStage(species)) return stage == 5 || stage == 8;
        return species != GUARDIAN && species != STRIDER
            && species.drained() instanceof AnimalPartsBlock.DrainedFourCuts && (stage == 4 || stage == 6);
    }

    private static int collectionDepth(Livestock species) {
        return bleedDuration(species) == 225 ? 5 : 16;
    }
    public static boolean dropCarcass(ServerLevel level, LivingEntity victim, net.minecraft.world.entity.Entity attacker) {
        if (victim.isBaby()) return false;
        Livestock species = livestockForVictim(victim);
        boolean skeletonHorse = victim.getType() == EntityType.SKELETON_HORSE;
        boolean enderman = ButcheryUndead.matches(victim.getType(), EntityType.ENDERMAN, "enderman");
        AnimalSkeletonBlock.Corpse boneCorpse = ButcherySkeletons.corpseForVictim(victim.getType());
        FishCarcassBlock fish = species == null && !skeletonHorse ? ButcheryFish.forVictim(victim) : null;
        ArthropodCarcassBlock arthropod = species == null && fish == null && !skeletonHorse
            ? ButcheryHostiles.forVictim(victim.getType()) : null;
        String remainingLoot = ButcheryRemainingCreatures.deathLoot(victim);
        if (species == null && !skeletonHorse && fish == null && arthropod == null && boneCorpse == null && !enderman
                && remainingLoot == null) return false;
        if (!ButcheryConfig.carcassEnabled(victim.getType()) || !qualifiesForCarcass(level, attacker)
                || victim instanceof MushroomCow cow && !ButcheryConfig.mooshroomEnabled(cow)) return false;
        if (fish != null) {
            victim.spawnAtLocation(level, new ItemStack(fish));
            return true;
        }
        String loot = remainingLoot != null ? remainingLoot : skeletonHorse ? "skeleton_horse_carcass_loot" : enderman ? "enderman_carcass_loot"
            : boneCorpse != null ? boneCorpse.family() + "_corpse_loot"
            : arthropod != null ? arthropod.deathLoot() : species.deathLoot();
        var table = ResourceKey.create(Registries.LOOT_TABLE, id("butchery", "blocks/" + loot));
        for (ItemStack stack : level.getServer().reloadableRegistries().getLootTable(table)
                .getRandomItems(new LootParams.Builder(level).create(LootContextParamSets.EMPTY))) {
            victim.spawnAtLocation(level, stack);
        }
        return true;
    }

    public static boolean qualifiesForCarcass(ServerLevel level, net.minecraft.world.entity.Entity attacker) {
        if (!ButcheryConfig.specificTools() || attacker instanceof Animal || attacker instanceof Monster) return true;
        ItemStack weapon = attacker instanceof LivingEntity living ? living.getMainHandItem() : ItemStack.EMPTY;
        return isCleaver(weapon) || enchantmentLevel(level, weapon, BUTCHERS_TOUCH) != 0;
    }

    private static void soilApron(Player player) {
        var slot = net.minecraft.world.entity.EquipmentSlot.CHEST;
        ItemStack armor = player.getItemBySlot(slot);
        if (armor.is(ButcheryModItems.BUTCHERS_APRON_CHESTPLATE)) {
            player.setItemSlot(slot, armor.transmuteCopy(ButcheryModItems.BLOODY_BUTCHERS_APRON_CHESTPLATE, 1));
        }
    }

    private static Livestock livestockForVictim(LivingEntity victim) {
        var type = victim.getType();
        if (ButcheryUndead.matches(type, EntityType.WITCH, "witch")) return WITCH;
        if (ButcheryUndead.matches(type, EntityType.PHANTOM, "phantom")) return PHANTOM;
        if (type != EntityType.ELDER_GUARDIAN && ButcheryUndead.matches(type, EntityType.GUARDIAN, "guardian")) return GUARDIAN;
        if (ButcheryUndead.matches(type, EntityType.HUSK, "husk")) return HUSK;
        if (ButcheryUndead.matches(type, EntityType.DROWNED, "drowned")) return DROWNED;
        if (ButcheryUndead.matches(type, EntityType.ZOMBIE_VILLAGER, "zombie_villager")) return ZOMBIE_VILLAGER;
        if (ButcheryUndead.matches(type, EntityType.ZOMBIFIED_PIGLIN, "zombified_piglin")) return ZOMBIFIED_PIGLIN;
        if (ButcheryUndead.matches(type, EntityType.PIGLIN_BRUTE, "piglin_brute")) return PIGLIN_BRUTE;
        if (ButcheryUndead.matches(type, EntityType.PIGLIN, "piglin")) return PIGLIN;
        if (ButcheryUndead.matches(type, EntityType.EVOKER, "evoker")) return EVOKER;
        if (ButcheryUndead.matches(type, EntityType.PILLAGER, "pillager")) return PILLAGER;
        if (ButcheryUndead.matches(type, EntityType.VINDICATOR, "vindicator")) return VINDICATOR;
        if (ButcheryUndead.matches(type, EntityType.VILLAGER, "villager")
                || ButcheryUndead.matches(type, EntityType.WANDERING_TRADER, "wandering_trader")) return VILLAGER;
        if (ButcheryUndead.matches(type, EntityType.ZOMBIE, "zombie")) return ZOMBIE;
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
        if (type == EntityType.STRIDER) return STRIDER;
        if (type == EntityType.SNIFFER) return SNIFFER;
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
    static boolean isSkinningKnife(ItemStack stack) {
        return stack.is(SKINNING_KNIVES) || stack.is(FORGE_SKINNING_KNIVES);
    }

    static int enchantmentLevel(ServerLevel level, ItemStack tool, ResourceKey<Enchantment> key) {
        if (key.equals(Enchantments.LOOTING) && !ButcheryConfig.enabled("looting_enchantment", true)) return 0;
        return level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key)
            .map(holder -> net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(holder, tool))
            .orElse(0);
    }

    static void dropCutLoot(ServerLevel level, BlockPos pos, String name, int looting) {
        if (name == null || !ButcheryConfig.enabled("organs", true) && isOrganLoot(name)) return;
        drop(level, pos, name);
        if (looting >= 1 && looting <= 3) {
            for (int roll = 0; roll < (int) Mth.nextDouble(level.getRandom(), 0, looting); roll++) {
                drop(level, pos, name);
            }
        }
    }

    private static boolean isOrganLoot(String table) {
        return table.startsWith("organs_drop_") || table.startsWith("end_organs_drop_") || table.startsWith("rotten_organ_drop_")
            || switch (table) {
                case "frog_heart_drop", "player_heart_drop", "player_intestine_drop", "player_stomach_drop", "player_liver_drop" -> true;
                default -> false;
            };
    }

    private static TagKey<Block> headTag(String path) {
        return TagKey.create(Registries.BLOCK, id("butchery", path));
    }

    static String headBreakdownLoot(BlockState state) {
        if ((state.is(HEADS) || ButcheryHumanoids.isHead(state.getBlock()))
                && !state.is(UNBREAKABLE_HEADS) && !state.is(EYELESS_HEADS) && !state.is(SKULLLESS_HEADS)) {
            return "head_breakdown";
        }
        if (state.is(SKULLS)) return "skulls_breakdown";
        if (state.is(EYELESS_HEADS)) return "eyeless_head_breakdown";
        if (state.is(SKULLLESS_HEADS)) return "skullless_head_breakdown";
        if (state.is(ICE_SKULLS)) return "ice_skull_breakdown";
        if (state.is(WITHER_SKULLS)) return "wither_skull_breakdown";
        if (state.is(IRON_HEADS)) return "iron_heads_breakdown";
        if (state.is(SPIDER_HEADS)) return "spider_eyes_drop";
        return null;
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










