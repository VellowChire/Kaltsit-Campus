package com.huawei.hms.framework.network.grs.p849a;

import android.content.Context;
import android.content.pm.PackageManager;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12568c {

    /* JADX INFO: renamed from: a */
    private static final String f53142a = "c";

    /* JADX INFO: renamed from: b */
    private PLSharedPreferences f53143b;

    public C12568c(Context context, String str) {
        this.f53143b = null;
        String packageName = context.getPackageName();
        Logger.m56453d(f53142a, "get pkgname from context is{%s}", packageName);
        this.f53143b = new PLSharedPreferences(context, str + packageName);
        m56493a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m56493a(Context context) {
        try {
            String string = Long.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode);
            String strM56494a = m56494a("version", "");
            if (string.equals(strM56494a)) {
                return;
            }
            Logger.m56458i(f53142a, "app version changed! old version{%s} and new version{%s}", strM56494a, string);
            m56499c();
            m56498b("version", string);
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.m56461w(f53142a, "get app version failed and catch NameNotFoundException");
        }
    }

    /* JADX INFO: renamed from: a */
    public String m56494a(String str, String str2) {
        return this.f53143b.getString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, ?> m56495a() {
        return this.f53143b.getAll();
    }

    /* JADX INFO: renamed from: a */
    public void m56496a(String str) {
        this.f53143b.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public String m56497b() {
        return m56494a(C3719b.f5133m, "");
    }

    /* JADX INFO: renamed from: b */
    public void m56498b(String str, String str2) {
        this.f53143b.putString(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public void m56499c() {
        this.f53143b.clear();
    }
}
