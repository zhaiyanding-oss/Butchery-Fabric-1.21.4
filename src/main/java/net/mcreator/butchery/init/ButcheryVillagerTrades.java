package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

public final class ButcheryVillagerTrades {
    private ButcheryVillagerTrades() {}

    public static void initialize() {
        sell(1, 3, ButcheryModItems.SPONGE);
        sell(1, 2, net.mcreator.butchery.fluid.BloodSystem.GRATE);
        sell(1, 2, ButcheryModBlocks.HOOK);
        buy(1, ButcheryModItems.RAW_TBONE_STEAK, 1);
        buy(1, ButcheryModItems.RAW_SALMON, 1);
        buy(1, ButcheryModItems.HEART, 1);
        sell(1, 1, ButcheryModItems.COOKED_LEG_OF_LAMB);
        sell(1, 1, ButcheryModItems.COOKED_MULE_STEAK);
        sell(2, 5, ButcheryModItems.WISHBONE);
        sell(2, 4, ButcheryAcid.ACID);
        sell(3, 4, ButcheryModItems.IRON_CLEAVER);
        sell(3, 4, ButcheryModItems.IRON_SKINNING_KNIFE);
        sell(3, 2, ButcheryModItems.COW_SKIN);
        sell(3, 2, ButcheryModItems.OCELOT_SKIN);
        sell(3, 2, ButcheryModItems.CREEPER_SKIN);
        sell(4, 2, ButcheryWorkshop.BASIN);
        sell(5, 26, ButcheryModItems.DIAMOND_HAMMER);
    }

    private static void sell(int level, int emeralds, ItemLike stock) {
        register(level, new ItemCost(Items.EMERALD, emeralds), new ItemStack(stock));
    }

    private static void buy(int level, ItemLike stock, int emeralds) {
        register(level, new ItemCost(stock), new ItemStack(Items.EMERALD, emeralds));
    }

    private static void register(int level, ItemCost cost, ItemStack product) {
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.BUTCHER, level,
            trades -> trades.add((trader, random) -> new MerchantOffer(cost, product.copy(), 10, 5, 0.05F)));
    }
}

