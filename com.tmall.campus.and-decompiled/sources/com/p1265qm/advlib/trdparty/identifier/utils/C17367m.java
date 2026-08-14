package com.p1265qm.advlib.trdparty.identifier.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.m */
/* JADX INFO: loaded from: classes6.dex */
public class C17367m {

    /* JADX INFO: renamed from: a */
    private static final String[] f64549a = {"000000000000000", "e21833235b6eef10", "012345678912345"};

    /* JADX INFO: renamed from: b */
    private static final String[] f64550b = {"310260000000000"};

    /* JADX INFO: renamed from: c */
    private static volatile C17367m f64551c;

    /* JADX INFO: renamed from: d */
    private String f64552d;

    /* JADX INFO: renamed from: h */
    private String f64556h;

    /* JADX INFO: renamed from: e */
    private String f64553e = "";

    /* JADX INFO: renamed from: f */
    private String f64554f = "";

    /* JADX INFO: renamed from: g */
    private int f64555g = 0;

    /* JADX INFO: renamed from: i */
    private String f64557i = "";

    /* JADX INFO: renamed from: j */
    private String f64558j = "";

    /* JADX INFO: renamed from: k */
    private String f64559k = "";

    /* JADX INFO: renamed from: l */
    private String f64560l = "";

    /* JADX INFO: renamed from: m */
    private String f64561m = "";

    /* JADX INFO: renamed from: n */
    private String f64562n = "";

    /* JADX INFO: renamed from: o */
    private String f64563o = "";

    @SuppressLint({"HardwareIds"})
    private C17367m(Context context) {
        this.f64552d = null;
        this.f64556h = null;
        if (C17346c.m75778l() != null) {
            this.f64552d = C17346c.m75778l().getImei();
        }
        if (this.f64556h != null || C17346c.m75778l() == null) {
            return;
        }
        this.f64556h = C17346c.m75778l().getImsi();
    }

    /* JADX INFO: renamed from: a */
    public static C17367m m76019a(Context context) {
        if (f64551c == null) {
            synchronized (C17367m.class) {
                try {
                    if (f64551c == null) {
                        f64551c = new C17367m(context);
                    }
                } finally {
                }
            }
        }
        return f64551c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m76022b() {
        for (String str : f64550b) {
            if (str.equalsIgnoreCase(this.f64556h)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m76023c() {
        return "android".equalsIgnoreCase(this.f64559k);
    }

    /* JADX INFO: renamed from: d */
    public String m76024d() {
        return this.f64560l;
    }

    /* JADX INFO: renamed from: e */
    public String m76025e() {
        return m76020a(this.f64558j);
    }

    /* JADX INFO: renamed from: f */
    public String m76026f() {
        return m76020a(this.f64552d);
    }

    /* JADX INFO: renamed from: g */
    public String m76027g() {
        return m76020a(this.f64553e);
    }

    /* JADX INFO: renamed from: h */
    public String m76028h() {
        return this.f64556h;
    }

    /* JADX INFO: renamed from: i */
    public String m76029i() {
        return m76020a(this.f64554f);
    }

    /* JADX INFO: renamed from: j */
    public String m76030j() {
        String str = this.f64557i;
        return str == null ? "0" : str;
    }

    /* JADX INFO: renamed from: k */
    public int m76031k() {
        return this.f64555g;
    }

    public String toString() {
        return "TelephonyInfos{imei='" + this.f64552d + DinamicTokenizer.TokenSQ + ", imei2='" + this.f64553e + DinamicTokenizer.TokenSQ + ", meid='" + this.f64554f + DinamicTokenizer.TokenSQ + ", sims=" + this.f64555g + ", imsi='" + this.f64556h + DinamicTokenizer.TokenSQ + ", mpc='" + this.f64557i + DinamicTokenizer.TokenSQ + ", iccid='" + this.f64558j + DinamicTokenizer.TokenSQ + ", operatorName='" + this.f64559k + DinamicTokenizer.TokenSQ + ", cellLocation='" + this.f64560l + DinamicTokenizer.TokenSQ + ", operator='" + this.f64561m + DinamicTokenizer.TokenSQ + ", mcc='" + this.f64562n + DinamicTokenizer.TokenSQ + ", mnc='" + this.f64563o + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    private static String m76020a(String str) {
        if (TextUtils.isEmpty(str) || str.contains("unknown") || str.contains("null") || str.contains("nil")) {
            return "";
        }
        int i = 0;
        for (int i2 = 0; i2 <= str.length() - 1; i2++) {
            if ('0' == str.charAt(i2) && (i = i + 1) > str.length() / 2) {
                return "";
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m76021a() {
        for (String str : f64549a) {
            if (str.equalsIgnoreCase(this.f64552d)) {
                return true;
            }
        }
        return false;
    }
}
