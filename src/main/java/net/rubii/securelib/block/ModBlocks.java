package net.rubii.securelib.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rubii.securelib.SecureLib;
import net.rubii.securelib.block.custom.*;
import net.rubii.securelib.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SecureLib.MODID);

    public static final DeferredBlock<Block> CARD_READER = registerBlock("card_reader", () ->
            new CardReaderBlock(BlockBehaviour.Properties.of()
            .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion(),
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.DECORATED_POT_BREAK, true, 20
    ));

    public static final DeferredBlock<Block> KEYPAD = registerBlock("keypad", () ->
            new KeypadBlock(BlockBehaviour.Properties.of()
            .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion(),
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, 20
    ));

    public static final DeferredBlock<Block> KEYPAD_READER = registerBlock("keypad_reader", () ->
            new KeypadReaderBlock(BlockBehaviour.Properties.of()
            .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion(),
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.DECORATED_POT_BREAK, true, 20
    ));

    public static final DeferredBlock<Block> CARD_PRINTER = registerBlock("card_printer", () ->
            new CardPrinterBlock(BlockBehaviour.Properties.of()
            .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion()
    ));

    public static final DeferredBlock<Block> CARD_WRITER = registerBlock("card_writer", () ->
            new CardWriterBlock(BlockBehaviour.Properties.of()
            .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion()
    ));

    public static final DeferredBlock<Block> TRICARD_WRITER = registerBlock("tricard_writer", () ->
            new TricardWriterBlock(BlockBehaviour.Properties.of()
                    .strength(30f).destroyTime(1f).requiresCorrectToolForDrops().sound(SoundType.METAL).noOcclusion()
            ));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
