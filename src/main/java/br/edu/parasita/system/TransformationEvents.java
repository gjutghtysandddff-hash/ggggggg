package br.edu.parasita.system;

import br.edu.parasita.ParasitaMod;
import br.edu.parasita.registry.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ParasitaMod.MODID)
public class TransformationEvents {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;

        if (player.getPersistentData().getBoolean("parasita_transformed")
                && player.getVehicle() == null) {
            player.getPersistentData().putBoolean("parasita_transformed", false);
            player.removeEffect(MobEffects.INVISIBILITY);
            player.displayClientMessage(Component.literal("Você saiu do corpo do Parasita."), true);
        }

        if (player.getPersistentData().getBoolean("parasita_transforming")
                && player.level().getGameTime() >= player.getPersistentData().getLong("parasita_transform_end")) {
            player.getPersistentData().putBoolean("parasita_transforming", false);
            var parasite = ModEntities.PARASITE_MONSTER.get().create(player.level());
            if (parasite == null) return;

            parasite.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
            parasite.setCustomName(Component.literal("Você — Parasita"));
            parasite.setPersistenceRequired();
            player.level().addFreshEntity(parasite);

            player.removeEffect(MobEffects.BLINDNESS);
            player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 60 * 60, 0, false, false, false));
            player.startRiding(parasite, true);
            player.getPersistentData().putBoolean("parasita_transformed", true);
            player.displayClientMessage(Component.literal("Transformação completa! WASD controla o Parasita. Pressione Shift para sair."), true);
        }
    }
}
