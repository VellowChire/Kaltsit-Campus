package com.byazt.p369fl;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.fl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 705, 15})
public final class C7795t {
    /* JADX INFO: renamed from: vf */
    public static float m34321vf(String str, float f) {
        if (str == null) {
            return f;
        }
        try {
            return Float.parseFloat(str);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return f;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m34322vf(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return (int) Float.parseFloat(str);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m34323vf(String str, long j) {
        if (str == null) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static double m34320vf(String str, double d) {
        if (str == null) {
            return d;
        }
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return d;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m34324vf(String str, boolean z) {
        if (str == null) {
            return z;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return z;
        }
    }
}
