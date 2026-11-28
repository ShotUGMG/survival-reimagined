package net.mcreator.survivalreimagined.compat.jade;

import net.mcreator.survivalreimagined.block.entity.AdvancedAlloyForgeBlockEntity;
import net.mcreator.survivalreimagined.block.entity.ForgeBlockEntity;
import net.mcreator.survivalreimagined.configuration.SurvivalReimaginedConfigConfiguration;
import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.StreamServerDataProvider;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElementHelper;

import java.util.List;
import java.util.stream.IntStream;

public enum ForgeJadeProvider implements IBlockComponentProvider, StreamServerDataProvider<BlockAccessor, ForgeJadeProvider.Data> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        Data data = decodeFromData(accessor).orElse(null);
        if (data == null || (!data.advanced()) && data.inventory().stream().allMatch(ItemStack::isEmpty)) {
            return;
        }

        IElementHelper helper = IElementHelper.get();
        tooltip.add(helper.item(data.inventory().get(0)));
        tooltip.append(helper.item(data.inventory().get(1)));
        tooltip.append(helper.spacer(4, 0));
        tooltip.append(helper.progress(data.total() == 0 ? 0F : (float) data.progress() / data.total()).translate(new Vec2(-2, 0)));
        tooltip.append(helper.item(data.inventory().get(2)));
        if (data.advanced() && shouldShowMachineDetails(accessor)) {
            tooltip.add(Component.translatable("tooltip.survival_reimagined.jade.reactor_rod_capacity", data.capacity(), data.maxCapacity()));
            if (!data.upgrades().isEmpty()) {
                tooltip.add(Component.translatable("tooltip.survival_reimagined.jade.installed_upgrades"));
                for (ItemStack upgrade : data.upgrades()) {
                    tooltip.add(Component.literal("- " + upgrade.getHoverName().getString()));
                }
            }
        }
    }

    private static boolean shouldShowMachineDetails(BlockAccessor accessor) {
        return !SurvivalReimaginedConfigConfiguration.JADE_MACHINE_DETAILS_REQUIRE_SNEAK.get() || (accessor.getPlayer() != null && accessor.getPlayer().isShiftKeyDown());
    }

    @Override
    public Data streamData(BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof ForgeBlockEntity forge) {
            return new Data(forge.getPersistentData().getInt("BurnTime"), 60, List.of(forge.getItem(0),
                    forge.getItem(1), forge.getItem(3)), false, 0, 0, List.of());
        }
        AdvancedAlloyForgeBlockEntity forge = (AdvancedAlloyForgeBlockEntity) accessor.getBlockEntity();
        return new Data(forge.getPersistentData().getInt("SmeltTime"), 300, List.of(forge.getItem(1),
                forge.getItem(2), forge.getItem(0)), true,
                forge.getPersistentData().getInt("FuelCapacity"), forge.getPersistentData().getInt("FuelCapacityMax"), IntStream.rangeClosed(4, 7).mapToObj(forge::getItem).toList());
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Data> streamCodec() {
        return Data.STREAM_CODEC;
    }

    @Override
    public ResourceLocation getUid() {
        return SurvivalReimaginedJadePlugin.FORGE_PROGRESS;
    }

    public record Data(int progress, int total, List<ItemStack> inventory, boolean advanced, int capacity, int maxCapacity, List<ItemStack> upgrades) {
        private Extra extra() { return new Extra(advanced, capacity, maxCapacity, upgrades); }

        public static final StreamCodec<RegistryFriendlyByteBuf, Data> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Data::progress,
                ByteBufCodecs.VAR_INT, Data::total,
                ItemStack.OPTIONAL_LIST_STREAM_CODEC, Data::inventory,
                Extra.STREAM_CODEC, Data::extra,
                (progress, total, inventory, extra) -> new Data(progress, total, inventory, extra.advanced(), extra.capacity(), extra.maxCapacity(), extra.upgrades())
        );

        private record Extra(boolean advanced, int capacity, int maxCapacity, List<ItemStack> upgrades) {
            private static final StreamCodec<RegistryFriendlyByteBuf, Extra> STREAM_CODEC = StreamCodec.composite(
                    ByteBufCodecs.BOOL, Extra::advanced,
                    ByteBufCodecs.VAR_INT, Extra::capacity,
                    ByteBufCodecs.VAR_INT, Extra::maxCapacity,
                    ItemStack.OPTIONAL_LIST_STREAM_CODEC, Extra::upgrades,
                    Extra::new
            );
        }
    }
}