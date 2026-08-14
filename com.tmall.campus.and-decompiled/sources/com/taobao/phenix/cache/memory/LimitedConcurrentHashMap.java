package com.taobao.phenix.cache.memory;

import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class LimitedConcurrentHashMap<K, V> extends ConcurrentHashMap<K, V> {
    private static final long serialVersionUID = 1;
    private final int maxSize;
    private final ArrayDeque<K> orderQueue;

    public LimitedConcurrentHashMap(int i) {
        super(i);
        this.orderQueue = new ArrayDeque<>();
        this.maxSize = i;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        V v2;
        synchronized (this) {
            try {
                v2 = (V) super.putIfAbsent(k, v);
                if (v2 == null) {
                    this.orderQueue.offer(k);
                    while (this.orderQueue.size() > this.maxSize) {
                        K kPoll = this.orderQueue.poll();
                        if (kPoll != null) {
                            remove(kPoll);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v2;
    }
}
