package br.edu.parasita.registry;

import br.edu.parasita.ParasitaMod;
import br.edu.parasita.entity.ParasiteMonster;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ParasitaMod.MODID);

    public static final RegistryObject<EntityType<ParasiteMonster>> PARASITE_MONSTER =
        ENTITIES.register("parasite_monster", () ->
            EntityType.Builder.of(ParasiteMonster::new, MobCategory.MONSTER)
                .sized(0.75F, 2.45F)
                .clientTrackingRange(8)
                .build("parasita:parasite_monster")
        );

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }
}
