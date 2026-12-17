package com.ksoichiro.mcmod.fancyicecream.neoforge;

import com.ksoichiro.mcmod.fancyicecream.FancyIceCream;
import com.ksoichiro.mcmod.fancyicecream.item.ModelRegistrar;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(FancyIceCream.MOD_ID)
public class FancyIceCreamNeoForge {
    public FancyIceCreamNeoForge(IEventBus modEventBus) {
        FancyIceCreamNeoForgeItems.register(modEventBus);
        FancyIceCreamNeoForgeEntityType.register(modEventBus);
        FancyIceCreamNeoForgeTab.register(modEventBus);
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            FancyIceCreamNeoForgeEntityRenderers.register(modEventBus);
        }
        try {
            ModelRegistrar.registerModels();
        } catch (NoClassDefFoundError e) {
            // Client-only classes not available on dedicated server
        }
    }
}
