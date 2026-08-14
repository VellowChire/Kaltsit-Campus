package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import com.octopus.p1218ad.internal.p1260c.AbstractC17239g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.f */
/* JADX INFO: compiled from: HaoboLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17238f {

    /* JADX INFO: renamed from: a */
    public static String f63732a = "OCTOPUS_SDK";

    /* JADX INFO: renamed from: b */
    public static String f63733b = f63732a + "-MEDIATION";

    /* JADX INFO: renamed from: c */
    public static String f63734c = f63732a + "-INTERFACE";

    /* JADX INFO: renamed from: d */
    public static String f63735d = f63732a + "-REQUEST";

    /* JADX INFO: renamed from: e */
    public static String f63736e = f63732a + "-RESPONSE";

    /* JADX INFO: renamed from: f */
    public static String f63737f = f63732a + "-PB";

    /* JADX INFO: renamed from: g */
    public static String f63738g = f63732a + "-XML";

    /* JADX INFO: renamed from: h */
    public static String f63739h = f63732a + "-JSON";

    /* JADX INFO: renamed from: i */
    public static String f63740i = f63732a + "-JS";

    /* JADX INFO: renamed from: j */
    public static String f63741j = f63732a + "-MRAID";

    /* JADX INFO: renamed from: k */
    public static String f63742k = f63732a + "-APPBROWSER";

    /* JADX INFO: renamed from: l */
    public static String f63743l = f63732a + "-NATIVE";

    /* JADX INFO: renamed from: m */
    public static String f63744m = f63732a + "-VIDEO";

    /* JADX INFO: renamed from: n */
    public static String f63745n = f63732a + "-FIX";

    /* JADX INFO: renamed from: o */
    public static String f63746o = f63732a + "-PINGER";

    /* JADX INFO: renamed from: p */
    public static String f63747p = f63732a + "-LRUDISKUSAGE";

    /* JADX INFO: renamed from: q */
    public static String f63748q = f63732a + "-CACHESERVER";

    /* JADX INFO: renamed from: r */
    public static String f63749r = f63732a + "-URLSOURCE";

    /* JADX INFO: renamed from: s */
    public static String f63750s = f63732a + "-PROXYCACHE";

    /* JADX INFO: renamed from: t */
    public static String f63751t = f63732a + "-PROXYCACHEUTILS";

    /* JADX INFO: renamed from: u */
    public static String f63752u = f63732a + "-STORAGEUTILS";

    /* JADX INFO: renamed from: v */
    private static SoftReference<Context> f63753v = new SoftReference<>(null);

    /* JADX INFO: renamed from: w */
    private static String f63754w = "";

    /* JADX INFO: renamed from: x */
    private static String f63755x = "";

    /* JADX INFO: renamed from: y */
    private static String f63756y = "";

    /* JADX INFO: renamed from: z */
    private static final ArrayList<AbstractC17239g> f63757z = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    private static void m75096a(String str, String str2, int i, Throwable th) {
    }

    /* JADX INFO: renamed from: a */
    public static void m75095a(String str, String str2) {
        if (str2 != null) {
            m75092a(AbstractC17239g.a.V, str, str2);
            m75096a(str, str2, 4, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75098b(String str, String str2) {
        if (str2 != null) {
            m75092a(AbstractC17239g.a.D, str, str2);
            m75096a(str, str2, 4, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m75100c(String str, String str2) {
        if (str2 != null) {
            m75092a(AbstractC17239g.a.I, str, str2);
            m75096a(str, str2, 4, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m75101d(String str, String str2) {
        if (str2 != null) {
            m75092a(AbstractC17239g.a.W, str, str2);
            m75096a(str, str2, 5, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75097a(String str, String str2, Throwable th) {
        if (str2 != null) {
            m75093a(AbstractC17239g.a.W, str, str2, th);
            m75096a(str, str2, 5, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m75102e(String str, String str2) {
        if (str2 != null) {
            m75092a(AbstractC17239g.a.E, str, str2);
            m75096a(str, str2, 6, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75099b(String str, String str2, Throwable th) {
        if (str2 != null) {
            m75093a(AbstractC17239g.a.E, str, str2, th);
            m75096a(str, str2, 6, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75091a(Context context) {
        f63753v = new SoftReference<>(context);
    }

    /* JADX INFO: renamed from: a */
    public static String m75089a(int i) {
        try {
            Context context = f63753v.get();
            if (context == null) {
                return null;
            }
            return context.getString(i);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m75090a() {
        f63755x = "";
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m75094a(String str) {
        f63755x = str;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m75092a(AbstractC17239g.a aVar, String str, String str2) {
        m75093a(aVar, str, str2, (Throwable) null);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m75093a(AbstractC17239g.a aVar, String str, String str2, Throwable th) {
        try {
            for (AbstractC17239g abstractC17239g : f63757z) {
                if (aVar.ordinal() >= abstractC17239g.m75103a().ordinal()) {
                    if (th != null) {
                        abstractC17239g.m75105a(aVar, str, str2, th);
                    } else {
                        abstractC17239g.m75104a(aVar, str, str2);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
