package com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23154d {
    /* JADX INFO: renamed from: a */
    public static String m78909a(Context context) {
        return m78910a(context, "com.huawei.hwid") ? "com.huawei.hwid" : m78910a(context, PackageConstants.SERVICES_PACKAGE_ALL_SCENE) ? PackageConstants.SERVICES_PACKAGE_ALL_SCENE : m78910a(context, "com.huawei.hwid.tv") ? "com.huawei.hwid.tv" : "com.huawei.hwid";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78910a(Context context, String str) {
        return m78911b(context, str) != null;
    }

    /* JADX INFO: renamed from: b */
    public static PackageInfo m78911b(Context context, String str) {
        String str2;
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
            str2 = "getPackageInfo NameNotFoundException";
            Log.w("ApkUtil", str2);
            return null;
        } catch (Exception unused2) {
            str2 = "getPackageInfo Exception";
            Log.w("ApkUtil", str2);
            return null;
        }
    }
}
