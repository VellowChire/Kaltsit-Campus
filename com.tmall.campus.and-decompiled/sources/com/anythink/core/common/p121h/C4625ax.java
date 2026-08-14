package com.anythink.core.common.p121h;

import com.anythink.core.api.ATAdMixBidInfo;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.ax */
/* JADX INFO: loaded from: classes2.dex */
public final class C4625ax {

    /* JADX INFO: renamed from: a */
    double f12630a;

    /* JADX INFO: renamed from: b */
    C4652bx f12631b;

    /* JADX INFO: renamed from: c */
    ATAdMixBidInfo.BidEntity f12632c;

    /* JADX INFO: renamed from: d */
    private int f12633d;

    /* JADX INFO: renamed from: e */
    private C4672n f12634e;

    /* JADX INFO: renamed from: f */
    private boolean f12635f;

    /* JADX INFO: renamed from: g */
    private String f12636g;

    /* JADX INFO: renamed from: h */
    private int f12637h;

    /* JADX INFO: renamed from: i */
    private double f12638i;

    /* JADX INFO: renamed from: j */
    private String f12639j;

    /* JADX INFO: renamed from: k */
    private String f12640k;

    /* JADX INFO: renamed from: l */
    private Double f12641l;

    /* JADX INFO: renamed from: m */
    private int f12642m;

    /* JADX INFO: renamed from: n */
    private double f12643n;

    /* JADX INFO: renamed from: o */
    private String f12644o;

    /* JADX INFO: renamed from: p */
    private boolean f12645p;

    /* JADX INFO: renamed from: q */
    private String f12646q;

    /* JADX INFO: renamed from: r */
    private int f12647r;

    /* JADX INFO: renamed from: s */
    private int f12648s;

    /* JADX INFO: renamed from: t */
    private int f12649t;

    /* JADX INFO: renamed from: u */
    private double f12650u;

    /* JADX INFO: renamed from: v */
    private double f12651v;

    /* JADX INFO: renamed from: w */
    private boolean f12652w;

    /* JADX INFO: renamed from: x */
    private double f12653x;

    /* JADX INFO: renamed from: y */
    private String f12654y;

    public C4625ax(int i, C4652bx c4652bx, C4672n c4672n) {
        this.f12641l = null;
        this.f12647r = 1;
        this.f12633d = i;
        this.f12631b = c4652bx;
        this.f12635f = c4652bx.m9688as();
        this.f12652w = c4652bx.m9689at();
        if (c4672n != null) {
            C4672n c4672nM10210ag = c4672n.m10210ag();
            this.f12634e = c4672nM10210ag;
            C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
        }
        this.f12636g = "0";
        int iM9830y = c4652bx.m9830y();
        if (iM9830y == 2) {
            this.f12636g = "2";
        } else if (iM9830y == 6) {
            this.f12636g = "3";
        } else {
            this.f12636g = "1";
        }
        this.f12637h = c4652bx.m9650aP();
        if (c4652bx.m9795n() == 8) {
            try {
                this.f12646q = c4652bx.m9814s().get("unit_id").toString();
            } catch (Throwable unused) {
            }
        }
        this.f12647r = c4652bx.m9702bA();
    }

    public C4625ax(int i, C4652bx c4652bx, C4672n c4672n, double d) {
        this(i, c4652bx, c4672n);
        this.f12630a = d;
    }

    /* JADX INFO: renamed from: a */
    public final ATAdMixBidInfo.BidEntity m9128a() {
        return this.f12632c;
    }

    /* JADX INFO: renamed from: a */
    public final void m9132a(ATAdMixBidInfo.BidEntity bidEntity) {
        this.f12632c = bidEntity;
    }

    /* JADX INFO: renamed from: b */
    public final int m9136b() {
        return this.f12648s;
    }

    /* JADX INFO: renamed from: a */
    public final void m9131a(int i) {
        this.f12648s = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9130a(double d, String str, String str2) {
        this.f12638i = d;
        this.f12639j = str;
        this.f12640k = str2;
    }

    /* JADX INFO: renamed from: c */
    public final double m9140c() {
        return this.f12638i;
    }

    /* JADX INFO: renamed from: d */
    public final String m9143d() {
        return this.f12639j;
    }

    /* JADX INFO: renamed from: e */
    public final String m9145e() {
        return this.f12640k;
    }

    /* JADX INFO: renamed from: a */
    private void m9115a(C4652bx c4652bx) {
        this.f12636g = "0";
        if (c4652bx == null) {
            return;
        }
        int iM9830y = c4652bx.m9830y();
        if (iM9830y == 2) {
            this.f12636g = "2";
        } else if (iM9830y == 6) {
            this.f12636g = "3";
        } else {
            this.f12636g = "1";
        }
        this.f12637h = c4652bx.m9650aP();
        if (c4652bx.m9795n() == 8) {
            try {
                this.f12646q = c4652bx.m9814s().get("unit_id").toString();
            } catch (Throwable unused) {
            }
        }
        this.f12647r = c4652bx.m9702bA();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9146f() {
        return this.f12635f;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9147g() {
        return this.f12652w;
    }

    /* JADX INFO: renamed from: h */
    public final double m9148h() {
        return this.f12630a;
    }

    /* JADX INFO: renamed from: i */
    public final int m9149i() {
        return this.f12633d;
    }

    /* JADX INFO: renamed from: j */
    public final String m9150j() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9533aP();
        }
        return "";
    }

    /* JADX INFO: renamed from: L */
    private String m9113L() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return String.valueOf(c4672n.m10175Z());
        }
        return "";
    }

    /* JADX INFO: renamed from: M */
    private String m9114M() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return String.valueOf(c4672n.m9530aM());
        }
        return "";
    }

    /* JADX INFO: renamed from: k */
    public final String m9151k() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9532aO();
        }
        return "";
    }

    /* JADX INFO: renamed from: l */
    public final int m9152l() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m10173Y();
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final String m9153m() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m10150M();
        }
        return "";
    }

    /* JADX INFO: renamed from: n */
    public final String m9154n() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9531aN();
        }
        return "";
    }

    /* JADX INFO: renamed from: o */
    public final String m9155o() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9534aQ();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final String m9156p() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9525aH();
        }
        return "";
    }

    /* JADX INFO: renamed from: q */
    public final String m9157q() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9526aI();
        }
        return "";
    }

    /* JADX INFO: renamed from: r */
    public final JSONObject m9158r() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m9521aD();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final int m9159s() {
        C4672n c4672n = this.f12634e;
        if (c4672n != null) {
            return c4672n.m10292k();
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public final String m9160t() {
        return this.f12636g;
    }

    /* JADX INFO: renamed from: u */
    public final int m9161u() {
        return this.f12637h;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m9162v() {
        return this.f12637h == 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m9133a(Double d) {
        this.f12641l = d;
    }

    /* JADX INFO: renamed from: w */
    public final Double m9163w() {
        return this.f12641l;
    }

    /* JADX INFO: renamed from: x */
    public final int m9164x() {
        return this.f12642m;
    }

    /* JADX INFO: renamed from: b */
    public final void m9138b(int i) {
        this.f12642m = i;
    }

    /* JADX INFO: renamed from: y */
    public final double m9165y() {
        return this.f12643n;
    }

    /* JADX INFO: renamed from: a */
    public final void m9129a(double d) {
        this.f12643n = d;
    }

    /* JADX INFO: renamed from: z */
    public final String m9166z() {
        return this.f12644o;
    }

    /* JADX INFO: renamed from: a */
    public final void m9134a(String str) {
        this.f12644o = str;
    }

    /* JADX INFO: renamed from: A */
    public final C4672n m9117A() {
        return this.f12634e;
    }

    /* JADX INFO: renamed from: B */
    public final C4652bx m9118B() {
        return this.f12631b;
    }

    /* JADX INFO: renamed from: a */
    public final void m9135a(boolean z) {
        this.f12645p = z;
    }

    /* JADX INFO: renamed from: C */
    public final String m9119C() {
        return this.f12645p ? "1" : "0";
    }

    /* JADX INFO: renamed from: D */
    public final String m9120D() {
        return this.f12646q;
    }

    /* JADX INFO: renamed from: E */
    public final int m9121E() {
        return this.f12647r;
    }

    /* JADX INFO: renamed from: d */
    private void m9116d(int i) {
        this.f12647r = i;
    }

    /* JADX INFO: renamed from: c */
    public final void m9142c(int i) {
        this.f12649t = i;
    }

    /* JADX INFO: renamed from: F */
    public final int m9122F() {
        return this.f12649t;
    }

    /* JADX INFO: renamed from: H */
    public final double m9124H() {
        return this.f12650u;
    }

    /* JADX INFO: renamed from: b */
    public final void m9137b(double d) {
        this.f12650u = d;
    }

    /* JADX INFO: renamed from: I */
    public final double m9125I() {
        return this.f12651v;
    }

    /* JADX INFO: renamed from: c */
    public final void m9141c(double d) {
        this.f12651v = d;
    }

    /* JADX INFO: renamed from: J */
    public final double m9126J() {
        return this.f12653x;
    }

    /* JADX INFO: renamed from: d */
    public final void m9144d(double d) {
        this.f12653x = d;
    }

    /* JADX INFO: renamed from: K */
    public final String m9127K() {
        return this.f12654y;
    }

    /* JADX INFO: renamed from: b */
    public final void m9139b(String str) {
        this.f12654y = str;
    }

    /* JADX INFO: renamed from: G */
    public final MgComparedResult m9123G() {
        C4672n c4672n = this.f12634e;
        MgPreLoadAdRequest preLoadInfo = (c4672n == null || c4672n.m10177a() == null) ? null : c4672n.m10177a().getPreLoadInfo();
        if (preLoadInfo != null) {
            return preLoadInfo.getMgComparedResult();
        }
        return null;
    }
}
