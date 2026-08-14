package com.taobao.phenix.cache;

/* JADX INFO: loaded from: classes6.dex */
public interface LruCache<K, V> {
    void clear();

    V get(K k);

    float hotPercent();

    int maxSize();

    boolean put(int i, K k, V v);

    V remove(K k);

    void resize(int i, float f);

    int size();

    boolean trimTo(int i);
}
