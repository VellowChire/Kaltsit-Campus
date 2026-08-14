package com.kuaishou.weapon.p887p0;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bq */
/* JADX INFO: loaded from: classes5.dex */
public final class C12940bq {

    /* JADX INFO: renamed from: a */
    public static final String f54308a = "weapon.set";

    /* JADX INFO: renamed from: e */
    private static String f54312e;

    /* JADX INFO: renamed from: b */
    private static String f54309b = C12950c.m58374b("Y29tLmt3YWkud2VhcG9u", 2);

    /* JADX INFO: renamed from: c */
    private static String f54310c = C12950c.m58374b(f54310c, 2);

    /* JADX INFO: renamed from: c */
    private static String f54310c = C12950c.m58374b(f54310c, 2);

    /* JADX INFO: renamed from: d */
    private static String f54311d = C12950c.m58374b(f54311d, 2);

    /* JADX INFO: renamed from: d */
    private static String f54311d = C12950c.m58374b(f54311d, 2);

    private C12940bq() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m58336a(Context context) {
        if (!TextUtils.isEmpty(f54312e)) {
            return f54312e;
        }
        String strM58340c = m58340c(context);
        f54312e = strM58340c;
        return strM58340c;
    }

    /* JADX INFO: renamed from: c */
    private static String m58340c(Context context) {
        String strM58344e = m58344e(context);
        if (!TextUtils.isEmpty(strM58344e)) {
            return strM58344e;
        }
        String strM58342d = m58342d(context);
        if (!TextUtils.isEmpty(strM58342d)) {
            m58338b(context, strM58342d);
        }
        return strM58342d;
    }

    /* JADX INFO: renamed from: d */
    private static String m58342d(Context context) {
        String strM58228f;
        String strM58222c;
        try {
            C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if (!zM58613e && !zM58613e2) {
                strM58228f = "";
            } else {
                strM58228f = C12929bf.m58228f(context);
            }
            if (TextUtils.isEmpty(strM58228f)) {
                strM58228f = UUID.randomUUID().toString();
            }
            String str = strM58228f + f54309b;
            if (!zM58613e && !zM58613e2) {
                strM58222c = "";
            } else {
                strM58222c = C12929bf.m58222c(context);
            }
            if (TextUtils.isEmpty(strM58222c) || strM58222c.startsWith("RISK")) {
                strM58222c = "0";
            }
            String string = new StringBuffer(strM58222c).reverse().toString();
            return new C12935bl(context).m58323a(C12994f.m58583a(str).toUpperCase() + "|" + string.toUpperCase(), C12930bg.f54281u);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m58344e(Context context) {
        String strM58337a = m58337a(context, f54310c);
        String strM58345f = m58345f(context);
        if (!TextUtils.isEmpty(strM58337a) && TextUtils.equals(strM58337a, strM58345f)) {
            return strM58337a;
        }
        if (!TextUtils.isEmpty(strM58337a)) {
            m58343d(context, strM58337a);
            return strM58337a;
        }
        if (!TextUtils.isEmpty(strM58345f)) {
            m58341c(context, strM58345f);
            return strM58345f;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m58337a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m58345f(Context context) {
        try {
            return C12981dd.m58492a(context).m58503d();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m58338b(Context context, String str) {
        m58341c(context, str);
        m58343d(context, str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58339b(Context context) {
        return Settings.System.canWrite(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: c */
    private static void m58341c(Context context, String str) {
        try {
            if (m58339b(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Settings.System.putString(contentResolver, f54310c, str);
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                Settings.System.putString(contentResolver, f54308a, sb.toString());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m58343d(Context context, String str) {
        C12981dd.m58492a(context).m58502c(str);
    }
}
