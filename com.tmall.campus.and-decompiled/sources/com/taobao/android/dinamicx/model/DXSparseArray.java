package com.taobao.android.dinamicx.model;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes6.dex */
public class DXSparseArray<E> extends SparseArray<E> {
    public DXSparseArray() {
    }

    public DXSparseArray(int i) {
        super(i);
    }

    public DXSparseArray(DXSparseArray<E> dXSparseArray) {
        putAll(dXSparseArray);
    }

    public void putAll(DXSparseArray<E> dXSparseArray) {
        if (dXSparseArray == null) {
            return;
        }
        for (int i = 0; i < dXSparseArray.size(); i++) {
            put(dXSparseArray.keyAt(i), dXSparseArray.valueAt(i));
        }
    }
}
