package com.ksoichiro.mcmod.fancyicecream.neoforge;

import com.ksoichiro.mcmod.fancyicecream.FancyIceCream;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamCupRenderer;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamStandRenderer;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.TripleIceCreamStandRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

// MC 26.4 replaced EntityRenderersEvent.RegisterRenderers with a client registry keyed by entity type ID.
// Client-only: ClientRegistries must not be loaded on a dedicated server.
public class FancyIceCreamNeoForgeEntityRenderers {
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERER = DependentDeferredRegister.createEntityRenderers(FancyIceCream.MOD_ID);

    static {
        ENTITY_RENDERER.registerRenderer(FancyIceCreamNeoForgeEntityType.ICE_CREAM_STAND, IceCreamStandRenderer::new);
        ENTITY_RENDERER.registerRenderer(FancyIceCreamNeoForgeEntityType.TRIPLE_ICE_CREAM_STAND, TripleIceCreamStandRenderer::new);
        ENTITY_RENDERER.registerRenderer(FancyIceCreamNeoForgeEntityType.ICE_CREAM_CUP, IceCreamCupRenderer::new);
    }

    public static void register(IEventBus modEventBus) {
        ENTITY_RENDERER.register(modEventBus);
    }
}
