package com.taobao.phenix.compat;

import com.taobao.fresco.disk.cache.CacheEventListener;

/* JADX INFO: loaded from: classes6.dex */
public class NoOpCacheEventListener implements CacheEventListener {
    public static NoOpCacheEventListener sInstance;

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onEviction(CacheEventListener.EvictionReason evictionReason, int i, long j) {
    }

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onHit() {
    }

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onMiss() {
    }

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onReadException() {
    }

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onWriteAttempt() {
    }

    @Override // com.taobao.fresco.disk.cache.CacheEventListener
    public void onWriteException() {
    }

    public static synchronized NoOpCacheEventListener instance() {
        try {
            if (sInstance == null) {
                sInstance = new NoOpCacheEventListener();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }
}
