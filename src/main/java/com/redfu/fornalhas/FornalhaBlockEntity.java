package com.redfu.fornalhas;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class FornalhaBlockEntity extends BlockEntity implements WorldlyContainer, ExtendedMenuProvider<Integer> {
    private final ItemStack[] items = {ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
    public int progress = 0;
    public int burnTime = 0;
    public int burnTotal = 1;

    public final ContainerData data = new ContainerData() {
        @Override public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> cookTotal();
                case 2 -> burnTime;
                default -> burnTotal;
            };
        }
        @Override public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 2 -> burnTime = value;
                case 3 -> burnTotal = value;
                default -> {}
            }
        }
        @Override public int getCount() { return 4; }
    };

    public FornalhaBlockEntity(BlockPos pos, BlockState state) {
        super(FornalhasMod.FURNACE_TYPE, pos, state);
    }

    public int tier() {
        return getBlockState().getBlock() instanceof FornalhaBlock f ? f.tier : 0;
    }

    public int cookTotal() {
        return Math.max(1, 200 / FornalhasMod.SPEED[tier()]);
    }

    private Optional<RecipeHolder<SmeltingRecipe>> recipe(ServerLevel level) {
        if (items[0].isEmpty()) return Optional.empty();
        return level.recipeAccess().getRecipeFor(RecipeType.SMELTING,
                new SingleRecipeInput(items[0]), level);
    }

    private int fuelDuration(ItemStack stack) {
        if (stack.is(Items.COAL) || stack.is(Items.CHARCOAL)) return 1600;
        if (stack.is(Items.COAL_BLOCK)) return 16000;
        if (stack.is(Items.LAVA_BUCKET)) return 20000;
        if (stack.is(Items.BLAZE_ROD)) return 2400;
        if (stack.is(Items.STICK)) return 100;
        if (stack.has(DataComponents.COOKING_FUEL)) return 300;
        return 0;
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        if ((burnTime > 0 || tier() == 5) && !items[0].isEmpty()
                && level.getRandom().nextInt(60) == 0) {
            level.playSound(null, pos, FornalhasMod.BURN_SOUNDS[tier()],
                    net.minecraft.sounds.SoundSource.BLOCKS, 0.6f, 1.0f);
        }
        boolean lit = burnTime > 0;
        Optional<RecipeHolder<SmeltingRecipe>> recipe = recipe(serverLevel);
        boolean canSmelt = recipe.isPresent() && canFit(recipe.get().value()
                .assemble(new SingleRecipeInput(items[0])));
        if (burnTime > 0) burnTime--;
        if (canSmelt) {
            if (burnTime == 0 && tier() < 5) {
                int duration = fuelDuration(items[1]);
                if (duration > 0) {
                    burnTime = burnTotal = duration * (tier() + 1);
                    items[1].shrink(1);
                    if (items[1].isEmpty()) items[1] = ItemStack.EMPTY;
                    setChanged();
                }
            }
            if (burnTime > 0 || tier() == 5) {
                progress++;
                if (progress >= cookTotal()) {
                    progress = 0;
                    ItemStack result = recipe.get().value().assemble(new SingleRecipeInput(items[0]));
                    if (items[2].isEmpty()) items[2] = result;
                    else items[2].grow(result.getCount());
                    items[0].shrink(1);
                    if (items[0].isEmpty()) items[0] = ItemStack.EMPTY;
                    setChanged();
                }
            } else {
                progress = Math.max(0, progress - 2);
            }
        } else {
            progress = Math.max(0, progress - 2);
        }
        boolean nowLit = burnTime > 0 || (tier() == 5 && canSmelt);
        if (nowLit != state.getValue(FornalhaBlock.LIT)) {
            level.setBlock(pos, state.setValue(FornalhaBlock.LIT, nowLit), 3);
        }
    }

    private boolean canFit(ItemStack result) {
        return items[2].isEmpty()
                || (ItemStack.isSameItemSameComponents(items[2], result)
                && items[2].getCount() + result.getCount() <= items[2].getMaxStackSize());
    }

    @Override public int[] getSlotsForFace(Direction side) {
        if (side == Direction.UP) return new int[]{0};
        if (side == Direction.DOWN) return new int[]{2, 1};
        return new int[]{1};
    }
    @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) {
        return slot != 2;
    }
    @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
        return slot == 2;
    }

    @Override public int getContainerSize() { return 3; }
    @Override public boolean isEmpty() {
        for (ItemStack s : items) if (!s.isEmpty()) return false;
        return true;
    }
    @Override public ItemStack getItem(int slot) { return items[slot]; }
    @Override public ItemStack removeItem(int slot, int amount) {
        ItemStack result = items[slot].split(amount);
        if (items[slot].isEmpty()) items[slot] = ItemStack.EMPTY;
        setChanged();
        return result;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) {
        ItemStack result = items[slot];
        items[slot] = ItemStack.EMPTY;
        return result;
    }
    @Override public void setItem(int slot, ItemStack stack) {
        items[slot] = stack;
        setChanged();
    }
    @Override public boolean stillValid(Player player) { return true; }
    @Override public void clearContent() {
        for (int i = 0; i < 3; i++) items[i] = ItemStack.EMPTY;
    }

    @Override public Integer getScreenOpeningData(ServerPlayer player) { return tier(); }
    @Override public Component getDisplayName() { return getBlockState().getBlock().getName(); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new FornalhaMenu(id, inventory, this, data);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        for (int i = 0; i < 3; i++) out.store("item" + i, ItemStack.OPTIONAL_CODEC, items[i]);
        out.putInt("progress", progress);
        out.putInt("burnTime", burnTime);
        out.putInt("burnTotal", burnTotal);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        for (int i = 0; i < 3; i++) items[i] = in.read("item" + i, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        progress = in.getIntOr("progress", 0);
        burnTime = in.getIntOr("burnTime", 0);
        burnTotal = Math.max(1, in.getIntOr("burnTotal", 1));
    }
}
