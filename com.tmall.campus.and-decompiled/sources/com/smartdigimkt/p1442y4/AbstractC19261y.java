package com.smartdigimkt.p1442y4;

import android.content.Context;
import com.smartdigimkt.p1399r4.C18806c;

/* JADX INFO: renamed from: com.smartdigimkt.y4.y */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19261y {
    /* JADX INFO: renamed from: a */
    public static void m78364a(Context context, String str, String str2, long j) {
        if (context == null) {
            return;
        }
        try {
            C18806c.m77581a().m77582a(context, str).mo77577a(Long.valueOf(j), str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m78367b(Context context, String str, String str2, int i) {
        if (context == null) {
            return;
        }
        try {
            C18806c.m77581a().m77582a(context, str).mo77577a(Integer.valueOf(i), str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78365a(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        try {
            C18806c.m77581a().m77582a(context, str).mo77577a(str3, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m78366b(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        try {
            return (String) C18806c.m77581a().m77582a(context, str).mo77580b("", str2);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m78363a(Context context, String str, String str2) {
        if (context == null) {
            return 0L;
        }
        try {
            Long l = (Long) C18806c.m77581a().m77582a(context, str).mo77580b(0L, str2);
            if (l != null) {
                return l.longValue();
            }
        } catch (Throwable unused) {
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static int m78362a(Context context, String str, String str2, int i) {
        if (context == null) {
            return i;
        }
        try {
            return ((Integer) C18806c.m77581a().m77582a(context, str).mo77580b(Integer.valueOf(i), str2)).intValue();
        } catch (Throwable unused) {
            return i;
        }
    }
}
