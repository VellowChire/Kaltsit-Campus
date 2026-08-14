package com.taobao.phenix.builder;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.taobao.phenix.cache.LruCache;
import com.taobao.phenix.cache.memory.CachedRootImage;
import com.taobao.phenix.cache.memory.ImageCacheAndPool;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.manager.MemCacheManager;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class MemCacheBuilder {
    public ComponentCallbacks2 mComponentCallbacks;
    public Context mContext;
    public boolean mHaveBuilt;
    public Float mHotPercent;
    public Integer mMaxSize;
    public LruCache<String, CachedRootImage> mMemoryCache;

    public LruCache<String, CachedRootImage> memoryCache() {
        return this.mMemoryCache;
    }

    public synchronized LruCache<String, CachedRootImage> build() {
        if (this.mHaveBuilt) {
            return this.mMemoryCache;
        }
        Context contextApplicationContext = Phenix.instance().applicationContext();
        this.mContext = contextApplicationContext;
        Preconditions.checkNotNull(contextApplicationContext, "Phenix.with(Context) hasn't been called before MemCacheBuilder building");
        this.mHaveBuilt = true;
        LruCache<String, CachedRootImage> lruCache = this.mMemoryCache;
        if (lruCache != null) {
            int iMaxSize = lruCache.maxSize();
            float fHotPercent = this.mMemoryCache.hotPercent();
            Integer num = this.mMaxSize;
            int iIntValue = num != null ? num.intValue() : iMaxSize;
            Float f = this.mHotPercent;
            float fFloatValue = f != null ? f.floatValue() : fHotPercent;
            if (iMaxSize != iIntValue || Math.abs(fHotPercent - fFloatValue) >= 1.0E-4d) {
                this.mMemoryCache.resize(iIntValue, fFloatValue);
            }
            return registerComponentCallbacks(this.mMemoryCache);
        }
        if (this.mMaxSize == null) {
            this.mMaxSize = Integer.valueOf(MemCacheManager.getMaxAvailableSize(this.mContext));
        }
        if (this.mHotPercent == null) {
            this.mHotPercent = Float.valueOf(0.2f);
        }
        ImageCacheAndPool imageCacheAndPool = new ImageCacheAndPool(this.mMaxSize.intValue(), this.mHotPercent.floatValue());
        this.mMemoryCache = imageCacheAndPool;
        return registerComponentCallbacks(imageCacheAndPool);
    }

    public final LruCache<String, CachedRootImage> registerComponentCallbacks(final LruCache<String, CachedRootImage> lruCache) {
        ComponentCallbacks2 componentCallbacks2 = new ComponentCallbacks2() { // from class: com.taobao.phenix.builder.MemCacheBuilder.1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i) {
                UnitedLog.m78568d("ImageCachePool", "ComponentCallbacks2 onTrimMemory, level=%d", Integer.valueOf(i));
                if (i >= 60) {
                    lruCache.clear();
                    UnitedLog.m78579w("ImageCachePool", "clear all at TRIM_MEMORY_MODERATE", new Object[0]);
                } else if (i >= 40) {
                    int size = lruCache.size() / 2;
                    lruCache.trimTo(size);
                    UnitedLog.m78579w("ImageCachePool", "trim to size=%d at TRIM_MEMORY_BACKGROUND", Integer.valueOf(size));
                }
            }
        };
        this.mComponentCallbacks = componentCallbacks2;
        this.mContext.registerComponentCallbacks(componentCallbacks2);
        return lruCache;
    }

    public void finalize() {
        try {
            super.finalize();
            ComponentCallbacks2 componentCallbacks2 = this.mComponentCallbacks;
            if (componentCallbacks2 != null) {
                this.mContext.unregisterComponentCallbacks(componentCallbacks2);
            }
        } catch (Throwable unused) {
            if (this.mComponentCallbacks != null) {
                this.mContext.unregisterComponentCallbacks(this.mComponentCallbacks);
            }
        }
    }
}
