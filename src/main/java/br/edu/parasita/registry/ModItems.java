package br.edu.parasita.registry;

import br.edu.parasita.ParasitaMod;
import br.edu.parasita.item.InfectionSporeItem;
import br.edu.parasita.item.TransformationCoreItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, ParasitaMod.MODID);

    public static final RegistryObject<Item> SPORE =
        ITEMS.register("spore", () -> new InfectionSporeItem(new Item.Properties()));
    public static final RegistryObject<Item> CORE =
        ITEMS.register("core", () -> new TransformationCoreItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> JOURNAL =
        ITEMS.register("journal", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> PARASITE_SPAWN_EGG =
        ITEMS.register("parasite_spawn_egg", () ->
            new ForgeSpawnEggItem(ModEntities.PARASITE_MONSTER, 0x17151B, 0xA51C35, new Item.Properties())
        );

    public static void register(IEventBus bus) { ITEMS.register(bus); }
}
