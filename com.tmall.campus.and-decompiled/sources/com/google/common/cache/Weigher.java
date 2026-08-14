package com.google.common.cache;

/* JADX INFO: loaded from: classes4.dex */
public interface Weigher<K, V> {
    int weigh(K k, V v);
}
