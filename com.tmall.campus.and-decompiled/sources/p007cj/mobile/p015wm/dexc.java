package p007cj.mobile.p015wm;

import p007cj.mobile.p015wm.appsdkdex.crypt.WMStringFogImpl;

/* JADX INFO: compiled from: StringFog.java */
/* JADX INFO: loaded from: classes.dex */
public final class dexc {
    public static final WMStringFogImpl dexa = new WMStringFogImpl();

    public static String dexa(String str) {
        return dexa.decrypt(str, "WM");
    }

    public static String dexb(String str) {
        return dexa.encrypt(str, "WM");
    }

    public static boolean dexc(String str) {
        return dexa.overflow(str, "WM");
    }
}
