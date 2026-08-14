package com.byazt.p562oh;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1166, 16})
public class C9292vf<E> extends SparseArray<E> {

    /* JADX INFO: renamed from: vf */
    public final SparseArray<Object> f41216vf;

    public C9292vf(SparseArray<Object> sparseArray) {
        this.f41216vf = sparseArray;
    }

    @Override // android.util.SparseArray
    public E get(int i, E e) {
        Object obj;
        E e2 = (E) super.get(i, null);
        if (e2 != null) {
            return e2;
        }
        SparseArray<Object> sparseArray = this.f41216vf;
        if (sparseArray != null && (obj = sparseArray.get(i, null)) != null) {
            e2 = (E) obj;
        }
        return e2 != null ? e2 : e;
    }

    @Override // android.util.SparseArray
    public boolean contains(int i) {
        if (super.contains(i)) {
            return true;
        }
        SparseArray<Object> sparseArray = this.f41216vf;
        return sparseArray != null && sparseArray.indexOfKey(i) >= 0;
    }

    /* JADX INFO: renamed from: vf */
    public SparseArray<Object> m43900vf() {
        return this.f41216vf;
    }
}
