package com.taobao.phenix.cache.memory;

import com.taobao.phenix.cache.LruCache;

/* JADX INFO: loaded from: classes6.dex */
public class NonOpMemoryCache implements LruCache<String, CachedRootImage> {
    @Override // com.taobao.phenix.cache.LruCache
    public void clear() {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public CachedRootImage get(String str) {
        return null;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public float hotPercent() {
        return 0.0f;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public int maxSize() {
        return 0;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean put(int i, String str, CachedRootImage cachedRootImage) {
        return false;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public CachedRootImage remove(String str) {
        return null;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public void resize(int i, float f) {
    }

    @Override // com.taobao.phenix.cache.LruCache
    public int size() {
        return 0;
    }

    @Override // com.taobao.phenix.cache.LruCache
    public boolean trimTo(int i) {
        return false;
    }
}
