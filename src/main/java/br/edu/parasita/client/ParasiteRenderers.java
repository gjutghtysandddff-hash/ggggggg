package br.edu.parasita.client;

import br.edu.parasita.ParasitaMod;
import br.edu.parasita.registry.ModEntities;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ParasitaMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ParasiteRenderers {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.PARASITE_MONSTER.get(), context ->
            new ZombieRenderer(context) {
                @Override
                public ResourceLocation getTextureLocation(net.minecraft.world.entity.monster.Zombie entity) {
                    return new ResourceLocation(ParasitaMod.MODID, "textures/entity/parasite_monster.png");
                }
            }
        );
    }
}
