package com.anythink.core.common.p202v;

import android.content.Context;
import com.anythink.core.common.p186s.C5117b;
import com.anythink.core.common.p186s.InterfaceC5100a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.v.ad */
/* JADX INFO: loaded from: classes2.dex */
public final class C5173ad {
    /* JADX INFO: renamed from: a */
    public static void m14305a(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13609b();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14306a(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13610b(str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14308a(Context context, String str, String str2, long j) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13603a(str2, Long.valueOf(j));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14309a(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13604a(str2, str3, 2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14315b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13603a(str2, str3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14307a(Context context, String str, String str2, int i) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13603a(str2, Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m14312b(Context context, String str, String str2, long j) {
        if (context == null) {
            return j;
        }
        try {
            Long l = (Long) C5117b.m13825a().m13831a(context, str).mo13608b(str2, Long.valueOf(j));
            if (l != null) {
                return l.longValue();
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    /* JADX INFO: renamed from: b */
    public static int m14311b(Context context, String str, String str2, int i) {
        if (context == null) {
            return i;
        }
        try {
            return ((Integer) C5117b.m13825a().m13831a(context, str).mo13608b(str2, Integer.valueOf(i))).intValue();
        } catch (Throwable unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m14317c(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return (String) C5117b.m13825a().m13831a(context, str).mo13608b(str2, str3);
        } catch (Throwable unused) {
            return str3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, ?> m14313b(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            Map<String, ?> mapMo13602a = C5117b.m13825a().m13831a(context, str).mo13602a();
            return mapMo13602a != null ? mapMo13602a : new HashMap();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14310a(Context context, String str, Map<String, Object> map) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13605a(map);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14314b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            C5117b.m13825a().m13831a(context, str).mo13603a(str2, Boolean.FALSE);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14318c(Context context, String str, String str2) {
        if (context == null) {
            return true;
        }
        try {
            Boolean bool = (Boolean) C5117b.m13825a().m13831a(context, str).mo13608b(str2, Boolean.TRUE);
            if (bool != null) {
                return bool.booleanValue();
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5100a m14316c(Context context, String str) {
        return C5117b.m13825a().m13831a(context, str);
    }
}
