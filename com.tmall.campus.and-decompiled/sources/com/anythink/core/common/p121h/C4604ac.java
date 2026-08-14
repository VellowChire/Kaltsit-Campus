package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.p202v.C5201o;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.ac */
/* JADX INFO: loaded from: classes2.dex */
public class C4604ac {

    /* JADX INFO: renamed from: a */
    static final String f12398a = "reqId";

    /* JADX INFO: renamed from: b */
    static final String f12399b = "hasShow";

    /* JADX INFO: renamed from: c */
    static final String f12400c = "hasClick";

    /* JADX INFO: renamed from: d */
    static final String f12401d = "price";

    /* JADX INFO: renamed from: e */
    static final String f12402e = "networkFirmId";

    /* JADX INFO: renamed from: f */
    static final String f12403f = "isHB";

    /* JADX INFO: renamed from: g */
    static final String f12404g = "adsListType";

    /* JADX INFO: renamed from: h */
    static final String f12405h = "tpBidId";

    /* JADX INFO: renamed from: i */
    static final String f12406i = "deal_type";

    /* JADX INFO: renamed from: j */
    static final String f12407j = "deal_id";

    /* JADX INFO: renamed from: k */
    static final String f12408k = "deal_pri";

    /* JADX INFO: renamed from: l */
    private static String f12409l = "ac";

    /* JADX INFO: renamed from: m */
    private boolean f12410m;

    /* JADX INFO: renamed from: n */
    private final String f12411n;

    /* JADX INFO: renamed from: o */
    private boolean f12412o;

    /* JADX INFO: renamed from: p */
    private boolean f12413p;

    /* JADX INFO: renamed from: q */
    private C4652bx f12414q;

    /* JADX INFO: renamed from: r */
    private C4652bx f12415r;

    /* JADX INFO: renamed from: s */
    private int f12416s;

    /* JADX INFO: renamed from: t */
    private double f12417t;

    /* JADX INFO: renamed from: u */
    private boolean f12418u;

    /* JADX INFO: renamed from: v */
    private int f12419v;

    /* JADX INFO: renamed from: w */
    private String f12420w;

    /* JADX INFO: renamed from: x */
    private String f12421x;

    /* JADX INFO: renamed from: y */
    private String f12422y;

    /* JADX INFO: renamed from: z */
    private int f12423z;

    /* JADX INFO: renamed from: a */
    private static int m8826a(int i) {
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            if (i == 4 || i == 5) {
                return 4;
            }
            if (i == 7) {
                return 3;
            }
            if (i != 8 && i != 11) {
                return 1;
            }
        }
        return 2;
    }

    public C4604ac(String str) {
        this.f12411n = str;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8830a(C4652bx c4652bx) {
        this.f12414q = c4652bx;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8832b(C4652bx c4652bx) {
        this.f12415r = c4652bx;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4652bx m8829a() {
        return this.f12414q;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C4652bx m8831b() {
        return this.f12415r;
    }

    /* JADX INFO: renamed from: c */
    public final String m8833c() {
        return this.f12411n;
    }

    /* JADX INFO: renamed from: d */
    public final void m8834d() {
        this.f12412o = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m8835e() {
        this.f12413p = true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8836f() {
        return this.f12412o;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m8837g() {
        return this.f12413p;
    }

    public String toString() {
        String str;
        if (this.f12410m) {
            str = ", priceInDisk=" + this.f12417t + ", networkFirmIdInDisk=" + this.f12416s + ", winnerIsHBInDisk=" + this.f12418u + ", adsListTypeInDisk=" + this.f12419v + ", tpBidIdInDisk=" + this.f12420w + ", pmpTypeStringInDisk=" + this.f12421x + ", pmpOrderIdInDisk=" + this.f12422y + ", pmpPriorityInDisk=" + this.f12423z;
        } else {
            str = null;
        }
        StringBuilder sb = new StringBuilder("BiddingRecorder{fromLocalDisk=");
        sb.append(this.f12410m);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", requestId=");
        sb.append(this.f12411n);
        sb.append(", hasShow=");
        sb.append(this.f12412o);
        sb.append(", hasClick=");
        sb.append(this.f12413p);
        sb.append(", loadedMaxPriceUgInMemory=");
        sb.append(this.f12414q);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public final String m8838h() {
        double dM14603a;
        String str;
        int i;
        int i2;
        int iM8826a;
        String str2;
        String str3;
        String strM8880u;
        String strM8879t;
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z = this.f12412o;
            int iM8881v = 0;
            boolean z2 = this.f12413p;
            if (this.f12410m) {
                dM14603a = this.f12417t;
                i2 = this.f12416s;
                iM8826a = m8826a(this.f12419v);
                str2 = this.f12420w;
                str3 = this.f12421x;
                strM8880u = this.f12422y;
                i = this.f12423z;
            } else {
                dM14603a = C5201o.m14603a(this.f12414q);
                int iM9795n = this.f12414q.m9795n();
                C4605ad c4605adM9612Y = this.f12414q.m9612Y();
                int iM8826a2 = m8826a(this.f12414q.m9783k());
                if (c4605adM9612Y == null || TextUtils.isEmpty(c4605adM9612Y.f12457g)) {
                    str = "";
                } else {
                    str = c4605adM9612Y.f12457g;
                }
                if (c4605adM9612Y == null) {
                    i = 0;
                    i2 = iM9795n;
                    iM8826a = iM8826a2;
                    str2 = str;
                    str3 = "";
                    strM8880u = str3;
                } else {
                    if (TextUtils.isEmpty(c4605adM9612Y.m8879t())) {
                        strM8879t = "";
                    } else {
                        strM8879t = c4605adM9612Y.m8879t();
                        iM8881v = c4605adM9612Y.m8881v();
                    }
                    if (TextUtils.isEmpty(c4605adM9612Y.m8880u())) {
                        str2 = str;
                        strM8880u = "";
                        String str4 = strM8879t;
                        i = iM8881v;
                        i2 = iM9795n;
                        iM8826a = iM8826a2;
                        str3 = str4;
                    } else {
                        String str5 = strM8879t;
                        i = iM8881v;
                        i2 = iM9795n;
                        iM8826a = iM8826a2;
                        str3 = str5;
                        String str6 = str;
                        strM8880u = c4605adM9612Y.m8880u();
                        str2 = str6;
                    }
                }
            }
            jSONObject.put("price", dM14603a);
            jSONObject.put(f12402e, i2);
            jSONObject.put("demandType", iM8826a);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("tp_bid_id", str2);
            }
            jSONObject.put("imp", z ? 1 : 0);
            jSONObject.put("click", z2 ? 1 : 0);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put(f12406i, str3);
                jSONObject.put(f12408k, i);
            }
            if (!TextUtils.isEmpty(strM8880u)) {
                jSONObject.put(f12407j, strM8880u);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4604ac m8827a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C4604ac c4604ac = new C4604ac(jSONObject.getString(f12398a));
            c4604ac.f12410m = true;
            c4604ac.f12412o = jSONObject.optBoolean(f12399b);
            c4604ac.f12413p = jSONObject.optBoolean(f12400c);
            c4604ac.f12417t = jSONObject.optDouble("price", -1.0d);
            c4604ac.f12416s = jSONObject.optInt(f12402e);
            c4604ac.f12418u = jSONObject.optBoolean(f12403f);
            c4604ac.f12419v = jSONObject.optInt(f12404g);
            c4604ac.f12420w = jSONObject.optString(f12405h);
            c4604ac.f12421x = jSONObject.optString(f12406i, "");
            c4604ac.f12422y = jSONObject.optString(f12407j, "");
            c4604ac.f12423z = jSONObject.optInt(f12408k, 0);
            return c4604ac;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized JSONObject m8839i() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put(f12398a, this.f12411n);
            jSONObject.put(f12399b, this.f12412o);
            jSONObject.put(f12400c, this.f12413p);
            C4652bx c4652bx = this.f12414q;
            if (c4652bx != null) {
                jSONObject.put("price", C5201o.m14603a(c4652bx));
                jSONObject.put(f12402e, this.f12414q.m9795n());
                jSONObject.put(f12403f, this.f12414q.m9827w());
                jSONObject.put(f12404g, this.f12414q.m9783k());
                C4605ad c4605adM9612Y = this.f12414q.m9612Y();
                if (c4605adM9612Y != null && !TextUtils.isEmpty(c4605adM9612Y.f12457g)) {
                    jSONObject.put(f12405h, c4605adM9612Y.f12457g);
                }
                if (c4605adM9612Y != null) {
                    if (!TextUtils.isEmpty(c4605adM9612Y.m8879t())) {
                        jSONObject.put(f12406i, c4605adM9612Y.m8879t());
                        jSONObject.put(f12408k, c4605adM9612Y.m8881v());
                    }
                    if (!TextUtils.isEmpty(c4605adM9612Y.m8880u())) {
                        jSONObject.put(f12407j, c4605adM9612Y.m8880u());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: m */
    private boolean m8828m() {
        return this.f12410m;
    }

    /* JADX INFO: renamed from: j */
    public final double m8840j() {
        if (this.f12410m) {
            return this.f12417t;
        }
        C4652bx c4652bx = this.f12414q;
        if (c4652bx != null) {
            return C5201o.m14603a(c4652bx);
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: k */
    public final int m8841k() {
        if (this.f12410m) {
            return this.f12416s;
        }
        C4652bx c4652bx = this.f12414q;
        if (c4652bx != null) {
            return c4652bx.m9795n();
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m8842l() {
        if (this.f12410m) {
            return this.f12418u;
        }
        C4652bx c4652bx = this.f12414q;
        if (c4652bx != null) {
            return c4652bx.m9827w();
        }
        return false;
    }
}
