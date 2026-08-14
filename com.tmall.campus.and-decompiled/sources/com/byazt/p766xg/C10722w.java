package com.byazt.p766xg;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10186w;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.xg.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 80})
public class C10722w {

    /* JADX INFO: renamed from: a */
    public static int f49120a;

    /* JADX INFO: renamed from: vf */
    public static int f49121vf;

    /* JADX INFO: renamed from: vf */
    public static String m52685vf(InterfaceC9827vf interfaceC9827vf) {
        StringBuilder sb = new StringBuilder();
        try {
            if (m52687vf()) {
                sb.append("MIUI-");
            } else if (m52680a()) {
                sb.append("FLYME-");
            } else {
                String strM52678a = m52678a(interfaceC9827vf);
                if (m52688vf(strM52678a, interfaceC9827vf)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strM52678a)) {
                    sb.append(strM52678a);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52687vf() {
        if (f49121vf == 0) {
            try {
                Class.forName("miui.os.Build");
                f49121vf = 1;
            } catch (Exception unused) {
            }
        }
        return f49121vf == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52680a() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX INFO: renamed from: a */
    public static String m52678a(InterfaceC9827vf interfaceC9827vf) {
        return m52679a(C3657a.f4932a, interfaceC9827vf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static String m52679a(String str, InterfaceC9827vf interfaceC9827vf) {
        String strM52684t;
        try {
            strM52684t = m52684t(interfaceC9827vf);
            try {
                if (TextUtils.isEmpty(strM52684t)) {
                    final C10186w c10186w = new C10186w(new vf(str, interfaceC9827vf), 5, 2);
                    ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("getSystemPropertyTask") { // from class: com.byazt.xg.w.1
                        @Override // java.lang.Runnable
                        public void run() {
                            c10186w.run();
                        }
                    });
                    strM52684t = (String) c10186w.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strM52684t = "";
        }
        return strM52684t == null ? "" : strM52684t;
    }

    /* JADX INFO: renamed from: t */
    private static String m52684t(InterfaceC9827vf interfaceC9827vf) {
        try {
            return C10723y.m52693vf("rom_info", interfaceC9827vf).get("rom_property_info", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.byazt.xg.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, 480})
    public static class vf implements Callable<String> {

        /* JADX INFO: renamed from: a */
        public InterfaceC9827vf f49123a;

        /* JADX INFO: renamed from: vf */
        public String f49124vf;

        public vf(String str, InterfaceC9827vf interfaceC9827vf) {
            this.f49124vf = str;
            this.f49123a = interfaceC9827vf;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            System.currentTimeMillis();
            String strM52686vf = C10722w.m52686vf(this.f49124vf);
            System.currentTimeMillis();
            if (!TextUtils.isEmpty(strM52686vf)) {
                try {
                    C10723y.m52693vf("rom_info", this.f49123a).put("rom_property_info", strM52686vf);
                } catch (Throwable unused) {
                }
            }
            return strM52686vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52686vf(String str) {
        InterfaceC9823s interfaceC9823s = (InterfaceC9823s) C9619dt.getService("system_info");
        if (interfaceC9823s != null) {
            return interfaceC9823s.get(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: t */
    public static String m52683t() {
        String str = Build.DISPLAY + "_" + Build.VERSION.INCREMENTAL;
        String str2 = Build.MANUFACTURER;
        if (m52687vf()) {
            return "miui_" + str;
        }
        if (m52681dt()) {
            return "huawei_" + str;
        }
        Locale locale = Locale.ROOT;
        if (str2.toLowerCase(locale).contains("oppo")) {
            return "oppo_" + str;
        }
        if (str2.toLowerCase(locale).contains("vivo")) {
            return "vivo_" + str;
        }
        if (!str2.toLowerCase(locale).contains("oneplus")) {
            return str;
        }
        return "oneplus_" + str;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m52681dt() {
        if (f49120a == 0) {
            try {
                Class.forName("com.huawei.system.BuildEx");
                f49120a = 1;
            } catch (Exception unused) {
            }
        }
        return f49120a == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52688vf(String str, InterfaceC9827vf interfaceC9827vf) {
        if (TextUtils.isEmpty(str)) {
            str = m52678a(interfaceC9827vf);
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || m52682i();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m52682i() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
