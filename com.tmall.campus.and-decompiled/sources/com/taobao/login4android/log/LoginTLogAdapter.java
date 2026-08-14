package com.taobao.login4android.log;

import android.util.Log;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes6.dex */
public class LoginTLogAdapter {
    private static final String TAG_PREFIX = "LoginSDK_";
    private static boolean isTlogValid = true;

    /* JADX INFO: renamed from: i */
    public static void m78555i(String str, String str2) {
        if (isTlogValid) {
            AdapterForTLog.logi(TAG_PREFIX + str, str2);
            return;
        }
        Log.i(TAG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m78553e(String str, String str2, Throwable th) {
        if (isTlogValid) {
            AdapterForTLog.loge(TAG_PREFIX + str, str2, th);
            return;
        }
        Log.e(TAG_PREFIX + str, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78552e(String str, String str2) {
        if (isTlogValid) {
            AdapterForTLog.loge(TAG_PREFIX + str, str2);
            return;
        }
        Log.e(TAG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m78554e(String str, Throwable th) {
        m78553e(str, "", th);
    }

    /* JADX INFO: renamed from: d */
    public static void m78551d(String str, String str2) {
        if (isTlogValid) {
            AdapterForTLog.logd(TAG_PREFIX + str, str2);
            return;
        }
        Log.d(TAG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m78557w(String str, String str2, Throwable th) {
        if (isTlogValid) {
            AdapterForTLog.logw(TAG_PREFIX + str, str2, th);
            return;
        }
        Log.w(TAG_PREFIX + str, str2, th);
    }

    /* JADX INFO: renamed from: w */
    public static void m78556w(String str, String str2) {
        if (isTlogValid) {
            AdapterForTLog.logw(TAG_PREFIX + str, str2);
            return;
        }
        Log.w(TAG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m78558w(String str, Throwable th) {
        m78557w(str, "", th);
    }
}
