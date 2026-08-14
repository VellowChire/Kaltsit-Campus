package com.taobao.phenix.common;

import android.graphics.Bitmap;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes6.dex */
public class SizeUtil {
    public static int getResizedDimension(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        double d2 = i2;
        return ((double) i) * d > d2 ? (int) (d2 / d) : i;
    }

    public static int getSplitHeight(int i) {
        return i & 65535;
    }

    public static int getSplitWidth(int i) {
        return (i & SupportMenu.CATEGORY_MASK) >> 16;
    }

    public static int mergeWH(int i, int i2) {
        return (i << 16) | (i2 & 65535);
    }

    public static int findBestSampleSize(int i, int i2, int i3, int i4) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    public static int getBitmapSize(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getHeight() * bitmap.getRowBytes();
        }
    }
}
