package com.byazt.p548no;

import android.util.SparseArray;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.no.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2234, 73})
public class C9194i {

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> f40877vf;

    /* JADX INFO: renamed from: vf */
    public static void m43275vf(Function<SparseArray<Object>, Object> function) {
        f40877vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43274vf() {
        Function<SparseArray<Object>, Object> function = f40877vf;
        if (function != null) {
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(10004).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m43272a() {
        Function<SparseArray<Object>, Object> function = f40877vf;
        if (function != null) {
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(10005).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static String m43273t() {
        Function<SparseArray<Object>, Object> function = f40877vf;
        if (function != null) {
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(10006).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }
}
