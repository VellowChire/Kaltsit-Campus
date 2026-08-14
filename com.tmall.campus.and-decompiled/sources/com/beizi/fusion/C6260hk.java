package com.beizi.fusion;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.beizi.fusion.hk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6260hk {

    /* JADX INFO: renamed from: a */
    private d f24440a;

    /* JADX INFO: renamed from: com.beizi.fusion.hk$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6260hk f24441a = new C6260hk();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hk$c */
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
        private final String f24455a;

        /* JADX INFO: renamed from: b */
        private final String f24456b;

        c(String str, String str2) {
            this.f24455a = str;
            this.f24456b = str2;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hk$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final String f24457a;

        /* JADX INFO: renamed from: b */
        private final String f24458b;

        /* JADX INFO: renamed from: c */
        private final String f24459c;

        private d(String str, String str2, String str3) {
            this.f24457a = str;
            this.f24458b = str2;
            this.f24459c = str3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6260hk m21847a() {
        return b.f24441a;
    }

    /* JADX INFO: renamed from: b */
    private void m21850b(String str) {
        if (m21853d()) {
            m21849a(str, c.HARMONY);
            return;
        }
        c cVar = c.MAGICUI;
        if (TextUtils.isEmpty(m21848a(cVar.f24456b))) {
            m21849a(str, c.EMUI);
        } else {
            m21849a(str, cVar);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m21852d(String str) {
        try {
            if (Integer.valueOf(AbstractC6614to.m24673a("ro.miui.ui.version.code", "0")).intValue() >= 816) {
                m21849a(str, c.HYPER);
                return;
            }
        } catch (NumberFormatException unused) {
        }
        m21849a(str, c.MIUI);
    }

    /* JADX INFO: renamed from: e */
    private String m21854e(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll(TextNode.PADDING_TEXT, "").toUpperCase() : "";
    }

    /* JADX INFO: renamed from: c */
    public void m21856c() {
        c cVarValueOf;
        if (this.f24440a != null) {
            return;
        }
        String strM21854e = m21854e(Build.BRAND);
        if (TextUtils.isEmpty(strM21854e)) {
            return;
        }
        try {
            cVarValueOf = c.valueOf(strM21854e);
        } catch (Throwable unused) {
            cVarValueOf = null;
        }
        if (cVarValueOf != null) {
            m21849a(strM21854e, cVarValueOf);
            return;
        }
        strM21854e.getClass();
        switch (strM21854e) {
            case "XIAOMI":
                m21852d(strM21854e);
                break;
            case "HONOR":
                m21850b(strM21854e);
                break;
            case "HUAWEI":
                m21851c(strM21854e);
                break;
        }
    }

    private C6260hk() {
        if (b.f24441a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21849a(String str, c cVar) {
        if (TextUtils.isEmpty(cVar.f24455a)) {
            return;
        }
        this.f24440a = new d(str, cVar.f24455a.contains(".") ? m21848a(cVar.f24455a) : cVar.f24455a, m21848a(cVar.f24456b));
    }

    /* JADX INFO: renamed from: b */
    public String m21855b() {
        d dVar = this.f24440a;
        if (dVar != null) {
            return dVar.f24459c;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private String m21848a(String str) {
        return AbstractC6614to.m24673a(str, "");
    }

    /* JADX INFO: renamed from: d */
    private boolean m21853d() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m21851c(String str) {
        if (m21853d()) {
            m21849a(str, c.HARMONY);
        } else {
            m21849a(str, c.EMUI);
        }
    }
}
