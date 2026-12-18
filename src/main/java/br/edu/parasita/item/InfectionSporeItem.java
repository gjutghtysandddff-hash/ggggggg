package br.edu.parasita.item;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
public class InfectionSporeItem extends Item {
    public InfectionSporeItem(Properties properties) { super(properties); }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, net.minecraft.world.InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            int stage = player.getPersistentData().getInt("parasita_stage");
            player.getPersistentData().putInt("parasita_stage", Math.min(3, stage + 1));
            player.displayClientMessage(net.minecraft.network.chat.Component.literal("A infecção avançou..."), true);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
