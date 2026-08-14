package com.alibaba.android.umbrella.link;

import androidx.collection.LruCache;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkLogCache<T> {
    public final LruCache<Integer, T> lruCache = new LruCache<>(300);
    public final AtomicInteger listIndex = new AtomicInteger(0);

    public interface LinkLogConsumer<T> {
        void consume(T t);
    }

    public void add(T t) {
        this.lruCache.put(Integer.valueOf(this.listIndex.getAndIncrement()), t);
    }

    public void consumeAndEraseLocked(LinkLogConsumer<T> linkLogConsumer) {
        Iterator<T> it = this.lruCache.snapshot().values().iterator();
        while (it.hasNext()) {
            linkLogConsumer.consume(it.next());
        }
        this.lruCache.evictAll();
        this.listIndex.set(0);
    }

    public void resizeCacheIfNeed(int i) {
        if (this.lruCache.maxSize() == i) {
            return;
        }
        this.lruCache.resize(i);
    }
}
