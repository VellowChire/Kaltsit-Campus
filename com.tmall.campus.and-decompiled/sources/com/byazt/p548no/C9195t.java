package com.byazt.p548no;

import android.util.SparseArray;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10922vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.no.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2234, 15})
public class C9195t {

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> f40878vf;

    /* JADX INFO: renamed from: vf */
    public static void m43278vf(Function<SparseArray<Object>, Object> function) {
        f40878vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43277vf(C10922vf c10922vf, boolean z) {
        if (c10922vf != null && C9420y.m44864qa().m44931sh()) {
            m43276a(c10922vf, z);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m43276a(C10922vf c10922vf, boolean z) {
        if (f40878vf != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            if (z) {
                c9289dtM43885vf.m43888vf(10002).m43890vf(Void.class);
                c9289dtM43885vf.m43889vf(20003, c10922vf.m53286t());
                f40878vf.apply(c9289dtM43885vf.m43887a());
            } else {
                c9289dtM43885vf.m43888vf(10002).m43890vf(Void.class);
                c9289dtM43885vf.m43889vf(20002, c10922vf.m53286t());
                f40878vf.apply(c9289dtM43885vf.m43887a());
            }
        }
    }
}
