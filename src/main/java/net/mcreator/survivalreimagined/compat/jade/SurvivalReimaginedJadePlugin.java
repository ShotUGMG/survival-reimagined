package net.mcreator.survivalreimagined.compat.jade;


import net.mcreator.survivalreimagined.SurvivalReimaginedMod;
import net.mcreator.survivalreimagined.block.*;
import net.mcreator.survivalreimagined.block.entity.*;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public final class SurvivalReimaginedJadePlugin implements IWailaPlugin {
    public static final ResourceLocation MACHINE_INFO = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "machine_info");
    public static final ResourceLocation FORGE_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "forge_progress");
    public static final ResourceLocation MPT_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "mpt_progress");
    public static final ResourceLocation MILLSTONE_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "millstone_progress");
    public static final ResourceLocation DRYING_RACK_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "drying_rack_progress");
    public static final ResourceLocation MRT_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "metal_refining_table");
    public static final ResourceLocation CAMPFIRE_PROGRESS = ResourceLocation.fromNamespaceAndPath(SurvivalReimaginedMod.MODID, "campfire_progress");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(ForgeJadeProvider.INSTANCE, ForgeBlockEntity.class);
        registration.registerBlockDataProvider(ForgeJadeProvider.INSTANCE, AdvancedAlloyForgeBlockEntity.class);
        registration.registerBlockDataProvider(MineralProcessingJadeProvider.INSTANCE, MineralProcessingTableBlockEntity.class);
        registration.registerBlockDataProvider(MillstoneJadeProvider.INSTANCE, MillstoneBlockEntity.class);
        registration.registerBlockDataProvider(DryingRackJadeProvider.INSTANCE, DryingRackBlockEntity.class);
        registration.registerBlockDataProvider(MetalRefiningTableJadeProvider.INSTANCE, MetalRefiningTableBlockEntity.class);
        registration.registerBlockDataProvider(CampfireJadeProvider.INSTANCE, CampfireBlockEntity.class);
        registration.registerBlockDataProvider(RuneMagicInfuserJadeProvider.INSTANCE, RuneMagicInfuserBlockEntity.class);
        registration.registerBlockDataProvider(TanningBarrelJadeProvider.INSTANCE, TanningBarrelBlockEntity.class);
        registration.registerBlockDataProvider(CrudeTorchJadeProvider.INSTANCE, CrudeTorchBlockEntity.class);


        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, ForgeBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, AdvancedAlloyForgeBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, MineralProcessingTableBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, DryingRackBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, MetalRefiningTableBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, CampfireBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, RuneMagicInfuserBlockEntity.class);
        registration.registerItemStorage(InventoryJadeProvider.INSTANCE, TanningBarrelBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(ForgeJadeProvider.INSTANCE, ForgeBlock.class);
        registration.registerBlockComponent(ForgeJadeProvider.INSTANCE, AdvancedAlloyForgeBlock.class);
        registration.registerBlockComponent(MineralProcessingJadeProvider.INSTANCE, MineralProcessingTableBlock.class);
        registration.registerBlockComponent(MillstoneJadeProvider.INSTANCE, MillstoneBlock.class);
        registration.registerBlockComponent(DryingRackJadeProvider.INSTANCE, DryingRackBlock.class);
        registration.registerBlockComponent(MetalRefiningTableJadeProvider.INSTANCE, MetalRefiningTableBlock.class);
        registration.registerBlockComponent(CampfireJadeProvider.INSTANCE, CampfireBlock.class);
        registration.registerBlockComponent(CrudeTorchJadeProvider.INSTANCE, CrudeTorchBlock.class);
        registration.registerBlockComponent(RuneMagicInfuserJadeProvider.INSTANCE, RuneMagicInfuserBlock.class);
        registration.registerBlockComponent(TanningBarrelJadeProvider.INSTANCE, TanningBarrelBlock.class);
        registration.registerItemStorageClient(InventoryJadeProvider.INSTANCE);
    }
}
