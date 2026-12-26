package fr.geming400.easeit.client;

import net.minecraft.util.math.ColorHelper;

import java.time.Duration;

public final class EaseItUtils {
    private EaseItUtils() {}

    /**
     * Sets the given alpha to the argb value.
     * <p>
     * When <b>rendering text</b>, if the alpha value is {@code < 0x05} then it renders
     * as it the alpha value was {@code 0xFF} instead.
     * <p>
     * This fixes that by returning {@code 0x05} instead, which is close
     * enough to being hidden. The human eye can't see the difference.
     * @see ColorHelper.Argb#withAlpha
     */
    public static int withFixedAlpha(int alpha, int argb) {
        return alpha < 0x05
                ? ColorHelper.Argb.withAlpha(0x05, argb)
                : ColorHelper.Argb.withAlpha(alpha, argb);
    }

    /**
     * Sets the given alpha to the argb value.
     * <p>
     * When rendering text, if the alpha value is {@code < 0x05} then it renders
     * as it the alpha value was {@code 0xFF} instead.
     * <p>
     * This fixes that by returning {@code 0x05} instead, so that it never
     * becomes invisible.
     * @see ColorHelper.Argb#withAlpha
     */
    public static int withFixedAlpha(float alpha, int argb) {
        return withFixedAlpha((int) (alpha * 255), argb);
    }

    public static int durationToTicks(Duration duration) {
        return Math.toIntExact(duration.toSeconds() * 20);
    }
}
