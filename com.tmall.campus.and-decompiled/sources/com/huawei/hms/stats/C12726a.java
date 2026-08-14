package com.huawei.hms.stats;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.stats.a */
/* JADX INFO: compiled from: AnalyticsSwitchHolder.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12726a {

    /* JADX INFO: renamed from: a */
    public static int f53614a;

    /* JADX INFO: renamed from: b */
    public static final Object f53615b = new Object();

    /* JADX INFO: renamed from: a */
    public static boolean m57298a(Context context) {
        Bundle bundle;
        if (context == null) {
            HMSLog.m57337e("AnalyticsSwitchHolder", "In getBiIsReportSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    return bundle.getBoolean("com.huawei.hms.client.bireport.setting");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.m57337e("AnalyticsSwitchHolder", "In getBiIsReportSetting, Failed to read meta data bi report setting.");
            }
        }
        HMSLog.m57339i("AnalyticsSwitchHolder", "In getBiIsReportSetting, configuration not found for bi report setting.");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57299b(Context context) {
        Bundle bundle;
        if (context == null) {
            HMSLog.m57337e("AnalyticsSwitchHolder", "In getBiSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    return bundle.getBoolean("com.huawei.hms.client.bi.setting");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.m57337e("AnalyticsSwitchHolder", "In getBiSetting, Failed to read meta data bisetting.");
            }
        }
        HMSLog.m57339i("AnalyticsSwitchHolder", "In getBiSetting, configuration not found for bisetting.");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57300c(Context context) {
        synchronized (f53615b) {
            try {
                boolean z = true;
                if (f53614a == 0) {
                    if (context == null) {
                        return true;
                    }
                    if (m57298a(context)) {
                        HMSLog.m57339i("AnalyticsSwitchHolder", "Builder->biReportSetting :true");
                        f53614a = 1;
                    } else if (m57299b(context)) {
                        HMSLog.m57339i("AnalyticsSwitchHolder", "Builder->biSetting :true");
                        f53614a = 2;
                    } else if ("CN".equalsIgnoreCase(GrsApp.getInstance().getIssueCountryCode(context))) {
                        f53614a = 1;
                    } else {
                        HMSLog.m57339i("AnalyticsSwitchHolder", "not ChinaROM");
                        try {
                            int i = Settings.Secure.getInt(context.getContentResolver(), "hw_app_analytics_state");
                            HMSLog.m57339i("AnalyticsSwitchHolder", "hw_app_analytics_state value is " + i);
                            if (i == 1) {
                                f53614a = 1;
                            } else {
                                f53614a = 2;
                            }
                        } catch (Settings.SettingNotFoundException unused) {
                            HMSLog.m57339i("AnalyticsSwitchHolder", "Get OOBE failed");
                            f53614a = 2;
                        }
                    }
                }
                if (f53614a == 1) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }
}
