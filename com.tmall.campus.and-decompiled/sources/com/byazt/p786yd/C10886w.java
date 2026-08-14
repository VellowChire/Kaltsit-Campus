package com.byazt.p786yd;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 80})
public class C10886w {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f49484vf;

    public C10886w(Function<SparseArray<Object>, Object> function) {
        this.f49484vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m53110vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 270032);
        sparseArray.put(-99999985, Void.class);
        this.f49484vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m53111vf(AbstractC10884t abstractC10884t) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC10884t);
        sparseArray.put(-99999987, 270033);
        sparseArray.put(-99999985, Void.class);
        this.f49484vf.apply(sparseArray);
    }
}
