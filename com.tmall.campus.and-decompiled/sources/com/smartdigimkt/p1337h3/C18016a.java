package com.smartdigimkt.p1337h3;

import android.text.TextUtils;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1440y2.C19229g;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.h3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18016a implements Serializable {

    /* JADX INFO: renamed from: a */
    public String f66588a;

    /* JADX INFO: renamed from: b */
    public int f66589b;

    /* JADX INFO: renamed from: c */
    public int f66590c;

    /* JADX INFO: renamed from: d */
    public int f66591d;

    /* JADX INFO: renamed from: e */
    public String f66592e;

    /* JADX INFO: renamed from: f */
    public String f66593f;

    /* JADX INFO: renamed from: g */
    public String f66594g;

    /* JADX INFO: renamed from: h */
    public String f66595h;

    /* JADX INFO: renamed from: i */
    public String f66596i;

    /* JADX INFO: renamed from: j */
    public int f66597j;

    /* JADX INFO: renamed from: k */
    public String f66598k;

    /* JADX INFO: renamed from: l */
    public int f66599l;

    /* JADX INFO: renamed from: m */
    public String f66600m;

    /* JADX INFO: renamed from: n */
    public long f66601n;

    /* JADX INFO: renamed from: o */
    public String f66602o;

    /* JADX INFO: renamed from: p */
    public int f66603p;

    /* JADX INFO: renamed from: q */
    public int f66604q;

    /* JADX INFO: renamed from: r */
    public AbstractC18075d f66605r;

    /* JADX INFO: renamed from: s */
    public HashMap f66606s;

    /* JADX INFO: renamed from: t */
    public boolean f66607t;

    /* JADX INFO: renamed from: u */
    public boolean f66608u;

    /* JADX INFO: renamed from: v */
    public double f66609v;

    /* JADX INFO: renamed from: w */
    public int f66610w;

    public C18016a() {
        C19229g.m78213f().getClass();
        this.f66599l = -1;
    }

    /* JADX INFO: renamed from: a */
    public static C18016a m77024a(String str, C19185e c19185e, C19186f c19186f) {
        C18016a c18016a = new C18016a();
        c18016a.f66596i = c19186f.f70738h;
        c18016a.f66597j = c19186f.f70732b;
        c18016a.f66592e = c19186f.f70741k;
        c18016a.f66593f = str;
        c18016a.f66588a = c19185e.f70706e;
        c18016a.f66589b = c19185e.f70714m;
        c18016a.f66600m = c19186f.f70734d;
        C18147b c18147b = c19186f.f70731a;
        if (c18147b != null) {
            c18147b.f67449E = str;
            long jCurrentTimeMillis = System.currentTimeMillis() + c18147b.f67466q;
            c18147b.f67467r = jCurrentTimeMillis;
            if (TextUtils.isEmpty(c18016a.f66596i)) {
                c18016a.f66596i = c18147b.f67437e;
            }
            c18016a.f66595h = c18147b.f67460P;
            c18016a.f66594g = c18147b.f67442j;
            c18016a.f66598k = c18147b.f67468s;
            c18016a.f66602o = c18147b.f67469t;
            c18016a.f66601n = jCurrentTimeMillis;
        }
        c18016a.f66603p = c19185e.f70721t;
        c18016a.f66604q = c19185e.f70722u;
        c18016a.f66609v = c19186f.f70748r;
        c18016a.f66610w = c19186f.f70728A;
        return c18016a;
    }
}
