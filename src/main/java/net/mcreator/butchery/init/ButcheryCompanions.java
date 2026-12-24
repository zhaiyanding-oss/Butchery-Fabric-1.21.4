package net.mcreator.butchery.init;

import java.util.LinkedHashMap;
import java.util.Map;
import net.mcreator.butchery.block.AnimalPartsBlock;

public final class ButcheryCompanions {
    public static final Map<String, ButcheryWildlife.Parts> CATS = registerCats();
    public static final AnimalPartsBlock.Drained SKINNED_CAT = ButcheryWildlife.registerDrained(
        "cat_carcass", properties -> new AnimalPartsBlock.SkinnedCat(properties, CompanionShapes::skinnedCat));

    private ButcheryCompanions() {}

    static void initialize() {}

    private static Map<String, ButcheryWildlife.Parts> registerCats() {
        Map<String, ButcheryWildlife.Parts> cats = new LinkedHashMap<>();
        for (String variant : new String[] {"tabby", "black", "red", "siamese", "british_shorthair",
                "calico", "persian", "ragdoll", "white", "jellie", "all_black"}) {
            String carcass = variant + "_cat_carcass";
            cats.put(variant, ButcheryWildlife.registerCarcasses(carcass, "drained_" + carcass,
                CompanionShapes::cat, properties -> new AnimalPartsBlock.DrainedCat(properties, CompanionShapes::drainedCat)));
            String head = (variant.equals("british_shorthair") ? "shorthair" : variant) + "_cat_head";
            ButcheryWildlife.registerHead(head, head + "_mount", CompanionShapes::catHead, CompanionShapes::catMount);
        }
        return Map.copyOf(cats);
    }
}
