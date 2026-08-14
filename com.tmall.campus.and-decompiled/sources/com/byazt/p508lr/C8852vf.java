package com.byazt.p508lr;

import android.util.SparseArray;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.lr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 765, 16})
public class C8852vf {

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> f39220vf;

    /* JADX INFO: renamed from: vf */
    public static void m41215vf(Function<SparseArray<Object>, Object> function) {
        f39220vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41216vf(boolean z) {
        if (f39220vf != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            c9289dtM43885vf.m43888vf(10000).m43890vf(Void.class);
            c9289dtM43885vf.m43889vf(20000, Boolean.valueOf(z));
            f39220vf.apply(c9289dtM43885vf.m43887a());
        }
    }
}
