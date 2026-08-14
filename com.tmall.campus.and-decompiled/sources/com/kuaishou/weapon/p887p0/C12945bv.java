package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bv */
/* JADX INFO: loaded from: classes5.dex */
public class C12945bv {

    /* JADX INFO: renamed from: a */
    private static String f54318a = C12950c.m58374b("Y29tLmt3YWkud2VhcG9uLmNvbmp1cmU=\n", 2);

    /* JADX INFO: renamed from: b */
    private static String f54319b = C12950c.m58374b(f54319b, 2);

    /* JADX INFO: renamed from: b */
    private static String f54319b = C12950c.m58374b(f54319b, 2);

    /* JADX INFO: renamed from: a */
    public static String m58357a(Context context) {
        String str = TextUtils.isEmpty(m58362d(context)) ? "0" : "1";
        String strM58361c = m58361c(context);
        if (TextUtils.isEmpty(strM58361c)) {
            return "0" + str;
        }
        String str2 = "1" + str;
        m58360b(context, strM58361c);
        return str2;
    }

    /* JADX INFO: renamed from: b */
    public static String m58359b(Context context) {
        String strM58361c = m58361c(context);
        String strM58362d = m58362d(context);
        if (!TextUtils.isEmpty(strM58361c) && TextUtils.equals(strM58361c, strM58362d)) {
            return strM58361c;
        }
        if (!TextUtils.isEmpty(strM58361c)) {
            m58360b(context, strM58361c);
            return strM58361c;
        }
        if (!TextUtils.isEmpty(strM58362d)) {
            m58358a(context, strM58362d);
            return strM58362d;
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m58361c(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), f54318a);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m58362d(Context context) {
        try {
            return C12981dd.m58492a(context).m58505e();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58358a(Context context, String str) {
        try {
            if (Settings.System.canWrite(context.getApplicationContext())) {
                Settings.System.putString(context.getContentResolver(), f54318a, str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m58360b(Context context, String str) {
        C12981dd.m58492a(context).m58504d(str);
    }
}
