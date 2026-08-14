package com.taobao.android.dinamicx.model;

/* JADX INFO: loaded from: classes6.dex */
public class DXSyncLongSparseArray<E> extends DXLongSparseArray<E> {
    public DXSyncLongSparseArray() {
    }

    public DXSyncLongSparseArray(int i) {
        super(i);
    }

    public DXSyncLongSparseArray(DXLongSparseArray<E> dXLongSparseArray) {
        putAll((DXLongSparseArray) dXLongSparseArray);
    }

    @Override // androidx.collection.LongSparseArray
    public synchronized void put(long j, E e) {
        super.put(j, e);
    }

    @Override // androidx.collection.LongSparseArray
    public synchronized E get(long j, E e) {
        return (E) super.get(j, e);
    }

    @Override // androidx.collection.LongSparseArray
    public synchronized E get(long j) {
        return (E) super.get(j);
    }
}
