package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.huawei.hms.common.PackageConstants;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.beizi.fusion.gk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6232gk {

    /* JADX INFO: renamed from: a */
    private String f24235a;

    /* JADX INFO: renamed from: b */
    private d f24236b;

    /* JADX INFO: renamed from: com.beizi.fusion.gk$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6232gk f24237a = new C6232gk();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gk$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum c {
        REALME("ColorOS", "ro.build.version.oplusrom"),
        OPPO("ColorOS", "ro.build.version.oplusrom"),
        MIUI("MIUI", "ro.miui.ui.version.name"),
        HYPER("HyperOS", "ro.mi.os.version.incremental"),
        REDMI("MIUI", "ro.miui.ui.version.name"),
        HARMONY("HarmonyOS", C3657a.f4933b),
        MAGICUI("MagicUI", "ro.build.version.magic"),
        EMUI("EMUI", C3657a.f4932a),
        MEIZU("Flyme", "ro.build.display.id"),
        ONEPLUS("HydrogenOS", "ro.rom.version"),
        VIVO("Funtouch", "ro.vivo.os.version"),
        NUBIA("ro.build.nubia.rom.name", "ro.build.nubia.rom.code");


        /* JADX INFO: renamed from: a */
        private final String f24251a;

        /* JADX INFO: renamed from: b */
        private final String f24252b;

        c(String str, String str2) {
            this.f24251a = str;
            this.f24252b = str2;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gk$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final String f24253a;

        /* JADX INFO: renamed from: b */
        private final String f24254b;

        /* JADX INFO: renamed from: c */
        private final String f24255c;

        private d(String str, String str2, String str3) {
            this.f24253a = str;
            this.f24254b = str2;
            this.f24255c = str3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6232gk m21551a() {
        return b.f24237a;
    }

    /* JADX INFO: renamed from: b */
    private void m21554b(String str) {
        if (m21557d()) {
            m21553a(str, c.HARMONY);
            return;
        }
        c cVar = c.MAGICUI;
        if (TextUtils.isEmpty(m21552a(cVar.f24252b))) {
            m21553a(str, c.EMUI);
        } else {
            m21553a(str, cVar);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m21556d(String str) {
        try {
            if (Integer.parseInt(C6642uo.m24804a("ro.miui.ui.version.code", "0")) >= 816) {
                m21553a(str, c.HYPER);
                return;
            }
        } catch (NumberFormatException unused) {
        }
        m21553a(str, c.MIUI);
    }

    /* JADX INFO: renamed from: e */
    private String m21558e(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll(TextNode.PADDING_TEXT, "").toUpperCase() : "";
    }

    /* JADX INFO: renamed from: f */
    private boolean m21560f() {
        return Build.MANUFACTURER.equalsIgnoreCase("VIVO") || Build.BRAND.equalsIgnoreCase("VIVO");
    }

    /* JADX INFO: renamed from: g */
    private boolean m21561g() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    /* JADX INFO: renamed from: c */
    public void m21565c() {
        c cVarValueOf;
        if (this.f24236b != null) {
            return;
        }
        String strM21558e = m21558e(Build.BRAND);
        if (TextUtils.isEmpty(strM21558e)) {
            return;
        }
        try {
            cVarValueOf = c.valueOf(strM21558e);
        } catch (IllegalArgumentException unused) {
            cVarValueOf = null;
        }
        if (cVarValueOf != null) {
            m21553a(strM21558e, cVarValueOf);
            return;
        }
        strM21558e.getClass();
        switch (strM21558e) {
            case "XIAOMI":
                m21556d(strM21558e);
                break;
            case "HONOR":
                m21554b(strM21558e);
                break;
            case "HUAWEI":
                m21555c(strM21558e);
                break;
        }
    }

    private C6232gk() {
        if (b.f24237a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21553a(String str, c cVar) {
        if (TextUtils.isEmpty(cVar.f24251a)) {
            return;
        }
        this.f24236b = new d(str, cVar.f24251a.contains(".") ? m21552a(cVar.f24251a) : cVar.f24251a, m21552a(cVar.f24252b));
    }

    /* JADX INFO: renamed from: e */
    private boolean m21559e() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME");
    }

    /* JADX INFO: renamed from: b */
    public String m21563b() {
        d dVar = this.f24236b;
        if (dVar != null) {
            return dVar.f24255c;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private String m21552a(String str) {
        return C6642uo.m24804a(str, "");
    }

    /* JADX INFO: renamed from: d */
    private boolean m21557d() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m21562a(Context context) {
        return AbstractC6008al.m19537a(context, "com.huawei.hwid");
    }

    /* JADX INFO: renamed from: b */
    public String m21564b(Context context) {
        if (TextUtils.isEmpty(this.f24235a)) {
            if (m21560f()) {
                this.f24235a = AbstractC6008al.m19539b(context.getApplicationContext(), "com.bbk.appstore");
            } else if (m21559e()) {
                this.f24235a = AbstractC6008al.m19539b(context.getApplicationContext(), "com.heytap.market");
            } else if (m21561g()) {
                this.f24235a = AbstractC6008al.m19539b(context.getApplicationContext(), "com.xiaomi.market");
            } else {
                this.f24235a = AbstractC6008al.m19537a(context.getApplicationContext(), PackageConstants.SERVICES_PACKAGE_APPMARKET);
            }
        }
        return this.f24235a;
    }

    /* JADX INFO: renamed from: c */
    private void m21555c(String str) {
        if (m21557d()) {
            m21553a(str, c.HARMONY);
        } else {
            m21553a(str, c.EMUI);
        }
    }
}
