package br.edu.parasita.item;

import br.edu.parasita.registry.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Starts the Parasite cocoon sequence. The player is hidden during the
 * incubation and the parasite body is spawned when the sequence completes.
 */
public class TransformationCoreItem extends Item {
    public TransformationCoreItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            if (player.getPersistentData().getBoolean("parasita_transforming")
                    || player.getPersistentData().getBoolean("parasita_transformed")) {
                player.displayClientMessage(Component.literal("A transformação já está em andamento."), true);
                return InteractionResultHolder.consume(stack);
            }
            player.getPersistentData().putBoolean("parasita_transforming", true);
            player.getPersistentData().putLong("parasita_transform_end", level.getGameTime() + 100L);
            player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 105, 0, false, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 105, 5, false, false, false));
            player.displayClientMessage(Component.literal("O casulo está envolvendo seu corpo..."), true);
            level.playSound(null, player.blockPosition(), SoundEvents.SCULK_CATALYST_BLOOM,
                    SoundSource.PLAYERS, 1.0F, 0.65F);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
