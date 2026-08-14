package com.byazt.p821zr;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zr.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1462, 15})
public class C11179t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f51250vf;

    public C11179t(Function<SparseArray<Object>, Object> function) {
        this.f51250vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39314vf(View view, float f, float f2, boolean z) {
        SparseArray<Object> sparseArray = new SparseArray<>(6);
        sparseArray.put(0, view);
        sparseArray.put(1, Float.valueOf(f));
        sparseArray.put(2, Float.valueOf(f2));
        sparseArray.put(3, Boolean.valueOf(z));
        sparseArray.put(-99999987, 142101);
        sparseArray.put(-99999985, Void.class);
        this.f51250vf.apply(sparseArray);
    }
}
