package com.byazt.p562oh;

import android.util.SparseArray;
import com.byazt.odb.C9276vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oh.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1166, 71})
public class C9289dt {

    /* JADX INFO: renamed from: vf */
    public final SparseArray<Object> f41214vf;

    private C9289dt() {
        this.f41214vf = new SparseArray<>();
    }

    public C9289dt(SparseArray<Object> sparseArray) {
        this.f41214vf = C9276vf.m43836vf().m43837a() < 6803 ? new C9292vf(sparseArray) : sparseArray;
    }

    /* JADX INFO: renamed from: vf */
    public static C9289dt m43885vf() {
        return new C9289dt();
    }

    /* JADX INFO: renamed from: vf */
    public static C9289dt m43886vf(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
        }
        return new C9289dt(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public C9289dt m43888vf(int i) {
        this.f41214vf.put(-99999987, Integer.valueOf(i));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9289dt m43890vf(Class<?> cls) {
        this.f41214vf.put(-99999985, cls);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9289dt m43889vf(int i, Object obj) {
        this.f41214vf.put(i, obj);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public SparseArray<Object> m43887a() {
        return this.f41214vf;
    }
}
