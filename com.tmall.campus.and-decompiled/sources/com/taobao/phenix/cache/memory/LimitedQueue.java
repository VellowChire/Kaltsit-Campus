package com.taobao.phenix.cache.memory;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
public class LimitedQueue<E> extends ConcurrentLinkedQueue<E> {
    private int limit;

    public LimitedQueue(int i) {
        this.limit = i;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        boolean zAdd = super.add(e);
        while (zAdd && size() > this.limit) {
            super.remove();
        }
        return zAdd;
    }
}
