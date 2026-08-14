package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 73})
public class C9657i {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43318vf;

    public C9657i(Function<SparseArray<Object>, Object> function) {
        this.f43318vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo46175vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 143101);
        sparseArray.put(-99999985, Void.class);
        this.f43318vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo46176vf(List<AbstractC9901ju> list) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, list);
        sparseArray.put(-99999987, 143102);
        sparseArray.put(-99999985, Void.class);
        this.f43318vf.apply(sparseArray);
    }
}
