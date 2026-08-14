package com.byazt.p575oy;

import android.text.TextUtils;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.byazt.p309cr.C7414a;
import com.byazt.p399gv.C8071mj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oy.td */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 84})
public final class C9414td {

    /* JADX INFO: renamed from: a */
    public static final int f41928a = 7611;

    /* JADX INFO: renamed from: vf */
    public static final Boolean f41935vf = Boolean.TRUE;

    /* JADX INFO: renamed from: t */
    public static boolean f41934t = false;

    /* JADX INFO: renamed from: dt */
    public static int f41929dt = 7611;

    /* JADX INFO: renamed from: i */
    public static String f41932i = "7.6.1.1";

    /* JADX INFO: renamed from: w */
    public static int f41936w = 1000;

    /* JADX INFO: renamed from: mj */
    public static boolean f41933mj = true;

    /* JADX INFO: renamed from: y */
    public static String f41937y = "main";

    /* JADX INFO: renamed from: g */
    public static boolean f41931g = false;

    /* JADX INFO: renamed from: fo */
    public static String f41930fo = "6.6.0.0";

    /* JADX INFO: renamed from: a */
    public static boolean m44754a() {
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m44755dt() {
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44760vf() {
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m44758t() {
        return C8071mj.m36176a();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m44756i() {
        return C7414a.m31205vf().isTTVideoOk();
    }

    /* JADX INFO: renamed from: w */
    public static String m44761w() {
        StringBuilder sb = new StringBuilder();
        sb.append(f41937y);
        sb.append(m44760vf() ? "_plugin" : "");
        sb.append(f41931g ? "_open" : "_close");
        return sb.toString();
    }

    /* JADX INFO: renamed from: mj */
    public static String m44757mj() {
        return m44759vf("com.byted.pangle", 7611);
    }

    /* JADX INFO: renamed from: vf */
    public static String m44759vf(String str, int i) {
        return "";
    }

    /* JADX INFO: renamed from: y */
    public static boolean m44762y() {
        return TextUtils.equals(BuildConfig.FLAVOR, f41937y);
    }
}
