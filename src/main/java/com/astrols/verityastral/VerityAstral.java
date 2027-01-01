package com.astrols.verityastral;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(VerityAstral.MOD_ID)
public final class VerityAstral {
    public static final String MOD_ID = "verityastral";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

    public static final DeferredBlock<Block> VERITY = register("verity");
    public static final DeferredBlock<Block> KAWAI = register("kawai");
    public static final DeferredBlock<Block> OBMAN = register("obman");
    public static final DeferredBlock<Block> ZHEST = register("zhest");
    public static final DeferredBlock<Block> FREAK = register("freak");
    public static final DeferredBlock<Block> GEITY = register("geity");
    public static final DeferredBlock<Block> LUBOV = register("lubov");
    public static final DeferredBlock<Block> MOGITY = register("mogity");
    public static final DeferredBlock<Block> PUZAT = register("puzat");
    public static final DeferredBlock<Block> VOPROS = register("vopros");

    private static DeferredBlock<Block> register(String name) {
        DeferredBlock<Block> block = BLOCKS.registerBlock(
            name, VerityBlock::new, BlockBehaviour.Properties.of().strength(1.5F, 6.0F)
        );
        ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    public VerityAstral(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(VerityCommands::registerCommands);
    }
}
