package com.byazt.p562oh;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oh.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1166, 73})
public class C9290i {

    /* JADX INFO: renamed from: vf */
    public final SparseArray<Object> f41215vf = new SparseArray<>();

    private C9290i() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9290i m43891vf() {
        return new C9290i();
    }

    /* JADX INFO: renamed from: vf */
    public C9290i m43893vf(int i) {
        this.f41215vf.put(-999900, Integer.valueOf(i));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9290i m43895vf(String str) {
        this.f41215vf.put(-999901, str);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9290i m43896vf(boolean z) {
        this.f41215vf.put(-999903, Boolean.valueOf(z));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9290i m43894vf(SparseArray<Object> sparseArray) {
        this.f41215vf.put(-999902, sparseArray);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public SparseArray<Object> m43892a() {
        return this.f41215vf;
    }
}
