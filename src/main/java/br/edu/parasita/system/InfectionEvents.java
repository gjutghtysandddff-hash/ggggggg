package br.edu.parasita.system;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import br.edu.parasita.ParasitaMod;
@Mod.EventBusSubscriber(modid = ParasitaMod.MODID)
public class InfectionEvents {
    @SubscribeEvent
    public static void onDamage(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide) return;
        int stage = player.getPersistentData().getInt("parasita_stage");
        if (stage < 1 || player.getPersistentData().getLong("parasita_cooldown") > player.level().getGameTime()) return;
        if (player.getHealth() - event.getAmount() > 0) return;
        event.setCanceled(true);
        player.setHealth(Math.max(6.0F, player.getMaxHealth() * 0.35F));
        player.clearFire();
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 160, 1));
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 240, 0));
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 240, 1));
        player.getPersistentData().putLong("parasita_cooldown", player.level().getGameTime() + 12000L);
        player.getPersistentData().putInt("parasita_stage", Math.min(3, stage + 1));
        player.displayClientMessage(net.minecraft.network.chat.Component.literal("O PARASITA ASSUMIU O CONTROLE..."), true);
    }
}
