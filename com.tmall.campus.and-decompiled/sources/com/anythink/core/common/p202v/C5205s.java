package com.anythink.core.common.p202v;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p117d.C4559i;

/* JADX INFO: renamed from: com.anythink.core.common.v.s */
/* JADX INFO: loaded from: classes2.dex */
public class C5205s {

    /* JADX INFO: renamed from: a */
    private static final String f17816a = "s";

    /* JADX INFO: renamed from: b */
    private static double f17817b;

    /* JADX INFO: renamed from: c */
    private static double f17818c;

    /* JADX INFO: renamed from: a */
    public static double m14708a() {
        return f17818c;
    }

    /* JADX INFO: renamed from: b */
    public static double m14712b() {
        return f17817b;
    }

    /* JADX INFO: renamed from: a */
    public static void m14711a(double d) {
        f17817b = d;
        if (d > 0.0d) {
            f17818c = 1.0d / d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ATAdConst.CURRENCY m14710a(String str) {
        if (C4559i.k.f11438b.equalsIgnoreCase(str)) {
            return ATAdConst.CURRENCY.RMB;
        }
        if (C4559i.k.f11437a.equalsIgnoreCase(str)) {
            return ATAdConst.CURRENCY.USD;
        }
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.s$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17819a;

        static {
            int[] iArr = new int[ATAdConst.CURRENCY.values().length];
            f17819a = iArr;
            try {
                iArr[ATAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17819a[ATAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17819a[ATAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        if (r8 == com.anythink.core.api.ATAdConst.CURRENCY.RMB_CENT) goto L18;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double m14709a(double d, ATAdConst.CURRENCY currency, ATAdConst.CURRENCY currency2) {
        double d2;
        if (d <= 0.0d || currency2 == null || currency == null) {
            return d;
        }
        try {
            int i = AnonymousClass1.f17819a[currency.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (currency2 == ATAdConst.CURRENCY.USD) {
                        return f17817b * (d / 100.0d);
                    }
                    if (currency2 == ATAdConst.CURRENCY.RMB) {
                        return d / 100.0d;
                    }
                } else {
                    if (currency2 == ATAdConst.CURRENCY.RMB) {
                        d2 = f17818c;
                        return d * d2;
                    }
                    if (currency2 == ATAdConst.CURRENCY.RMB_CENT) {
                        d *= f17818c;
                        return d * 100.0d;
                    }
                }
                return d * 1.0d;
            }
            if (currency2 == ATAdConst.CURRENCY.USD) {
                d2 = f17817b;
                return d * d2;
            }
        } catch (Throwable unused) {
            return d;
        }
    }
}
