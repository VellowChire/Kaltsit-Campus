package com.byazt.aze;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: renamed from: com.byazt.aze.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 3})
public class C7136ju {

    /* JADX INFO: renamed from: vf */
    public static final CharSequence f29799vf = "sony";

    /* JADX INFO: renamed from: a */
    public static final CharSequence f29797a = "amigo";

    /* JADX INFO: renamed from: t */
    public static final CharSequence f29798t = "funtouch";

    /* JADX INFO: renamed from: vf */
    public static String m29173vf() {
        if (C7141t.m29200t()) {
            return m29165fo();
        }
        if (C7141t.m29199dt()) {
            return m29170l();
        }
        if (m29169ju()) {
            return m29167h();
        }
        String strM29177z = m29177z();
        if (!TextUtils.isEmpty(strM29177z)) {
            return strM29177z;
        }
        if (m29168i()) {
            return m29164dt();
        }
        if (m29175w()) {
            return m29171mj();
        }
        if (m29172t()) {
            return m29163a();
        }
        String strM29176y = m29176y();
        return !TextUtils.isEmpty(strM29176y) ? strM29176y : Build.DISPLAY;
    }

    /* JADX INFO: renamed from: a */
    public static String m29163a() {
        return m29174vf("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m29172t() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* JADX INFO: renamed from: dt */
    public static String m29164dt() {
        return m29174vf("ro.vivo.os.build.display.id") + "_" + m29174vf("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m29168i() {
        String strM29174vf = m29174vf("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strM29174vf) && strM29174vf.toLowerCase(Locale.getDefault()).contains(f29798t);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m29175w() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains(f29797a);
    }

    /* JADX INFO: renamed from: mj */
    public static String m29171mj() {
        return Build.DISPLAY + "_" + m29174vf("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: y */
    public static String m29176y() {
        if (m29166g()) {
            return "eui_" + m29174vf("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    public static boolean m29166g() {
        return !TextUtils.isEmpty(m29174vf("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: fo */
    public static String m29165fo() {
        if (C7141t.m29200t()) {
            return "miui_" + m29174vf("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    /* JADX INFO: renamed from: z */
    public static String m29177z() {
        String strM29201vf = C7141t.m29201vf();
        if (strM29201vf != null && strM29201vf.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return strM29201vf + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: l */
    public static String m29170l() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m29169ju() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    /* JADX INFO: renamed from: h */
    public static String m29167h() {
        if (m29169ju()) {
            return "coloros_" + m29174vf("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private static String m29174vf(String str) {
        BufferedReader bufferedReader;
        String line = "";
        try {
            Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
            try {
                line = bufferedReader.readLine();
                processExec.destroy();
                C7143w.m29216vf(bufferedReader);
                return line;
            } catch (Throwable unused) {
                C7143w.m29216vf(bufferedReader);
                return line;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
    }
}
