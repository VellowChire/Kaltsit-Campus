package com.byazt.p548no;

import android.util.SparseArray;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.no.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2234, 16})
public class C9196vf {

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> f40879vf;

    /* JADX INFO: renamed from: vf */
    public static void m43279vf(Function<SparseArray<Object>, Object> function) {
        f40879vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43280vf(boolean z) {
        if (f40879vf != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            c9289dtM43885vf.m43888vf(10000).m43890vf(Boolean.class);
            c9289dtM43885vf.m43889vf(20000, Boolean.valueOf(z));
            f40879vf.apply(c9289dtM43885vf.m43887a());
        }
    }
}
