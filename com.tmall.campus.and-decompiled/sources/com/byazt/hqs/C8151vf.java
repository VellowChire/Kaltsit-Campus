package com.byazt.hqs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hqs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 767, 16})
public class C8151vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f35488vf;

    public C8151vf(Function<SparseArray<Object>, Object> function) {
        this.f35488vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo31608vf() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 244101);
        sparseArray.put(-99999985, Void.class);
        this.f35488vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo31585vf(int i, String str, boolean z) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(2, Boolean.valueOf(z));
        sparseArray.put(-99999987, 244102);
        sparseArray.put(-99999985, Void.class);
        this.f35488vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo31607a() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 244103);
        sparseArray.put(-99999985, Void.class);
        this.f35488vf.apply(sparseArray);
    }
}
