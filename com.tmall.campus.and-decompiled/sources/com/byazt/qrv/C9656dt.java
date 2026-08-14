package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 71})
public class C9656dt {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43317vf;

    public C9656dt(Function<SparseArray<Object>, Object> function) {
        this.f43317vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39309vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 132101);
        sparseArray.put(-99999985, Void.class);
        this.f43317vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39310vf(AbstractC9909z abstractC9909z) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9909z);
        sparseArray.put(-99999987, 132102);
        sparseArray.put(-99999985, Void.class);
        this.f43317vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39308vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 132104);
        sparseArray.put(-99999985, Void.class);
        this.f43317vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo39307a(AbstractC9909z abstractC9909z) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9909z);
        sparseArray.put(-99999987, 132103);
        sparseArray.put(-99999985, Void.class);
        this.f43317vf.apply(sparseArray);
    }
}
