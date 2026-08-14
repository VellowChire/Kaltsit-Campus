package io.noties.markwon.image;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import io.noties.markwon.image.ImageSize;

/* JADX INFO: loaded from: classes8.dex */
public class ImageSizeResolverDef extends ImageSizeResolver {
    public static final String TAG = "MD_ImageSizeResolverDef";
    protected static final String UNIT_EM = "em";
    protected static final String UNIT_PERCENT = "%";
    public static final String UNIT_PX = "px";
    public static final String UNIT_RPX = "rpx";

    @Override // io.noties.markwon.image.ImageSizeResolver
    @NonNull
    public Rect resolveImageSize(@NonNull AsyncDrawable asyncDrawable) {
        Log.d(TAG, "resolveImageSize ");
        return resolveImageSize(asyncDrawable, asyncDrawable.getImageSize(), asyncDrawable.getResult().getBounds(), asyncDrawable.getLastKnownCanvasWidth(), asyncDrawable.getLastKnowTextSize());
    }

    @NonNull
    public Rect resolveImageSize(@NonNull AsyncDrawable asyncDrawable, @Nullable ImageSize imageSize, @NonNull Rect rect, int i, float f) {
        int iResolveAbsolute;
        if (imageSize == null) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            float f2 = i;
            float f3 = (2.0f * f2) / MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TOTAL_CACHED_LEN;
            if (iHeight < iWidth && i > 0) {
                int i2 = (int) ((f2 / iWidth) * iHeight);
                int i3 = (int) (180 * f3);
                iHeight = i2 > i3 ? i3 : i2;
                iWidth = i;
            } else if (iWidth <= iHeight && i > 0) {
                iHeight = (int) (180 * f3);
                iWidth = (int) ((iHeight / rect.height()) * iWidth);
            }
            Rect rect2 = new Rect(0, 0, iWidth, iHeight);
            if (iWidth > i) {
                return new Rect(0, 0, i, (int) ((rect2.height() / (iWidth / f2)) + 0.5f));
            }
            return rect2;
        }
        ImageSize.Dimension dimension = imageSize.width;
        ImageSize.Dimension dimension2 = imageSize.height;
        int iWidth2 = rect.width();
        int iHeight2 = rect.height();
        float f4 = iWidth2 / iHeight2;
        if (dimension != null) {
            if (UNIT_PERCENT.equals(dimension.unit)) {
                iResolveAbsolute = (int) ((i * (dimension.value / 100.0f)) + 0.5f);
            } else {
                iResolveAbsolute = resolveAbsolute(dimension, iWidth2, f);
            }
            return new Rect(0, 0, iResolveAbsolute, (dimension2 == null || UNIT_PERCENT.equals(dimension2.unit)) ? (int) ((iResolveAbsolute / f4) + 0.5f) : resolveAbsolute(dimension2, iHeight2, f));
        }
        if (dimension2 == null || UNIT_PERCENT.equals(dimension2.unit)) {
            return rect;
        }
        int iResolveAbsolute2 = resolveAbsolute(dimension2, iHeight2, f);
        return new Rect(0, 0, (int) ((iResolveAbsolute2 * f4) + 0.5f), iResolveAbsolute2);
    }

    private int dpToPx(Context context, float f) {
        if (context != null) {
            return Math.round(f * context.getResources().getDisplayMetrics().density);
        }
        return Math.round(f * 2.0f);
    }

    public int resolveAbsolute(@NonNull ImageSize.Dimension dimension, int i, float f) {
        float f2;
        if ("em".equals(dimension.unit)) {
            f2 = dimension.value * f;
        } else {
            f2 = dimension.value;
        }
        return (int) (f2 + 0.5f);
    }
}
