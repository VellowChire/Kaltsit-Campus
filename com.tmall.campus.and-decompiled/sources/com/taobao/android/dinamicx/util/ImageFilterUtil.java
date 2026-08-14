package com.taobao.android.dinamicx.util;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class ImageFilterUtil {
    @Nullable
    public static ColorFilter getImageColorFilterFromType(int i) {
        if (i != 1) {
            return null;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        return new ColorMatrixColorFilter(colorMatrix);
    }

    public static void setFilterToImageView(@NonNull ImageView imageView, int i) {
        setFilterToImageView(imageView, i, null);
    }

    public static void setFilterToImageView(@NonNull ImageView imageView, int i, @Nullable ColorFilter colorFilter) {
        ColorFilter imageColorFilterFromType = getImageColorFilterFromType(i);
        if (imageColorFilterFromType != null) {
            imageView.setColorFilter(imageColorFilterFromType);
        } else if (colorFilter != null) {
            imageView.setColorFilter(colorFilter);
        } else {
            imageView.clearColorFilter();
        }
    }
}
