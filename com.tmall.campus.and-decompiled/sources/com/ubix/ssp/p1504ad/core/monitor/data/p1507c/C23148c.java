package com.ubix.ssp.p1504ad.core.monitor.data.p1507c;

import android.net.Uri;
import com.ubixnow.ooooo.ooOOO0Oo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.c.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23148c {

    /* JADX INFO: renamed from: a */
    private static C23148c f71717a;

    /* JADX INFO: renamed from: b */
    private final Uri f71718b;

    /* JADX INFO: renamed from: c */
    private final Uri f71719c;

    /* JADX INFO: renamed from: d */
    private final Uri f71720d;

    /* JADX INFO: renamed from: e */
    private final Uri f71721e;

    /* JADX INFO: renamed from: f */
    private final Uri f71722f;

    /* JADX INFO: renamed from: g */
    private final Uri f71723g;

    /* JADX INFO: renamed from: h */
    private final Uri f71724h;

    /* JADX INFO: renamed from: i */
    private final Uri f71725i;

    /* JADX INFO: renamed from: j */
    private final Uri f71726j;

    /* JADX INFO: renamed from: k */
    private final Uri f71727k;

    /* JADX INFO: renamed from: l */
    private final Uri f71728l;

    /* JADX INFO: renamed from: m */
    private final Uri f71729m;

    /* JADX INFO: renamed from: n */
    private final Uri f71730n;

    /* JADX INFO: renamed from: o */
    private final Uri f71731o;

    private C23148c(String str) {
        this.f71718b = Uri.parse("content://" + str + ".UbixDataContentProvider/events");
        this.f71719c = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooO0oo);
        this.f71720d = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooO);
        this.f71723g = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOO0O);
        this.f71721e = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOO0);
        this.f71724h = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOO);
        this.f71725i = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOoo);
        this.f71726j = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooO0O0);
        this.f71727k = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOO0o);
        this.f71728l = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOO0);
        this.f71722f = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOOO);
        this.f71729m = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOOo);
        this.f71730n = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOo0);
        this.f71731o = Uri.parse("content://" + str + ".UbixDataContentProvider/" + ooOOO0Oo.OooOOo);
    }

    /* JADX INFO: renamed from: a */
    public static C23148c m78897a(String str) {
        if (f71717a == null) {
            f71717a = new C23148c(str);
        }
        return f71717a;
    }

    /* JADX INFO: renamed from: a */
    public Uri m78898a() {
        return this.f71718b;
    }
}
