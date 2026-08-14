package com.byazt.fim;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fim.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 596, 15})
public class C7776t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f33255vf;

    public C7776t(Function<SparseArray<Object>, Object> function) {
        this.f33255vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public String m34283vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 267001);
        sparseArray.put(-99999985, String.class);
        return (String) this.f33255vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public String m34280a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 267002);
        sparseArray.put(-99999985, String.class);
        return (String) this.f33255vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: t */
    public String m34282t() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 267003);
        sparseArray.put(-99999985, String.class);
        return (String) this.f33255vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: dt */
    public String m34281dt() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 267004);
        sparseArray.put(-99999985, String.class);
        return (String) this.f33255vf.apply(sparseArray);
    }
}
