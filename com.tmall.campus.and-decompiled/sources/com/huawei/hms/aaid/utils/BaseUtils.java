package com.huawei.hms.aaid.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.opendevice.AbstractC12678b;
import com.huawei.hms.opendevice.AbstractC12680d;
import com.huawei.hms.opendevice.AbstractC12681e;
import com.huawei.hms.opendevice.C12685i;
import com.huawei.hms.opendevice.C12690n;
import com.huawei.hms.support.log.HMSLog;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BaseUtils {
    public static void clearSubjectIds(Context context) {
        C12685i.m57107a(context).removeKey("subjectId");
    }

    public static void delLocalToken(Context context, String str) {
        C12685i.m57107a(context).m57113c(str);
    }

    public static void deleteAllTokenCache(Context context) {
        C12685i.m57107a(context).m57109a();
    }

    public static void deleteCacheData(Context context, String str) {
        C12685i.m57107a(context).removeKey(str);
    }

    public static String getBaseUrl(Context context, String str, String str2, String str3, String str4) {
        return AbstractC12681e.m57102a(context, str, str2, str3, str4);
    }

    public static String getCacheData(Context context, String str, boolean z) {
        return z ? C12685i.m57107a(context).m57108a(str) : C12685i.m57107a(context).getString(str);
    }

    public static String getLocalToken(Context context, String str) {
        return C12685i.m57107a(context).m57111b(str);
    }

    public static boolean getProxyInit(Context context) {
        return C12685i.m57107a(context).getBoolean("_proxy_init");
    }

    public static String[] getSubjectIds(Context context) {
        String string = C12685i.m57107a(context).getString("subjectId");
        return TextUtils.isEmpty(string) ? new String[0] : string.split(SymbolExpUtil.SYMBOL_COMMA);
    }

    public static void initSecret(Context context) {
        AbstractC12678b.m57080a(context);
    }

    public static boolean isMainProc(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        String str = context.getApplicationInfo().processName;
        int iMyPid = Process.myPid();
        HMSLog.m57334d("BaseUtils", "my.pid -> " + iMyPid + ", mainProcessName -> " + str);
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            HMSLog.m57334d("BaseUtils", "info.pid -> " + runningAppProcessInfo.pid + ", info.processName -> " + runningAppProcessInfo.processName);
            if (runningAppProcessInfo.pid == iMyPid && str.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    public static void reportAaidToken(Context context, String str) {
        C12690n.m57117a(context, str);
    }

    public static boolean saveCacheData(Context context, String str, String str2, boolean z) {
        return z ? C12685i.m57107a(context).m57110a(str, str2) : C12685i.m57107a(context).saveString(str, str2);
    }

    public static void saveProxyInit(Context context, boolean z) {
        C12685i.m57107a(context).saveBoolean("_proxy_init", z);
    }

    public static void saveToken(Context context, String str, String str2) {
        C12685i.m57107a(context).m57112b(str, str2);
    }

    public static String sendPostRequest(Context context, String str, String str2, Map<String, String> map) {
        return AbstractC12680d.m57098a(context, str, str2, map);
    }
}
