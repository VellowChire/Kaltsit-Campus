package com.huawei.updatesdk.p874b.p883g;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12848a {

    /* JADX INFO: renamed from: a */
    private static String f54063a;

    /* JADX INFO: renamed from: a */
    public static String m57874a() {
        String str = f54063a;
        if (str != null) {
            return str;
        }
        Context contextM57718a = C12810a.m57717c().m57718a();
        try {
            String packageName = contextM57718a.getPackageName();
            PackageInfo packageInfo = contextM57718a.getPackageManager().getPackageInfo(contextM57718a.getPackageName(), 0);
            if (packageInfo != null) {
                packageName = packageName + packageInfo.versionName;
            }
            String str2 = Build.BRAND;
            if (TextUtils.isEmpty(str2)) {
                str2 = "other";
            }
            String str3 = packageName + "_" + str2;
            f54063a = str3;
            return str3;
        } catch (Exception e) {
            C12796a.m57642b("ApplicationSession", "getUserAgent() " + e.toString());
            return null;
        }
    }
}
