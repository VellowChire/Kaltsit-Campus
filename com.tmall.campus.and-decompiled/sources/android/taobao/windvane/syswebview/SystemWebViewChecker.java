package android.taobao.windvane.syswebview;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.TaoLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SystemWebViewChecker {
    public static volatile boolean isSystemWebViewInfoCommitted = false;
    public static PackageInfo sysWebViewInfo;

    public static void commitSystemWebViewInfoOnce(Context context) {
        if (isSystemWebViewInfoCommitted) {
            return;
        }
        isSystemWebViewInfoCommitted = true;
        PackageInfo systemWebViewInfo = getSystemWebViewInfo(context);
        if (systemWebViewInfo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package", systemWebViewInfo.packageName);
            jSONObject.put("version", systemWebViewInfo.versionName);
            jSONObject.put("os", Build.VERSION.RELEASE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        AppMonitorUtil.commitSuccess("SystemWebView", jSONObject.toString());
    }

    public static String getSystemWebViewVersionLocal() {
        PackageInfo packageInfo = sysWebViewInfo;
        if (packageInfo != null) {
            return packageInfo.versionName;
        }
        return null;
    }

    public static PackageInfo getSystemWebViewInfo(Context context) {
        PackageInfo packageInfo = sysWebViewInfo;
        if (packageInfo != null) {
            return packageInfo;
        }
        try {
            PackageInfo currentWebViewPackage = SystemWebViewCompat.getCurrentWebViewPackage(context);
            if (currentWebViewPackage == null) {
                return null;
            }
            sysWebViewInfo = currentWebViewPackage;
            return currentWebViewPackage;
        } catch (Throwable th) {
            TaoLog.m20e("SystemWebViewChecker", "getSystemWebViewInfo fail", th, new Object[0]);
            return null;
        }
    }
}
