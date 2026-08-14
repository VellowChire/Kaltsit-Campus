package com.taobao.phenix.bitmap;

import android.graphics.Bitmap;
import com.taobao.phenix.cache.memory.CachedRootImage;

/* JADX INFO: loaded from: classes6.dex */
public interface BitmapPool {
    Bitmap getFromPool(int i, int i2, Bitmap.Config config);

    void maxPoolSize(int i);

    boolean putIntoPool(CachedRootImage cachedRootImage);
}
