package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.v */
/* JADX INFO: loaded from: classes5.dex */
public class C13011v {

    /* JADX INFO: renamed from: h */
    public static JSONObject f54792h = null;

    /* JADX INFO: renamed from: i */
    public static final String f54793i = "1";

    /* JADX INFO: renamed from: j */
    public static final String f54794j = "2";

    /* JADX INFO: renamed from: k */
    public static final String f54795k = "3";

    /* JADX INFO: renamed from: l */
    public static final String f54796l = "4";

    /* JADX INFO: renamed from: m */
    public static final String f54797m = "5";

    /* JADX INFO: renamed from: n */
    public static final String f54798n = "6";

    /* JADX INFO: renamed from: o */
    public static final String f54799o = "7";

    /* JADX INFO: renamed from: a */
    public int f54800a;

    /* JADX INFO: renamed from: b */
    public long f54801b;

    /* JADX INFO: renamed from: c */
    public long f54802c;

    /* JADX INFO: renamed from: d */
    public String f54803d;

    /* JADX INFO: renamed from: e */
    public String f54804e;

    /* JADX INFO: renamed from: f */
    public String f54805f;

    /* JADX INFO: renamed from: g */
    public int f54806g;

    /* JADX INFO: renamed from: p */
    private PackageInfo f54807p;

    /* JADX INFO: renamed from: q */
    private ApplicationInfo f54808q;

    /* JADX INFO: renamed from: r */
    private Context f54809r;

    public C13011v(PackageInfo packageInfo, Context context) {
        this.f54807p = packageInfo;
        this.f54809r = context;
    }

    public C13011v(ApplicationInfo applicationInfo, Context context) {
        this.f54808q = applicationInfo;
        this.f54809r = context;
    }

    /* JADX INFO: renamed from: a */
    public int m58731a() {
        return this.f54800a;
    }

    /* JADX INFO: renamed from: a */
    public void m58732a(int i) {
        this.f54800a = i;
    }

    /* JADX INFO: renamed from: b */
    public String m58735b() {
        return this.f54804e;
    }

    /* JADX INFO: renamed from: a */
    public void m58734a(String str) {
        this.f54804e = str;
    }

    /* JADX INFO: renamed from: c */
    public String m58739c() {
        return this.f54805f;
    }

    /* JADX INFO: renamed from: b */
    public void m58738b(String str) {
        this.f54805f = str;
    }

    /* JADX INFO: renamed from: d */
    public long m58741d() {
        return this.f54801b;
    }

    /* JADX INFO: renamed from: a */
    public void m58733a(long j) {
        this.f54801b = j;
    }

    /* JADX INFO: renamed from: e */
    public String m58742e() {
        return this.f54803d;
    }

    /* JADX INFO: renamed from: c */
    public void m58740c(String str) {
        this.f54803d = str;
    }

    /* JADX INFO: renamed from: f */
    public long m58743f() {
        return this.f54802c;
    }

    /* JADX INFO: renamed from: b */
    public void m58737b(long j) {
        this.f54802c = j;
    }

    /* JADX INFO: renamed from: g */
    public int m58744g() {
        return this.f54806g;
    }

    /* JADX INFO: renamed from: b */
    public void m58736b(int i) {
        this.f54806g = i;
    }

    /* JADX INFO: renamed from: h */
    public void m58745h() {
        PackageInfo packageInfo = this.f54807p;
        if (packageInfo == null && this.f54808q == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f54808q != null) {
                    this.f54807p = this.f54809r.getPackageManager().getPackageInfo(this.f54808q.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f54807p;
        m58734a(packageInfo2 == null ? this.f54808q.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f54807p;
        m58732a((packageInfo3 == null ? this.f54808q : packageInfo3.applicationInfo).flags & 1);
        m58738b(m58747j());
        PackageInfo packageInfo4 = this.f54807p;
        if (packageInfo4 != null) {
            m58733a(packageInfo4.firstInstallTime);
            m58737b(this.f54807p.lastUpdateTime);
            m58740c(this.f54807p.versionName);
            m58736b(this.f54807p.versionCode);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m58746i() {
        PackageInfo packageInfo = this.f54807p;
        if (packageInfo == null && this.f54808q == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f54808q != null) {
                    this.f54807p = this.f54809r.getPackageManager().getPackageInfo(this.f54808q.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f54807p;
        m58734a(packageInfo2 == null ? this.f54808q.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f54807p;
        m58732a((packageInfo3 == null ? this.f54808q : packageInfo3.applicationInfo).flags & 1);
        PackageInfo packageInfo4 = this.f54807p;
        if (packageInfo4 != null) {
            m58733a(packageInfo4.firstInstallTime);
            m58737b(this.f54807p.lastUpdateTime);
            m58740c(this.f54807p.versionName);
            m58736b(this.f54807p.versionCode);
        }
    }

    /* JADX INFO: renamed from: j */
    public String m58747j() {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = this.f54807p;
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                String string = applicationInfo.loadLabel(this.f54809r.getPackageManager()).toString();
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
            } else {
                ApplicationInfo applicationInfo2 = this.f54808q;
                if (applicationInfo2 != null) {
                    String string2 = applicationInfo2.loadLabel(this.f54809r.getPackageManager()).toString();
                    if (!TextUtils.isEmpty(string2)) {
                        return string2;
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: k */
    public JSONObject m58748k() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", m58739c());
            jSONObject.put("2", m58735b());
            jSONObject.put("3", m58742e());
            jSONObject.put("4", m58744g());
            jSONObject.put("5", m58731a());
            jSONObject.put("6", m58741d());
            jSONObject.put("7", m58743f());
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
