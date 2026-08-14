package com.huawei.updatesdk.p874b.p875a.p876a;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12800d;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12820b {

    /* JADX INFO: renamed from: b */
    private static C12820b f54021b;

    /* JADX INFO: renamed from: a */
    private final Map<String, C12819a> f54022a = new HashMap();

    private C12820b() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C12820b m57774a() {
        try {
            if (f54021b == null) {
                f54021b = new C12820b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54021b;
    }

    /* JADX INFO: renamed from: a */
    public String m57775a(PackageInfo packageInfo) throws Throwable {
        if (packageInfo == null || packageInfo.packageName == null || TextUtils.isEmpty(packageInfo.applicationInfo.sourceDir)) {
            return null;
        }
        C12819a c12819a = this.f54022a.get(packageInfo.packageName);
        if (c12819a != null && c12819a.m57772b() == packageInfo.lastUpdateTime && c12819a.m57773c() == packageInfo.versionCode) {
            return c12819a.m57768a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(packageInfo.lastUpdateTime);
        sb.append(packageInfo.versionCode);
        sb.append(packageInfo.packageName);
        String str = "packagekey" + packageInfo.packageName;
        String str2 = "fileshakey" + packageInfo.packageName;
        boolean z = !TextUtils.equals(sb.toString(), C12824a.m57791d().m57800c(str));
        if (z) {
            C12824a.m57791d().m57796a(str, sb.toString());
        }
        String strM57800c = C12824a.m57791d().m57800c(str2);
        if (TextUtils.isEmpty(strM57800c) || z) {
            strM57800c = AbstractC12800d.m57651a(packageInfo.applicationInfo.sourceDir, "SHA-256");
            C12824a.m57791d().m57796a(str2, strM57800c);
        }
        C12819a c12819a2 = new C12819a();
        c12819a2.m57771a(strM57800c);
        c12819a2.m57770a(packageInfo.lastUpdateTime);
        c12819a2.m57769a(packageInfo.versionCode);
        this.f54022a.put(packageInfo.packageName, c12819a2);
        return strM57800c;
    }
}
