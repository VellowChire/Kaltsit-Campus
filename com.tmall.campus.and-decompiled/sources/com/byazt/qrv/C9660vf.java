package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p649se.AbstractC9906vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 16})
public class C9660vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43321vf;

    public C9660vf(Function<SparseArray<Object>, Object> function) {
        this.f43321vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39208vf(AbstractC9895a abstractC9895a) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(-99999987, 114102);
        sparseArray.put(-99999985, Void.class);
        this.f43321vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39210vf(AbstractC9906vf abstractC9906vf) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9906vf);
        sparseArray.put(-99999987, 114103);
        sparseArray.put(-99999985, Void.class);
        this.f43321vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo39207a(AbstractC9895a abstractC9895a) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(-99999987, 114104);
        sparseArray.put(-99999985, Void.class);
        this.f43321vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39209vf(AbstractC9895a abstractC9895a, AbstractC9906vf abstractC9906vf) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(1, abstractC9906vf);
        sparseArray.put(-99999987, 114105);
        sparseArray.put(-99999985, Void.class);
        this.f43321vf.apply(sparseArray);
    }
}
