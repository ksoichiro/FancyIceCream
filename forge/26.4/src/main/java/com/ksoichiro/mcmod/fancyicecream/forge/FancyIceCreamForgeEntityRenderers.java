package com.ksoichiro.mcmod.fancyicecream.forge;

import com.ksoichiro.mcmod.fancyicecream.FancyIceCream;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamCup;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamCupRenderer;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamStand;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamStandRenderer;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.TripleIceCreamStand;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.TripleIceCreamStandRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;

// MC 26.4 replaced EntityRenderersEvent.RegisterRenderers with a client registry keyed by entity type ID,
// so each renderer is registered under the same name as its entity type.
// Client-only: ClientRegistries must not be loaded on a dedicated server.
public class FancyIceCreamForgeEntityRenderers {
    private static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERER = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, FancyIceCream.MOD_ID);

    static {
        ENTITY_RENDERER.register("ice_cream_stand", () -> (EntityRendererProvider<IceCreamStand>) IceCreamStandRenderer::new);
        ENTITY_RENDERER.register("triple_ice_cream_stand", () -> (EntityRendererProvider<TripleIceCreamStand>) TripleIceCreamStandRenderer::new);
        ENTITY_RENDERER.register("ice_cream_cup", () -> (EntityRendererProvider<IceCreamCup>) IceCreamCupRenderer::new);
    }

    public static void register(BusGroup busGroup) {
        ENTITY_RENDERER.register(busGroup);
    }
}
