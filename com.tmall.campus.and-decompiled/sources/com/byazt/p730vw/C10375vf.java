package com.byazt.p730vw;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vw.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2106, 16})
public class C10375vf extends C10373a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f47114vf;

    public C10375vf(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47114vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m50632vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 151105);
        sparseArray.put(-99999985, Void.class);
        this.f47114vf.apply(sparseArray);
    }
}
