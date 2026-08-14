package com.nirvana.tools.jsoner;

import android.util.LruCache;

/* JADX INFO: loaded from: classes6.dex */
public class JsonCache {
    private LruCache<Class, C17032a> mJsonCache = new LruCache<>(100);

    public void clearCache() {
        this.mJsonCache.evictAll();
    }

    public C17032a getJsonClass(Class cls) {
        return this.mJsonCache.get(cls);
    }

    public void putJsonClass(Class cls, C17032a c17032a) {
        this.mJsonCache.put(cls, c17032a);
    }
}
