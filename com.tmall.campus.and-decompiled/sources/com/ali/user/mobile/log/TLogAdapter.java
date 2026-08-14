package com.ali.user.mobile.log;

import android.util.Log;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes.dex */
public class TLogAdapter {
    private static final boolean DEBUG = Debuggable.isDebug();
    private static final String TAG_PREFIX = "LoginSDK_";
    private static boolean isTlogValid = false;

    static {
        try {
            isTlogValid = true;
        } catch (ClassNotFoundException unused) {
            isTlogValid = false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m1847i(String str, String str2) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1841i(TAG_PREFIX + str, str2);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.logi(TAG_PREFIX + str, str2);
            return;
        }
        if (DEBUG) {
            Log.i(TAG_PREFIX + str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1845e(String str, String str2, Throwable th) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1840e(TAG_PREFIX + str, str2, th);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.loge(TAG_PREFIX + str, str2, th);
            return;
        }
        if (DEBUG) {
            Log.e(TAG_PREFIX + str, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1844e(String str, String str2) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1839e(TAG_PREFIX + str, str2);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.loge(TAG_PREFIX + str, str2);
            return;
        }
        if (DEBUG) {
            Log.e(TAG_PREFIX + str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1846e(String str, Throwable th) {
        m1845e(str, "", th);
    }

    /* JADX INFO: renamed from: d */
    public static void m1843d(String str, String str2) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1837d(TAG_PREFIX + str, str2);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.logd(TAG_PREFIX + str, str2);
            return;
        }
        if (DEBUG) {
            Log.d(TAG_PREFIX + str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1849w(String str, String str2, Throwable th) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1842w(TAG_PREFIX + str, str2);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.logw(TAG_PREFIX + str, str2, th);
            return;
        }
        if (DEBUG) {
            Log.w(TAG_PREFIX + str, str2, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1848w(String str, String str2) {
        if (DataProviderFactory.getDataProvider().getLoggerProxy() != null) {
            DataProviderFactory.getDataProvider().getLoggerProxy().m1842w(TAG_PREFIX + str, str2);
            return;
        }
        if (isTlogValid) {
            AdapterForTLog.logw(TAG_PREFIX + str, str2);
            return;
        }
        if (DEBUG) {
            Log.w(TAG_PREFIX + str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1850w(String str, Throwable th) {
        m1849w(str, "", th);
    }
}
