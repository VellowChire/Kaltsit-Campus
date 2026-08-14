package com.anythink.core.common.p121h;

import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.cf */
/* JADX INFO: loaded from: classes2.dex */
public final class C4661cf {

    /* JADX INFO: renamed from: a */
    int f13198a;

    /* JADX INFO: renamed from: b */
    private C4672n f13199b;

    /* JADX INFO: renamed from: c */
    private C4652bx f13200c;

    /* JADX INFO: renamed from: d */
    private String f13201d;

    /* JADX INFO: renamed from: e */
    private String f13202e;

    /* JADX INFO: renamed from: f */
    private String f13203f;

    /* JADX INFO: renamed from: g */
    private String f13204g;

    /* JADX INFO: renamed from: h */
    private String f13205h;

    /* JADX INFO: renamed from: i */
    private double f13206i;

    /* JADX INFO: renamed from: j */
    private double f13207j;

    /* JADX INFO: renamed from: k */
    private double f13208k;

    /* JADX INFO: renamed from: l */
    private double f13209l;

    /* JADX INFO: renamed from: m */
    private int f13210m;

    /* JADX INFO: renamed from: n */
    private Double f13211n = null;

    /* JADX INFO: renamed from: o */
    private String f13212o = null;

    /* JADX INFO: renamed from: p */
    private Double f13213p;

    /* JADX INFO: renamed from: q */
    private Double f13214q;

    /* JADX INFO: renamed from: r */
    private int f13215r;

    /* JADX INFO: renamed from: s */
    private boolean f13216s;

    /* JADX INFO: renamed from: t */
    private double f13217t;

    /* JADX INFO: renamed from: a */
    public final void m9938a(Double d, String str) {
        this.f13211n = d;
        this.f13212o = str;
    }

    /* JADX INFO: renamed from: a */
    public final Double m9932a() {
        return this.f13211n;
    }

    /* JADX INFO: renamed from: b */
    public final String m9942b() {
        return this.f13212o;
    }

    /* JADX INFO: renamed from: a */
    public final void m9936a(C4672n c4672n) {
        this.f13199b = c4672n;
    }

    /* JADX INFO: renamed from: c */
    public final Double m9946c() {
        return this.f13213p;
    }

    /* JADX INFO: renamed from: a */
    public final void m9937a(Double d) {
        this.f13213p = d;
    }

    /* JADX INFO: renamed from: a */
    public final void m9935a(C4652bx c4652bx) {
        this.f13205h = "0";
        if (c4652bx == null) {
            return;
        }
        this.f13200c = c4652bx;
        int iM9830y = c4652bx.m9830y();
        if (iM9830y == 2) {
            this.f13205h = "2";
        } else if (iM9830y == 6) {
            this.f13205h = "3";
        } else {
            this.f13205h = "1";
        }
        this.f13210m = c4652bx.m9649aO();
    }

    /* JADX INFO: renamed from: a */
    public final void m9940a(Map<String, Object> map) {
        this.f13201d = m9928a(map, "offer_id");
        this.f13202e = m9928a(map, "dsp_id");
        if (map != null) {
            Object obj = map.get("ws_imp_switch");
            if (obj instanceof Integer) {
                Integer num = (Integer) obj;
                if (num.intValue() != 0) {
                    this.f13198a = num.intValue();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m9928a(Map<String, Object> map, String str) {
        if (map != null) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return obj.toString();
            }
            if (obj != null) {
                return obj.toString();
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public final int m9948d() {
        return this.f13198a;
    }

    /* JADX INFO: renamed from: e */
    public final String m9950e() {
        return this.f13201d;
    }

    /* JADX INFO: renamed from: f */
    public final String m9951f() {
        return this.f13202e;
    }

    /* JADX INFO: renamed from: g */
    public final String m9952g() {
        return this.f13203f;
    }

    /* JADX INFO: renamed from: h */
    public final String m9953h() {
        return this.f13204g;
    }

    /* JADX INFO: renamed from: i */
    public final String m9954i() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m10312o();
        }
        return "";
    }

    /* JADX INFO: renamed from: j */
    public final String m9955j() {
        return this.f13205h;
    }

    /* JADX INFO: renamed from: D */
    private String m9923D() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m9533aP();
        }
        return "";
    }

    /* JADX INFO: renamed from: E */
    private String m9924E() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return String.valueOf(c4672n.m10175Z());
        }
        return "";
    }

    /* JADX INFO: renamed from: F */
    private String m9925F() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return String.valueOf(c4672n.m9530aM());
        }
        return "";
    }

    /* JADX INFO: renamed from: G */
    private String m9926G() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m9532aO();
        }
        return "";
    }

    /* JADX INFO: renamed from: k */
    public final int m9956k() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m10173Y();
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final String m9957l() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m10150M();
        }
        return "";
    }

    /* JADX INFO: renamed from: H */
    private String m9927H() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m9531aN();
        }
        return "";
    }

    /* JADX INFO: renamed from: m */
    public final String m9958m() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m9534aQ();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final JSONObject m9959n() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m9521aD();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m9933a(double d) {
        this.f13206i = d;
    }

    /* JADX INFO: renamed from: b */
    public final void m9943b(double d) {
        this.f13207j = d;
    }

    /* JADX INFO: renamed from: o */
    public final double m9960o() {
        return this.f13206i;
    }

    /* JADX INFO: renamed from: p */
    public final double m9961p() {
        return this.f13207j;
    }

    /* JADX INFO: renamed from: q */
    public final double m9962q() {
        return this.f13217t;
    }

    /* JADX INFO: renamed from: c */
    public final void m9947c(double d) {
        this.f13217t = d;
    }

    /* JADX INFO: renamed from: a */
    public final void m9939a(String str) {
        this.f13203f = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m9945b(String str) {
        this.f13204g = str;
    }

    /* JADX INFO: renamed from: r */
    public final double m9963r() {
        return this.f13208k;
    }

    /* JADX INFO: renamed from: s */
    public final void m9964s() {
        this.f13208k = 0.0d;
    }

    /* JADX INFO: renamed from: t */
    public final double m9965t() {
        return this.f13209l;
    }

    /* JADX INFO: renamed from: d */
    public final void m9949d(double d) {
        this.f13209l = d;
    }

    /* JADX INFO: renamed from: u */
    public final int m9966u() {
        return this.f13210m;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m9967v() {
        return this.f13210m == 1;
    }

    /* JADX INFO: renamed from: w */
    public final Double m9968w() {
        return this.f13214q;
    }

    /* JADX INFO: renamed from: b */
    public final void m9944b(Double d) {
        this.f13214q = d;
    }

    /* JADX INFO: renamed from: x */
    public final int m9969x() {
        return this.f13215r;
    }

    /* JADX INFO: renamed from: a */
    public final void m9934a(int i) {
        this.f13215r = i;
    }

    /* JADX INFO: renamed from: y */
    public final C4672n m9970y() {
        return this.f13199b;
    }

    /* JADX INFO: renamed from: z */
    public final C4652bx m9971z() {
        return this.f13200c;
    }

    /* JADX INFO: renamed from: A */
    public final int m9929A() {
        C4672n c4672n = this.f13199b;
        if (c4672n != null) {
            return c4672n.m10292k();
        }
        return 0;
    }

    /* JADX INFO: renamed from: B */
    public final String m9930B() {
        return this.f13216s ? "1" : "0";
    }

    /* JADX INFO: renamed from: a */
    public final void m9941a(boolean z) {
        this.f13216s = z;
    }

    /* JADX INFO: renamed from: C */
    public final MgComparedResult m9931C() {
        C4672n c4672n = this.f13199b;
        MgPreLoadAdRequest preLoadInfo = (c4672n == null || c4672n.m10177a() == null) ? null : c4672n.m10177a().getPreLoadInfo();
        if (preLoadInfo != null) {
            return preLoadInfo.getMgComparedResult();
        }
        return null;
    }
}
