package com.byazt.p817zn;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import java.util.Locale;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.byazt.zn.pw */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 34})
public class C11137pw {

    /* JADX INFO: renamed from: a */
    public static int f51074a = 0;

    /* JADX INFO: renamed from: mj */
    public static int f51077mj = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: vf */
    public static volatile int f51079vf;

    /* JADX INFO: renamed from: y */
    public static String f51081y;

    /* JADX INFO: renamed from: t */
    public static final CharSequence f51078t = "sony";

    /* JADX INFO: renamed from: dt */
    public static final CharSequence f51075dt = "amigo";

    /* JADX INFO: renamed from: i */
    public static final CharSequence f51076i = "funtouch";

    /* JADX INFO: renamed from: w */
    public static final CharSequence f51080w = LiveConfigKey.ORIGIN;

    /* JADX INFO: renamed from: vf */
    public static String m54607vf() {
        return m54608vf("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: a */
    public static String m54589a() {
        if (m54590c()) {
            return "miui_" + m54608vf("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    /* JADX INFO: renamed from: t */
    public static String m54605t() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: dt */
    public static String m54593dt() {
        if (m54592cz()) {
            return "coloros_" + m54608vf("ro.build.version.kllkrom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    public static String m54597i() {
        String emuiInfo = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getEmuiInfo();
        if (emuiInfo != null) {
            if (emuiInfo.toLowerCase().contains("emotionui") || emuiInfo.toLowerCase().contains("magicui")) {
                return emuiInfo + "_" + Build.DISPLAY;
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    public static boolean m54609w() {
        String strM54608vf = m54608vf("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strM54608vf)) {
            return false;
        }
        return strM54608vf.toLowerCase().contains(f51076i) || strM54608vf.toLowerCase().contains(LiveConfigKey.ORIGIN);
    }

    /* JADX INFO: renamed from: mj */
    public static String m54602mj() {
        return "vivo_" + m54608vf("ro.vivo.os.build.display.id") + "_" + m54608vf("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: y */
    public static boolean m54610y() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(f51075dt);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54595g() {
        try {
            return "FreemeOS".equalsIgnoreCase(m54608vf("ro.build.freemeos_label"));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: fo */
    public static String m54594fo() {
        return Build.DISPLAY + "_" + m54608vf("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: z */
    public static boolean m54611z() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* JADX INFO: renamed from: l */
    public static String m54600l() {
        if (m54599ju()) {
            return "eui_" + m54608vf("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m54599ju() {
        return !TextUtils.isEmpty(m54608vf("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: h */
    public static String m54596h() {
        if (TextUtils.isEmpty(f51081y)) {
            f51081y = m54591cp();
        }
        return f51081y;
    }

    /* JADX INFO: renamed from: cp */
    private static String m54591cp() {
        if (m54590c()) {
            return m54589a();
        }
        if (m54603ot()) {
            return m54605t();
        }
        if (m54592cz()) {
            return m54593dt();
        }
        String strM54597i = m54597i();
        if (!TextUtils.isEmpty(strM54597i)) {
            return strM54597i;
        }
        if (m54609w()) {
            return m54602mj();
        }
        if (m54610y()) {
            return m54594fo();
        }
        if (m54611z()) {
            return m54607vf();
        }
        String strM54600l = m54600l();
        if (!TextUtils.isEmpty(strM54600l)) {
            return strM54600l;
        }
        if (Build.MANUFACTURER.toLowerCase(Locale.ROOT).contains("oneplus")) {
            return "oneplus_" + Build.DISPLAY + "_" + Build.VERSION.INCREMENTAL;
        }
        if (m54598jq()) {
            return "honor_" + ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getEmuiInfo();
        }
        if (m54595g()) {
            return "freeme_" + ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getEmuiInfo();
        }
        return Build.DISPLAY + "_" + Build.VERSION.INCREMENTAL;
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m54601lg() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                if (str.toLowerCase().contains("oppo")) {
                    return true;
                }
                return str.toLowerCase().contains("realme");
            }
        } catch (Exception e) {
            C8826qa.m41125dt("romUtil", e.getMessage());
        }
        return false;
    }

    /* JADX INFO: renamed from: qa */
    public static boolean m54604qa() {
        try {
            String str = Build.MANUFACTURER;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.toLowerCase().contains("vivo");
        } catch (Exception e) {
            C8826qa.m41125dt("romUtils", e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: cz */
    public static boolean m54592cz() {
        if (f51077mj == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strM54513ju = C11136po.m54513ju("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase(Locale.ROOT).contains(strM54513ju)) {
                f51077mj = 1;
            } else {
                f51077mj = 0;
            }
        }
        return f51077mj == 1;
    }

    /* JADX INFO: renamed from: jq */
    public static boolean m54598jq() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("honor")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("honor")) || RomHelper.MANUFACTURER_HONOR.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static String m54608vf(String str) {
        InterfaceC9823s interfaceC9823s = (InterfaceC9823s) C9619dt.getService("system_info");
        if (interfaceC9823s != null) {
            return interfaceC9823s.get(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: tn */
    public static int m54606tn() {
        try {
            return (int) Os.sysconf(OsConstants._SC_PAGESIZE);
        } catch (Throwable unused) {
            return FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m54590c() {
        if (f51079vf == 0) {
            try {
                Class.forName("miui.os.Build");
                f51079vf = 1;
            } catch (Throwable unused) {
                f51079vf = 2;
            }
        }
        return f51079vf == 1;
    }

    /* JADX INFO: renamed from: ot */
    public static boolean m54603ot() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }
}
