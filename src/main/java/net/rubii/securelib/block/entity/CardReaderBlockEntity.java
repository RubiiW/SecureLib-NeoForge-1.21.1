package net.rubii.securelib.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.rubii.securelib.api.block.entity.AbstractCardReaderBlockEntity;
import org.jetbrains.annotations.NotNull;

public class CardReaderBlockEntity extends AbstractCardReaderBlockEntity {
    private int timer = 0;

    public CardReaderBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.CARD_READER_BE.get(), pos, blockState);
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
}
