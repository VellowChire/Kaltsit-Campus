package com.byazt.fim;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fim.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 596, 80})
public class C7778w {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f33257vf;

    public C7778w(Function<SparseArray<Object>, Object> function) {
        this.f33257vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m34287vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 270012);
        sparseArray.put(-99999985, Void.class);
        this.f33257vf.apply(sparseArray);
    }
}
