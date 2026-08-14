package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.p1151g.AbstractC15342b;
import java.io.IOException;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bs */
/* JADX INFO: loaded from: classes5.dex */
public final class C15593bs {
    public static String get(String str) {
        Object objM71213b = m71213b("get", new Class[]{String.class}, str);
        if (objM71213b instanceof String) {
            return (String) objM71213b;
        }
        return m71214ih(str);
    }

    public static String get(String str, String str2) {
        Object objM71213b = m71213b("get", new Class[]{String.class, String.class}, str, str2);
        if (objM71213b instanceof String) {
            return (String) objM71213b;
        }
        return (String) m71212a(str, str2, new AbstractC15342b<String, String>() { // from class: com.kwad.sdk.utils.bs.1
            /* JADX INFO: renamed from: ii */
            private static String m71215ii(String str3) {
                return str3;
            }

            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ String apply(String str3) {
                return m71215ii(str3);
            }
        });
    }

    public static int getInt(String str, int i) {
        Object objM71213b = m71213b("getInt", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
        if (objM71213b instanceof Integer) {
            return ((Integer) objM71213b).intValue();
        }
        return ((Integer) m71212a(str, Integer.valueOf(i), new AbstractC15342b<String, Integer>() { // from class: com.kwad.sdk.utils.bs.2
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ Integer apply(String str2) {
                return m71216ij(str2);
            }

            /* JADX INFO: renamed from: ij */
            private static Integer m71216ij(String str2) {
                return Integer.valueOf(Integer.parseInt(str2));
            }
        })).intValue();
    }

    public static long getLong(String str, long j) {
        Object objM71213b = m71213b("getLong", new Class[]{String.class, Long.TYPE}, str, Long.valueOf(j));
        if (objM71213b instanceof Long) {
            return ((Long) objM71213b).longValue();
        }
        return ((Long) m71212a(str, Long.valueOf(j), new AbstractC15342b<String, Long>() { // from class: com.kwad.sdk.utils.bs.3
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ Long apply(String str2) {
                return m71217ik(str2);
            }

            /* JADX INFO: renamed from: ik */
            private static Long m71217ik(String str2) {
                return Long.valueOf(Long.parseLong(str2));
            }
        })).longValue();
    }

    public static boolean getBoolean(String str, boolean z) {
        Object objM71213b = m71213b("getBoolean", new Class[]{String.class, Boolean.TYPE}, str, Boolean.valueOf(z));
        if (objM71213b instanceof Boolean) {
            return ((Boolean) objM71213b).booleanValue();
        }
        return ((Boolean) m71212a(str, Boolean.valueOf(z), new AbstractC15342b<String, Boolean>() { // from class: com.kwad.sdk.utils.bs.4
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final /* synthetic */ Boolean apply(String str2) {
                return m71218il(str2);
            }

            /* JADX INFO: renamed from: il */
            private static Boolean m71218il(String str2) {
                return Boolean.valueOf(Boolean.parseBoolean(str2));
            }
        })).booleanValue();
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: b */
    private static Object m71213b(String str, Class[] clsArr, Object... objArr) {
        try {
            return C15547ab.m70794a("android.os.SystemProperties", str, clsArr, objArr);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static <T> T m71212a(String str, T t, AbstractC15342b<String, T> abstractC15342b) {
        String strM71214ih = m71214ih(str);
        if (strM71214ih == null) {
            return t;
        }
        try {
            return abstractC15342b.apply(strM71214ih);
        } catch (Throwable unused) {
            return t;
        }
    }

    /* JADX INFO: renamed from: ih */
    private static String m71214ih(String str) {
        try {
            return C15326h.m69883c(Runtime.getRuntime().exec("getprop " + str).getInputStream());
        } catch (IOException e) {
            C14994c.printStackTrace(e);
            return null;
        }
    }
}
