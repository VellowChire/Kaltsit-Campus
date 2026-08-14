package com.byazt.zjs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zjs.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 239, 16})
public class C11076vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f50786vf;

    public C11076vf(Object obj) {
        this.f50786vf = obj != null ? (Function) obj : C7715vf.f32906a;
    }

    /* JADX INFO: renamed from: vf */
    public void m54027vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 223101);
        sparseArray.put(-99999985, Void.class);
        this.f50786vf.apply(sparseArray);
    }
}
