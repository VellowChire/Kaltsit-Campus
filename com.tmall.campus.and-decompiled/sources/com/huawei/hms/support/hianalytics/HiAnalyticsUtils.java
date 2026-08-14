package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.util.HiAnalyticTools;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.C12726a;
import com.huawei.hms.stats.C12727b;
import com.huawei.hms.stats.C12728c;
import com.huawei.hms.support.log.HMSLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class HiAnalyticsUtils {

    /* JADX INFO: renamed from: c */
    public static final Object f53654c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f53655d = new Object();

    /* JADX INFO: renamed from: e */
    public static HiAnalyticsUtils f53656e;

    /* JADX INFO: renamed from: a */
    public int f53657a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f53658b = C12728c.m57305a();

    /* JADX INFO: renamed from: a */
    public static LinkedHashMap<String, String> m57329a(Map<String, String> map) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        for (String str : map.keySet()) {
            linkedHashMap.put(str, map.get(str));
        }
        return linkedHashMap;
    }

    public static HiAnalyticsUtils getInstance() {
        HiAnalyticsUtils hiAnalyticsUtils;
        synchronized (f53654c) {
            try {
                if (f53656e == null) {
                    f53656e = new HiAnalyticsUtils();
                }
                hiAnalyticsUtils = f53656e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hiAnalyticsUtils;
    }

    public static String versionCodeToName(String str) {
        if (!TextUtils.isEmpty(str) && (str.length() == 8 || str.length() == 9)) {
            try {
                Integer.parseInt(str);
                return Integer.parseInt(str.substring(0, str.length() - 7)) + "." + Integer.parseInt(str.substring(str.length() - 7, str.length() - 5)) + "." + Integer.parseInt(str.substring(str.length() - 5, str.length() - 3)) + "." + Integer.parseInt(str.substring(str.length() - 3));
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }

    public void enableLog(Context context) {
        HMSLog.m57339i("HiAnalyticsUtils", "Enable Log");
        if (this.f53658b) {
            HiAnalyticTools.enableLog(context);
        } else {
            HmsHiAnalyticsUtils.enableLog();
        }
    }

    public boolean getInitFlag() {
        return !this.f53658b ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    public boolean hasError(Context context) {
        return C12726a.m57300c(context);
    }

    public void onBuoyEvent(Context context, String str, String str2) {
        if (hasError(context) || context == null) {
            return;
        }
        onEvent2(context, str, str2);
    }

    public void onEvent(Context context, String str, Map<String, String> map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (this.f53658b) {
            C12727b.m57303a(context, 0, str, m57329a(map));
            C12727b.m57303a(context, 1, str, m57329a(map));
        } else {
            HmsHiAnalyticsUtils.onEvent(0, str, m57329a(map));
            HmsHiAnalyticsUtils.onEvent(1, str, m57329a(map));
        }
        m57330a(context);
    }

    public void onEvent2(Context context, String str, String str2) {
        if (hasError(context) || context == null || !getInitFlag()) {
            return;
        }
        if (this.f53658b) {
            C12727b.m57304a(context, str, str2);
        } else {
            HmsHiAnalyticsUtils.onEvent(context, str, str2);
        }
    }

    public void onNewEvent(Context context, String str, Map map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (this.f53658b) {
            C12727b.m57303a(context, 0, str, m57329a((Map<String, String>) map));
            C12727b.m57303a(context, 1, str, m57329a((Map<String, String>) map));
        } else {
            HmsHiAnalyticsUtils.onEvent(0, str, m57329a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onEvent(1, str, m57329a((Map<String, String>) map));
        }
        m57330a(context);
    }

    public void onReport(Context context, String str, Map map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (!this.f53658b) {
            HmsHiAnalyticsUtils.onEvent(0, str, m57329a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onEvent(1, str, m57329a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onReport();
        } else {
            C12727b.m57303a(context, 0, str, m57329a((Map<String, String>) map));
            C12727b.m57303a(context, 1, str, m57329a((Map<String, String>) map));
            C12727b.m57302a(context, 0);
            C12727b.m57302a(context, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m57330a(Context context) {
        synchronized (f53655d) {
            try {
                int i = this.f53657a;
                if (i < 60) {
                    this.f53657a = i + 1;
                } else {
                    this.f53657a = 0;
                    if (!this.f53658b) {
                        HmsHiAnalyticsUtils.onReport();
                    } else {
                        C12727b.m57302a(context, 0);
                        C12727b.m57302a(context, 1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void enableLog() {
        HMSLog.m57339i("HiAnalyticsUtils", "Enable Log");
        if (!this.f53658b) {
            HmsHiAnalyticsUtils.enableLog();
        } else {
            HMSLog.m57339i("HiAnalyticsUtils", "cp needs to pass in the context, this method is not supported");
        }
    }

    public void onReport(Context context, String str, Map map, int i) {
        if (hasError(context)) {
            return;
        }
        if (i != 0 && i != 1) {
            HMSLog.m57337e("HiAnalyticsUtils", "Data reporting type is not supported");
            return;
        }
        if (map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (!this.f53658b) {
            HmsHiAnalyticsUtils.onEvent(i, str, m57329a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onReport();
        } else {
            C12727b.m57303a(context, i, str, m57329a((Map<String, String>) map));
            C12727b.m57302a(context, i);
        }
    }

    public void onNewEvent(Context context, String str, Map map, int i) {
        if (hasError(context)) {
            return;
        }
        if (i != 0 && i != 1) {
            HMSLog.m57337e("HiAnalyticsUtils", "Data reporting type is not supported");
            return;
        }
        if (map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (!this.f53658b) {
            HmsHiAnalyticsUtils.onEvent(i, str, m57329a((Map<String, String>) map));
        } else {
            C12727b.m57303a(context, i, str, m57329a((Map<String, String>) map));
        }
        m57330a(context);
    }
}
