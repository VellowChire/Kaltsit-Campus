package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class AGCUtils {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m56406a(Context context, String str) {
        String string;
        AGConnectServicesConfig aGConnectServicesConfigFromContext = AGConnectServicesConfig.fromContext(context);
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getResources().getAssets().open("agconnect-services.json");
                    aGConnectServicesConfigFromContext.overlayWith(inputStreamOpen);
                    string = aGConnectServicesConfigFromContext.getString(str);
                } catch (IOException e) {
                    HMSLog.m57337e("AGCUtils", "Get " + str + " failed: " + e);
                    string = "";
                    IOUtils.closeQuietly(inputStreamOpen);
                    if (!TextUtils.isEmpty(string)) {
                    }
                }
            } catch (NullPointerException e2) {
                HMSLog.m57337e("AGCUtils", "Get " + str + " with AGConnectServicesConfig failed: " + e2);
                string = "";
                IOUtils.closeQuietly(inputStreamOpen);
                if (!TextUtils.isEmpty(string)) {
                }
            }
            IOUtils.closeQuietly(inputStreamOpen);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            HMSLog.m57337e("AGCUtils", "The " + str + " is null.");
            return "";
        } catch (Throwable th) {
            IOUtils.closeQuietly(inputStreamOpen);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m56407b(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m57337e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("com.huawei.hms.client.cpid")) == null) {
                HMSLog.m57339i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
                return "";
            }
            String strValueOf = String.valueOf(obj);
            return strValueOf.startsWith("cpid=") ? strValueOf.substring(5) : strValueOf;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m56408c(Context context) {
        return context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageName());
    }

    public static String getAppId(Context context) {
        String string;
        if (m56408c(context)) {
            return m56406a(context, "client/app_id");
        }
        try {
            string = AGConnectServicesConfig.fromContext(context).getString("client/app_id");
        } catch (NullPointerException unused) {
            HMSLog.m57337e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM56405a = m56405a(context);
        return !TextUtils.isEmpty(strM56405a) ? strM56405a : m56406a(context, "client/app_id");
    }

    public static String getCpId(Context context) {
        String string;
        if (m56408c(context)) {
            return m56406a(context, "client/cp_id");
        }
        try {
            string = AGConnectServicesConfig.fromContext(context).getString("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.m57337e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM56407b = m56407b(context);
        return !TextUtils.isEmpty(strM56407b) ? strM56407b : m56406a(context, "client/cp_id");
    }

    /* JADX INFO: renamed from: a */
    public static String m56405a(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m57337e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("com.huawei.hms.client.appid")) != null) {
                String strValueOf = String.valueOf(obj);
                return strValueOf.startsWith("appid=") ? strValueOf.substring(6) : strValueOf;
            }
            HMSLog.m57337e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        }
    }
}
