package com.byazt.p746wm;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p747wn.AbstractC10479vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wm.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1965, 63})
public class C10473a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f47659vf;

    public C10473a(Function<SparseArray<Object>, Object> function) {
        this.f47659vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m51077vf(int i, AbstractC10479vf abstractC10479vf) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, abstractC10479vf);
        sparseArray.put(-99999987, 122101);
        sparseArray.put(-99999985, Void.class);
        this.f47659vf.apply(sparseArray);
    }
}
