package com.ubixnow.ooooo;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.ubixnow.ooooo.a */
/* JADX INFO: compiled from: c.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23638a {
    public static boolean OooO00o(Context context, String str) {
        return OooO0O0(context, str) != null;
    }

    public static PackageInfo OooO0O0(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(str, 128);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ApkUtil", "getPackageInfo NameNotFoundException");
            return null;
        } catch (Exception unused2) {
            Log.w("ApkUtil", "getPackageInfo Exception");
            return null;
        }
    }

    public static String OooO00o(Context context) {
        return OooO00o(context, "com.huawei.hwid") ? "com.huawei.hwid" : OooO00o(context, PackageConstants.SERVICES_PACKAGE_ALL_SCENE) ? PackageConstants.SERVICES_PACKAGE_ALL_SCENE : OooO00o(context, "com.huawei.hwid.tv") ? "com.huawei.hwid.tv" : "com.huawei.hwid";
    }
}
