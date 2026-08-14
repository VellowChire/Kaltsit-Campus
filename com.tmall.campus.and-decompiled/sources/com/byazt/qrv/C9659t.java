package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 15})
public class C9659t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43320vf;

    public C9659t(Function<SparseArray<Object>, Object> function) {
        this.f43320vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39254vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 164101);
        sparseArray.put(-99999985, Void.class);
        this.f43320vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39255vf(List<AbstractC9897fo> list) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, list);
        sparseArray.put(-99999987, 164102);
        sparseArray.put(-99999985, Void.class);
        this.f43320vf.apply(sparseArray);
    }
}
