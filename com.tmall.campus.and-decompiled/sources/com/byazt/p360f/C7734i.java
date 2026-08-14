package com.byazt.p360f;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p620r.C9698w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import com.huawei.hms.common.PackageConstants;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.byazt.f.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 85, 73})
public class C7734i {

    /* JADX INFO: renamed from: a */
    public static String f32992a = "";

    /* JADX INFO: renamed from: dt */
    public static String f32993dt = "";

    /* JADX INFO: renamed from: i */
    public static String f32994i;

    /* JADX INFO: renamed from: mj */
    public static String f32995mj;

    /* JADX INFO: renamed from: t */
    public static String f32996t;

    /* JADX INFO: renamed from: vf */
    public static String f32997vf;

    /* JADX INFO: renamed from: w */
    public static String f32998w;

    /* JADX INFO: renamed from: y */
    public static Boolean f32999y;

    /* JADX INFO: renamed from: vf */
    public static boolean m33796vf() {
        return m33797vf("EMUI") || m33797vf("MAGICUI");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33779a() {
        return m33797vf("MAGICUI");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33794t() {
        return m33797vf("MIUI");
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33782dt() {
        return m33797vf("VIVO");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m33786i() {
        m33787jq();
        return m33797vf(f32997vf);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m33798w() {
        return m33797vf("FLYME");
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m33791mj() {
        return m33797vf("SAMSUNG");
    }

    /* JADX INFO: renamed from: y */
    public static String m33799y() {
        if (f32994i == null) {
            m33797vf("");
        }
        return f32994i;
    }

    /* JADX INFO: renamed from: g */
    public static String m33784g() {
        if (f32998w == null) {
            m33797vf("");
        }
        return f32998w;
    }

    /* JADX INFO: renamed from: fo */
    public static String m33783fo() {
        if (f32996t == null) {
            m33797vf("");
        }
        return f32996t;
    }

    /* JADX INFO: renamed from: jq */
    private static void m33787jq() {
        if (TextUtils.isEmpty(f32997vf)) {
            C9018t.m42254s();
            f32997vf = C11042i.f50590a;
            f32993dt = "ro.build.version." + C11042i.f50595t + "rom";
            f32992a = "com." + C11042i.f50595t + ".market";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33797vf(String str) {
        m33787jq();
        String str2 = f32994i;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strM33781dt = m33781dt("ro.miui.ui.version.name");
        f32998w = strM33781dt;
        if (!TextUtils.isEmpty(strM33781dt)) {
            f32994i = "MIUI";
            f32996t = "com.xiaomi.market";
            f32995mj = f32998w;
        } else {
            String strM33781dt2 = m33781dt(C3657a.f4932a);
            f32998w = strM33781dt2;
            if (!TextUtils.isEmpty(strM33781dt2)) {
                String str3 = m33780cz() ? "MAGICUI" : "EMUI";
                f32994i = str3;
                if (TextUtils.equals(str3, "MAGICUI")) {
                    f32996t = "com.hihonor.appmarket";
                } else {
                    f32996t = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                }
            } else {
                String strM33781dt3 = m33781dt("ro.build.version.magic");
                f32998w = strM33781dt3;
                if (!TextUtils.isEmpty(strM33781dt3)) {
                    f32994i = "MAGICUI";
                    f32996t = "com.hihonor.appmarket";
                } else {
                    String strM33781dt4 = m33781dt(f32993dt);
                    f32998w = strM33781dt4;
                    if (!TextUtils.isEmpty(strM33781dt4)) {
                        f32994i = f32997vf;
                        if (C9698w.m46496vf(f32992a) >= 0) {
                            f32996t = f32992a;
                        } else {
                            f32996t = "com.heytap.market";
                        }
                    } else {
                        String strM33781dt5 = m33781dt("ro.vivo.os.version");
                        f32998w = strM33781dt5;
                        if (!TextUtils.isEmpty(strM33781dt5)) {
                            f32994i = "VIVO";
                            f32996t = "com.bbk.appstore";
                        } else {
                            String strM33781dt6 = m33781dt("ro.smartisan.version");
                            f32998w = strM33781dt6;
                            if (!TextUtils.isEmpty(strM33781dt6)) {
                                f32994i = "SMARTISAN";
                                f32996t = "com.smartisanos.appstore";
                            } else {
                                String strM33781dt7 = m33781dt("ro.gn.sv.version");
                                f32998w = strM33781dt7;
                                if (!TextUtils.isEmpty(strM33781dt7)) {
                                    f32994i = "QIONEE";
                                    f32996t = "com.gionee.aora.market";
                                } else {
                                    String strM33781dt8 = m33781dt("ro.lenovo.lvp.version");
                                    f32998w = strM33781dt8;
                                    if (!TextUtils.isEmpty(strM33781dt8)) {
                                        f32994i = "LENOVO";
                                        f32996t = "com.lenovo.leos.appstore";
                                    } else if (m33800z().toUpperCase().contains("SAMSUNG")) {
                                        f32994i = "SAMSUNG";
                                        f32996t = "com.sec.android.app.samsungapps";
                                    } else if (m33800z().toUpperCase().contains("ZTE")) {
                                        f32994i = "ZTE";
                                        f32996t = "zte.com.market";
                                    } else if (m33800z().toUpperCase().contains("NUBIA")) {
                                        f32994i = "NUBIA";
                                        f32996t = "cn.nubia.neostore";
                                    } else if (m33789l().toUpperCase().contains("FLYME")) {
                                        f32994i = "FLYME";
                                        f32996t = "com.meizu.mstore";
                                        f32998w = m33789l();
                                    } else if (m33800z().toUpperCase().contains("ONEPLUS")) {
                                        f32994i = "ONEPLUS";
                                        f32998w = m33781dt("ro.rom.version");
                                        if (C9698w.m46496vf(f32992a) >= 0) {
                                            f32996t = f32992a;
                                        } else {
                                            f32996t = "com.heytap.market";
                                        }
                                    } else {
                                        f32994i = m33800z().toUpperCase();
                                        f32996t = "";
                                        f32998w = "";
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return f32994i.equals(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m33778a(String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            C7703w.m33547vf(bufferedReader);
            return line;
        } catch (Throwable unused2) {
            C7703w.m33547vf(bufferedReader);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m33793t(String str) throws Throwable {
        return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
    }

    /* JADX INFO: renamed from: dt */
    public static String m33781dt(String str) {
        if (C8187vf.m37098a().optBoolean("enable_reflect_system_properties", true)) {
            try {
                return m33793t(str);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return m33778a(str);
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    public static String m33800z() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static String m33789l() {
        String str = Build.DISPLAY;
        return str == null ? "" : str.trim();
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m33788ju() {
        m33795tn();
        return "V10".equals(f32995mj);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m33785h() {
        m33795tn();
        return "V11".equals(f32995mj);
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m33790lg() {
        m33795tn();
        return "V12".equals(f32995mj);
    }

    /* JADX INFO: renamed from: tn */
    private static void m33795tn() {
        if (f32995mj == null) {
            try {
                f32995mj = m33781dt("ro.miui.ui.version.name");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            String str = f32995mj;
            if (str == null) {
                str = "";
            }
            f32995mj = str;
        }
    }

    /* JADX INFO: renamed from: qa */
    public static boolean m33792qa() {
        if (f32999y == null) {
            f32999y = Boolean.valueOf(C7733dt.m33769mj().equals("harmony"));
        }
        return f32999y.booleanValue();
    }

    /* JADX INFO: renamed from: cz */
    public static boolean m33780cz() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("honor")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("honor");
    }
}
