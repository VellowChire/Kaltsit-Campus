package com.xiaomi.push;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.n */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24416n {
    /* JADX INFO: renamed from: a */
    public static void m85862a(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static void m85863a(Context context, String str, boolean z) {
        m85862a(context);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, z).commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m85864a(Map<String, String> map, String str, String str2) {
        if (map == null || str == null || str2 == null) {
            return;
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85865a(Context context, String str, boolean z) {
        m85862a(context);
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
    }
}
