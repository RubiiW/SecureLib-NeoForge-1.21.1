package net.rubii.securelib;

import net.minecraft.util.Tuple;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.util.thread.SidedThreadGroups;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.rubii.securelib.api.SecureLibBlocksRegistry;
import net.rubii.securelib.block.entity.ModBlockEntities;
import net.rubii.securelib.block.entity.renderer.CardWriterBlockEntityRenderer;
import net.rubii.securelib.block.entity.renderer.TricardWriterBlockEntityRenderer;
import net.rubii.securelib.components.ModDataComponents;
import net.rubii.securelib.item.ModItems;
import net.rubii.securelib.network.ModNetworking;
import net.rubii.securelib.screen.ModMenuTypes;
import net.rubii.securelib.screen.custom.*;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

import net.rubii.securelib.block.ModBlocks;
import net.rubii.securelib.util.ModCreativeModeTabs;

@Mod(SecureLib.MODID)
public class SecureLib {
    public static final String MODID = "securelib";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SecureLib(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(ModNetworking::register);

        SecureLibBlocksRegistry.registerCardReader(ModBlocks.CARD_READER);
        SecureLibBlocksRegistry.registerKeypad(ModBlocks.KEYPAD);
        SecureLibBlocksRegistry.registerKeypadReader(ModBlocks.KEYPAD_READER);

        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onRegisterMenuScreens(RegisterMenuScreensEvent event){
            event.register(ModMenuTypes.KEYPAD_MENU.get(), KeypadScreen::new);
            event.register(ModMenuTypes.KEYPAD_READER_MENU.get(), KeypadReaderScreen::new);
            event.register(ModMenuTypes.CARD_PRINTER_MENU.get(), CardPrinterScreen::new);
            event.register(ModMenuTypes.CARD_WRITER_MENU.get(), CardWriterScreen::new);
            event.register(ModMenuTypes.CARD_WRITER_ALT_MENU.get(), CardWriterAltScreen::new);
        }

        @SubscribeEvent
        public static void onRegisterBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event){
            event.registerBlockEntityRenderer(ModBlockEntities.CARD_WRITER_BE.get(), CardWriterBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(ModBlockEntities.TRICARD_WRITER_BE.get(), TricardWriterBlockEntityRenderer::new);
        }
    }
}