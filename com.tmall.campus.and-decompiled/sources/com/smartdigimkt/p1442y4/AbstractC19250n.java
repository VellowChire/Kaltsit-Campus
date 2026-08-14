package com.smartdigimkt.p1442y4;

import com.smartdigimkt.sdk.api.SDMAdConst;

/* JADX INFO: renamed from: com.smartdigimkt.y4.n */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19250n {

    /* JADX INFO: renamed from: a */
    public static double f71012a;

    /* JADX INFO: renamed from: b */
    public static double f71013b;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r8 == com.smartdigimkt.sdk.api.SDMAdConst.CURRENCY.RMB_CENT) goto L19;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double m78347a(double d, SDMAdConst.CURRENCY currency, SDMAdConst.CURRENCY currency2) {
        double d2;
        if (d <= 0.0d || currency2 == null || currency == null) {
            return d;
        }
        try {
            int i = AbstractC19249m.f71011a[currency.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (currency2 == SDMAdConst.CURRENCY.RMB) {
                        d2 = f71013b;
                    } else {
                        if (currency2 == SDMAdConst.CURRENCY.RMB_CENT) {
                            d *= f71013b;
                            return d * 100.0d;
                        }
                        d2 = 1.0d;
                    }
                } else if (currency2 == SDMAdConst.CURRENCY.USD) {
                    d /= 100.0d;
                    d2 = f71012a;
                } else {
                    if (currency2 == SDMAdConst.CURRENCY.RMB) {
                        return d / 100.0d;
                    }
                    d2 = 1.0d;
                }
            } else if (currency2 == SDMAdConst.CURRENCY.USD) {
                d2 = f71012a;
            }
            return d * d2;
        } catch (Throwable th) {
            th.getMessage();
            return d;
        }
    }
}
