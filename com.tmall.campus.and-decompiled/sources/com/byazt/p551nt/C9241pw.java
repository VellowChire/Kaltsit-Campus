package com.byazt.p551nt;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.nt.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 34})
public class C9241pw {

    /* JADX INFO: renamed from: t */
    public static final CharSequence f41045t = "sony";

    /* JADX INFO: renamed from: dt */
    public static final CharSequence f41043dt = "amigo";

    /* JADX INFO: renamed from: i */
    public static final CharSequence f41044i = "funtouch";

    /* JADX INFO: renamed from: w */
    public static final ExecutorService f41047w = C8653i.m40026vf("romutils", 2, new RejectedExecutionHandler() { // from class: com.byazt.nt.pw.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });

    /* JADX INFO: renamed from: vf */
    public static boolean f41046vf = false;

    /* JADX INFO: renamed from: a */
    public static boolean f41042a = false;

    /* JADX INFO: renamed from: vf */
    public static String m43590vf() {
        if (m43583lg()) {
            return m43586qa();
        }
        if (m43579i()) {
            return m43582l();
        }
        if (m43571a()) {
            return m43574cz();
        }
        if (m43580jq()) {
            return m43589tn();
        }
        String strM43581ju = m43581ju();
        if (!TextUtils.isEmpty(strM43581ju)) {
            return strM43581ju;
        }
        if (m43584mj()) {
            return m43592w();
        }
        if (m43593y()) {
            return m43577g();
        }
        if (m43575dt()) {
            return m43587t();
        }
        String strM43576fo = m43576fo();
        return !TextUtils.isEmpty(strM43576fo) ? strM43576fo : Build.DISPLAY;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43571a() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX INFO: renamed from: t */
    public static String m43587t() {
        return m43588t("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m43575dt() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m43579i() {
        if (!f41042a) {
            try {
                Class.forName("miui.os.Build");
                f41046vf = true;
                f41042a = true;
                return true;
            } catch (Exception unused) {
                f41042a = true;
            }
        }
        return f41046vf;
    }

    /* JADX INFO: renamed from: w */
    public static String m43592w() {
        return m43588t("ro.vivo.os.build.display.id") + "_" + m43588t("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m43584mj() {
        String strM43588t = m43588t("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strM43588t) && strM43588t.toLowerCase().contains(f41044i);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m43593y() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(f41043dt);
    }

    /* JADX INFO: renamed from: g */
    public static String m43577g() {
        return Build.DISPLAY + "_" + m43588t("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: fo */
    public static String m43576fo() {
        if (m43594z()) {
            return "eui_" + m43588t("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: z */
    public static boolean m43594z() {
        return !TextUtils.isEmpty(m43588t("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: l */
    public static String m43582l() {
        if (m43579i()) {
            return "miui_" + m43588t("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    /* JADX INFO: renamed from: ju */
    public static String m43581ju() {
        String strM43578h = m43578h();
        if (strM43578h != null && strM43578h.toLowerCase().contains("emotionui")) {
            return strM43578h + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: h */
    public static String m43578h() {
        return m43588t(C3657a.f4932a);
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m43583lg() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: renamed from: qa */
    public static String m43586qa() {
        if (m43583lg()) {
            try {
                return "smartisan_".concat(String.valueOf(m43588t("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    /* JADX INFO: renamed from: cz */
    public static String m43574cz() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: jq */
    public static boolean m43580jq() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo");
    }

    /* JADX INFO: renamed from: tn */
    public static String m43589tn() {
        if (m43580jq()) {
            return "coloros_" + m43588t("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m43570a(String str) {
        InterfaceC9823s interfaceC9823s = (InterfaceC9823s) C9619dt.getService("system_info");
        if (interfaceC9823s != null) {
            return interfaceC9823s.get(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: t */
    private static String m43588t(String str) {
        String strM43573cp;
        try {
            strM43573cp = m43573cp();
            try {
                if (TextUtils.isEmpty(strM43573cp)) {
                    FutureTask futureTask = new FutureTask(new vf(str));
                    f41047w.execute(futureTask);
                    strM43573cp = (String) futureTask.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strM43573cp = "";
        }
        return strM43573cp == null ? "" : strM43573cp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ot */
    public static InterfaceC10751t m43585ot() {
        try {
            if (C8157vf.m36867l() != null) {
                return C10726dt.m52709vf(null, "gm_rom_info");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.nt.pw$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 819, 72})
    public static class vf implements Callable<String> {

        /* JADX INFO: renamed from: vf */
        public final String f41048vf;

        public vf(String str) {
            this.f41048vf = str;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM43570a = C9241pw.m43570a(this.f41048vf);
            C8651a.m40009vf("RomUtils", "property:" + strM43570a + ",getSystemProperty use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(strM43570a)) {
                try {
                    C8651a.m40005t("RomUtils", "SP-getPropertyFromSP:".concat(String.valueOf(strM43570a)));
                    InterfaceC10751t interfaceC10751tM43585ot = C9241pw.m43585ot();
                    if (interfaceC10751tM43585ot != null) {
                        interfaceC10751tM43585ot.put("rom_property_info", strM43570a);
                    }
                } catch (Throwable unused) {
                }
            }
            return strM43570a;
        }
    }

    /* JADX INFO: renamed from: cp */
    private static String m43573cp() {
        try {
            InterfaceC10751t interfaceC10751tM43585ot = m43585ot();
            String string = interfaceC10751tM43585ot != null ? interfaceC10751tM43585ot.getString("rom_property_info", "") : "";
            C8651a.m40000a("RomUtils", "get Property From SP...=".concat(String.valueOf(string)));
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }
}
