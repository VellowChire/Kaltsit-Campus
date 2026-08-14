package com.meizu.cloud.pushsdk.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.util.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16735b {
    /* JADX INFO: renamed from: a */
    public static String m73322a(Context context, String str) {
        return m73323a(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID);
    }

    /* JADX INFO: renamed from: a */
    public static String m73323a(Context context, String str, String str2) {
        return m73359n(context, str).getString(str2, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m73324a(Context context, int i, String str) {
        m73327a(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID_EXPIRE_TIME, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m73325a(Context context, String str, int i) {
        m73327a(context, "mz_push_preference", str + ".notification_id", i);
    }

    /* JADX INFO: renamed from: a */
    public static void m73326a(Context context, String str, long j) {
        m73328a(context, "mz_push_preference_new", str + ".ad_last_close_time", j);
    }

    /* JADX INFO: renamed from: a */
    public static void m73327a(Context context, String str, String str2, int i) {
        m73359n(context, str).edit().putInt(str2, i).apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m73328a(Context context, String str, String str2, long j) {
        m73359n(context, str).edit().putLong(str2, j).apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m73329a(Context context, String str, String str2, String str3) {
        m73359n(context, str).edit().putString(str2, str3).apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m73330a(Context context, String str, String str2, boolean z) {
        m73359n(context, str).edit().putBoolean(str2, z).apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m73331a(Context context, String str, boolean z) {
        m73330a(context, "mz_push_preference", "switch_notification_message_" + str, z);
    }

    /* JADX INFO: renamed from: b */
    public static int m73332b(Context context, String str) {
        return m73333b(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str + "_" + PushConstants.KEY_PUSH_ID_EXPIRE_TIME);
    }

    /* JADX INFO: renamed from: b */
    public static int m73333b(Context context, String str, String str2) {
        return m73359n(context, str).getInt(str2, 0);
    }

    /* JADX INFO: renamed from: b */
    public static void m73334b(Context context, String str, int i) {
        m73327a(context, "mz_push_preference", str + ".notification_push_task_id", i);
    }

    /* JADX INFO: renamed from: b */
    public static void m73335b(Context context, String str, String str2, int i) {
        m73327a(context, "mz_push_preference", str + "." + str2, i);
    }

    /* JADX INFO: renamed from: b */
    public static void m73336b(Context context, String str, boolean z) {
        m73330a(context, "mz_push_preference", "switch_through_message_" + str, z);
    }

    /* JADX INFO: renamed from: c */
    public static int m73337c(Context context, String str) {
        return m73359n(context, "mz_push_preference").getInt(str + ".notification_id", 0);
    }

    /* JADX INFO: renamed from: c */
    public static long m73338c(Context context, String str, String str2) {
        return m73359n(context, str).getLong(str2, 0L);
    }

    /* JADX INFO: renamed from: c */
    public static void m73339c(Context context, String str, int i) {
        m73327a(context, "mz_push_preference", str + ".message_seq", i);
    }

    /* JADX INFO: renamed from: c */
    public static void m73340c(Context context, String str, boolean z) {
        m73330a(context, "mz_push_preference", str + ".first_request_publicKey", z);
    }

    /* JADX INFO: renamed from: d */
    public static int m73341d(Context context, String str) {
        return m73359n(context, "mz_push_preference").getInt(str + ".notification_push_task_id", 0);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m73342d(Context context, String str, String str2) {
        return m73359n(context, str).getBoolean(str2, true);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m73343e(Context context, String str) {
        return m73342d(context, "mz_push_preference", "switch_notification_message_" + str);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m73344e(Context context, String str, String str2) {
        return m73359n(context, str).edit().remove(str2).commit();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m73345f(Context context, String str) {
        return m73346f(context, "mz_push_preference", "switch_notification_message_" + str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m73346f(Context context, String str, String str2) {
        return m73359n(context, str).contains(str2);
    }

    /* JADX INFO: renamed from: g */
    public static String m73347g(Context context, String str) {
        return m73323a(context, "mz_push_preference", "push_alias_" + str);
    }

    /* JADX INFO: renamed from: g */
    public static void m73348g(Context context, String str, String str2) {
        m73329a(context, PushConstants.PUSH_ID_PREFERENCE_NAME, str2 + "_" + PushConstants.KEY_PUSH_ID, str);
    }

    /* JADX INFO: renamed from: h */
    public static void m73349h(Context context, String str, String str2) {
        m73329a(context, "mz_push_preference", "push_alias_" + str, str2);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m73350h(Context context, String str) {
        return m73342d(context, "mz_push_preference", "switch_through_message_" + str);
    }

    /* JADX INFO: renamed from: i */
    public static int m73351i(Context context, String str, String str2) {
        return m73333b(context, "mz_push_preference", str + "." + str2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m73352i(Context context, String str) {
        return m73346f(context, "mz_push_preference", "switch_through_message_" + str);
    }

    /* JADX INFO: renamed from: j */
    public static int m73353j(Context context, String str) {
        int iM73333b = m73333b(context, "mz_push_preference", str + ".message_seq") + 1;
        m73339c(context, str, iM73333b);
        DebugLogger.m72305e("mz_push_preference", "current messageSeq " + iM73333b);
        return iM73333b;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m73354j(Context context, String str, String str2) {
        return m73344e(context, "mz_push_preference", str + "." + str2);
    }

    /* JADX INFO: renamed from: k */
    public static String m73355k(Context context, String str) {
        return m73323a(context, "mz_push_preference", str + ".encryption_public_key");
    }

    /* JADX INFO: renamed from: k */
    public static void m73356k(Context context, String str, String str2) {
        m73329a(context, "mz_push_preference", str + ".encryption_public_key", str2);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m73357l(Context context, String str) {
        return m73342d(context, "mz_push_preference", str + ".first_request_publicKey");
    }

    /* JADX INFO: renamed from: m */
    public static long m73358m(Context context, String str) {
        return m73338c(context, "mz_push_preference_new", str + ".ad_last_close_time");
    }

    /* JADX INFO: renamed from: n */
    public static SharedPreferences m73359n(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }
}
