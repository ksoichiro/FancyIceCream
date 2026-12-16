package com.ksoichiro.mcmod.fancyicecream.fabric;

import com.ksoichiro.mcmod.fancyicecream.FancyIceCream;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamCup;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamCupRenderer;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamStand;
import com.ksoichiro.mcmod.fancyicecream.entity.decoration.TripleIceCreamStand;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class FancyIceCreamFabricEntityType {
    public static EntityType<IceCreamStand> ICE_CREAM_STAND;
    public static EntityType<TripleIceCreamStand> TRIPLE_ICE_CREAM_STAND;
    public static EntityType<IceCreamCup> ICE_CREAM_CUP;

    public static void register() {
        ICE_CREAM_STAND = Registry.register(BuiltInRegistries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "ice_cream_stand"),
                EntityType.Builder
                        .<IceCreamStand>of(IceCreamStand::new, MobCategory.MISC)
                        .sized(0.5F, 0.5F)
                        .clientTrackingRange(10)
                        .updateInterval(Integer.MAX_VALUE)
                        .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "ice_cream_stand"))));

        TRIPLE_ICE_CREAM_STAND = Registry.register(BuiltInRegistries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "triple_ice_cream_stand"),
                EntityType.Builder
                        .<TripleIceCreamStand>of(TripleIceCreamStand::new, MobCategory.MISC)
                        .sized(0.5F, 0.5F)
                        .clientTrackingRange(10)
                        .updateInterval(Integer.MAX_VALUE)
                        .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "triple_ice_cream_stand"))));

        ICE_CREAM_CUP = Registry.register(BuiltInRegistries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "ice_cream_cup"),
                EntityType.Builder
                        .<IceCreamCup>of(IceCreamCup::new, MobCategory.MISC)
                        .sized(0.5F, 0.5F)
                        .clientTrackingRange(10)
                        .updateInterval(Integer.MAX_VALUE)
                        .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(FancyIceCream.MOD_ID, "ice_cream_cup"))));

    }

    // MC 26.4 turned entity renderers into a client registry and Fabric API dropped
    // EntityRendererRegistry. Fabric's transitive access widener exposes the vanilla helper.
    public static void registerRenderers() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ICE_CREAM_STAND,
                com.ksoichiro.mcmod.fancyicecream.entity.decoration.IceCreamStandRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, TRIPLE_ICE_CREAM_STAND,
                com.ksoichiro.mcmod.fancyicecream.entity.decoration.TripleIceCreamStandRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ICE_CREAM_CUP,
                IceCreamCupRenderer::new);
    }
}
