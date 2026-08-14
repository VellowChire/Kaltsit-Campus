package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.h */
/* JADX INFO: loaded from: classes5.dex */
public class C12778h {

    /* JADX INFO: renamed from: a */
    private static final String f53917a = "h";

    /* JADX INFO: renamed from: a */
    public static String m57543a(String str) {
        Context contextM57516a = C12773c.m57516a();
        if (contextM57516a == null) {
            return "";
        }
        try {
            return contextM57516a.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            C12777g.m57539b(f53917a, "getVersion NameNotFoundException : " + e.getMessage());
            return "";
        } catch (Exception e2) {
            C12777g.m57539b(f53917a, "getVersion: " + e2.getMessage());
            return "";
        } catch (Throwable unused) {
            C12777g.m57539b(f53917a, "throwable");
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m57544b(String str) {
        Context contextM57516a = C12773c.m57516a();
        if (contextM57516a == null) {
            return 0;
        }
        try {
            return contextM57516a.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            C12777g.m57539b(f53917a, "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e) {
            C12777g.m57539b(f53917a, "getVersion: " + e.getMessage());
            return 0;
        }
    }
}
