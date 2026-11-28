package net.mcreator.survivalreimagined.compat.jade;

import net.mcreator.survivalreimagined.SurvivalReimaginedMod;
import net.mcreator.survivalreimagined.block.entity.MillstoneBlockEntity;
import net.minecraft.network.RegistryFriendlyByteBuf;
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

public enum MillstoneJadeProvider implements IBlockComponentProvider, StreamServerDataProvider<BlockAccessor, MillstoneJadeProvider.Data> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        Data data = decodeFromData(accessor).orElse(null);
        if (data == null || (data.inventory().stream().allMatch(ItemStack::isEmpty))) return;

        IElementHelper helper = IElementHelper.get();
        tooltip.add(helper.item(data.inventory().get(0)));
        tooltip.append(helper.spacer(4, 0));
        tooltip.append(helper.progress(data.total() <= 0 ? 0F : (float) data.progress() / data.total()).translate(new Vec2(-2, 0)));
        tooltip.append(helper.item(data.inventory().get(1)));
    }



    @Override
    public Data streamData(BlockAccessor accessor) {
        MillstoneBlockEntity millstone = (MillstoneBlockEntity) accessor.getBlockEntity();
        return new Data(List.of(millstone.getItem(1), millstone.getItem(0)),
                millstone.getPersistentData().getInt("Milling"), 8);
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Data> streamCodec() { return Data.STREAM_CODEC; }

    @Override
    public ResourceLocation getUid() { return SurvivalReimaginedJadePlugin.MILLSTONE_PROGRESS; }

    public record Data(List<ItemStack> inventory, int progress, int total) {
        public static final StreamCodec<RegistryFriendlyByteBuf, Data> STREAM_CODEC = StreamCodec.composite(
                ItemStack.OPTIONAL_LIST_STREAM_CODEC, Data::inventory,
                ByteBufCodecs.VAR_INT, Data::progress,
                ByteBufCodecs.VAR_INT, Data::total,
                Data::new);
    }
}
