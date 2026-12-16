/* SPDX-License-Identifier: MIT */

package li.cil.manual.api.prefab.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import li.cil.manual.api.render.FontRenderer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.LightCoordsUtil;

/**
 * Implementation of the {@link FontRenderer} interface using the default Minecraft font renderer.
 */
public final class MinecraftFontRenderer implements FontRenderer {
    private final net.minecraft.client.gui.Font font;

    public MinecraftFontRenderer(final net.minecraft.client.gui.Font font) {
        this.font = font;
    }

    @Override
    public void submit(final CharSequence value, final int argb, final PoseStack poseStack, final OrderedSubmitNodeCollector collector) {
        final FormattedCharSequence text = FormattedCharSequence.forward(value.toString(), Style.EMPTY);
        collector.submitText(poseStack, 0, 0, text, false, Font.DisplayMode.NORMAL, LightCoordsUtil.FULL_BRIGHT, argb, 0, 0);
    }

    @Override
    public void draw(final GuiGraphicsExtractor graphics, final CharSequence value, final int argb) {
        graphics.text(font, value.toString(), 0, 0, argb, false);
    }

    @Override
    public int width(final CharSequence value) {
        return font.width(value.toString());
    }

    @Override
    public int width(final Component value) {
        return font.width(value);
    }

    @Override
    public int lineHeight() {
        return font.lineHeight;
    }
}
