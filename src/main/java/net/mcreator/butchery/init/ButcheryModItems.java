package net.mcreator.butchery.init;

import net.mcreator.butchery.item.RemnantFoodItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import java.util.function.Function;

import net.mcreator.butchery.ButcheryFabric;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.mcreator.butchery.item.DisguiseArmorItem;
import net.minecraft.world.item.Items;
import net.mcreator.butchery.item.AllblackcatfurItem;
import net.mcreator.butchery.item.AnimalfatItem;
import net.mcreator.butchery.item.BatskinItem;
import net.mcreator.butchery.item.BatwingItem;
import net.mcreator.butchery.item.BeewingItem;
import net.mcreator.butchery.item.BirdfootItem;
import net.mcreator.butchery.item.BlackcatfurItem;
import net.mcreator.butchery.item.BlackhorseskinItem;
import net.mcreator.butchery.item.BonecleaverItem;
import net.mcreator.butchery.item.BonehacksawItem;
import net.mcreator.butchery.item.BonehammerItem;
import net.mcreator.butchery.item.BoneskinningknifeItem;
import net.mcreator.butchery.item.BottleofbloodItem;
import net.mcreator.butchery.item.BrokenwishboneItem;
import net.mcreator.butchery.item.BrownhorseskinItem;
import net.mcreator.butchery.item.BrownllamaskinItem;
import net.mcreator.butchery.item.BrownmooshroomskinItem;
import net.mcreator.butchery.item.ButcherspapersItem;
import net.mcreator.butchery.item.CalamariItem;
import net.mcreator.butchery.item.CalicocatfurItem;
import net.mcreator.butchery.item.CamelskinItem;
import net.mcreator.butchery.item.ChestnuthorseskinItem;
import net.mcreator.butchery.item.CookedbatmeatItem;
import net.mcreator.butchery.item.CookedbeebackmeatItem;
import net.mcreator.butchery.item.CookedbeefminceItem;
import net.mcreator.butchery.item.CookedbloodsausageItem;
import net.mcreator.butchery.item.CookedblueaxolotlfilletItem;
import net.mcreator.butchery.item.CookedbrownaxolotlfilletItem;
import net.mcreator.butchery.item.CookedcamelmeatItem;
import net.mcreator.butchery.item.CookedcatmeatItem;
import net.mcreator.butchery.item.CookedcavespiderlegItem;
import net.mcreator.butchery.item.CookedchickenlegItem;
import net.mcreator.butchery.item.CookedchickenwingItem;
import net.mcreator.butchery.item.CookedchucksteakItem;
import net.mcreator.butchery.item.CookedcodfilletItem;
import net.mcreator.butchery.item.CookedcreeperlegItem;
import net.mcreator.butchery.item.CookedcreepersteakItem;
import net.mcreator.butchery.item.CookedcyanaxolotlfilletItem;
import net.mcreator.butchery.item.CookeddolphinmeatItem;
import net.mcreator.butchery.item.CookeddonkeysteakItem;
import net.mcreator.butchery.item.CookedDragonMeatItem;
import net.mcreator.butchery.item.CookedelderguardianmeatItem;
import net.mcreator.butchery.item.CookedendermanintestinesItem;
import net.mcreator.butchery.item.CookedendermankidneyItem;
import net.mcreator.butchery.item.CookedendermanliverItem;
import net.mcreator.butchery.item.CookedendermanlungsItem;
import net.mcreator.butchery.item.CookedendermansteakItem;
import net.mcreator.butchery.item.CookedendermanstomachItem;
import net.mcreator.butchery.item.CookedevokermeatItem;
import net.mcreator.butchery.item.CookedfoxmeatItem;
import net.mcreator.butchery.item.CookedgoldaxolotlfilletItem;
import net.mcreator.butchery.item.CookedgrayfroglegItem;
import net.mcreator.butchery.item.CookedgreenfroglegItem;
import net.mcreator.butchery.item.CookedguardianmeatItem;
import net.mcreator.butchery.item.CookedhamItem;
import net.mcreator.butchery.item.CookedheartItem;
import net.mcreator.butchery.item.CookedhoglinchunkItem;
import net.mcreator.butchery.item.CookedhorsemeatItem;
import net.mcreator.butchery.item.CookedhumanmeatItem;
import net.mcreator.butchery.item.CookedkidneyItem;
import net.mcreator.butchery.item.CookedlambloinItem;
import net.mcreator.butchery.item.CookedlambminceItem;
import net.mcreator.butchery.item.CookedlambribItem;
import net.mcreator.butchery.item.CookedlambshoulderItem;
import net.mcreator.butchery.item.CookedlambsirloinItem;
import net.mcreator.butchery.item.CookedlegoflambItem;
import net.mcreator.butchery.item.CookedliverItem;
import net.mcreator.butchery.item.CookedllamasteakItem;
import net.mcreator.butchery.item.CookedlungsItem;
import net.mcreator.butchery.item.CookedmulesteakItem;
import net.mcreator.butchery.item.CookedocelotmeatItem;
import net.mcreator.butchery.item.CookedorangefroglegItem;
import net.mcreator.butchery.item.CookedpandasteakItem;
import net.mcreator.butchery.item.CookedpillagermeatItem;
import net.mcreator.butchery.item.CookedpinkaxolotlfilletItem;
import net.mcreator.butchery.item.CookedpolarbearmeatItem;
import net.mcreator.butchery.item.CookedpufferfishItem;
import net.mcreator.butchery.item.CookedravagermeatItem;
import net.mcreator.butchery.item.CookedribeyesteakItem;
import net.mcreator.butchery.item.CookedrumpSteakItem;
import net.mcreator.butchery.item.CookedsalmonItem;
import net.mcreator.butchery.item.CookedsausageItem;
import net.mcreator.butchery.item.CookedsirloinsteakItem;
import net.mcreator.butchery.item.CookedsniffersteakItem;
import net.mcreator.butchery.item.CookedspiderlegItem;
import net.mcreator.butchery.item.CookedstomachItem;
import net.mcreator.butchery.item.CookedstridermeatItem;
import net.mcreator.butchery.item.CookedtbonesteakItem;
import net.mcreator.butchery.item.CookedturtlemeatItem;
import net.mcreator.butchery.item.CookedvillagersteakItem;
import net.mcreator.butchery.item.CookedvindicatormeatItem;
import net.mcreator.butchery.item.CookedwolfmeatItem;
import net.mcreator.butchery.item.CoppercleaverItem;
import net.mcreator.butchery.item.CopperhacksawItem;
import net.mcreator.butchery.item.CopperhammerItem;
import net.mcreator.butchery.item.CopperskinningknifeItem;
import net.mcreator.butchery.item.CowSkinItem;
import net.mcreator.butchery.item.CracklingItem;
import net.mcreator.butchery.item.CreamyhorseskinItem;
import net.mcreator.butchery.item.CreamyllamaskinItem;
import net.mcreator.butchery.item.CreeperskinItem;
import net.mcreator.butchery.item.DarkbrownhorseskinItem;
import net.mcreator.butchery.item.DeepsmithingtemplateItem;
import net.mcreator.butchery.item.DiamondcleaverItem;
import net.mcreator.butchery.item.DiamondhacksawItem;
import net.mcreator.butchery.item.DiamondhammerItem;
import net.mcreator.butchery.item.DiamondskinningknifeItem;
import net.mcreator.butchery.item.DolphinskinItem;
import net.mcreator.butchery.item.DonkeyskinItem;
import net.mcreator.butchery.item.DragonboneItem;
import net.mcreator.butchery.item.DragonscaleingotItem;
import net.mcreator.butchery.item.DragonscaleItem;
import net.mcreator.butchery.item.DragonsmithingtemplateItem;
import net.mcreator.butchery.item.ElderguardianeyeItem;
import net.mcreator.butchery.item.ElderguardianspikeItem;
import net.mcreator.butchery.item.EndermanheartItem;
import net.mcreator.butchery.item.EndermanintestinesItem;
import net.mcreator.butchery.item.EndermankidneyItem;
import net.mcreator.butchery.item.EndermanliverItem;
import net.mcreator.butchery.item.EndermanlungsItem;
import net.mcreator.butchery.item.EndermanstomachItem;
import net.mcreator.butchery.item.EyeItem;
import net.mcreator.butchery.item.FleshItem;
import net.mcreator.butchery.item.FoxskinItem;
import net.mcreator.butchery.item.GoatskinItem;
import net.mcreator.butchery.item.GoldcleaverItem;
import net.mcreator.butchery.item.GoldhacksawItem;
import net.mcreator.butchery.item.GoldhammerItem;
import net.mcreator.butchery.item.GoldskinningknifeItem;
import net.mcreator.butchery.item.GrayhorseskinItem;
import net.mcreator.butchery.item.GrayllamaskinItem;
import net.mcreator.butchery.item.GuardianspikeItem;
import net.mcreator.butchery.item.HeartItem;
import net.mcreator.butchery.item.HoglinskinItem;
import net.mcreator.butchery.item.HoneystomachItem;
import net.mcreator.butchery.item.HoofItem;
import net.mcreator.butchery.item.IceyboneItem;
import net.mcreator.butchery.item.IntestinesItem;
import net.mcreator.butchery.item.IroncleaverItem;
import net.mcreator.butchery.item.IronhacksawItem;
import net.mcreator.butchery.item.IronhammerItem;
import net.mcreator.butchery.item.IronskinningknifeItem;
import net.mcreator.butchery.item.JelliecatfurItem;
import net.mcreator.butchery.item.KidneyItem;
import net.mcreator.butchery.item.LiverItem;
import net.mcreator.butchery.item.LungsItem;
import net.mcreator.butchery.item.MeatscrapsItem;
import net.mcreator.butchery.item.MuleskinItem;
import net.mcreator.butchery.item.NetheritecleaverItem;
import net.mcreator.butchery.item.NetheritehacksawItem;
import net.mcreator.butchery.item.NetheritehammerItem;
import net.mcreator.butchery.item.NetheriteskinningknifeItem;
import net.mcreator.butchery.item.OcelotskinItem;
import net.mcreator.butchery.item.PandaskinItem;
import net.mcreator.butchery.item.PersiancatfurItem;
import net.mcreator.butchery.item.PigskinItem;
import net.mcreator.butchery.item.PolarbearskinItem;
import net.mcreator.butchery.item.PufferfishspikeItem;
import net.mcreator.butchery.item.RagdollcatfurItem;
import net.mcreator.butchery.item.RawbatmeatItem;
import net.mcreator.butchery.item.RawbeebackmeatItem;
import net.mcreator.butchery.item.RawbeefminceItem;
import net.mcreator.butchery.item.RawbloodsausageItem;
import net.mcreator.butchery.item.RawblueaxolotlfilletItem;
import net.mcreator.butchery.item.RawbrownaxolotlfilletItem;
import net.mcreator.butchery.item.RawcamelmeatItem;
import net.mcreator.butchery.item.RawcatmeatItem;
import net.mcreator.butchery.item.RawcavespiderlegItem;
import net.mcreator.butchery.item.RawchickenlegItem;
import net.mcreator.butchery.item.RawchickenwingItem;
import net.mcreator.butchery.item.RawchucksteakItem;
import net.mcreator.butchery.item.RawcodfilletItem;
import net.mcreator.butchery.item.RawcreeperlegItem;
import net.mcreator.butchery.item.RawcreepersteakItem;
import net.mcreator.butchery.item.RawcyanaxolotlfilletItem;
import net.mcreator.butchery.item.RawdolphinmeatItem;
import net.mcreator.butchery.item.RawdonkeysteakItem;
import net.mcreator.butchery.item.RawdragonmeatItem;
import net.mcreator.butchery.item.RawelderguardianmeatItem;
import net.mcreator.butchery.item.RawendermansteakItem;
import net.mcreator.butchery.item.RawevokermeatItem;
import net.mcreator.butchery.item.RawfoxmeatItem;
import net.mcreator.butchery.item.RawgoldaxolotlfilletItem;
import net.mcreator.butchery.item.RawgrayfroglegItem;
import net.mcreator.butchery.item.RawgreenfroglegItem;
import net.mcreator.butchery.item.RawguardianmeatItem;
import net.mcreator.butchery.item.RawhamItem;
import net.mcreator.butchery.item.RawhoglinchunkItem;
import net.mcreator.butchery.item.RawhorsemeatItem;
import net.mcreator.butchery.item.RawhumanmeatItem;
import net.mcreator.butchery.item.RawlambloinItem;
import net.mcreator.butchery.item.RawlambminceItem;
import net.mcreator.butchery.item.RawlambribItem;
import net.mcreator.butchery.item.RawlambshoulderItem;
import net.mcreator.butchery.item.RawlambsirloinItem;
import net.mcreator.butchery.item.RawlegoflambItem;
import net.mcreator.butchery.item.RawllamasteakItem;
import net.mcreator.butchery.item.RawmulesteakItem;
import net.mcreator.butchery.item.RawocelotmeatItem;
import net.mcreator.butchery.item.RaworangefroglegItem;
import net.mcreator.butchery.item.RawpandasteakItem;
import net.mcreator.butchery.item.RawpillagermeatItem;
import net.mcreator.butchery.item.RawpinkaxolotlfilletItem;
import net.mcreator.butchery.item.RawpolarbearmeatItem;
import net.mcreator.butchery.item.RawporkbellyItem;
import net.mcreator.butchery.item.RawporklegItem;
import net.mcreator.butchery.item.RawporkloinItem;
import net.mcreator.butchery.item.RawporkshoulderItem;
import net.mcreator.butchery.item.RawpufferfishItem;
import net.mcreator.butchery.item.RawravagermeatItem;
import net.mcreator.butchery.item.RawribeyesteakItem;
import net.mcreator.butchery.item.RawrumpsteakItem;
import net.mcreator.butchery.item.RawsalmonItem;
import net.mcreator.butchery.item.RawsausageItem;
import net.mcreator.butchery.item.RawshulkermeatItem;
import net.mcreator.butchery.item.RawsirloinsteakItem;
import net.mcreator.butchery.item.RawsniffersteakItem;
import net.mcreator.butchery.item.RawspiderlegItem;
import net.mcreator.butchery.item.RawstridermeatItem;
import net.mcreator.butchery.item.RawtbonesteakItem;
import net.mcreator.butchery.item.RawturtlemeatItem;
import net.mcreator.butchery.item.RawvillagersteakItem;
import net.mcreator.butchery.item.RawvindicatormeatItem;
import net.mcreator.butchery.item.RawwolfmeatItem;
import net.mcreator.butchery.item.RedcatfurItem;
import net.mcreator.butchery.item.RedmooshroomskinItem;
import net.mcreator.butchery.item.SaltItem;
import net.mcreator.butchery.item.SausageattachmentItem;
import net.mcreator.butchery.item.SculkboneItem;
import net.mcreator.butchery.item.SheepskinItem;
import net.mcreator.butchery.item.ShorthaircatfurItem;
import net.mcreator.butchery.item.SiamesecatfurItem;
import net.mcreator.butchery.item.SnifferfurItem;
import net.mcreator.butchery.item.SnowfoxskinItem;
import net.mcreator.butchery.item.SpikeddragonboneItem;
import net.mcreator.butchery.item.StomachItem;
import net.mcreator.butchery.item.SulfurItem;
import net.mcreator.butchery.item.TabbycatfurItem;
import net.mcreator.butchery.item.TentaclesItem;
import net.mcreator.butchery.item.TurtleshellfragmentItem;
import net.mcreator.butchery.item.WhitecatfurItem;
import net.mcreator.butchery.item.WhitehorseskinItem;
import net.mcreator.butchery.item.WhitellamaskinItem;
import net.mcreator.butchery.item.WishboneItem;
import net.mcreator.butchery.item.WitherboneItem;
import net.mcreator.butchery.item.WolfpeltItem;
import net.mcreator.butchery.item.ZoglinskinItem;

public final class ButcheryModItems {
    public static final Item BONE_CLEAVER = register("bone_cleaver", BonecleaverItem::new);
    public static final Item IRON_CLEAVER = register("iron_cleaver", IroncleaverItem::new);
    public static final Item GOLD_CLEAVER = register("gold_cleaver", GoldcleaverItem::new);
    public static final Item DIAMOND_CLEAVER = register("diamond_cleaver", DiamondcleaverItem::new);
    public static final Item NETHERITE_CLEAVER = register("netherite_cleaver", NetheritecleaverItem::new);
    public static final Item IRON_SKINNING_KNIFE = register("iron_skinning_knife", IronskinningknifeItem::new);
    public static final Item BONE_SKINNING_KNIFE = register("bone_skinning_knife", BoneskinningknifeItem::new);
    public static final Item GOLD_SKINNING_KNIFE = register("gold_skinning_knife", GoldskinningknifeItem::new);
    public static final Item DIAMOND_SKINNING_KNIFE = register("diamond_skinning_knife", DiamondskinningknifeItem::new);
    public static final Item NETHERITE_SKINNING_KNIFE = register("netherite_skinning_knife", NetheriteskinningknifeItem::new);
    public static final Item BOTTLE_OF_BLOOD = register("bottle_of_blood", BottleofbloodItem::new);
    public static final Item BOTTLE_OF_INFECTED_BLOOD = register("bottle_of_infected_blood", properties -> new Item(
        properties.stacksTo(16).food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(6)
            .saturationModifier(0.3f).alwaysEdible().build(), net.minecraft.world.item.component.Consumables.DEFAULT_DRINK)
            .usingConvertsTo(net.minecraft.world.item.Items.GLASS_BOTTLE)));
    public static final Item ROTTEN_HEART = rottenOrgan("rotten_heart", 3, 0.3f);
    public static final Item ROTTEN_INTESTINES = rottenOrgan("rotten_intestines", 2, 0.2f);
    public static final Item ROTTEN_KIDNEY = rottenOrgan("rotten_kidney", 3, 0.2f);
    public static final Item ROTTEN_LIVER = rottenOrgan("rotten_liver", 3, 0.2f);
    public static final Item ROTTEN_LUNGS = rottenOrgan("rotten_lungs", 4, 0.2f);
    public static final Item ROTTEN_STOMACH = rottenOrgan("rotten_stomach", 2, 0.2f);

    private static Item rottenOrgan(String key, int nutrition, float saturation) {
        return register(key, properties -> new Item(properties.food(new net.minecraft.world.food.FoodProperties.Builder()
                .nutrition(nutrition).saturationModifier(saturation).build())) {
            @Override public net.minecraft.world.item.ItemStack finishUsingItem(net.minecraft.world.item.ItemStack stack,
                    net.minecraft.world.level.Level level, net.minecraft.world.entity.LivingEntity user) {
                var result = super.finishUsingItem(stack, level, user);
                if (!level.isClientSide() && level.random.nextFloat() < 0.8f) {
                    user.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.HUNGER,
                        600, 1, false, false));
                }
                return result;
            }
        });
    }
    public static final Item SALT = register("salt", SaltItem::new);
    public static final Item BUTCHERS_PAPERS = register("butchers_papers", ButcherspapersItem::new);
    public static final Item IRON_HAMMER = register("iron_hammer", IronhammerItem::new);
    public static final Item BONE_HAMMER = register("bone_hammer", BonehammerItem::new);
    public static final Item DIAMOND_HAMMER = register("diamond_hammer", DiamondhammerItem::new);
    public static final Item GOLD_HAMMER = register("gold_hammer", GoldhammerItem::new);
    public static final Item NETHERITE_HAMMER = register("netherite_hammer", NetheritehammerItem::new);
    public static final Item ANIMAL_FAT = register("animal_fat", AnimalfatItem::new);
    public static final Item COOKED_HEART = register("cooked_heart", CookedheartItem::new);
    public static final Item COOKED_KIDNEY = register("cooked_kidney", CookedkidneyItem::new);
    public static final Item COOKED_LIVER = register("cooked_liver", CookedliverItem::new);
    public static final Item COOKED_LUNGS = register("cooked_lungs", CookedlungsItem::new);
    public static final Item COOKED_STOMACH = register("cooked_stomach", CookedstomachItem::new);
    public static final Item HEART = register("heart", HeartItem::new);
    public static final Item INTESTINES = register("intestines", IntestinesItem::new);
    public static final Item KIDNEY = register("kidney", KidneyItem::new);
    public static final Item LIVER = register("liver", LiverItem::new);
    public static final Item LUNGS = register("lungs", LungsItem::new);
    public static final Item STOMACH = register("stomach", StomachItem::new);
    public static final Item COOKED_ENDERMAN_INTESTINES = register("cooked_enderman_intestines", CookedendermanintestinesItem::new);
    public static final Item COOKED_ENDERMAN_KIDNEY = register("cooked_enderman_kidney", CookedendermankidneyItem::new);
    public static final Item COOKED_ENDERMAN_LIVER = register("cooked_enderman_liver", CookedendermanliverItem::new);
    public static final Item COOKED_ENDERMAN_LUNGS = register("cooked_enderman_lungs", CookedendermanlungsItem::new);
    public static final Item COOKED_ENDERMAN_STOMACH = register("cooked_enderman_stomach", CookedendermanstomachItem::new);
    public static final Item ENDERMAN_HEART = register("enderman_heart", EndermanheartItem::new);
    public static final Item ENDERMAN_INTESTINES = register("enderman_intestines", EndermanintestinesItem::new);
    public static final Item ENDERMAN_KIDNEY = register("enderman_kidney", EndermankidneyItem::new);
    public static final Item ENDERMAN_LIVER = register("enderman_liver", EndermanliverItem::new);
    public static final Item ENDERMAN_LUNGS = register("enderman_lungs", EndermanlungsItem::new);
    public static final Item ENDERMAN_STOMACH = register("enderman_stomach", EndermanstomachItem::new);
    public static final Item CRACKLING = register("crackling", CracklingItem::new);
    public static final Item COOKED_HAM = register("cooked_ham", CookedhamItem::new);
    public static final Item RAW_HAM = register("raw_ham", RawhamItem::new);
    public static final Item RAW_PORK_BELLY = register("raw_pork_belly", RawporkbellyItem::new);
    public static final Item RAW_PORK_LEG = register("raw_pork_leg", RawporklegItem::new);
    public static final Item RAW_PORK_LOIN = register("raw_pork_loin", RawporkloinItem::new);
    public static final Item RAW_PORK_SHOULDER = register("raw_pork_shoulder", RawporkshoulderItem::new);
    public static final Item COOKED_PORK_BELLY = cookedPork("cooked_pork_belly", 10, 0.5f);
    public static final Item COOKED_PORK_LEG = cookedPork("cooked_pork_leg", 7, 0.4f);
    public static final Item COOKED_PORK_LOIN = cookedPork("cooked_pork_loin", 8, 0.4f);
    public static final Item COOKED_PORK_SHOULDER = cookedPork("cooked_pork_shoulder", 8, 0.5f);

    private static Item cookedPork(String id, int nutrition, float saturation) {
        return register(id, properties -> new Item(properties
            .food(new net.minecraft.world.food.FoodProperties.Builder()
                .nutrition(nutrition).saturationModifier(saturation).build())
            .usingConvertsTo(CRACKLING)));
    }
    public static final Item HOOF = register("hoof", HoofItem::new);
    public static final Item PIG_SKIN = register("pig_skin", PigskinItem::new);
    public static final Item COOKED_CHUCK_STEAK = register("cooked_chuck_steak", CookedchucksteakItem::new);
    public static final Item COOKED_RIBEYE_STEAK = register("cooked_ribeye_steak", CookedribeyesteakItem::new);
    public static final Item COOKED_RUMP_STEAK = register("cooked_rump_steak", CookedrumpSteakItem::new);
    public static final Item COOKED_SIRLOIN_STEAK = register("cooked_sirloin_steak", CookedsirloinsteakItem::new);
    public static final Item COOKED_TBONE_STEAK = register("cooked_tbone_steak", CookedtbonesteakItem::new);
    public static final Item RAW_CHUCK_STEAK = register("raw_chuck_steak", RawchucksteakItem::new);
    public static final Item RAW_RIBEYE_STEAK = register("raw_ribeye_steak", RawribeyesteakItem::new);
    public static final Item RAW_RUMP_STEAK = register("raw_rump_steak", RawrumpsteakItem::new);
    public static final Item RAW_SIRLOIN_STEAK = register("raw_sirloin_steak", RawsirloinsteakItem::new);
    public static final Item RAW_TBONE_STEAK = register("raw_tbone_steak", RawtbonesteakItem::new);
    public static final Item COW_SKIN = register("cow_skin", CowSkinItem::new);
    public static final Item SHEEP_SKIN = register("sheep_skin", SheepskinItem::new);
    public static final Item RAW_LEG_OF_LAMB = register("raw_leg_of_lamb", RawlegoflambItem::new);
    public static final Item RAW_LAMB_LOIN = register("raw_lamb_loin", RawlambloinItem::new);
    public static final Item RAW_LAMB_RIB = register("raw_lamb_rib", RawlambribItem::new);
    public static final Item RAW_LAMB_SHOULDER = register("raw_lamb_shoulder", RawlambshoulderItem::new);
    public static final Item RAW_LAMB_SIRLOIN = register("raw_lamb_sirloin", RawlambsirloinItem::new);
    public static final Item COOKED_LAMB_LOIN = register("cooked_lamb_loin", CookedlambloinItem::new);
    public static final Item COOKED_LAMB_RIB = register("cooked_lamb_rib", CookedlambribItem::new);
    public static final Item COOKED_LAMB_SHOULDER = register("cooked_lamb_shoulder", CookedlambshoulderItem::new);
    public static final Item COOKED_LAMB_SIRLOIN = register("cooked_lamb_sirloin", CookedlambsirloinItem::new);
    public static final Item COOKED_LEG_OF_LAMB = register("cooked_leg_of_lamb", CookedlegoflambItem::new);
    public static final Item RAW_CHICKEN_WING = register("raw_chicken_wing", RawchickenwingItem::new);
    public static final Item COOKED_CHICKEN_WING = register("cooked_chicken_wing", CookedchickenwingItem::new);
    public static final Item RAW_CHICKEN_LEG = register("raw_chicken_leg", RawchickenlegItem::new);
    public static final Item COOKED_CHICKEN_LEG = register("cooked_chicken_leg", CookedchickenlegItem::new);
    public static final Item RAW_BAT_MEAT = register("raw_bat_meat", RawbatmeatItem::new);
    public static final Item COOKED_BAT_MEAT = register("cooked_bat_meat", CookedbatmeatItem::new);
    public static final Item BAT_WING = register("bat_wing", BatwingItem::new);
    public static final Item BAT_SKIN = register("bat_skin", BatskinItem::new);
    public static final Item RAW_DOLPHIN_MEAT = register("raw_dolphin_meat", RawdolphinmeatItem::new);
    public static final Item COOKED_DOLPHIN_MEAT = register("cooked_dolphin_meat", CookeddolphinmeatItem::new);
    public static final Item DOLPHIN_SKIN = register("dolphin_skin", DolphinskinItem::new);
    public static final Item TENTACLES = register("tentacles", TentaclesItem::new);
    public static final Item CALAMARI = register("calamari", CalamariItem::new);
    public static final Item GOAT_SKIN = register("goat_skin", GoatskinItem::new);
    public static final Item BROWN_MOOSHROOM_SKIN = register("brown_mooshroom_skin", BrownmooshroomskinItem::new);
    public static final Item RED_MOOSHROOM_SKIN = register("red_mooshroom_skin", RedmooshroomskinItem::new);
    public static final Item RAW_OCELOT_MEAT = register("raw_ocelot_meat", RawocelotmeatItem::new);
    public static final Item COOKED_OCELOT_MEAT = register("cooked_ocelot_meat", CookedocelotmeatItem::new);
    public static final Item OCELOT_SKIN = register("ocelot_skin", OcelotskinItem::new);
    public static final Item CAMEL_SKIN = register("camel_skin", CamelskinItem::new);
    public static final Item RAW_CAMEL_MEAT = register("raw_camel_meat", RawcamelmeatItem::new);
    public static final Item COOKED_CAMEL_MEAT = register("cooked_camel_meat", CookedcamelmeatItem::new);
    public static final Item RAW_CAVE_SPIDER_LEG = register("raw_cave_spider_leg", RawcavespiderlegItem::new);
    public static final Item COOKED_CAVE_SPIDER_LEG = register("cooked_cave_spider_leg", CookedcavespiderlegItem::new);
    public static final Item RAW_SPIDER_LEG = register("raw_spider_leg", RawspiderlegItem::new);
    public static final Item COOKED_SPIDER_LEG = register("cooked_spider_leg", CookedspiderlegItem::new);
    public static final Item RAW_COD_FILLET = register("raw_cod_fillet", RawcodfilletItem::new);
    public static final Item COOKED_COD_FILLET = register("cooked_cod_fillet", CookedcodfilletItem::new);
    public static final Item RAW_SALMON = register("raw_salmon", RawsalmonItem::new);
    public static final Item COOKED_SALMON = register("cooked_salmon", CookedsalmonItem::new);
    public static final Item CREEPER_SKIN = register("creeper_skin", CreeperskinItem::new);
    public static final Item RAW_CREEPER_STEAK = register("raw_creeper_steak", RawcreepersteakItem::new);
    public static final Item RAW_SILVERFISH_CHUNKS = register("raw_silverfish_chunks", props -> chunks(props, 2));
    public static final Item COOKED_SILVERFISH_CHUNKS = register("cooked_silverfish_chunks", props -> chunks(props, 6));
    public static final Item RAW_ENDERMITE_CHUNKS = register("raw_endermite_chunks", props -> chunks(props, 3));
    public static final Item COOKED_ENDERMITE_CHUNKS = register("cooked_endermite_chunks", props -> chunks(props, 8));
    public static final Item COOKED_CREEPER_STEAK = register("cooked_creeper_steak", CookedcreepersteakItem::new);
    public static final Item RAW_CREEPER_LEG = register("raw_creeper_leg", RawcreeperlegItem::new);
    public static final Item COOKED_CREEPER_LEG = register("cooked_creeper_leg", CookedcreeperlegItem::new);
    public static final Item DONKEY_SKIN = register("donkey_skin", DonkeyskinItem::new);
    public static final Item RAW_DONKEY_STEAK = register("raw_donkey_steak", RawdonkeysteakItem::new);
    public static final Item COOKED_DONKEY_STEAK = register("cooked_donkey_steak", CookeddonkeysteakItem::new);
    public static final Item RAW_MULE_STEAK = register("raw_mule_steak", RawmulesteakItem::new);
    public static final Item COOKED_MULE_STEAK = register("cooked_mule_steak", CookedmulesteakItem::new);
    public static final Item MULE_SKIN = register("mule_skin", MuleskinItem::new);
    public static final Item RAW_EVOKER_MEAT = register("raw_evoker_meat", RawevokermeatItem::new);
    public static final Item COOKED_EVOKER_MEAT = register("cooked_evoker_meat", CookedevokermeatItem::new);
    public static final Item RAW_FOX_MEAT = register("raw_fox_meat", RawfoxmeatItem::new);
    public static final Item COOKED_FOX_MEAT = register("cooked_fox_meat", CookedfoxmeatItem::new);
    public static final Item FOX_SKIN = register("fox_skin", FoxskinItem::new);
    public static final Item SNOW_FOX_SKIN = register("snow_fox_skin", SnowfoxskinItem::new);
    public static final Item RAW_GUARDIAN_MEAT = register("raw_guardian_meat", RawguardianmeatItem::new);
    public static final Item COOKED_GUARDIAN_MEAT = register("cooked_guardian_meat", CookedguardianmeatItem::new);
    public static final Item GUARDIAN_SPIKE = register("guardian_spike", GuardianspikeItem::new);
    public static final Item RAW_HOGLIN_CHUNK = register("raw_hoglin_chunk", RawhoglinchunkItem::new);
    public static final Item COOKED_HOGLIN_CHUNK = register("cooked_hoglin_chunk", CookedhoglinchunkItem::new);
    public static final Item HOGLIN_SKIN = register("hoglin_skin", HoglinskinItem::new);
    public static final Item PANDA_SKIN = register("panda_skin", PandaskinItem::new);
    public static final Item RAW_PANDA_STEAK = register("raw_panda_steak", RawpandasteakItem::new);
    public static final Item COOKED_PANDA_STEAK = register("cooked_panda_steak", CookedpandasteakItem::new);
    public static final Item RAW_PILLAGER_MEAT = register("raw_pillager_meat", RawpillagermeatItem::new);
    public static final Item COOKED_PILLAGER_MEAT = register("cooked_pillager_meat", CookedpillagermeatItem::new);
    public static final Item RAW_VINDICATOR_MEAT = register("raw_vindicator_meat", RawvindicatormeatItem::new);
    public static final Item COOKED_VINDICATOR_MEAT = register("cooked_vindicator_meat", CookedvindicatormeatItem::new);
    public static final Item POLAR_BEAR_SKIN = register("polar_bear_skin", PolarbearskinItem::new);
    public static final Item RAW_POLAR_BEAR_MEAT = register("raw_polar_bear_meat", RawpolarbearmeatItem::new);
    public static final Item COOKED_POLAR_BEAR_MEAT = register("cooked_polar_bear_meat", CookedpolarbearmeatItem::new);
    public static final Item RAW_PUFFERFISH = register("raw_pufferfish", RawpufferfishItem::new);
    public static final Item COOKED_PUFFERFISH = register("cooked_pufferfish", CookedpufferfishItem::new);
    public static final Item PUFFERFISH_SPIKE = register("pufferfish_spike", PufferfishspikeItem::new);
    public static final Item RAW_SHULKER_MEAT = register("raw_shulker_meat", RawshulkermeatItem::new);
    public static final Item RAW_STRIDER_MEAT = register("raw_strider_meat", RawstridermeatItem::new);
    public static final Item COOKED_STRIDER_MEAT = register("cooked_strider_meat", CookedstridermeatItem::new);
    public static final Item RAW_VILLAGER_STEAK = register("raw_villager_steak", RawvillagersteakItem::new);
    public static final Item COOKED_VILLAGER_STEAK = register("cooked_villager_steak", CookedvillagersteakItem::new);
    public static final Item WITHER_BONE = register("wither_bone", WitherboneItem::new);
    public static final Item RAW_TURTLE_MEAT = register("raw_turtle_meat", RawturtlemeatItem::new);
    public static final Item COOKED_TURTLE_MEAT = register("cooked_turtle_meat", CookedturtlemeatItem::new);
    public static final Item TURTLE_SHELL_FRAGMENT = register("turtle_shell_fragment", TurtleshellfragmentItem::new);
    public static final Item RAW_GRAY_FROG_LEG = register("raw_gray_frog_leg", RawgrayfroglegItem::new);
    public static final Item FROG_HEART = register("frog_heart", net.mcreator.butchery.item.FrogHeartItem::new);
    public static final Item COOKED_GRAY_FROG_LEG = register("cooked_gray_frog_leg", CookedgrayfroglegItem::new);
    public static final Item RAW_GREEN_FROG_LEG = register("raw_green_frog_leg", RawgreenfroglegItem::new);
    public static final Item COOKED_GREEN_FROG_LEG = register("cooked_green_frog_leg", CookedgreenfroglegItem::new);
    public static final Item RAW_ORANGE_FROG_LEG = register("raw_orange_frog_leg", RaworangefroglegItem::new);
    public static final Item COOKED_ORANGE_FROG_LEG = register("cooked_orange_frog_leg", CookedorangefroglegItem::new);
    public static final Item BROWN_LLAMA_SKIN = register("brown_llama_skin", BrownllamaskinItem::new);
    public static final Item CREAMY_LLAMA_SKIN = register("creamy_llama_skin", CreamyllamaskinItem::new);
    public static final Item GRAY_LLAMA_SKIN = register("gray_llama_skin", GrayllamaskinItem::new);
    public static final Item WHITE_LLAMA_SKIN = register("white_llama_skin", WhitellamaskinItem::new);
    public static final Item RAW_LLAMA_STEAK = register("raw_llama_steak", RawllamasteakItem::new);
    public static final Item COOKED_LLAMA_STEAK = register("cooked_llama_steak", CookedllamasteakItem::new);
    public static final Item BLACK_HORSE_SKIN = register("black_horse_skin", BlackhorseskinItem::new);
    public static final Item CREAMY_HORSE_SKIN = register("creamy_horse_skin", CreamyhorseskinItem::new);
    public static final Item BROWN_HORSE_SKIN = register("brown_horse_skin", BrownhorseskinItem::new);
    public static final Item DARK_BROWN_HORSE_SKIN = register("dark_brown_horse_skin", DarkbrownhorseskinItem::new);
    public static final Item CHESTNUT_HORSE_SKIN = register("chestnut_horse_skin", ChestnuthorseskinItem::new);
    public static final Item GRAY_HORSE_SKIN = register("gray_horse_skin", GrayhorseskinItem::new);
    public static final Item WHITE_HORSE_SKIN = register("white_horse_skin", WhitehorseskinItem::new);
    public static final Item MEAT_SCRAPS = register("meat_scraps", MeatscrapsItem::new);
    public static final Item SAUSAGE_ATTACHMENT = register("sausage_attachment", SausageattachmentItem::new);
    public static final Item RAW_BEEF_MINCE = register("raw_beef_mince", RawbeefminceItem::new);
    public static final Item COOKED_BEEF_MINCE = register("cooked_beef_mince", CookedbeefminceItem::new);
    public static final Item RAW_LAMB_MINCE = register("raw_lamb_mince", RawlambminceItem::new);
    public static final Item COOKED_LAMB_MINCE = register("cooked_lamb_mince", CookedlambminceItem::new);
    public static final Item RAW_SAUSAGE = register("raw_sausage", RawsausageItem::new);
    public static final Item RAW_BLOOD_SAUSAGE = register("raw_blood_sausage", RawbloodsausageItem::new);
    public static final Item COOKED_SAUSAGE = register("cooked_sausage", CookedsausageItem::new);
    public static final Item COOKED_BLOOD_SAUSAGE = register("cooked_blood_sausage", CookedbloodsausageItem::new);
    public static final Item COOKED_DRAGON_MEAT = register("cooked_dragon_meat", CookedDragonMeatItem::new);
    public static final Item DRAGON_BONE = register("dragon_bone", DragonboneItem::new);
    public static final Item DRAGON_SCALE = register("dragon_scale", DragonscaleItem::new);
    public static final Item DRAGON_SCALE_INGOT = register("dragon_scale_ingot", DragonscaleingotItem::new);
    public static final Item DRAGON_SMITHING_TEMPLATE = register("dragon_smithing_template", DragonsmithingtemplateItem::new);
    public static final Item RAW_DRAGON_MEAT = register("raw_dragon_meat", RawdragonmeatItem::new);
    public static final Item SPIKED_DRAGON_BONE = register("spiked_dragon_bone", SpikeddragonboneItem::new);
    public static final Item RAW_PINK_AXOLOTL_FILLET = register("raw_pink_axolotl_fillet", RawpinkaxolotlfilletItem::new);
    public static final Item COOKED_PINK_AXOLOTL_FILLET = register("cooked_pink_axolotl_fillet", CookedpinkaxolotlfilletItem::new);
    public static final Item RAW_BLUE_AXOLOTL_FILLET = register("raw_blue_axolotl_fillet", RawblueaxolotlfilletItem::new);
    public static final Item COOKED_BLUE_AXOLOTL_FILLET = register("cooked_blue_axolotl_fillet", CookedblueaxolotlfilletItem::new);
    public static final Item RAW_CYAN_AXOLOTL_FILLET = register("raw_cyan_axolotl_fillet", RawcyanaxolotlfilletItem::new);
    public static final Item COOKED_CYAN_AXOLOTL_FILLET = register("cooked_cyan_axolotl_fillet", CookedcyanaxolotlfilletItem::new);
    public static final Item RAW_GOLD_AXOLOTL_FILLET = register("raw_gold_axolotl_fillet", RawgoldaxolotlfilletItem::new);
    public static final Item COOKED_GOLD_AXOLOTL_FILLET = register("cooked_gold_axolotl_fillet", CookedgoldaxolotlfilletItem::new);
    public static final Item RAW_BROWN_AXOLOTL_FILLET = register("raw_brown_axolotl_fillet", RawbrownaxolotlfilletItem::new);
    public static final Item COOKED_BROWN_AXOLOTL_FILLET = register("cooked_brown_axolotl_fillet", CookedbrownaxolotlfilletItem::new);
    public static final Item RAW_ENDERMAN_STEAK = register("raw_enderman_steak", RawendermansteakItem::new);
    public static final Item COOKED_ENDERMAN_STEAK = register("cooked_enderman_steak", CookedendermansteakItem::new);
    public static final Item BLACK_CAT_FUR = register("black_cat_fur", BlackcatfurItem::new);
    public static final Item WHITE_CAT_FUR = register("white_cat_fur", WhitecatfurItem::new);
    public static final Item TABBY_CAT_FUR = register("tabby_cat_fur", TabbycatfurItem::new);
    public static final Item RED_CAT_FUR = register("red_cat_fur", RedcatfurItem::new);
    public static final Item SIAMESE_CAT_FUR = register("siamese_cat_fur", SiamesecatfurItem::new);
    public static final Item SHORTHAIR_CAT_FUR = register("shorthair_cat_fur", ShorthaircatfurItem::new);
    public static final Item CALICO_CAT_FUR = register("calico_cat_fur", CalicocatfurItem::new);
    public static final Item PERSIAN_CAT_FUR = register("persian_cat_fur", PersiancatfurItem::new);
    public static final Item RAGDOLL_CAT_FUR = register("ragdoll_cat_fur", RagdollcatfurItem::new);
    public static final Item JELLIE_CAT_FUR = register("jellie_cat_fur", JelliecatfurItem::new);
    public static final Item RAW_CAT_MEAT = register("raw_cat_meat", RawcatmeatItem::new);
    public static final Item COOKED_CAT_MEAT = register("cooked_cat_meat", CookedcatmeatItem::new);
    public static final Item ALL_BLACK_CAT_FUR = register("all_black_cat_fur", AllblackcatfurItem::new);
    public static final Item RAW_ELDER_GUARDIAN_MEAT = register("raw_elder_guardian_meat", RawelderguardianmeatItem::new);
    public static final Item COOKED_ELDER_GUARDIAN_MEAT = register("cooked_elder_guardian_meat", CookedelderguardianmeatItem::new);
    public static final Item ELDER_GUARDIAN_EYE = register("elder_guardian_eye", ElderguardianeyeItem::new);
    public static final Item ELDER_GUARDIAN_SPIKE = register("elder_guardian_spike", ElderguardianspikeItem::new);
    public static final Item BONE_HACKSAW = register("bone_hacksaw", BonehacksawItem::new);
    public static final Item IRON_HACKSAW = register("iron_hacksaw", IronhacksawItem::new);
    public static final Item GOLD_HACKSAW = register("gold_hacksaw", GoldhacksawItem::new);
    public static final Item DIAMOND_HACKSAW = register("diamond_hacksaw", DiamondhacksawItem::new);
    public static final Item NETHERITE_HACKSAW = register("netherite_hacksaw", NetheritehacksawItem::new);
    public static final Item WISHBONE = register("wishbone", WishboneItem::new);
    public static final Item MAGIC_WISHBONE = register("magic_wishbone", props -> new WishboneItem(props, true));
    public static final Item BROKEN_WISHBONE = register("broken_wishbone", BrokenwishboneItem::new);
    public static final Item ZOGLIN_SKIN = register("zoglin_skin", ZoglinskinItem::new);
    public static final Item WOLF_PELT = register("wolf_pelt", WolfpeltItem::new);
    public static final Item RAW_WOLF_MEAT = register("raw_wolf_meat", RawwolfmeatItem::new);
    public static final Item COOKED_WOLF_MEAT = register("cooked_wolf_meat", CookedwolfmeatItem::new);
    public static final Item EYE = register("eye", EyeItem::new);
    public static final Item HONEY_STOMACH = register("honey_stomach", HoneystomachItem::new);
    public static final Item BEE_WINGS = register("bee_wings", BeewingItem::new);
    public static final Item RAW_BEE_BACK_MEAT = register("raw_bee_back_meat", RawbeebackmeatItem::new);
    public static final Item COOKED_BEE_BACK_MEAT = register("cooked_bee_back_meat", CookedbeebackmeatItem::new);
    public static final Item RAW_SNIFFER_STEAK = register("raw_sniffer_steak", RawsniffersteakItem::new);
    public static final Item COOKED_SNIFFER_STEAK = register("cooked_sniffer_steak", CookedsniffersteakItem::new);
    public static final Item SNIFFER_FUR = register("sniffer_fur", SnifferfurItem::new);
    public static final Item COPPER_CLEAVER = register("copper_cleaver", CoppercleaverItem::new);
    public static final Item COPPER_SKINNING_KNIFE = register("copper_skinning_knife", CopperskinningknifeItem::new);
    public static final Item COPPER_HACKSAW = register("copper_hacksaw", CopperhacksawItem::new);
    public static final Item COPPER_HAMMER = register("copper_hammer", CopperhammerItem::new);
    public static final Item ICEY_BONE = register("icey_bone", IceyboneItem::new);
    public static final Item SCULK_BONE = register("sculk_bone", SculkboneItem::new);
    public static final Item WITHER_BONE_MEAL = register("wither_bone_meal",
        properties -> new net.mcreator.butchery.item.SpecialBoneMealItem(properties, net.mcreator.butchery.item.SpecialBoneMealItem.Kind.WITHER));
    public static final Item ICEY_BONE_MEAL = register("icey_bone_meal",
        properties -> new net.mcreator.butchery.item.SpecialBoneMealItem(properties, net.mcreator.butchery.item.SpecialBoneMealItem.Kind.ICE));
    public static final Item SCULK_BONE_MEAL = register("sculkbonemeal",
        properties -> new net.mcreator.butchery.item.SpecialBoneMealItem(properties, net.mcreator.butchery.item.SpecialBoneMealItem.Kind.SCULK));
    public static final Item RAW_HORSE_MEAT = register("raw_horse_meat", RawhorsemeatItem::new);
    public static final Item COOKED_HORSE_MEAT = register("cooked_horse_meat", CookedhorsemeatItem::new);
    public static final Item SULFUR = register("sulfur", SulfurItem::new);
    public static final Item DEEP_SMITHING_TEMPLATE = register("deep_smithing_template", DeepsmithingtemplateItem::new);
    public static final Item FLESH = register("flesh", FleshItem::new);
    public static final Item RAWHUMANMEAT = register("rawhumanmeat", RawhumanmeatItem::new);
    public static final Item COOKEDHUMANMEAT = register("cookedhumanmeat", CookedhumanmeatItem::new);
    public static final Item RAW_RAVAGER_MEAT = register("raw_ravager_meat", RawravagermeatItem::new);
    public static final Item COOKED_RAVAGER_MEAT = register("cooked_ravager_meat", CookedravagermeatItem::new);
    public static final Item BIRD_FOOT = register("bird_foot", BirdfootItem::new);

    public static final Item EVOKER_ROBES_HELMET = register("evoker_robes_helmet", props ->
        new DisguiseArmorItem(DisguiseArmorItem.EVOKER_ROBES, ArmorType.HELMET, props));
    public static final Item EVOKER_ROBES_CHESTPLATE = register("evoker_robes_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.EVOKER_ROBES, ArmorType.CHESTPLATE, props));
    public static final Item EVOKER_ROBES_LEGGINGS = register("evoker_robes_leggings", props ->
        new DisguiseArmorItem(DisguiseArmorItem.EVOKER_ROBES, ArmorType.LEGGINGS, props));
    public static final Item EVOKER_ROBES_BOOTS = register("evoker_robes_boots", props ->
        new DisguiseArmorItem(DisguiseArmorItem.EVOKER_ROBES, ArmorType.BOOTS, props));
    public static final Item PILLAGER_ARMOR_HELMET = register("pillager_armor_helmet", props ->
        new DisguiseArmorItem(DisguiseArmorItem.PILLAGER_ARMOR, ArmorType.HELMET, props));
    public static final Item PILLAGER_ARMOR_CHESTPLATE = register("pillager_armor_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.PILLAGER_ARMOR, ArmorType.CHESTPLATE, props));
    public static final Item PILLAGER_ARMOR_LEGGINGS = register("pillager_armor_leggings", props ->
        new DisguiseArmorItem(DisguiseArmorItem.PILLAGER_ARMOR, ArmorType.LEGGINGS, props));
    public static final Item PILLAGER_ARMOR_BOOTS = register("pillager_armor_boots", props ->
        new DisguiseArmorItem(DisguiseArmorItem.PILLAGER_ARMOR, ArmorType.BOOTS, props));
    public static final Item VINDICATORARMOR_HELMET = register("vindicatorarmor_helmet", props ->
        new DisguiseArmorItem(DisguiseArmorItem.VINDICATORARMOR, ArmorType.HELMET, props));
    public static final Item VINDICATORARMOR_CHESTPLATE = register("vindicatorarmor_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.VINDICATORARMOR, ArmorType.CHESTPLATE, props));
    public static final Item VINDICATORARMOR_LEGGINGS = register("vindicatorarmor_leggings", props ->
        new DisguiseArmorItem(DisguiseArmorItem.VINDICATORARMOR, ArmorType.LEGGINGS, props));
    public static final Item VINDICATORARMOR_BOOTS = register("vindicatorarmor_boots", props ->
        new DisguiseArmorItem(DisguiseArmorItem.VINDICATORARMOR, ArmorType.BOOTS, props));
    public static final Item PIGLIN_BRUTE_ARMOR_CHESTPLATE = register("piglin_brute_armor_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.PIGLIN_BRUTE_ARMOR, ArmorType.CHESTPLATE, props));

    public static final Item RAW_WITCH_MEAT = register("raw_witch_meat", props -> chunks(props, 6));
    public static final Item COOKED_WITCH_MEAT = register("cooked_witch_meat", props -> chunks(props, 13));
    public static final Item WITCHES_CLOTHES_HELMET = register("witches_clothes_helmet", props ->
        new DisguiseArmorItem(DisguiseArmorItem.WITCHES_CLOTHES, ArmorType.HELMET, props));
    public static final Item WITCHES_CLOTHES_CHESTPLATE = register("witches_clothes_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.WITCHES_CLOTHES, ArmorType.CHESTPLATE, props));
    public static final Item STRAY_NECKLACE_CHESTPLATE = register("stray_necklace_chestplate", props ->
        new DisguiseArmorItem(DisguiseArmorItem.STRAY_NECKLACE, ArmorType.CHESTPLATE, props));

    private ButcheryModItems() {
    }

    public static final Item SLIME_CHUNKS = register("slime_chunks", props -> chunks(props, 7));
    public static final Item MAGMA_CHUNKS = register("magma_chunks", props ->
        new RemnantFoodItem(props, 8, 0.3F, false, eater -> eater.igniteForSeconds(1)));
    public static final Item POISON_SAC = register("poison_sac", props ->
        new RemnantFoodItem(props, 3, 0.3F, false, eater -> eater.addEffect(new MobEffectInstance(MobEffects.POISON, 300, 1, false, false))));
    public static final Item RAW_WARDEN_MEAT = register("raw_warden_meat", props ->
        new RemnantFoodItem(props, 10, 0.3F, false, RemnantFoodItem::blindness));
    public static final Item COOKED_WARDEN_MEAT = register("cooked_warden_meat", props ->
        new RemnantFoodItem(props, 19, 0.35F, false, RemnantFoodItem::blindness));
    public static final Item WITHERED_HEART = register("withered_heart", props ->
        new RemnantFoodItem(props, 18, 0.3F, true, ButcheryRemnantEffects::eatHeart));

    public static final Item DRAGON_SCALE_ARMOR_HELMET = register("dragon_scale_armor_helmet", props ->
        new ArmorItem(ButcheryRemnantArmor.DRAGON, ArmorType.HELMET, props.fireResistant()));
    public static final Item DRAGON_SCALE_ARMOR_CHESTPLATE = register("dragon_scale_armor_chestplate", props ->
        new ArmorItem(ButcheryRemnantArmor.DRAGON, ArmorType.CHESTPLATE, props.fireResistant()));
    public static final Item DRAGON_SCALE_ARMOR_LEGGINGS = register("dragon_scale_armor_leggings", props ->
        new ArmorItem(ButcheryRemnantArmor.DRAGON, ArmorType.LEGGINGS, props.fireResistant()));
    public static final Item DRAGON_SCALE_ARMOR_BOOTS = register("dragon_scale_armor_boots", props ->
        new ArmorItem(ButcheryRemnantArmor.DRAGON, ArmorType.BOOTS, props.fireResistant()));
    public static final Item TURTLE_SHELL_ARMOR_CHESTPLATE = register("turtle_shell_armor_chestplate", props ->
        new ArmorItem(ButcheryRemnantArmor.TURTLE, ArmorType.CHESTPLATE, props));
    public static final Item TURTLE_SHELL_ARMOR_LEGGINGS = register("turtle_shell_armor_leggings", props ->
        new ArmorItem(ButcheryRemnantArmor.TURTLE, ArmorType.LEGGINGS, props));
    public static final Item TURTLE_SHELL_ARMOR_BOOTS = register("turtle_shell_armor_boots", props ->
        new ArmorItem(ButcheryRemnantArmor.TURTLE, ArmorType.BOOTS, props));
    public static final Item FUR_SUIT_HELMET = register("fur_suit_helmet", props ->
        new ArmorItem(ButcheryRemnantArmor.FUR, ArmorType.HELMET, props));
    public static final Item FUR_SUIT_CHESTPLATE = register("fur_suit_chestplate", props ->
        new ArmorItem(ButcheryRemnantArmor.FUR, ArmorType.CHESTPLATE, props));
    public static final Item FUR_SUIT_LEGGINGS = register("fur_suit_leggings", props ->
        new ArmorItem(ButcheryRemnantArmor.FUR, ArmorType.LEGGINGS, props));
    public static final Item FUR_SUIT_BOOTS = register("fur_suit_boots", props ->
        new ArmorItem(ButcheryRemnantArmor.FUR, ArmorType.BOOTS, props));
    public static final Item BUTCHERS_APRON_CHESTPLATE = register("butchers_apron_chestplate", props ->
        new ArmorItem(ButcheryRemnantArmor.APRON, ArmorType.CHESTPLATE, props));
    public static final Item BLOODY_BUTCHERS_APRON_CHESTPLATE = register("bloody_butchers_apron_chestplate", props ->
        new ArmorItem(ButcheryRemnantArmor.BLOODY_APRON, ArmorType.CHESTPLATE, props));
    public static final Item COOKED_INTESTINES = register("cooked_intestines", props ->
        new RemnantFoodItem(props, 4, 0.3F, false, eater -> eater.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 1, false, false))));
    public static final Item COOKED_SHULKER_MEAT = register("cooked_shulker_meat", props ->
        new RemnantFoodItem(props, 10, 0.3F, false, eater -> eater.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60, 1, false, false))));

    public static final Item RAG = register("rag", props -> new net.mcreator.butchery.item.WetCleaningItem(props.stacksTo(1), 5));
    public static final Item SPONGE = register("sponge", props -> new net.mcreator.butchery.item.WetCleaningItem(props, 10));

    public static void initialize() {
        // Calling this method loads the class and registers its items.
    }

    private static Item chunks(Item.Properties props, int nutrition) {
        return new Item(props.food(new net.minecraft.world.food.FoodProperties.Builder()
            .nutrition(nutrition).saturationModifier(0.3F).build()));
    }

    private static Item register(String path, Function<Item.Properties, Item> factory) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ButcheryFabric.MOD_ID, path);
        return Items.registerItem(ResourceKey.create(Registries.ITEM, id), factory);
    }
}



