package com.byazt.fim;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11179t;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fim.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 596, 73})
public class C7775i extends C11179t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f33254vf;

    public C7775i(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f33254vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m34279vf(View view, String str, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, view);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(-99999987, 142102);
        sparseArray.put(-99999985, Void.class);
        this.f33254vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m34278vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 142103);
        sparseArray.put(-99999985, Void.class);
        this.f33254vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m34277a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 142104);
        sparseArray.put(-99999985, Void.class);
        this.f33254vf.apply(sparseArray);
    }
}
