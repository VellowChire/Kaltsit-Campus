package com.kwad.sdk.api;

import androidx.annotation.Nullable;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.p1082a.AbstractRunnableC14397b;
import com.kwad.sdk.api.p1082a.C14396a;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.api.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14399c {

    /* JADX INFO: renamed from: PT */
    private static List<Throwable> f59572PT;
    private static IKsAdSDK aHA;
    public static Set<String> aHB;

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ List m66385z(List list) {
        f59572PT = null;
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m66379a(IKsAdSDK iKsAdSDK) {
        aHA = iKsAdSDK;
        m66376Hx();
    }

    /* JADX INFO: renamed from: Hu */
    public static IKsAdSDK m66373Hu() {
        return aHA;
    }

    /* JADX INFO: renamed from: Hv */
    public static boolean m66374Hv() {
        Boolean bool = (Boolean) m66382g("enableDynamic", new Object[0]);
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    /* JADX INFO: renamed from: Hw */
    public static int m66375Hw() {
        Integer num = (Integer) m66382g("getAutoRevertTime", new Object[0]);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: Hx */
    private static void m66376Hx() {
        try {
            aHB = (Set) m66382g("getThrowClassNotFoundSet", new Object[0]);
        } catch (Throwable unused) {
            aHB = null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static <T> T m66382g(String str, Object... objArr) {
        try {
            T t = (T) aHA.mo66291dM(str, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: cV */
    public static String m66381cV(String str) {
        return (String) m66382g("TRANSFORM_API_HOST", str);
    }

    /* JADX INFO: renamed from: t */
    public static void m66384t(Throwable th) {
        try {
            if (aHA != null && KsAdSDK.haseInit()) {
                aHA.mo66292re(th);
            } else {
                m66380b(th);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m66380b(Throwable th) {
        try {
            if (f59572PT == null) {
                f59572PT = new CopyOnWriteArrayList();
            }
            f59572PT.add(th);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: pg */
    public static void m66383pg() {
        try {
            C14396a.m66372a(new AbstractRunnableC14397b() { // from class: com.kwad.sdk.api.c.1
                @Override // com.kwad.sdk.api.p1082a.AbstractRunnableC14397b
                public final void doTask() {
                    try {
                        if (C14399c.f59572PT == null) {
                            return;
                        }
                        for (Throwable th : C14399c.f59572PT) {
                            if (C14399c.aHA != null && KsAdSDK.haseInit()) {
                                C14399c.aHA.mo66292re(th);
                            }
                        }
                        C14399c.f59572PT.clear();
                        C14399c.m66385z(null);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
