package com.noodlegamer76.shadered.event;

import com.mojang.blaze3d.systems.RenderSystem;
import com.noodlegamer76.shadered.Shadered;
import com.noodlegamer76.shadered.client.renderer.skybox.SkyboxRenderer;
import com.noodlegamer76.shadered.client.util.ModRenderTypes;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPK;
import com.noodlegamer76.shadered.gameloader.files.source.vpk.VPKLoader;
import com.noodlegamer76.shadered.gameloader.info.games.GameInfos;
import com.noodlegamer76.shadered.gameloader.load.source.model.ModelLoader;
import com.noodlegamer76.shadered.world.block.InitBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.nio.file.Path;

@Mod.EventBusSubscriber(modid = Shadered.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientSetup {

    @SubscribeEvent
    public static void setupClient(FMLClientSetupEvent event) {
        //TODO: make a proper loading system that works with resource reloads
        SkyboxRenderer.getInstance().setup();

        RenderSystem.recordRenderCall(() -> {
            Path vpkPath = GameInfos.GARRYS_MOD.vpkPaths().get(0);
            VPK vpk = VPKLoader.loadFile(vpkPath);
            if (vpk != null) {
                ModelLoader.loadModel(vpk, "models/chairs", "armchair");
            }
        });

        ItemBlockRenderTypes.setRenderLayer(InitBlocks.SKYBLOCK.get(), ModRenderTypes.SKYBLOCK);
        ItemBlockRenderTypes.setRenderLayer(InitBlocks.SKYBLOCK_STAIRS.get(), ModRenderTypes.SKYBLOCK);
        ItemBlockRenderTypes.setRenderLayer(InitBlocks.SKYBLOCK_SLAB.get(), ModRenderTypes.SKYBLOCK);
    }
}
