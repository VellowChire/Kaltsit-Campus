package com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23344a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23345b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23346c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23347d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23348e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23349f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23350g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23351h;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c.C23352i;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.y.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23342a {

    /* JADX INFO: renamed from: a */
    private static C23342a f73079a;

    /* JADX INFO: renamed from: b */
    private AbstractC23343b f73080b;

    private C23342a() {
        m80308n();
    }

    /* JADX INFO: renamed from: a */
    public static C23342a m80294a() {
        C23342a c23342a = f73079a;
        if (c23342a != null) {
            return c23342a;
        }
        C23342a c23342a2 = new C23342a();
        f73079a = c23342a2;
        return c23342a2;
    }

    /* JADX INFO: renamed from: a */
    private String m80295a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C23329t.m80222e("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC23343b m80296b() {
        try {
            if (m80298d()) {
                return new C23349f();
            }
            if (!m80299e() && !m80297c()) {
                if (m80305k()) {
                    return m80300f() ? new C23347d() : new C23348e();
                }
                if (m80303i()) {
                    return new C23350g();
                }
                if (!m80302h() && !m80301g()) {
                    if (m80304j()) {
                        C23351h c23351h = new C23351h();
                        if (c23351h.mo80310a().contains("OriginOS")) {
                            return c23351h;
                        }
                        if (c23351h.mo80310a().contains("Funtouch")) {
                            return new C23345b();
                        }
                    }
                    return new C23352i();
                }
                return new C23344a();
            }
            return new C23346c();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m80297c() {
        return !TextUtils.isEmpty(m80295a(C3657a.f4932a, ""));
    }

    /* JADX INFO: renamed from: d */
    public boolean m80298d() {
        return Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: e */
    public boolean m80299e() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m80300f() {
        return !TextUtils.isEmpty(m80295a("ro.mi.os.version.incremental", ""));
    }

    /* JADX INFO: renamed from: g */
    public boolean m80301g() {
        return Build.MANUFACTURER.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS");
    }

    /* JADX INFO: renamed from: h */
    public boolean m80302h() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("OPPO") && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(m80295a("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m80303i() {
        return Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }

    /* JADX INFO: renamed from: j */
    public boolean m80304j() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(m80295a("ro.vivo.os.version", ""));
    }

    /* JADX INFO: renamed from: k */
    public boolean m80305k() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public String m80306l() {
        AbstractC23343b abstractC23343b = this.f73080b;
        return abstractC23343b == null ? "" : abstractC23343b.mo80311b();
    }

    /* JADX INFO: renamed from: m */
    public String m80307m() {
        AbstractC23343b abstractC23343b = this.f73080b;
        return abstractC23343b == null ? "" : abstractC23343b.mo80310a();
    }

    /* JADX INFO: renamed from: n */
    public void m80308n() {
        this.f73080b = m80296b();
    }
}
