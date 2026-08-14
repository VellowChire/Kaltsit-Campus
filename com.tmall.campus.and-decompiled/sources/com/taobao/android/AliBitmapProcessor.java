package com.taobao.android;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface AliBitmapProcessor {

    public interface AliBitmapSupplier {
        @NonNull
        Bitmap get(int width, int height, Bitmap.Config config);
    }

    String getId();

    Bitmap process(@NonNull String uri, @NonNull AliBitmapSupplier bitmapSupplier, @NonNull Bitmap source);
}
