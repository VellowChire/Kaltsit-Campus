package com.byazt.p548no;

import android.util.SparseArray;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p796yt.C10956vf;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.no.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2234, 80})
public class C9197w {
    /* JADX INFO: renamed from: vf */
    public static void m43281vf(C10956vf c10956vf) {
        if (c10956vf == null) {
            return;
        }
        Function<SparseArray<Object>, Object> functionM53553pw = c10956vf.m53553pw();
        if (functionM53553pw != null) {
            Object objApply = functionM53553pw.apply(C9289dt.m43885vf().m43888vf(10001).m43890vf(Boolean.class).m43887a());
            if (objApply instanceof Boolean) {
                C9192a.m43267vf(((Boolean) objApply).booleanValue());
            }
        }
        if (c10956vf.m53556td() != null) {
            Object objApply2 = functionM53553pw.apply(C9289dt.m43885vf().m43888vf(10003).m43890vf(Map.class).m43887a());
            if (objApply2 instanceof Map) {
                System.out.println("onetap " + objApply2.toString());
                C9193dt.m43269vf((Map) objApply2);
            }
        }
        C9195t.m43278vf(c10956vf.m53560ww());
        C9194i.m43275vf(c10956vf.m53562yz());
        C9196vf.m43279vf(c10956vf.m53549mg());
    }
}
