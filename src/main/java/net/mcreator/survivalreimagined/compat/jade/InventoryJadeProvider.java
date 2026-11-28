package net.mcreator.survivalreimagined.compat.jade;

import net.mcreator.survivalreimagined.block.entity.AdvancedAlloyForgeBlockEntity;
import net.mcreator.survivalreimagined.block.entity.ForgeBlockEntity;
import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.Accessor;
import snownee.jade.api.view.*;

import java.util.ArrayList;
import java.util.List;

public enum InventoryJadeProvider implements IServerExtensionProvider<ItemStack>, IClientExtensionProvider<ItemStack, ItemView> {
    INSTANCE;

    private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath("survival_reimagined", "forge_inventory");

    public static boolean isUpgrade(ItemStack stack) {
        return stack.is(SurvivalReimaginedModItems.FUEL_UPGRADE.get())
                || stack.is(SurvivalReimaginedModItems.FUEL_UPGRADE_MKII.get())
                || stack.is(SurvivalReimaginedModItems.YIELD_UPGRADE.get())
                || stack.is(SurvivalReimaginedModItems.YIELD_UPGRADE_MKII.get())
                || stack.is(SurvivalReimaginedModItems.YIELD_UPGRADE_MKIII.get())
                || stack.is(SurvivalReimaginedModItems.EFFICIENCY_UPGRADE.get())
                || stack.is(SurvivalReimaginedModItems.BLOCK_PACKAGING_UPGRADE.get());
    }

    @Override
    public List<ViewGroup<ItemStack>> getGroups(Accessor<?> accessor) {
        List<ItemStack> visibleItems = new ArrayList<>();



        if (accessor.getTarget() instanceof AdvancedAlloyForgeBlockEntity forge) {
            addReactorRodIfPresent(visibleItems, forge.getItem(3));


            for (int slot = 4; slot <= 7; slot++) {
                ItemStack upgrade = forge.getItem(slot);
                if (isUpgrade(upgrade)) {
                    visibleItems.add(upgrade.copy());
                }
            }
        } else if (accessor.getTarget() instanceof ForgeBlockEntity forge) {
            ItemStack fuel = forge.getItem(2);
            if (fuel.is(TagKey.create(Registries.ITEM, ResourceLocation.parse("c:fuels")))) {
                visibleItems.add(fuel.copy());
            }
        }
        return visibleItems.isEmpty() ? List.of() : List.of(new ViewGroup<>(visibleItems));
    }

    private static void addReactorRodIfPresent(List<ItemStack> visibleItems, ItemStack rod) {
        if (rod.is(SurvivalReimaginedModItems.REACTOR_ROD.get())
        || rod.is(SurvivalReimaginedModItems.ADVANCED_REACTOR_ROD.get())
        || rod.is(SurvivalReimaginedModItems.DEPLETED_REACTOR_ROD.get())
        || rod.is(SurvivalReimaginedModItems.DRAINED_ADVANCED_REACTOR_ROD.get())) {
            visibleItems.add(rod.copy());
        }
    }


    @Override
    public List<ClientViewGroup<ItemView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<ItemStack>> groups) {
        return ClientViewGroup.map(groups, ItemView::new, null);
    }

    @Override
    public ResourceLocation getUid() { return UID; }
}
