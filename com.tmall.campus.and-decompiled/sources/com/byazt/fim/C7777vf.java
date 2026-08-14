package com.byazt.fim;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fim.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 596, 16})
public class C7777vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f33256vf;

    public C7777vf(Function<SparseArray<Object>, Object> function) {
        this.f33256vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m34286vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 268013);
        sparseArray.put(-99999985, Void.class);
        this.f33256vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m34285vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268014);
        sparseArray.put(-99999985, Void.class);
        this.f33256vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m34284a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 268015);
        sparseArray.put(-99999985, Void.class);
        this.f33256vf.apply(sparseArray);
    }
}
