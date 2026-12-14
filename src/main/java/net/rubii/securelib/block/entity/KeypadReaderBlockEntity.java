package net.rubii.securelib.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.rubii.securelib.api.block.entity.AbstractKeypadReaderBlockEntity;
import net.rubii.securelib.screen.custom.KeypadReaderMenu;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class KeypadReaderBlockEntity extends AbstractKeypadReaderBlockEntity implements MenuProvider {
    private int timer = 0;

    public KeypadReaderBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.KEYPAD_READER_BE.get(), pos, blockState);
    }

    //DATA
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        tag.putInt("timer", timer);

        super.saveAdditional(tag, registries);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);

        timer = tag.getInt("timer");
    }

    public void decreaseTimer() {
        if (timer > 0) timer--;
    }

    public void setTimer(int timer) {
        this.timer = timer;
    }

    public int getTimer() {
        return this.timer;
    }

    //MENU
    @Override
    @NotNull
    public Component getDisplayName() {
        return Component.translatable("block.securelib.keypad");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int i, @NotNull Inventory inventory, @NotNull Player player) {
        return new KeypadReaderMenu(i, inventory, this);
    }
}
