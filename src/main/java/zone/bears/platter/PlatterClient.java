package zone.bears.platter;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import zone.bears.platter.client.PlatterBlockEntityRenderState;
import zone.bears.platter.client.PlatterRenderer;
import zone.bears.platter.tile.PlatterTile;

import static zone.bears.platter.Registration.personal_platter_tile;
import static zone.bears.platter.Registration.platter_tile;

@Mod(value = Platter.MODID, dist = Dist.CLIENT)
public class PlatterClient {
    public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(Platter.MODID);
    public static final DeferredHolder<BlockEntityRendererProvider<?, ?>, BlockEntityRendererProvider<PlatterTile, PlatterBlockEntityRenderState>> PLATTERBLOCKENTITYRENDERER = BLOCK_ENTITY_RENDERERS.registerRenderer(platter_tile, PlatterRenderer::new);
    public static final DeferredHolder<BlockEntityRendererProvider<?, ?>, BlockEntityRendererProvider<PlatterTile, PlatterBlockEntityRenderState>> PERSONALPLATTERBLOCKENTITYRENDERER = BLOCK_ENTITY_RENDERERS.registerRenderer(personal_platter_tile, PlatterRenderer::new);

    public PlatterClient(IEventBus modEventBus) {
        BLOCK_ENTITY_RENDERERS.register(modEventBus);
    }
}
