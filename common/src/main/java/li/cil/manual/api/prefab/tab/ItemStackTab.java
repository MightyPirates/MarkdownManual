/* SPDX-License-Identifier: MIT */

package li.cil.manual.api.prefab.tab;

import com.google.common.base.Suppliers;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/**
 * Simple implementation of a tab icon renderer using an item stack as its graphic.
 */
public final class ItemStackTab extends AbstractTab {
    private final Supplier<ItemStack> stack;

    public ItemStackTab(final String path, @Nullable final Component tooltip, final Supplier<ItemStack> stack) {
        super(path, tooltip);
        this.stack = Suppliers.memoize(stack::get);
    }

    @Override
    public void renderIcon(final GuiGraphicsExtractor graphics) {
        graphics.fakeItem(stack.get(), 0, 0);
    }
}
