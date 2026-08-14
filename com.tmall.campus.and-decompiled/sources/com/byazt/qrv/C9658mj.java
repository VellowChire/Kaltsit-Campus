package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 120})
public class C9658mj {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43319vf;

    public C9658mj(Function<SparseArray<Object>, Object> function) {
        this.f43319vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo36139vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 124101);
        sparseArray.put(-99999985, Void.class);
        this.f43319vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo36140vf(AbstractC9903lg abstractC9903lg) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9903lg);
        sparseArray.put(-99999987, 124102);
        sparseArray.put(-99999985, Void.class);
        this.f43319vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo36138vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 124104);
        sparseArray.put(-99999985, Void.class);
        this.f43319vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo36137a(AbstractC9903lg abstractC9903lg) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9903lg);
        sparseArray.put(-99999987, 124103);
        sparseArray.put(-99999985, Void.class);
        this.f43319vf.apply(sparseArray);
    }
}
