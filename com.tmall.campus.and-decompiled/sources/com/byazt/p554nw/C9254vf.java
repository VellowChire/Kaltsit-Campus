package com.byazt.p554nw;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p600qa.C9550g;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.byazt.nw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 233, 16})
public class C9254vf {

    /* JADX INFO: renamed from: vf */
    public static final CharSequence f41067vf = "sony";

    /* JADX INFO: renamed from: a */
    public static final CharSequence f41064a = "amigo";

    /* JADX INFO: renamed from: t */
    public static final CharSequence f41066t = "funtouch";

    /* JADX INFO: renamed from: dt */
    public static final vf<Boolean> f41065dt = new vf<Boolean>() { // from class: com.byazt.nw.vf.1
        @Override // com.byazt.p554nw.C9254vf.vf
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Boolean mo30978a(Object... objArr) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                return Boolean.valueOf("harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0])));
            } catch (Throwable unused) {
                return Boolean.FALSE;
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    public static String m43670vf() {
        return m43671vf(C3657a.f4932a);
    }

    /* JADX INFO: renamed from: a */
    public static String m43648a() {
        if (m43656h()) {
            return m43661lg();
        }
        if (m43673w()) {
            return m43651cz();
        }
        if (m43658jq()) {
            return m43649c();
        }
        String strM43666qa = m43666qa();
        if (!TextUtils.isEmpty(strM43666qa)) {
            return strM43666qa;
        }
        if (m43662mj()) {
            return m43657i();
        }
        if (m43675y()) {
            return m43655g();
        }
        if (m43652dt()) {
            return m43667t();
        }
        String strM43654fo = m43654fo();
        return !TextUtils.isEmpty(strM43654fo) ? strM43654fo : Build.DISPLAY;
    }

    /* JADX INFO: renamed from: t */
    public static String m43667t() {
        return m43671vf("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m43652dt() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* JADX INFO: renamed from: i */
    public static String m43657i() {
        return m43671vf("ro.vivo.os.build.display.id") + "_" + m43671vf("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: w */
    public static boolean m43673w() {
        String str = Build.DISPLAY;
        return (!TextUtils.isEmpty(str) && str.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m43662mj() {
        String strM43671vf = m43671vf("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strM43671vf) && strM43671vf.toLowerCase().contains(f41066t);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m43675y() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(f41064a);
    }

    /* JADX INFO: renamed from: g */
    public static String m43655g() {
        return Build.DISPLAY + "_" + m43671vf("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: fo */
    public static String m43654fo() {
        if (m43676z()) {
            return "eui_" + m43671vf("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: z */
    public static boolean m43676z() {
        return !TextUtils.isEmpty(m43671vf("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m43660l() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("honor")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("honor")) || RomHelper.MANUFACTURER_HONOR.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m43659ju() {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (Exception e) {
            C8826qa.m41125dt("Honor", e.getMessage());
        }
        return !TextUtils.isEmpty((String) cls.getDeclaredMethod("get", String.class).invoke(cls, C3657a.f4932a));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m43656h() {
        try {
            return Class.forName("miui.os.Build").getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: lg */
    public static String m43661lg() {
        if (m43656h()) {
            return "miui_" + m43671vf("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    /* JADX INFO: renamed from: qa */
    public static String m43666qa() {
        String strM43670vf = m43670vf();
        if (strM43670vf != null) {
            if (strM43670vf.toLowerCase().contains("emotionui") || strM43670vf.toLowerCase().contains("magicui")) {
                return strM43670vf + "_" + Build.DISPLAY;
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: cz */
    public static String m43651cz() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: jq */
    public static boolean m43658jq() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("oppo") || str.toLowerCase().contains("realme");
    }

    /* JADX INFO: renamed from: tn */
    public static boolean m43669tn() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    /* JADX INFO: renamed from: c */
    public static String m43649c() {
        if (m43658jq()) {
            return "coloros_" + m43671vf("ro.build.version.opporom") + "_" + Build.DISPLAY;
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private static String m43671vf(String str) {
        String strM45789vf = C9550g.m45789vf(str);
        return !TextUtils.isEmpty(strM45789vf) ? strM45789vf : C9552ju.m45806vf(str);
    }

    /* JADX INFO: renamed from: ot */
    public static boolean m43663ot() {
        String str = Build.BRAND;
        if (str == null) {
            return false;
        }
        return str.toLowerCase(Locale.ENGLISH).contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU);
    }

    /* JADX INFO: renamed from: cp */
    public static boolean m43650cp() {
        return "OnePlus".equalsIgnoreCase(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m43664p() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: td */
    private static String m43668td() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m43653e() {
        if ("lenovo".equalsIgnoreCase(Build.BRAND) || "motorola".equalsIgnoreCase(Build.MANUFACTURER)) {
            return true;
        }
        String str = Build.FINGERPRINT;
        if (!TextUtils.isEmpty(str)) {
            return str.contains("VIBEUI_V2");
        }
        String strM43671vf = m43671vf("ro.build.version.incremental");
        return !TextUtils.isEmpty(strM43671vf) && strM43671vf.contains("VIBEUI_V2");
    }

    /* JADX INFO: renamed from: pw */
    public static boolean m43665pw() {
        return m43668td().toUpperCase().contains("NUBIA");
    }

    /* JADX INFO: renamed from: ww */
    public static boolean m43674ww() {
        return m43668td().toUpperCase().contains("ASUS");
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43672vf(Context context) {
        return m43668td().toUpperCase().contains("HUAWEI");
    }

    /* JADX INFO: renamed from: com.byazt.nw.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 233, 303})
    public static abstract class vf<T> {

        /* JADX INFO: renamed from: vf */
        public volatile T f41068vf;

        /* JADX INFO: renamed from: a */
        public abstract T mo30978a(Object... objArr);

        /* JADX INFO: renamed from: t */
        public final T m43678t(Object... objArr) {
            if (this.f41068vf == null) {
                synchronized (this) {
                    try {
                        if (this.f41068vf == null) {
                            this.f41068vf = mo30978a(objArr);
                        }
                    } finally {
                    }
                }
            }
            return this.f41068vf;
        }
    }
}
