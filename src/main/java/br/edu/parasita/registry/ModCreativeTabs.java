package br.edu.parasita.registry;

import br.edu.parasita.ParasitaMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ParasitaMod.MODID);

    public static final RegistryObject<CreativeModeTab> PARASITA_TAB =
        TABS.register("parasita_tab", () ->
            CreativeModeTab.builder()
                .title(Component.literal("PARASITA"))
                .icon(() -> ModItems.CORE.get().getDefaultInstance())
                .displayItems((parameters, output) -> {
                    output.accept(ModItems.SPORE.get());
                    output.accept(ModItems.CORE.get());
                    output.accept(ModItems.JOURNAL.get());
                    output.accept(ModItems.PARASITE_SPAWN_EGG.get());
                })
                .build()
        );
}
