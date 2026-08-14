package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.basead.adx.api.IATAdxHandler;
import com.anythink.core.bridge.entity.C4496c;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.p109c.p112c.C4511c;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.ad */
/* JADX INFO: loaded from: classes2.dex */
public final class C4605ad extends C4684z implements Comparable<C4605ad> {

    /* JADX INFO: renamed from: A */
    public static final String f12424A = "PA";

    /* JADX INFO: renamed from: B */
    public static final int f12425B = 0;

    /* JADX INFO: renamed from: C */
    public static final int f12426C = 1;

    /* JADX INFO: renamed from: D */
    public static final int f12427D = 2;

    /* JADX INFO: renamed from: E */
    public static final int f12428E = 3;

    /* JADX INFO: renamed from: x */
    public static final String f12429x = "";

    /* JADX INFO: renamed from: y */
    public static final String f12430y = "PDB";

    /* JADX INFO: renamed from: z */
    public static final String f12431z = "PD";

    /* JADX INFO: renamed from: F */
    private final String f12432F;

    /* JADX INFO: renamed from: G */
    private boolean f12433G;

    /* JADX INFO: renamed from: H */
    private C4652bx f12434H;

    /* JADX INFO: renamed from: I */
    private String f12435I;

    /* JADX INFO: renamed from: J */
    private a f12436J;

    /* JADX INFO: renamed from: K */
    private IATAdxHandler f12437K;

    /* JADX INFO: renamed from: L */
    private double f12438L;

    /* JADX INFO: renamed from: M */
    private String f12439M;

    /* JADX INFO: renamed from: N */
    private int f12440N;

    /* JADX INFO: renamed from: O */
    private boolean f12441O;

    /* JADX INFO: renamed from: P */
    private String f12442P;

    /* JADX INFO: renamed from: Q */
    private int f12443Q;

    /* JADX INFO: renamed from: R */
    private String f12444R;

    /* JADX INFO: renamed from: S */
    private String f12445S;

    /* JADX INFO: renamed from: T */
    private int f12446T;

    /* JADX INFO: renamed from: U */
    private String f12447U;

    /* JADX INFO: renamed from: V */
    private int f12448V;

    /* JADX INFO: renamed from: W */
    private String f12449W;

    /* JADX INFO: renamed from: X */
    private boolean f12450X;

    /* JADX INFO: renamed from: a */
    public int f12451a;

    /* JADX INFO: renamed from: b */
    public String f12452b;

    /* JADX INFO: renamed from: c */
    public String f12453c;

    /* JADX INFO: renamed from: d */
    public int f12454d;

    /* JADX INFO: renamed from: e */
    public long f12455e;

    /* JADX INFO: renamed from: f */
    public long f12456f;

    /* JADX INFO: renamed from: g */
    public String f12457g;

    /* JADX INFO: renamed from: h */
    public String f12458h;

    /* JADX INFO: renamed from: i */
    public String f12459i;

    /* JADX INFO: renamed from: j */
    public String f12460j;

    /* JADX INFO: renamed from: k */
    public String f12461k;

    /* JADX INFO: renamed from: l */
    public double f12462l;

    /* JADX INFO: renamed from: m */
    public String f12463m;

    /* JADX INFO: renamed from: n */
    public int f12464n;

    /* JADX INFO: renamed from: o */
    public double f12465o;

    /* JADX INFO: renamed from: p */
    public double f12466p;

    /* JADX INFO: renamed from: q */
    public String f12467q;

    /* JADX INFO: renamed from: r */
    public double f12468r;

    /* JADX INFO: renamed from: s */
    public C4511c f12469s;

    /* JADX INFO: renamed from: t */
    public boolean f12470t;

    /* JADX INFO: renamed from: u */
    public List<C4604ac> f12471u;

    /* JADX INFO: renamed from: v */
    public C4661cf f12472v;

    /* JADX INFO: renamed from: w */
    public JSONObject f12473w;

    /* JADX INFO: renamed from: com.anythink.core.common.h.ad$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m8886a();

        /* JADX INFO: renamed from: b */
        void m8887b();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C4605ad c4605ad) {
        return C5197k.m14478a(this, c4605ad);
    }

    private C4605ad(boolean z, double d, String str, String str2, String str3, String str4, String str5) {
        super(z, d, str, str2, str3, str4, str5, ATAdConst.CURRENCY.USD);
        this.f12432F = C4605ad.class.getSimpleName() + SymbolExpUtil.SYMBOL_COLON;
        this.f12438L = 0.0d;
        this.f12443Q = -1;
        this.f12445S = "";
        this.f12446T = 0;
    }

    public C4605ad(boolean z, double d, double d2, String str, String str2, String str3, String str4, String str5) {
        super(z, d2, str, str2, str3, str4, str5, ATAdConst.CURRENCY.USD);
        this.f12432F = C4605ad.class.getSimpleName() + SymbolExpUtil.SYMBOL_COLON;
        this.f12438L = 0.0d;
        this.f12443Q = -1;
        this.f12445S = "";
        this.f12446T = 0;
        this.sortPrice = d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8858a() {
        return this.f12456f < System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public final String m8859b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C4591p.a.f12161c, this.token);
            jSONObject.put("cur", this.f12452b);
            jSONObject.put("origin_price", this.originPrice);
            jSONObject.put(C5255e.a.f18114h, this.price);
            jSONObject.put("nurl", this.winNoticeUrl);
            jSONObject.put("lurl", this.loseNoticeUrl);
            jSONObject.put("unit_id", this.f12453c);
            jSONObject.put("nw_firm_id", this.f12454d);
            jSONObject.put(UTConstant.Args.UT_PROPERTY_SUCCESS, this.isSuccess ? 1 : 0);
            jSONObject.put("err_code", this.f12451a);
            jSONObject.put("err_msg", this.errorMsg);
            jSONObject.put("expire", this.f12455e);
            jSONObject.put("out_data_time", this.f12456f);
            jSONObject.put("is_send_winurl", this.f12433G);
            jSONObject.put("tp_bid_id", this.f12457g);
            jSONObject.put("burl", this.displayNoticeUrl);
            jSONObject.put("ad_source_id", this.f12461k);
            jSONObject.put("cur_rate", this.f12462l);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C4813k.f14680ai, this.f12464n);
            jSONObject.put("ctrl", jSONObject2);
            if (!TextUtils.isEmpty(this.f12463m)) {
                jSONObject.put("bid_response", this.f12463m);
            }
            jSONObject.put("ecpm_api", this.f12465o);
            jSONObject.put("cny_ecpm_api", this.f12466p);
            jSONObject.put(C4813k.f14638T, this.f12467q);
            jSONObject.put("second_price", this.f12468r);
            jSONObject.put("req_url", this.f12458h);
            jSONObject.put("bd_type", this.useType);
            jSONObject.put(C4813k.f14687ap, this.sortPrice);
            jSONObject.put("cny_price", this.rmbPrice);
            jSONObject.put("request_id", this.f12435I);
            jSONObject.put("a_r", this.f12438L);
            Object obj = this.f12473w;
            if (obj != null) {
                jSONObject.put("adx_ctrl", obj);
            }
            if (!TextUtils.isEmpty(this.f12439M)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C4813k.f14665aT, this.f12439M);
                jSONObject3.put("id", this.f12440N);
                if (!TextUtils.isEmpty(this.f12442P)) {
                    jSONObject3.put("cny_e_c", this.f12442P);
                }
                jSONObject.put(C5273l.a.f18660aB, jSONObject3);
            }
            jSONObject.put("adx_mtg_mix_type", this.f12443Q);
            jSONObject.put("deal_type", this.f12445S);
            jSONObject.put("deal_id", this.f12447U);
            jSONObject.put("deal_pri", this.f12448V);
            jSONObject.put("origin_request_id", getOriginRequestId());
            jSONObject.put("x_c", this.f12449W);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static C4605ad m8847a(String str) {
        try {
            return m8848a(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4605ad m8848a(JSONObject jSONObject) {
        try {
            C4605ad c4605ad = new C4605ad(jSONObject.optInt(UTConstant.Args.UT_PROPERTY_SUCCESS) == 1, jSONObject.has(C5255e.a.f18114h) ? jSONObject.optDouble(C5255e.a.f18114h, 0.0d) : 0.0d, jSONObject.optString(C4591p.a.f12161c), jSONObject.optString("nurl"), jSONObject.optString("lurl"), jSONObject.optString("burl"), jSONObject.optString("err_msg"));
            c4605ad.f12452b = jSONObject.optString("cur");
            c4605ad.f12453c = jSONObject.optString("unit_id");
            c4605ad.f12454d = jSONObject.optInt("nw_firm_id");
            c4605ad.f12451a = jSONObject.optInt("err_code");
            c4605ad.f12455e = jSONObject.optLong("expire");
            c4605ad.f12456f = jSONObject.optLong("out_data_time");
            c4605ad.f12433G = jSONObject.optBoolean("is_send_winurl");
            c4605ad.f12459i = jSONObject.optString(C4591p.a.f12165g);
            c4605ad.f12457g = jSONObject.optString("tp_bid_id");
            c4605ad.f12460j = jSONObject.optString("burl_win");
            c4605ad.f12461k = jSONObject.optString("ad_source_id");
            c4605ad.f12462l = jSONObject.optDouble("cur_rate", 0.0d);
            c4605ad.f12463m = jSONObject.optString("bid_response");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ctrl");
            if (jSONObjectOptJSONObject != null) {
                c4605ad.f12464n = jSONObjectOptJSONObject.optInt(C4813k.f14680ai);
            }
            c4605ad.f12465o = jSONObject.optDouble("ecpm_api", 0.0d);
            c4605ad.f12466p = jSONObject.optDouble("cny_ecpm_api", 0.0d);
            c4605ad.f12467q = jSONObject.optString(C4813k.f14638T);
            c4605ad.f12468r = jSONObject.optDouble("second_price", 0.0d);
            c4605ad.f12458h = jSONObject.optString("req_url", "");
            c4605ad.useType = jSONObject.optInt("bd_type", 1);
            double dOptDouble = jSONObject.optDouble(C4813k.f14687ap, c4605ad.price);
            c4605ad.sortPrice = dOptDouble;
            c4605ad.originPrice = jSONObject.optDouble("origin_price", dOptDouble);
            c4605ad.rmbPrice = jSONObject.optDouble("cny_price", 0.0d);
            int i = c4605ad.f12454d;
            if (i == 1) {
                double d = c4605ad.f12465o;
                if (d > 0.0d) {
                    c4605ad.price = d;
                    c4605ad.sortPrice = d;
                }
                double d2 = c4605ad.f12466p;
                if (d2 > 0.0d) {
                    c4605ad.rmbPrice = d2;
                }
            }
            if (i == 66) {
                c4605ad.f12438L = jSONObject.optDouble("a_r", 0.0d);
            }
            Object objOpt = jSONObject.opt("request_id");
            if (objOpt != null) {
                c4605ad.f12435I = objOpt.toString();
            }
            c4605ad.f12473w = jSONObject.optJSONObject("adx_ctrl");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C5273l.a.f18660aB);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                c4605ad.f12439M = jSONObjectOptJSONObject2.optString(C4813k.f14665aT);
                c4605ad.f12442P = jSONObjectOptJSONObject2.optString("cny_e_c");
                c4605ad.f12440N = jSONObjectOptJSONObject2.optInt("id");
            }
            byte b = -1;
            c4605ad.f12443Q = jSONObject.optInt("adx_mtg_mix_type", -1);
            String strOptString = jSONObject.optString("deal_type", "");
            c4605ad.f12445S = strOptString;
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 2545) {
                    if (iHashCode != 2548) {
                        if (iHashCode == 79054 && strOptString.equals(f12430y)) {
                            b = 0;
                        }
                    } else if (strOptString.equals(f12431z)) {
                        b = 1;
                    }
                } else if (strOptString.equals(f12424A)) {
                    b = 2;
                }
            } else if (strOptString.equals("")) {
                b = 3;
            }
            if (b == 0) {
                c4605ad.f12446T = 3;
            } else if (b == 1) {
                c4605ad.f12446T = 2;
            } else if (b == 2) {
                c4605ad.f12446T = 1;
            } else {
                c4605ad.f12446T = 0;
            }
            c4605ad.f12447U = jSONObject.optString("deal_id", "");
            c4605ad.f12448V = jSONObject.optInt("deal_pri", 0);
            c4605ad.setOriginRequestId(jSONObject.optString("origin_request_id", ""));
            c4605ad.f12449W = jSONObject.optString("x_c", "");
            return c4605ad;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m8846a(C4605ad c4605ad) {
        return C5197k.m14478a(this, c4605ad);
    }

    /* JADX INFO: renamed from: b */
    public final void m8860b(String str) {
        this.f12435I = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m8861c() {
        return this.f12435I;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m8863d() {
        if (this.f12433G) {
            return true;
        }
        this.f12433G = true;
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m8864e() {
        this.biddingNotice = null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8856a(C4604ac c4604ac) {
        if (c4604ac == null) {
            return;
        }
        try {
            if (this.f12471u == null) {
                this.f12471u = Collections.synchronizedList(new ArrayList(4));
            }
            if (!this.f12471u.contains(c4604ac)) {
                this.f12471u.add(c4604ac);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized C4652bx m8865f() {
        C4652bx c4652bx;
        List<C4604ac> list = this.f12471u;
        c4652bx = null;
        if (list != null) {
            Iterator<C4604ac> it = list.iterator();
            while (it.hasNext()) {
                C4652bx c4652bxM8829a = it.next().m8829a();
                if (c4652bxM8829a != null && C5197k.m14479a(c4652bxM8829a, c4652bx) < 0) {
                    c4652bx = c4652bxM8829a;
                }
            }
        }
        return c4652bx;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized C4652bx m8866g() {
        C4652bx c4652bx;
        List<C4604ac> list = this.f12471u;
        c4652bx = null;
        if (list != null) {
            Iterator<C4604ac> it = list.iterator();
            while (it.hasNext()) {
                C4652bx c4652bxM8831b = it.next().m8831b();
                if (c4652bxM8831b != null && C5197k.m14479a(c4652bxM8831b, c4652bx) < 0) {
                    c4652bx = c4652bxM8831b;
                }
            }
        }
        return c4652bx;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m8867h() {
        List<C4604ac> list = this.f12471u;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: A */
    private C4661cf m8843A() {
        return this.f12472v;
    }

    /* JADX INFO: renamed from: a */
    private void m8850a(C4661cf c4661cf) {
        this.f12472v = c4661cf;
    }

    /* JADX INFO: renamed from: a */
    public final void m8855a(IATAdxHandler iATAdxHandler) {
        this.f12437K = iATAdxHandler;
    }

    /* JADX INFO: renamed from: i */
    public final IATAdxHandler m8868i() {
        return this.f12437K;
    }

    /* JADX INFO: renamed from: j */
    public final double m8869j() {
        return this.f12438L;
    }

    /* JADX INFO: renamed from: B */
    private a m8844B() {
        return this.f12436J;
    }

    /* JADX INFO: renamed from: a */
    private void m8849a(a aVar) {
        this.f12436J = aVar;
    }

    /* JADX INFO: renamed from: k */
    public final C4652bx m8870k() {
        return this.f12434H;
    }

    /* JADX INFO: renamed from: a */
    public final void m8857a(C4652bx c4652bx, double d) {
        this.f12434H = c4652bx;
        this.f12468r = d;
    }

    /* JADX INFO: renamed from: l */
    public final String m8871l() {
        return this.f12439M;
    }

    /* JADX INFO: renamed from: d */
    private void m8852d(String str) {
        this.f12439M = str;
    }

    /* JADX INFO: renamed from: m */
    public final String m8872m() {
        return this.f12442P;
    }

    /* JADX INFO: renamed from: e */
    private void m8853e(String str) {
        this.f12442P = str;
    }

    /* JADX INFO: renamed from: n */
    public final int m8873n() {
        return this.f12440N;
    }

    /* JADX INFO: renamed from: b */
    private void m8851b(int i) {
        this.f12440N = i;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m8874o() {
        return this.f12441O;
    }

    /* JADX INFO: renamed from: p */
    public final void m8875p() {
        this.f12441O = true;
    }

    /* JADX INFO: renamed from: q */
    public final String m8876q() {
        return this.f12444R;
    }

    /* JADX INFO: renamed from: c */
    public final void m8862c(String str) {
        this.f12444R = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m8854a(int i) {
        int i2 = this.f12443Q;
        if (i2 < 0 || i != 4) {
            return -1;
        }
        return i2 == 5 ? 3 : 4;
    }

    /* JADX INFO: renamed from: C */
    private List<C4604ac> m8845C() {
        return this.f12471u;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m8877r() {
        return this.f12446T != 0;
    }

    /* JADX INFO: renamed from: s */
    public final int m8878s() {
        return this.f12446T;
    }

    /* JADX INFO: renamed from: t */
    public final String m8879t() {
        return this.f12445S;
    }

    /* JADX INFO: renamed from: u */
    public final String m8880u() {
        return this.f12447U;
    }

    /* JADX INFO: renamed from: v */
    public final int m8881v() {
        return this.f12448V;
    }

    /* JADX INFO: renamed from: w */
    public final String m8882w() {
        return this.f12449W;
    }

    /* JADX INFO: renamed from: x */
    public final void m8883x() {
        this.f12450X = true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m8884y() {
        return this.f12450X;
    }

    /* JADX INFO: renamed from: z */
    public final C4496c m8885z() {
        C4496c c4496c = new C4496c();
        c4496c.f10600a = this.isSuccess;
        c4496c.f10601b = this.token;
        c4496c.f10602c = Double.valueOf(this.price);
        c4496c.f10603d = this.winNoticeUrl;
        c4496c.f10604e = this.loseNoticeUrl;
        c4496c.f10606g = this.errorMsg;
        c4496c.f10607h = this.f12452b;
        c4496c.f10608i = this.f12453c;
        c4496c.f10609j = this.f12454d;
        c4496c.f10610k = this.f12451a;
        c4496c.f10611l = this.f12455e;
        c4496c.f10612m = this.f12456f;
        c4496c.f10613n = this.f12433G;
        c4496c.f10614o = this.f12459i;
        c4496c.f10615p = this.f12457g;
        c4496c.f10616q = this.f12460j;
        c4496c.f10617r = this.f12461k;
        c4496c.f10618s = this.f12462l;
        c4496c.f10619t = this.f12465o;
        c4496c.f10620u = this.f12466p;
        c4496c.f10621v = this.f12467q;
        c4496c.f10622w = this.f12458h;
        c4496c.f10623x = this.useType;
        c4496c.f10624y = this.sortPrice;
        c4496c.f10625z = this.originPrice;
        c4496c.f10587A = this.rmbPrice;
        c4496c.f10588B = this.f12438L;
        c4496c.f10589C = this.f12435I;
        c4496c.f10590D = this.f12443Q;
        c4496c.f10591E = this.f12445S;
        c4496c.f10592F = this.f12446T;
        c4496c.f10593G = this.f12447U;
        c4496c.f10594H = this.f12448V;
        c4496c.f10595I = this.originRequestId;
        c4496c.f10596J = this.f12449W;
        c4496c.f10597K = this.f12439M;
        c4496c.f10598L = this.f12442P;
        c4496c.f10599M = this.f12440N;
        return c4496c;
    }
}
