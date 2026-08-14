package com.alipay.sdk.p048m.p076n0;

import android.content.Context;
import com.alipay.sdk.p048m.p072l0.C3727d;
import com.alipay.sdk.p048m.p072l0.C3729f;
import java.util.zip.Adler32;

/* JADX INFO: renamed from: com.alipay.sdk.m.n0.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3741c {

    /* JADX INFO: renamed from: a */
    public static C3740b f5373a;

    /* JADX INFO: renamed from: b */
    public static final Object f5374b = new Object();

    /* JADX INFO: renamed from: b */
    public static synchronized C3740b m2765b(Context context) {
        C3740b c3740b = f5373a;
        if (c3740b != null) {
            return c3740b;
        }
        if (context == null) {
            return null;
        }
        C3740b c3740bM2764a = m2764a(context);
        f5373a = c3740bM2764a;
        return c3740bM2764a;
    }

    /* JADX INFO: renamed from: a */
    public static long m2763a(C3740b c3740b) {
        if (c3740b == null) {
            return 0L;
        }
        String str = String.format("%s%s%s%s%s", c3740b.m2758c(), c3740b.m2760d(), Long.valueOf(c3740b.m2752a()), c3740b.m2762e(), c3740b.m2755b());
        if (C3729f.m2673a(str)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(str.getBytes());
        return adler32.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static C3740b m2764a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f5374b) {
            try {
                String strM2775b = C3742d.m2766a(context).m2775b();
                if (C3729f.m2673a(strM2775b)) {
                    return null;
                }
                if (strM2775b.endsWith("\n")) {
                    strM2775b = strM2775b.substring(0, strM2775b.length() - 1);
                }
                C3740b c3740b = new C3740b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM2665a = C3727d.m2665a(context);
                String strM2667b = C3727d.m2667b(context);
                c3740b.m2759c(strM2665a);
                c3740b.m2754a(strM2665a);
                c3740b.m2756b(jCurrentTimeMillis);
                c3740b.m2757b(strM2667b);
                c3740b.m2761d(strM2775b);
                c3740b.m2753a(m2763a(c3740b));
                return c3740b;
            } finally {
            }
        }
    }
}
