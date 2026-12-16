/* SPDX-License-Identifier: MIT */

package li.cil.manual.api.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.network.chat.Component;

/**
 * Base interface for font renderers.
 */
public interface FontRenderer {
    /**
     * Submit a string for world rendering, at the origin of the current transform.
     * <p>
     * GUI rendering uses a completely separate collector; use
     * {@link #draw(GuiGraphicsExtractor, CharSequence, int)} there instead.
     * <p>
     * Note that submitted geometry is drawn after the extract pass has completed, so
     * implementations must not retain a reference to a mutable {@code value}.
     *
     * @param value     the string to render.
     * @param argb      the color to render the string with.
     * @param poseStack the current transform stack.
     * @param collector the collector to submit the string to.
     */
    void submit(final CharSequence value, final int argb, final PoseStack poseStack, final OrderedSubmitNodeCollector collector);

    /**
     * Draws a string at the origin of the current transform of the specified graphics context.
     *
     * @param graphics the current graphics context.
     * @param value    the string to render.
     * @param argb     the color to render the string with.
     */
    void draw(final GuiGraphicsExtractor graphics, final CharSequence value, final int argb);

    /**
     * Computes the rendered width of the provided character sequence.
     *
     * @param value the value to get the render width for.
     * @return the render width of the specified value.
     */
    int width(final CharSequence value);

    /**
     * Computes the rendered width of the provided text component.
     *
     * @param value the value to get the render width for.
     * @return the render width of the specified value.
     */
    int width(final Component value);

    /**
     * Get the height of the characters drawn with the font renderer, in pixels.
     *
     * @return the height of the drawn characters.
     */
    int lineHeight();
}
