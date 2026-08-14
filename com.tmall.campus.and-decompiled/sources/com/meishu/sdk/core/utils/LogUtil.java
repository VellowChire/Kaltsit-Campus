package com.meishu.sdk.core.utils;

import android.util.Log;
import com.meishu.sdk.core.AdSdk;

/* JADX INFO: loaded from: classes5.dex */
public class LogUtil {
    public static final String TAG = "MeishuSdk";

    /* JADX INFO: renamed from: d */
    public static void m71801d(String str, String str2) {
        if (AdSdk.adConfig() != null && AdSdk.adConfig().enableDebug()) {
            Log.d(getTag(str), "" + str2);
        }
    }

    public static void dev(String str, String str2) {
    }

    public static void dev(String str, Throwable th) {
    }

    /* JADX INFO: renamed from: e */
    public static void m71802e(String str, String str2) {
        Log.e(getTag(str), "" + str2);
    }

    private static String getTag(String str) {
        StringBuffer stringBuffer = new StringBuffer(TAG);
        stringBuffer.append("_");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: i */
    public static void m71805i(String str, String str2, Throwable th) {
        if (AdSdk.adConfig() != null && AdSdk.adConfig().enableDebug()) {
            Log.i(getTag(str), "" + str2, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m71806w(String str, String str2) {
        Log.w(getTag(str), "" + str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m71803e(String str, String str2, Throwable th) {
        Log.e(getTag(str), "" + str2, th);
    }

    /* JADX INFO: renamed from: i */
    public static void m71804i(String str, String str2) {
        if (AdSdk.adConfig() != null && AdSdk.adConfig().enableDebug()) {
            Log.i(getTag(str), "" + str2);
        }
    }
}
