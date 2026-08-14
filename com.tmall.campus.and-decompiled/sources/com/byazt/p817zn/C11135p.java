package com.byazt.p817zn;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.cxp.C7461dt;
import com.byazt.mad.C8891dt;
import com.byazt.ogx.C9285a;
import com.byazt.p346eh.C7632vf;
import com.byazt.p364fe.C7763dt;
import com.byazt.p479kg.InterfaceC8604i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9417w;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wft.C10438t;
import com.huawei.hms.common.PackageConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.p */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 751})
public class C11135p {

    /* JADX INFO: renamed from: a */
    public static volatile String f51051a = "";

    /* JADX INFO: renamed from: dt */
    public static volatile boolean f51052dt = false;

    /* JADX INFO: renamed from: t */
    public static volatile boolean f51053t = false;

    /* JADX INFO: renamed from: vf */
    public static volatile String f51054vf = "";

    /* JADX INFO: renamed from: vf */
    public static void m54465vf(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f51053t = true;
            f51054vf = str;
            C10438t.m50950a(7, f51054vf == null ? "" : f51054vf);
            f51052dt = false;
            update(false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54464vf(C8891dt c8891dt) {
        C7632vf.m33064vf(c8891dt);
        C9285a.m43852vf().m43869vf(c8891dt);
    }

    /* JADX INFO: renamed from: a */
    public static String m54455a(C8891dt c8891dt) {
        JSONObject jSONObjectM54463vf;
        if (c8891dt != null) {
            String type = c8891dt.getType();
            if (TextUtils.equals(type, "error")) {
                return "error";
            }
            if (TextUtils.equals(type, "timeout")) {
                return "timeout";
            }
            InterfaceC8604i.vf vfVarM41317vf = c8891dt.m41317vf();
            if (vfVarM41317vf != null && !TextUtils.isEmpty(vfVarM41317vf.f38158vf) && (jSONObjectM54463vf = m54463vf(vfVarM41317vf)) != null) {
                return jSONObjectM54463vf.toString();
            }
        }
        return "error";
    }

    /* JADX INFO: renamed from: t */
    public static String m54459t(C8891dt c8891dt) {
        if (c8891dt == null) {
            return null;
        }
        String type = c8891dt.getType();
        if (TextUtils.equals(type, "error")) {
            return "error";
        }
        if (TextUtils.equals(type, "timeout")) {
            return "timeout";
        }
        InterfaceC8604i.vf vfVarM41317vf = c8891dt.m41317vf();
        if (vfVarM41317vf == null || TextUtils.isEmpty(vfVarM41317vf.f38158vf)) {
            return "error";
        }
        return vfVarM41317vf.f38158vf;
    }

    /* JADX INFO: renamed from: vf */
    private static JSONObject m54463vf(InterfaceC8604i.vf vfVar) {
        if (vfVar == null) {
            return null;
        }
        String str = vfVar.f38158vf;
        long j = vfVar.f38157t;
        boolean z = vfVar.f38156a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("oaid", str);
            jSONObject.putOpt("isTrackLimited", Boolean.valueOf(z));
            jSONObject.putOpt("hWIdVersionCode", Long.valueOf(j));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m54456a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "error";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("oaid", str);
            jSONObject.putOpt("isTrackLimited", Boolean.FALSE);
            jSONObject.putOpt("hWIdVersionCode", Integer.valueOf(m54461vf(C9390c.getContext())));
            return jSONObject.toString();
        } catch (Exception unused) {
            return "error";
        }
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC8604i.vf m54458t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new InterfaceC8604i.vf(str, false, m54461vf(C9390c.getContext()));
    }

    /* JADX INFO: renamed from: vf */
    private static int m54461vf(Context context) {
        String str = "com.huawei.hwid.tv";
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                str = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                str = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m54462vf(boolean z) {
        long j;
        if (!TextUtils.isEmpty(f51054vf)) {
            return f51054vf;
        }
        if (z && !TextUtils.isEmpty(f51051a)) {
            return f51051a;
        }
        try {
            String strM31671a = C7461dt.m31667vf().m31671a("new_app_log_oaid", (String) null);
            if (TextUtils.isEmpty(strM31671a)) {
                j = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strM31671a);
                f51051a = C8831vf.m41161t(jSONObject.getString("value"));
                j = jSONObject.getLong("time");
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(f51051a) && (z || System.currentTimeMillis() - j < 86400000)) {
            m54457a();
            return f51051a;
        }
        if (!f51053t) {
            C9417w.m44837vf().m44843a();
            C7763dt c7763dtM44938tn = C9420y.m44864qa().m44938tn();
            if (c7763dtM44938tn != null && !TextUtils.isEmpty(c7763dtM44938tn.getDevOaid())) {
                f51054vf = c7763dtM44938tn.getDevOaid();
                boolean z2 = !TextUtils.isEmpty(c7763dtM44938tn.getDevOaid());
                f51052dt = z2;
                update(z2);
            }
            C10438t.m50950a(7, f51054vf == null ? "" : f51054vf);
        }
        return f51054vf == null ? "" : f51054vf;
    }

    /* JADX INFO: renamed from: vf */
    public static int m54460vf() {
        return f51052dt ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    private static void m54457a() {
        f51052dt = C7461dt.m31667vf().m31675a("is_use_dev_oaid", false);
    }

    private static void update(boolean z) {
        if (TextUtils.isEmpty(f51054vf)) {
            return;
        }
        String strM41160a = C8831vf.m41160a(f51054vf);
        C7461dt.m31667vf().m31700t("app_log_oaid", f51054vf);
        C7461dt.m31667vf().m31700t("new_app_log_oaid", strM41160a);
        C7461dt.m31667vf().m31707vf("is_use_dev_oaid", z);
    }
}
