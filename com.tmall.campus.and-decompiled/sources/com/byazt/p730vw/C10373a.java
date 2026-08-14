package com.byazt.p730vw;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2106, 63})
public class C10373a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f47112vf;

    public C10373a(Function<SparseArray<Object>, Object> function) {
        this.f47112vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo37174vf(View view, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(-99999987, 151101);
        sparseArray.put(-99999985, Void.class);
        this.f47112vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo37172a(View view, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(-99999987, 151102);
        sparseArray.put(-99999985, Void.class);
        this.f47112vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo37175vf(View view, String str, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, view);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(-99999987, 151103);
        sparseArray.put(-99999985, Void.class);
        this.f47112vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo37173vf(View view, float f, float f2) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, view);
        sparseArray.put(1, Float.valueOf(f));
        sparseArray.put(2, Float.valueOf(f2));
        sparseArray.put(-99999987, 151104);
        sparseArray.put(-99999985, Void.class);
        this.f47112vf.apply(sparseArray);
    }
}
