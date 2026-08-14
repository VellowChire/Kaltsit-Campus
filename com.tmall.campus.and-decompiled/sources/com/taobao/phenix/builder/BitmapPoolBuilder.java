package com.taobao.phenix.builder;

import com.taobao.pexode.Pexode;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.cache.memory.CachedRootImage;
import com.taobao.phenix.intf.Phenix;

/* JADX INFO: loaded from: classes6.dex */
public class BitmapPoolBuilder {
    public BitmapPool mBitmapPool;
    public boolean mHaveBuilt;
    public Integer mMaxSize;

    public synchronized BitmapPool build() {
        BitmapPool bitmapPool;
        if (Pexode.isAshmemSupported()) {
            return null;
        }
        if (this.mHaveBuilt && (bitmapPool = this.mBitmapPool) != null) {
            return bitmapPool;
        }
        this.mHaveBuilt = true;
        BitmapPool bitmapPool2 = this.mBitmapPool;
        if (bitmapPool2 == null) {
            LruCache<String, CachedRootImage> lruCacheMemoryCache = Phenix.instance().memCacheBuilder().memoryCache();
            if (lruCacheMemoryCache instanceof BitmapPool) {
                BitmapPool bitmapPool3 = (BitmapPool) lruCacheMemoryCache;
                this.mBitmapPool = bitmapPool3;
                Integer num = this.mMaxSize;
                bitmapPool3.maxPoolSize(num != null ? num.intValue() : lruCacheMemoryCache.maxSize() / 4);
            }
        } else {
            Integer num2 = this.mMaxSize;
            if (num2 != null) {
                bitmapPool2.maxPoolSize(num2.intValue());
            }
        }
        return this.mBitmapPool;
    }
}
