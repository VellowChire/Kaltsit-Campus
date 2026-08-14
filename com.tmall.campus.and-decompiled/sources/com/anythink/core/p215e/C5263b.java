package com.anythink.core.p215e;

import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p115b.C4537a;
import com.anythink.core.common.p115b.C4538b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4616ao;
import com.anythink.core.common.p121h.C4650bv;
import com.anythink.core.common.p157m.p160b.C4871c;
import com.anythink.core.common.p164n.p165a.C4925c;
import com.anythink.core.common.p164n.p165a.C4933k;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5263b extends C5266e {

    /* JADX INFO: renamed from: a */
    public static final String f18155a = "b";

    /* JADX INFO: renamed from: A */
    private String f18156A;

    /* JADX INFO: renamed from: B */
    private long f18157B;

    /* JADX INFO: renamed from: C */
    private long f18158C;

    /* JADX INFO: renamed from: D */
    private int f18159D;

    /* JADX INFO: renamed from: E */
    private Map f18160E;

    /* JADX INFO: renamed from: F */
    private String f18161F;

    /* JADX INFO: renamed from: G */
    private String f18162G;

    /* JADX INFO: renamed from: H */
    private String f18163H;

    /* JADX INFO: renamed from: I */
    private String f18164I;

    /* JADX INFO: renamed from: J */
    private int f18165J;

    /* JADX INFO: renamed from: K */
    private int f18166K;

    /* JADX INFO: renamed from: L */
    private Map<String, C4650bv> f18167L;

    /* JADX INFO: renamed from: M */
    private Map<String, C4650bv> f18168M;

    /* JADX INFO: renamed from: N */
    private Map<String, Map<String, Integer>> f18169N;

    /* JADX INFO: renamed from: O */
    private Map<String, Map<String, Integer>> f18170O;

    /* JADX INFO: renamed from: P */
    private int f18171P;

    /* JADX INFO: renamed from: Q */
    private String f18172Q;

    /* JADX INFO: renamed from: R */
    private int f18173R;

    /* JADX INFO: renamed from: S */
    private String f18174S;

    /* JADX INFO: renamed from: T */
    private String f18175T;

    /* JADX INFO: renamed from: U */
    private int f18176U;

    /* JADX INFO: renamed from: V */
    private int f18177V;

    /* JADX INFO: renamed from: W */
    private String f18178W;

    /* JADX INFO: renamed from: X */
    private String f18179X;

    /* JADX INFO: renamed from: Y */
    private String f18180Y;

    /* JADX INFO: renamed from: Z */
    private int f18181Z;

    /* JADX INFO: renamed from: aA */
    private String f18182aA;

    /* JADX INFO: renamed from: aB */
    private JSONObject f18183aB;

    /* JADX INFO: renamed from: aC */
    private JSONObject f18184aC;

    /* JADX INFO: renamed from: aD */
    private int f18185aD;

    /* JADX INFO: renamed from: aE */
    private C5084g f18186aE;

    /* JADX INFO: renamed from: aF */
    private JSONObject f18187aF;

    /* JADX INFO: renamed from: aH */
    private boolean f18189aH;

    /* JADX INFO: renamed from: aJ */
    private String f18191aJ;

    /* JADX INFO: renamed from: aK */
    private String f18192aK;

    /* JADX INFO: renamed from: aL */
    private String f18193aL;

    /* JADX INFO: renamed from: aM */
    private String f18194aM;

    /* JADX INFO: renamed from: aN */
    private JSONObject f18195aN;

    /* JADX INFO: renamed from: aP */
    private String f18197aP;

    /* JADX INFO: renamed from: aQ */
    private String f18198aQ;

    /* JADX INFO: renamed from: aR */
    private int f18199aR;

    /* JADX INFO: renamed from: aS */
    private String f18200aS;

    /* JADX INFO: renamed from: aT */
    private JSONArray f18201aT;

    /* JADX INFO: renamed from: aU */
    private int f18202aU;

    /* JADX INFO: renamed from: aV */
    private String f18203aV;

    /* JADX INFO: renamed from: aY */
    private String f18206aY;

    /* JADX INFO: renamed from: aZ */
    private int f18207aZ;

    /* JADX INFO: renamed from: aa */
    private String f18208aa;

    /* JADX INFO: renamed from: ab */
    private long f18209ab;

    /* JADX INFO: renamed from: ac */
    private String f18210ac;

    /* JADX INFO: renamed from: ad */
    private String f18211ad;

    /* JADX INFO: renamed from: ae */
    private long f18212ae;

    /* JADX INFO: renamed from: af */
    private long f18213af;

    /* JADX INFO: renamed from: ag */
    private long f18214ag;

    /* JADX INFO: renamed from: ah */
    private int f18215ah;

    /* JADX INFO: renamed from: ai */
    private int f18216ai;

    /* JADX INFO: renamed from: aj */
    private int f18217aj;

    /* JADX INFO: renamed from: ak */
    private int f18218ak;

    /* JADX INFO: renamed from: al */
    private C4538b f18219al;

    /* JADX INFO: renamed from: am */
    private List<C4537a> f18220am;

    /* JADX INFO: renamed from: an */
    private int f18221an;

    /* JADX INFO: renamed from: ao */
    private String f18222ao;

    /* JADX INFO: renamed from: ap */
    private C4616ao f18223ap;

    /* JADX INFO: renamed from: aq */
    private int f18224aq;

    /* JADX INFO: renamed from: ar */
    private int f18225ar;

    /* JADX INFO: renamed from: as */
    private String f18226as;

    /* JADX INFO: renamed from: at */
    private String f18227at;

    /* JADX INFO: renamed from: au */
    private String f18228au;

    /* JADX INFO: renamed from: av */
    private String f18229av;

    /* JADX INFO: renamed from: aw */
    private int f18230aw;

    /* JADX INFO: renamed from: ax */
    private String f18231ax;

    /* JADX INFO: renamed from: ay */
    private int f18232ay;

    /* JADX INFO: renamed from: az */
    private long f18233az;

    /* JADX INFO: renamed from: b */
    protected boolean f18234b;

    /* JADX INFO: renamed from: bb */
    private String f18236bb;

    /* JADX INFO: renamed from: bc */
    private int f18237bc;

    /* JADX INFO: renamed from: be */
    private C4871c f18239be;

    /* JADX INFO: renamed from: bf */
    private int f18240bf;

    /* JADX INFO: renamed from: bg */
    private int f18241bg;

    /* JADX INFO: renamed from: c */
    Map<String, Object> f18242c;

    /* JADX INFO: renamed from: e */
    private long f18243e;

    /* JADX INFO: renamed from: f */
    private List<Integer> f18244f;

    /* JADX INFO: renamed from: g */
    private long f18245g;

    /* JADX INFO: renamed from: h */
    private String f18246h;

    /* JADX INFO: renamed from: i */
    private long f18247i;

    /* JADX INFO: renamed from: j */
    private int f18248j;

    /* JADX INFO: renamed from: k */
    private int f18249k;

    /* JADX INFO: renamed from: l */
    private String f18250l;

    /* JADX INFO: renamed from: m */
    private String f18251m;

    /* JADX INFO: renamed from: n */
    private int f18252n;

    /* JADX INFO: renamed from: o */
    private int f18253o;

    /* JADX INFO: renamed from: p */
    private long f18254p;

    /* JADX INFO: renamed from: q */
    private String f18255q;

    /* JADX INFO: renamed from: r */
    private String f18256r;

    /* JADX INFO: renamed from: s */
    private String f18257s;

    /* JADX INFO: renamed from: t */
    private int f18258t;

    /* JADX INFO: renamed from: u */
    private long f18259u;

    /* JADX INFO: renamed from: v */
    private int[] f18260v;

    /* JADX INFO: renamed from: w */
    private String f18261w;

    /* JADX INFO: renamed from: x */
    private int f18262x;

    /* JADX INFO: renamed from: y */
    private long f18263y;

    /* JADX INFO: renamed from: z */
    private String f18264z;

    /* JADX INFO: renamed from: aG */
    private int f18188aG = 2;

    /* JADX INFO: renamed from: aI */
    private int f18190aI = 2;

    /* JADX INFO: renamed from: aO */
    private int f18196aO = 2;

    /* JADX INFO: renamed from: aW */
    private int f18204aW = 1;

    /* JADX INFO: renamed from: aX */
    private int f18205aX = 1;

    /* JADX INFO: renamed from: ba */
    private int f18235ba = 2;

    /* JADX INFO: renamed from: bd */
    private int f18238bd = 14400000;

    /* JADX INFO: renamed from: b */
    public static boolean m15102b(int i) {
        return i == 2;
    }

    /* JADX INFO: renamed from: a */
    public final long m15200a() {
        return this.f18243e;
    }

    /* JADX INFO: renamed from: b */
    public final void m15255b() {
        this.f18243e = C4598c.f12292a;
    }

    /* JADX INFO: renamed from: c */
    public final List<Integer> m15257c() {
        return this.f18244f;
    }

    /* JADX INFO: renamed from: a */
    private void m15095a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    this.f18244f = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.f18244f.add((Integer) jSONArray.get(i));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m15260d() {
        return this.f18199aR;
    }

    /* JADX INFO: renamed from: g */
    private void m15132g(int i) {
        this.f18199aR = i;
    }

    /* JADX INFO: renamed from: e */
    public final String m15263e() {
        return this.f18200aS;
    }

    /* JADX INFO: renamed from: a */
    public final void m15205a(String str) {
        this.f18200aS = str;
    }

    /* JADX INFO: renamed from: f */
    public final JSONArray m15266f() {
        return this.f18201aT;
    }

    /* JADX INFO: renamed from: b */
    private void m15101b(JSONArray jSONArray) {
        this.f18201aT = jSONArray;
    }

    /* JADX INFO: renamed from: g */
    public final C5084g m15267g() {
        return this.f18186aE;
    }

    /* JADX INFO: renamed from: a */
    public final void m15204a(C5084g c5084g) {
        this.f18186aE = c5084g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15269h() {
        return this.f18185aD == 1;
    }

    /* JADX INFO: renamed from: h */
    private void m15135h(int i) {
        this.f18185aD = i;
    }

    /* JADX INFO: renamed from: i */
    public final String m15270i() {
        return this.f18182aA;
    }

    /* JADX INFO: renamed from: h */
    private void m15136h(String str) {
        this.f18182aA = str;
    }

    /* JADX INFO: renamed from: a */
    private void m15092a(C4871c c4871c) {
        this.f18239be = c4871c;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15271j() {
        return this.f18207aZ == 1;
    }

    /* JADX INFO: renamed from: k */
    public final int m15272k() {
        return this.f18240bf;
    }

    /* JADX INFO: renamed from: l */
    public final void m15273l() {
        this.f18240bf = 2;
    }

    /* JADX INFO: renamed from: m */
    public final int m15274m() {
        return this.f18241bg;
    }

    /* JADX INFO: renamed from: i */
    private void m15138i(int i) {
        this.f18241bg = i;
    }

    /* JADX INFO: renamed from: bc */
    private String m15103bc() {
        return this.f18231ax;
    }

    /* JADX INFO: renamed from: i */
    private void m15139i(String str) {
        this.f18231ax = str;
    }

    /* JADX INFO: renamed from: n */
    public final int m15275n() {
        return this.f18230aw;
    }

    /* JADX INFO: renamed from: o */
    public final void m15276o() {
        this.f18230aw = 1;
    }

    /* JADX INFO: renamed from: bd */
    private String m15104bd() {
        return this.f18229av;
    }

    /* JADX INFO: renamed from: j */
    private void m15141j(String str) {
        this.f18229av = str;
    }

    /* JADX INFO: renamed from: p */
    public final String m15277p() {
        return this.f18228au;
    }

    /* JADX INFO: renamed from: k */
    private void m15143k(String str) {
        this.f18228au = str;
    }

    /* JADX INFO: renamed from: q */
    public final String m15278q() {
        return this.f18227at;
    }

    /* JADX INFO: renamed from: l */
    private void m15145l(String str) {
        this.f18227at = str;
    }

    /* JADX INFO: renamed from: r */
    public final String m15279r() {
        return this.f18226as;
    }

    /* JADX INFO: renamed from: m */
    private void m15147m(String str) {
        this.f18226as = str;
    }

    /* JADX INFO: renamed from: s */
    public final int m15280s() {
        return this.f18224aq;
    }

    /* JADX INFO: renamed from: j */
    private void m15140j(int i) {
        this.f18224aq = i;
    }

    /* JADX INFO: renamed from: t */
    public final int m15281t() {
        return this.f18225ar;
    }

    /* JADX INFO: renamed from: k */
    private void m15142k(int i) {
        this.f18225ar = i;
    }

    /* JADX INFO: renamed from: u */
    public final C4616ao m15282u() {
        return this.f18223ap;
    }

    /* JADX INFO: renamed from: a */
    private void m15091a(C4616ao c4616ao) {
        this.f18223ap = c4616ao;
    }

    /* JADX INFO: renamed from: v */
    public final String m15283v() {
        return this.f18179X;
    }

    /* JADX INFO: renamed from: n */
    private void m15149n(String str) {
        this.f18179X = str;
    }

    /* JADX INFO: renamed from: be */
    private String m15105be() {
        return this.f18180Y;
    }

    /* JADX INFO: renamed from: o */
    private void m15151o(String str) {
        this.f18180Y = str;
    }

    /* JADX INFO: renamed from: w */
    public final String m15284w() {
        return this.f18178W;
    }

    /* JADX INFO: renamed from: p */
    private void m15153p(String str) {
        this.f18178W = str;
    }

    /* JADX INFO: renamed from: x */
    public final int m15285x() {
        return this.f18173R;
    }

    /* JADX INFO: renamed from: l */
    private void m15144l(int i) {
        this.f18173R = i;
    }

    /* JADX INFO: renamed from: y */
    public final String m15286y() {
        return this.f18174S;
    }

    /* JADX INFO: renamed from: q */
    private void m15155q(String str) {
        this.f18174S = str;
    }

    /* JADX INFO: renamed from: z */
    public final int m15287z() {
        return this.f18176U;
    }

    /* JADX INFO: renamed from: m */
    private void m15146m(int i) {
        this.f18176U = i;
    }

    /* JADX INFO: renamed from: A */
    public final int m15174A() {
        return this.f18171P;
    }

    /* JADX INFO: renamed from: B */
    public final void m15175B() {
        this.f18171P = 1;
    }

    /* JADX INFO: renamed from: C */
    public final String m15176C() {
        return this.f18172Q;
    }

    /* JADX INFO: renamed from: b */
    public final void m15256b(String str) {
        this.f18172Q = str;
    }

    /* JADX INFO: renamed from: D */
    public final String m15177D() {
        return this.f18164I;
    }

    /* JADX INFO: renamed from: r */
    private void m15157r(String str) {
        this.f18164I = str;
    }

    /* JADX INFO: renamed from: E */
    public final int m15178E() {
        return this.f18165J;
    }

    /* JADX INFO: renamed from: F */
    public final void m15179F() {
        this.f18165J = 30000;
    }

    /* JADX INFO: renamed from: G */
    public final int m15180G() {
        return this.f18166K;
    }

    /* JADX INFO: renamed from: H */
    public final void m15181H() {
        this.f18166K = 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m15182I() {
        return this.f18163H;
    }

    /* JADX INFO: renamed from: s */
    private void m15159s(String str) {
        this.f18163H = str;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m15183J() {
        return this.f18234b;
    }

    /* JADX INFO: renamed from: K */
    public final String m15184K() {
        return this.f18162G;
    }

    /* JADX INFO: renamed from: t */
    private void m15161t(String str) {
        this.f18162G = str;
    }

    /* JADX INFO: renamed from: L */
    public final int m15185L() {
        return this.f18159D;
    }

    /* JADX INFO: renamed from: n */
    private void m15148n(int i) {
        this.f18159D = i;
    }

    /* JADX INFO: renamed from: M */
    public final long m15186M() {
        return this.f18158C;
    }

    /* JADX INFO: renamed from: N */
    public final void m15187N() {
        this.f18158C = 51200L;
    }

    /* JADX INFO: renamed from: bf */
    private long m15106bf() {
        return this.f18247i;
    }

    /* JADX INFO: renamed from: a */
    public final void m15202a(long j) {
        this.f18247i = j;
    }

    /* JADX INFO: renamed from: O */
    public final Map<String, String> m15188O() {
        return this.f18160E;
    }

    /* JADX INFO: renamed from: a */
    private void m15094a(Map map) {
        this.f18160E = map;
    }

    /* JADX INFO: renamed from: bg */
    private String m15107bg() {
        return this.f18161F;
    }

    /* JADX INFO: renamed from: u */
    private void m15163u(String str) {
        this.f18161F = str;
    }

    /* JADX INFO: renamed from: P */
    public final JSONObject m15189P() {
        return this.f18184aC;
    }

    /* JADX INFO: renamed from: e */
    private void m15129e(JSONObject jSONObject) {
        this.f18184aC = jSONObject;
    }

    /* JADX INFO: renamed from: bh */
    private String m15108bh() {
        return this.f18203aV;
    }

    /* JADX INFO: renamed from: v */
    private void m15165v(String str) {
        this.f18203aV = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5263b m15090a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return null;
        }
        C5263b c5263b = new C5263b();
        try {
            c5263b.m15385b(jSONObject);
            c5263b.m15388c(jSONObject);
            c5263b.m15389d(jSONObject);
            if (jSONObject.isNull(a.f18323af)) {
                c5263b.f18246h = "unkown";
            } else {
                c5263b.f18246h = jSONObject.optString(a.f18323af);
            }
            if (jSONObject.isNull(a.f18322ae)) {
                c5263b.f18245g = C4559i.l.f11439a;
            } else {
                c5263b.f18245g = jSONObject.optLong(a.f18322ae);
            }
            if (jSONObject.isNull(a.f18326ai)) {
                c5263b.f18248j = 0;
            } else {
                c5263b.f18248j = jSONObject.optInt(a.f18326ai);
            }
            if (jSONObject.isNull(a.f18327aj)) {
                c5263b.f18249k = 0;
            } else {
                c5263b.f18249k = jSONObject.optInt(a.f18327aj);
            }
            if (jSONObject.isNull(a.f18328ak)) {
                c5263b.f18250l = "";
            } else {
                c5263b.f18250l = jSONObject.optString(a.f18328ak);
            }
            if (jSONObject.isNull(a.f18329al)) {
                c5263b.f18251m = "[\"AT\",\"BE\",\"BG\",\"HR\",\"CY\",\"CZ\",\"DK\",\"EE\",\"FI\",\"FR\",\"DE\",\"GR\",\"HU\",\"IS\",\"IE\",\"IT\",\"LV\",\"LI\",\"LT\",\"LU\",\"MT\",\"NL\",\"NO\",\"PL\",\"PT\",\"RO\",\"SK\",\"SI\",\"ES\",\"SE\",\"GB\",\"UK\"]";
            } else {
                c5263b.f18251m = jSONObject.optString(a.f18329al);
            }
            if (jSONObject.isNull(a.f18330am)) {
                c5263b.f18252n = 0;
            } else {
                c5263b.f18252n = jSONObject.optInt(a.f18330am);
            }
            c5263b.f18253o = jSONObject.optInt(a.f18331an, 1);
            if (jSONObject.isNull(a.f18332ao)) {
                c5263b.f18254p = 5000L;
            } else {
                c5263b.f18254p = jSONObject.optLong(a.f18332ao);
            }
            if (!jSONObject.isNull(a.f18334aq)) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(a.f18334aq);
                c5263b.f18257s = jSONObjectOptJSONObject3.optString(a.f18335ar);
                c5263b.f18261w = jSONObjectOptJSONObject3.optString(a.f18336as);
                c5263b.f18174S = jSONObjectOptJSONObject3.optString(a.f18297aF);
                c5263b.f18176U = jSONObjectOptJSONObject3.optInt(a.f18298aG);
                c5263b.f18173R = jSONObjectOptJSONObject3.optInt(a.f18299aH);
                c5263b.f18178W = jSONObjectOptJSONObject3.optString(a.f18300aI);
                if (!jSONObjectOptJSONObject3.isNull(a.f18348bd)) {
                    c5263b.f18206aY = jSONObjectOptJSONObject3.optString(a.f18348bd);
                }
                if (!jSONObjectOptJSONObject3.isNull(a.f18349be)) {
                    c5263b.f18207aZ = jSONObjectOptJSONObject3.optInt(a.f18349be);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(a.f18286V);
                if (jSONObjectOptJSONObject4 != null) {
                    c5263b.f18258t = jSONObjectOptJSONObject4.optInt(a.f18288X, 50);
                    c5263b.f18259u = jSONObjectOptJSONObject4.optLong(a.f18287W, 10000L);
                    c5263b.f18262x = jSONObjectOptJSONObject4.optInt(a.f18290Z, 50);
                    c5263b.f18263y = jSONObjectOptJSONObject4.optLong(a.f18289Y, 10000L);
                    try {
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(a.f18318aa);
                        Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
                        HashMap map = new HashMap();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                            map.put(next, new C4650bv(C5202p.m14664b(jSONObjectOptJSONObject6.optJSONArray("ids")), C5202p.m14664b(jSONObjectOptJSONObject6.optJSONArray("formats"))));
                        }
                        c5263b.f18167L = map;
                    } catch (Throwable unused) {
                        c5263b.f18167L = null;
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject(a.f18320ac);
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject7.keys();
                        HashMap map2 = new HashMap();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject(next2);
                            map2.put(next2, new C4650bv(C5202p.m14664b(jSONObjectOptJSONObject8.optJSONArray("ids")), C5202p.m14664b(jSONObjectOptJSONObject8.optJSONArray("formats"))));
                        }
                        c5263b.f18168M = map2;
                    } catch (Throwable unused2) {
                        c5263b.f18168M = null;
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject4.optJSONObject(a.f18319ab);
                        Iterator<String> itKeys3 = jSONObjectOptJSONObject9.keys();
                        HashMap map3 = new HashMap();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            HashMap map4 = new HashMap();
                            JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject9.optJSONObject(next3);
                            Iterator<String> itKeys4 = jSONObjectOptJSONObject10.keys();
                            while (itKeys4.hasNext()) {
                                String next4 = itKeys4.next();
                                map4.put(next4, Integer.valueOf(jSONObjectOptJSONObject10.optInt(next4)));
                            }
                            map3.put(next3, map4);
                        }
                        c5263b.f18169N = map3;
                    } catch (Throwable unused3) {
                        c5263b.f18169N = null;
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject4.optJSONObject(a.f18321ad);
                        Iterator<String> itKeys5 = jSONObjectOptJSONObject11.keys();
                        HashMap map5 = new HashMap();
                        while (itKeys5.hasNext()) {
                            String next5 = itKeys5.next();
                            HashMap map6 = new HashMap();
                            JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject11.optJSONObject(next5);
                            Iterator<String> itKeys6 = jSONObjectOptJSONObject12.keys();
                            while (itKeys6.hasNext()) {
                                String next6 = itKeys6.next();
                                map6.put(next6, Integer.valueOf(jSONObjectOptJSONObject12.optInt(next6)));
                            }
                            map5.put(next5, map6);
                        }
                        c5263b.f18170O = map5;
                    } catch (Throwable unused4) {
                        c5263b.f18170O = null;
                    }
                }
            }
            if (!jSONObject.isNull(a.f18349be)) {
                c5263b.f18207aZ = jSONObject.optInt(a.f18349be);
            }
            if (!jSONObject.isNull(a.f18337at)) {
                c5263b.f18157B = jSONObject.optLong(a.f18337at);
            }
            if (!jSONObject.isNull(a.f18338au)) {
                c5263b.f18158C = jSONObject.optLong(a.f18338au);
            }
            if (!jSONObject.isNull(a.f18339av)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString(a.f18339av));
                Iterator<String> itKeys7 = jSONObject2.keys();
                HashMap map7 = new HashMap();
                while (itKeys7.hasNext()) {
                    String next7 = itKeys7.next();
                    map7.put(next7, jSONObject2.optString(next7));
                }
                c5263b.f18160E = map7;
            }
            if (!jSONObject.isNull(a.f18342ay)) {
                c5263b.f18162G = jSONObject.optString(a.f18342ay);
            }
            if (!jSONObject.isNull(a.f18341ax)) {
                c5263b.f18159D = jSONObject.optInt(a.f18341ax);
            }
            if (!jSONObject.isNull(a.f18343az)) {
                c5263b.f18163H = jSONObject.optString(a.f18343az);
            }
            if (jSONObject.isNull(a.f18292aA)) {
                c5263b.f18165J = 60000;
            } else {
                c5263b.f18165J = jSONObject.optInt(a.f18292aA);
            }
            if (jSONObject.isNull(a.f18293aB)) {
                c5263b.f18166K = 0;
            } else {
                c5263b.f18166K = jSONObject.optInt(a.f18293aB);
            }
            if (jSONObject.isNull(a.f18294aC)) {
                c5263b.f18164I = "";
            } else {
                c5263b.f18164I = jSONObject.optString(a.f18294aC);
            }
            if (jSONObject.isNull(a.f18295aD)) {
                c5263b.f18171P = 1;
            } else {
                c5263b.f18171P = jSONObject.optInt(a.f18295aD);
            }
            if (jSONObject.isNull(a.f18296aE)) {
                c5263b.f18172Q = "";
            } else {
                c5263b.f18172Q = jSONObject.optString(a.f18296aE);
            }
            if (jSONObject.isNull(a.f18301aJ)) {
                c5263b.f18179X = "";
            } else {
                c5263b.f18179X = jSONObject.optString(a.f18301aJ);
            }
            if (!jSONObject.isNull(a.f18302aK)) {
                C4616ao c4616ao = new C4616ao();
                JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject(a.f18302aK);
                c4616ao.m9046b(jSONObjectOptJSONObject13.optString(a.f18303aL));
                c4616ao.m9048c(jSONObjectOptJSONObject13.optString(a.f18304aM));
                c4616ao.m9050d(jSONObjectOptJSONObject13.optString(a.f18305aN));
                c4616ao.m9044a(jSONObjectOptJSONObject13.optString(a.f18306aO));
                if (!jSONObject.isNull(a.f18311aT)) {
                    c4616ao.m9051e(jSONObjectOptJSONObject13.optString(a.f18311aT));
                }
                if (!jSONObject.isNull(a.f18312aU)) {
                    c4616ao.m9052f(jSONObjectOptJSONObject13.optString(a.f18312aU));
                }
                if (!jSONObject.isNull(a.f18313aV)) {
                    c4616ao.m9053g(jSONObjectOptJSONObject13.optString(a.f18313aV));
                }
                if (!jSONObject.isNull(a.f18314aW)) {
                    c4616ao.m9054h(jSONObjectOptJSONObject13.optString(a.f18314aW));
                }
                c5263b.f18223ap = c4616ao;
            } else {
                c5263b.f18223ap = null;
            }
            if (!jSONObject.isNull("custom")) {
                try {
                    JSONObject jSONObject3 = new JSONObject(jSONObject.optString("custom"));
                    HashMap map8 = new HashMap();
                    Iterator<String> itKeys8 = jSONObject3.keys();
                    while (itKeys8.hasNext()) {
                        String next8 = itKeys8.next();
                        map8.put(next8, jSONObject3.opt(next8));
                    }
                    c5263b.f18242c = map8;
                } catch (Throwable unused5) {
                }
            } else {
                c5263b.f18242c = null;
            }
            c5263b.f18224aq = jSONObject.optInt(a.f18308aQ);
            c5263b.f18225ar = jSONObject.optInt(a.f18309aR);
            c5263b.f18226as = jSONObject.optString(a.f18310aS);
            if (!jSONObject.isNull(a.f18315aX)) {
                c5263b.f18227at = jSONObject.optString(a.f18315aX);
            }
            if (!jSONObject.isNull(a.f18316aY)) {
                c5263b.f18228au = jSONObject.optString(a.f18316aY);
            }
            if (!jSONObject.isNull(a.f18317aZ)) {
                c5263b.f18229av = jSONObject.optString(a.f18317aZ);
            } else {
                c5263b.f18229av = "1";
            }
            if (!jSONObject.isNull(a.f18345ba)) {
                c5263b.f18230aw = jSONObject.optInt(a.f18345ba);
            } else {
                c5263b.f18230aw = 1;
            }
            if (!jSONObject.isNull(a.f18291a)) {
                c5263b.f18231ax = jSONObject.optString(a.f18291a);
            }
            if (!jSONObject.isNull(a.f18379u)) {
                c5263b.f18182aA = jSONObject.optString(a.f18379u);
            }
            if (!jSONObject.isNull(a.f18363e)) {
                c5263b.f18183aB = jSONObject.optJSONObject(a.f18363e);
            }
            if (!jSONObject.isNull(a.f18364f) && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(a.f18364f)) != null) {
                c5263b.f18184aC = jSONObjectOptJSONObject2;
            }
            c5263b.f18185aD = jSONObject.optInt(a.f18365g, 0);
            c5263b.f18186aE = C5084g.m13403a(jSONObject.optJSONObject(a.f18369k));
            c5263b.f18187aF = jSONObject.optJSONObject(a.f18370l);
            c5263b.f18188aG = jSONObject.optInt(a.f18371m, 2);
            c5263b.f18189aH = jSONObject.optInt(a.f18372n, 2) == 1;
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject(a.f18373o);
            if (jSONObjectOptJSONObject14 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject14.optJSONObject(AgooConstants.ACK_PACK_ERROR)) != null) {
                c5263b.f18190aI = jSONObjectOptJSONObject.optInt("hot_fix_sw", 2);
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject(a.f18374p);
            if (jSONObjectOptJSONObject15 != null) {
                c5263b.f18191aJ = jSONObjectOptJSONObject15.optString("c_t", "");
                c5263b.f18192aK = jSONObjectOptJSONObject15.optString("url", "");
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject(a.f18375q);
            if (jSONObjectOptJSONObject16 != null) {
                c5263b.f18232ay = jSONObjectOptJSONObject16.optInt(a.f18376r, 2);
                c5263b.f18233az = jSONObjectOptJSONObject16.optInt(a.f18377s, 0);
            } else {
                c5263b.f18232ay = 2;
                c5263b.f18233az = 0L;
            }
            c5263b.f18193aL = jSONObject.optString(a.f18378t);
            c5263b.f18205aX = jSONObject.optInt(a.f18346bb, 1);
            c5263b.f18194aM = jSONObject.optString(a.f18347bc);
            c5263b.f18243e = jSONObject.optLong(a.f18324ag, C4598c.f12292a);
            c5263b.f18240bf = jSONObject.optInt(a.f18350bf, 2);
            c5263b.m15095a(jSONObject.optJSONArray(a.f18325ah));
            c5263b.f18241bg = jSONObject.optInt(a.f18351bg, 1);
            c5263b.f18195aN = jSONObject.optJSONObject(a.f18380v);
            c5263b.f18235ba = jSONObject.optInt(a.f18381w, 2);
            c5263b.f18199aR = jSONObject.optInt(a.f18382x, 2);
            c5263b.f18200aS = jSONObject.optString(a.f18383y);
            c5263b.f18201aT = jSONObject.optJSONArray(a.f18384z);
            c5263b.f18196aO = jSONObject.optInt(a.f18352bh, 2);
            c5263b.f18198aQ = jSONObject.optString(a.f18354bj, "");
            c5263b.f18197aP = jSONObject.optString(a.f18353bi, "");
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject(C5273l.a.f18676aR);
            if (jSONObjectOptJSONObject17 != null) {
                c5263b.f18175T = jSONObjectOptJSONObject17.optString(a.f18272H);
                c5263b.f18177V = jSONObjectOptJSONObject17.optInt("domain_p");
                c5263b.f18236bb = jSONObjectOptJSONObject17.optString(a.f18265A);
                c5263b.f18203aV = jSONObjectOptJSONObject17.optString("adx_sdk_dl");
                c5263b.f18208aa = jSONObjectOptJSONObject17.optString("domain_http");
                c5263b.f18222ao = jSONObjectOptJSONObject17.optString(a.f18285U);
            }
            c5263b.f18237bc = jSONObject.optInt(a.f18266B);
            c5263b.f18238bd = jSONObject.optInt(a.f18267C);
            c5263b.f18202aU = jSONObject.optInt("wv_c_sw", 2);
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("st");
            C4871c c4871cM11670a = C4871c.m11670a(jSONObjectOptJSONObject18);
            if (jSONObjectOptJSONObject18 != null) {
                c5263b.f18204aW = jSONObjectOptJSONObject18.optInt("plugin_attr_sw", 1);
            }
            c5263b.f18239be = c4871cM11670a;
            if (!ATSDK.isCnSDK()) {
                C4925c.m11817a().m11827a(C4933k.f15454j, c4871cM11670a != null ? c4871cM11670a.m11674a() : null);
            }
            c5263b.f18181Z = jSONObject.optInt(a.f18269E, 0);
            c5263b.f18209ab = jSONObject.optLong(a.f18270F, 0L);
            JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("open_ns");
            if (jSONObjectOptJSONObject19 != null) {
                c5263b.f18210ac = jSONObjectOptJSONObject19.optString(a.f18272H, "");
                c5263b.f18211ad = jSONObjectOptJSONObject19.optString(a.f18273I, "");
            }
            if (jSONObjectOptJSONObject18 != null) {
                c5263b.f18212ae = jSONObjectOptJSONObject18.optLong(a.f18274J, 10000L);
                c5263b.f18213af = jSONObjectOptJSONObject18.optLong(a.f18275K, 10000L);
                c5263b.f18214ag = jSONObjectOptJSONObject18.optLong(a.f18276L, C4559i.l.f11441c);
                c5263b.f18215ah = jSONObjectOptJSONObject18.optInt(a.f18277M, 2);
                c5263b.f18216ai = jSONObjectOptJSONObject18.optInt(a.f18278N, 2);
            } else {
                c5263b.f18212ae = 10000L;
                c5263b.f18213af = 10000L;
                c5263b.f18214ag = C4559i.l.f11441c;
            }
            c5263b.m15391f(jSONObject.optInt("strategy_domain_type_key", 0));
            if (jSONObjectOptJSONObject18 != null) {
                m15093a(c5263b, jSONObjectOptJSONObject18);
                c5263b.f18221an = jSONObjectOptJSONObject18.optInt(a.f18284T, 2);
            }
        } catch (Throwable unused6) {
        }
        return c5263b;
    }

    /* JADX INFO: renamed from: a */
    public static void m15093a(C5263b c5263b, JSONObject jSONObject) {
        c5263b.f18217aj = jSONObject.optInt("anr_sw", 2);
        c5263b.f18218ak = jSONObject.optInt(a.f18281Q, 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(a.f18282R);
        if (jSONObjectOptJSONObject != null) {
            c5263b.f18219al = C4538b.m7944a(jSONObjectOptJSONObject);
        } else {
            c5263b.f18219al = C4538b.m7947c();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("anr_dyna_st");
        if (jSONArrayOptJSONArray != null) {
            c5263b.f18220am = C4537a.m7936a(jSONArrayOptJSONArray);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m15099b(C5263b c5263b, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(a.f18286V);
        if (jSONObjectOptJSONObject != null) {
            c5263b.f18258t = jSONObjectOptJSONObject.optInt(a.f18288X, 50);
            c5263b.f18259u = jSONObjectOptJSONObject.optLong(a.f18287W, 10000L);
            c5263b.f18262x = jSONObjectOptJSONObject.optInt(a.f18290Z, 50);
            c5263b.f18263y = jSONObjectOptJSONObject.optLong(a.f18289Y, 10000L);
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(a.f18318aa);
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                HashMap map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                    map.put(next, new C4650bv(C5202p.m14664b(jSONObjectOptJSONObject3.optJSONArray("ids")), C5202p.m14664b(jSONObjectOptJSONObject3.optJSONArray("formats"))));
                }
                c5263b.f18167L = map;
            } catch (Throwable unused) {
                c5263b.f18167L = null;
            }
            try {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(a.f18320ac);
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                HashMap map2 = new HashMap();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(next2);
                    map2.put(next2, new C4650bv(C5202p.m14664b(jSONObjectOptJSONObject5.optJSONArray("ids")), C5202p.m14664b(jSONObjectOptJSONObject5.optJSONArray("formats"))));
                }
                c5263b.f18168M = map2;
            } catch (Throwable unused2) {
                c5263b.f18168M = null;
            }
            try {
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject(a.f18319ab);
                Iterator<String> itKeys3 = jSONObjectOptJSONObject6.keys();
                HashMap map3 = new HashMap();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    HashMap map4 = new HashMap();
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(next3);
                    Iterator<String> itKeys4 = jSONObjectOptJSONObject7.keys();
                    while (itKeys4.hasNext()) {
                        String next4 = itKeys4.next();
                        map4.put(next4, Integer.valueOf(jSONObjectOptJSONObject7.optInt(next4)));
                    }
                    map3.put(next3, map4);
                }
                c5263b.f18169N = map3;
            } catch (Throwable unused3) {
                c5263b.f18169N = null;
            }
            try {
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject(a.f18321ad);
                Iterator<String> itKeys5 = jSONObjectOptJSONObject8.keys();
                HashMap map5 = new HashMap();
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    HashMap map6 = new HashMap();
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject(next5);
                    Iterator<String> itKeys6 = jSONObjectOptJSONObject9.keys();
                    while (itKeys6.hasNext()) {
                        String next6 = itKeys6.next();
                        map6.put(next6, Integer.valueOf(jSONObjectOptJSONObject9.optInt(next6)));
                    }
                    map5.put(next5, map6);
                }
                c5263b.f18170O = map5;
            } catch (Throwable unused4) {
                c5263b.f18170O = null;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m15167w(String str) {
        this.f18208aa = str;
    }

    /* JADX INFO: renamed from: Q */
    public final String m15190Q() {
        return this.f18208aa;
    }

    /* JADX INFO: renamed from: R */
    public final JSONObject m15191R() {
        return this.f18187aF;
    }

    /* JADX INFO: renamed from: f */
    private void m15131f(JSONObject jSONObject) {
        this.f18187aF = jSONObject;
    }

    /* JADX INFO: renamed from: S */
    public final long m15192S() {
        return this.f18157B;
    }

    /* JADX INFO: renamed from: T */
    public final void m15193T() {
        this.f18157B = 30000L;
    }

    /* JADX INFO: renamed from: bi */
    private long m15109bi() {
        return this.f18245g;
    }

    /* JADX INFO: renamed from: U */
    public final void m15194U() {
        this.f18245g = C4559i.l.f11439a;
    }

    /* JADX INFO: renamed from: bj */
    private String m15110bj() {
        return this.f18246h;
    }

    /* JADX INFO: renamed from: c */
    public final void m15259c(String str) {
        this.f18246h = str;
    }

    /* JADX INFO: renamed from: V */
    public final int m15195V() {
        return this.f18248j;
    }

    /* JADX INFO: renamed from: o */
    private void m15150o(int i) {
        this.f18248j = i;
    }

    /* JADX INFO: renamed from: W */
    public final int m15196W() {
        return this.f18249k;
    }

    /* JADX INFO: renamed from: p */
    private void m15152p(int i) {
        this.f18249k = i;
    }

    /* JADX INFO: renamed from: X */
    public final String m15197X() {
        return this.f18250l;
    }

    /* JADX INFO: renamed from: x */
    private void m15169x(String str) {
        this.f18250l = str;
    }

    /* JADX INFO: renamed from: bk */
    private String m15111bk() {
        return this.f18251m;
    }

    /* JADX INFO: renamed from: y */
    private void m15171y(String str) {
        this.f18251m = str;
    }

    /* JADX INFO: renamed from: Y */
    public final int m15198Y() {
        return this.f18252n;
    }

    /* JADX INFO: renamed from: q */
    private void m15154q(int i) {
        this.f18252n = i;
    }

    /* JADX INFO: renamed from: Z */
    public final int m15199Z() {
        return this.f18253o;
    }

    /* JADX INFO: renamed from: r */
    private void m15156r(int i) {
        this.f18253o = i;
    }

    /* JADX INFO: renamed from: bl */
    private long m15112bl() {
        return this.f18254p;
    }

    /* JADX INFO: renamed from: aa */
    public final void m15229aa() {
        this.f18254p = 5000L;
    }

    /* JADX INFO: renamed from: z */
    private void m15173z(String str) {
        this.f18256r = str;
    }

    /* JADX INFO: renamed from: bm */
    private String m15113bm() {
        return this.f18256r;
    }

    /* JADX INFO: renamed from: ab */
    public final String m15230ab() {
        return this.f18257s;
    }

    /* JADX INFO: renamed from: d */
    public final void m15262d(String str) {
        this.f18257s = str;
    }

    /* JADX INFO: renamed from: ac */
    public final int m15231ac() {
        return this.f18258t;
    }

    /* JADX INFO: renamed from: ad */
    public final void m15232ad() {
        this.f18258t = 50;
    }

    /* JADX INFO: renamed from: ae */
    public final long m15233ae() {
        return this.f18259u;
    }

    /* JADX INFO: renamed from: af */
    public final void m15234af() {
        this.f18259u = 10000L;
    }

    /* JADX INFO: renamed from: ag */
    public final String m15235ag() {
        return this.f18261w;
    }

    /* JADX INFO: renamed from: e */
    public final void m15264e(String str) {
        this.f18261w = str;
    }

    /* JADX INFO: renamed from: ah */
    public final int m15236ah() {
        return this.f18262x;
    }

    /* JADX INFO: renamed from: ai */
    public final void m15237ai() {
        this.f18262x = 50;
    }

    /* JADX INFO: renamed from: aj */
    public final long m15238aj() {
        return this.f18263y;
    }

    /* JADX INFO: renamed from: ak */
    public final void m15239ak() {
        this.f18263y = 10000L;
    }

    /* JADX INFO: renamed from: bn */
    private Map<String, Object> m15114bn() {
        return this.f18242c;
    }

    /* JADX INFO: renamed from: b */
    private void m15100b(Map<String, Object> map) {
        this.f18242c = map;
    }

    /* JADX INFO: renamed from: c */
    private void m15125c(Map<String, C4650bv> map) {
        this.f18167L = map;
    }

    /* JADX INFO: renamed from: a */
    public final C4650bv m15201a(int i) {
        Map<String, C4650bv> map = this.f18167L;
        if (map != null) {
            return map.get(String.valueOf(i));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m15127d(Map<String, C4650bv> map) {
        this.f18168M = map;
    }

    /* JADX INFO: renamed from: f */
    public final C4650bv m15265f(String str) {
        Map<String, C4650bv> map = this.f18168M;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: al */
    public final Map<String, Map<String, Integer>> m15240al() {
        return this.f18169N;
    }

    /* JADX INFO: renamed from: e */
    private void m15128e(Map<String, Map<String, Integer>> map) {
        this.f18169N = map;
    }

    /* JADX INFO: renamed from: am */
    public final Map<String, Map<String, Integer>> m15241am() {
        return this.f18170O;
    }

    /* JADX INFO: renamed from: f */
    private void m15130f(Map<String, Map<String, Integer>> map) {
        this.f18170O = map;
    }

    /* JADX INFO: renamed from: an */
    public final boolean m15242an() {
        return this.f18188aG == 1;
    }

    /* JADX INFO: renamed from: s */
    private void m15158s(int i) {
        this.f18188aG = i;
    }

    /* JADX INFO: renamed from: ao */
    public final boolean m15243ao() {
        return this.f18190aI == 1;
    }

    /* JADX INFO: renamed from: t */
    private void m15160t(int i) {
        this.f18190aI = i;
    }

    /* JADX INFO: renamed from: bo */
    private String m15115bo() {
        return this.f18191aJ;
    }

    /* JADX INFO: renamed from: A */
    private void m15071A(String str) {
        this.f18191aJ = str;
    }

    /* JADX INFO: renamed from: bp */
    private String m15116bp() {
        return this.f18192aK;
    }

    /* JADX INFO: renamed from: B */
    private void m15073B(String str) {
        this.f18192aK = str;
    }

    /* JADX INFO: renamed from: bq */
    private int m15117bq() {
        return this.f18232ay;
    }

    /* JADX INFO: renamed from: u */
    private void m15162u(int i) {
        this.f18232ay = i;
    }

    /* JADX INFO: renamed from: ap */
    public final long m15244ap() {
        return this.f18233az;
    }

    /* JADX INFO: renamed from: b */
    private void m15098b(long j) {
        this.f18233az = j;
    }

    /* JADX INFO: renamed from: aq */
    public final int m15245aq() {
        return this.f18205aX;
    }

    /* JADX INFO: renamed from: v */
    private void m15164v(int i) {
        this.f18205aX = i;
    }

    /* JADX INFO: renamed from: ar */
    public final String m15246ar() {
        return this.f18194aM;
    }

    /* JADX INFO: renamed from: C */
    private void m15075C(String str) {
        this.f18194aM = str;
    }

    /* JADX INFO: renamed from: as */
    public final String m15247as() {
        return this.f18206aY;
    }

    /* JADX INFO: renamed from: D */
    private void m15077D(String str) {
        this.f18206aY = str;
    }

    /* JADX INFO: renamed from: w */
    private void m15166w(int i) {
        this.f18207aZ = i;
    }

    /* JADX INFO: renamed from: at */
    public final JSONObject m15248at() {
        return this.f18195aN;
    }

    /* JADX INFO: renamed from: g */
    private void m15134g(JSONObject jSONObject) {
        this.f18195aN = jSONObject;
    }

    /* JADX INFO: renamed from: au */
    public final int m15249au() {
        return this.f18235ba;
    }

    /* JADX INFO: renamed from: x */
    private void m15168x(int i) {
        this.f18235ba = i;
    }

    /* JADX INFO: renamed from: br */
    private int m15118br() {
        return this.f18196aO;
    }

    /* JADX INFO: renamed from: y */
    private void m15170y(int i) {
        this.f18196aO = i;
    }

    /* JADX INFO: renamed from: bs */
    private String m15119bs() {
        return this.f18198aQ;
    }

    /* JADX INFO: renamed from: E */
    private void m15079E(String str) {
        this.f18198aQ = str;
    }

    /* JADX INFO: renamed from: bt */
    private String m15120bt() {
        return this.f18197aP;
    }

    /* JADX INFO: renamed from: F */
    private void m15081F(String str) {
        this.f18197aP = str;
    }

    /* JADX INFO: renamed from: av */
    public final String m15250av() {
        return this.f18175T;
    }

    /* JADX INFO: renamed from: G */
    private void m15083G(String str) {
        this.f18175T = str;
    }

    /* JADX INFO: renamed from: aw */
    public final int m15251aw() {
        return this.f18177V;
    }

    /* JADX INFO: renamed from: z */
    private void m15172z(int i) {
        this.f18177V = i;
    }

    /* JADX INFO: renamed from: ax */
    public final String m15252ax() {
        return this.f18236bb;
    }

    /* JADX INFO: renamed from: H */
    private void m15085H(String str) {
        this.f18236bb = str;
    }

    /* JADX INFO: renamed from: ay */
    public final boolean m15253ay() {
        return this.f18237bc == 1;
    }

    /* JADX INFO: renamed from: A */
    private void m15070A(int i) {
        this.f18237bc = i;
    }

    /* JADX INFO: renamed from: az */
    public final int m15254az() {
        return this.f18238bd;
    }

    /* JADX INFO: renamed from: B */
    private void m15072B(int i) {
        this.f18238bd = i;
    }

    /* JADX INFO: renamed from: bu */
    private int m15121bu() {
        return this.f18202aU;
    }

    /* JADX INFO: renamed from: C */
    private void m15074C(int i) {
        this.f18202aU = i;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15268g(String str) {
        C4871c c4871c = this.f18239be;
        return c4871c != null && c4871c.m11673a(str);
    }

    /* JADX INFO: renamed from: aA */
    public final int m15207aA() {
        C4871c c4871c = this.f18239be;
        if (c4871c != null) {
            return c4871c.m11675b();
        }
        return 1;
    }

    /* JADX INFO: renamed from: D */
    private void m15076D(int i) {
        this.f18181Z = i;
    }

    /* JADX INFO: renamed from: aB */
    public final int m15208aB() {
        if (this.f18181Z <= 0) {
            C4598c.m8739a();
            this.f18181Z = C4598c.m8765d() ? 3 : 2;
        }
        return this.f18181Z;
    }

    /* JADX INFO: renamed from: bv */
    private long m15122bv() {
        return this.f18209ab;
    }

    /* JADX INFO: renamed from: c */
    private void m15124c(long j) {
        this.f18209ab = j;
    }

    /* JADX INFO: renamed from: aC */
    public final int m15209aC() {
        return this.f18204aW;
    }

    /* JADX INFO: renamed from: E */
    private void m15078E(int i) {
        this.f18204aW = i;
    }

    /* JADX INFO: renamed from: aD */
    public final String m15210aD() {
        return this.f18210ac;
    }

    /* JADX INFO: renamed from: I */
    private void m15086I(String str) {
        this.f18210ac = str;
    }

    /* JADX INFO: renamed from: aE */
    public final String m15211aE() {
        return this.f18211ad;
    }

    /* JADX INFO: renamed from: J */
    private void m15087J(String str) {
        this.f18211ad = str;
    }

    /* JADX INFO: renamed from: aF */
    public final long m15212aF() {
        return this.f18212ae;
    }

    /* JADX INFO: renamed from: aG */
    public final void m15213aG() {
        this.f18212ae = 10000L;
    }

    /* JADX INFO: renamed from: aH */
    public final long m15214aH() {
        return this.f18213af;
    }

    /* JADX INFO: renamed from: aI */
    public final void m15215aI() {
        this.f18213af = 10000L;
    }

    /* JADX INFO: renamed from: aJ */
    public final long m15216aJ() {
        return this.f18214ag;
    }

    /* JADX INFO: renamed from: d */
    private void m15126d(long j) {
        this.f18214ag = j;
    }

    /* JADX INFO: renamed from: aK */
    public final int m15217aK() {
        return this.f18215ah;
    }

    /* JADX INFO: renamed from: F */
    private void m15080F(int i) {
        this.f18215ah = i;
    }

    /* JADX INFO: renamed from: aL */
    public final int m15218aL() {
        return this.f18216ai;
    }

    /* JADX INFO: renamed from: G */
    private void m15082G(int i) {
        this.f18216ai = i;
    }

    /* JADX INFO: renamed from: aM */
    public final int m15219aM() {
        return this.f18221an;
    }

    /* JADX INFO: renamed from: H */
    private void m15084H(int i) {
        this.f18221an = i;
    }

    /* JADX INFO: renamed from: aN */
    public final String m15220aN() {
        return this.f18222ao;
    }

    /* JADX INFO: renamed from: K */
    private void m15088K(String str) {
        this.f18222ao = str;
    }

    /* JADX INFO: renamed from: com.anythink.core.e.b$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final String f18265A = "dna";

        /* JADX INFO: renamed from: B */
        public static final String f18266B = "dna_sw";

        /* JADX INFO: renamed from: C */
        public static final String f18267C = "dna_invl";

        /* JADX INFO: renamed from: D */
        public static final String f18268D = "st";

        /* JADX INFO: renamed from: E */
        public static final String f18269E = "domain_p_mode";

        /* JADX INFO: renamed from: F */
        public static final String f18270F = "al_d_i";

        /* JADX INFO: renamed from: G */
        public static final String f18271G = "open_ns";

        /* JADX INFO: renamed from: H */
        public static final String f18272H = "domain";

        /* JADX INFO: renamed from: I */
        public static final String f18273I = "domain_bck";

        /* JADX INFO: renamed from: J */
        public static final String f18274J = "main_d_timeout";

        /* JADX INFO: renamed from: K */
        public static final String f18275K = "bck_d_timeout";

        /* JADX INFO: renamed from: L */
        public static final String f18276L = "api_hb_intvl";

        /* JADX INFO: renamed from: M */
        public static final String f18277M = "crash_stack_sw";

        /* JADX INFO: renamed from: N */
        public static final String f18278N = "tk_net_mode";

        /* JADX INFO: renamed from: O */
        public static final String f18279O = "strategy_domain_type_key";

        /* JADX INFO: renamed from: P */
        public static final String f18280P = "anr_sw";

        /* JADX INFO: renamed from: Q */
        public static final String f18281Q = "anr_dyna_cb";

        /* JADX INFO: renamed from: R */
        public static final String f18282R = "anr_dyna_cbt";

        /* JADX INFO: renamed from: S */
        public static final String f18283S = "anr_dyna_st";

        /* JADX INFO: renamed from: T */
        public static final String f18284T = "anr_tk_sw";

        /* JADX INFO: renamed from: U */
        public static final String f18285U = "tk_http";

        /* JADX INFO: renamed from: V */
        public static final String f18286V = "tkda_d_new";

        /* JADX INFO: renamed from: W */
        public static final String f18287W = "tk_interval";

        /* JADX INFO: renamed from: X */
        public static final String f18288X = "tk_amount";

        /* JADX INFO: renamed from: Y */
        public static final String f18289Y = "da_interval";

        /* JADX INFO: renamed from: Z */
        public static final String f18290Z = "da_amount";

        /* JADX INFO: renamed from: a */
        public static String f18291a = "pil";

        /* JADX INFO: renamed from: aA */
        private static String f18292aA = "psid_hl";

        /* JADX INFO: renamed from: aB */
        private static String f18293aB = "la_sw";

        /* JADX INFO: renamed from: aC */
        private static String f18294aC = "abtest_id";

        /* JADX INFO: renamed from: aD */
        private static String f18295aD = "crash_sw";

        /* JADX INFO: renamed from: aE */
        private static String f18296aE = "crash_list";

        /* JADX INFO: renamed from: aF */
        private static String f18297aF = "tcp_domain";

        /* JADX INFO: renamed from: aG */
        private static String f18298aG = "tcp_port";

        /* JADX INFO: renamed from: aH */
        private static String f18299aH = "tcp_tk_da_type";

        /* JADX INFO: renamed from: aI */
        private static String f18300aI = "tcp_rate";

        /* JADX INFO: renamed from: aJ */
        private static String f18301aJ = "sy_id";

        /* JADX INFO: renamed from: aK */
        private static String f18302aK = "adx";

        /* JADX INFO: renamed from: aL */
        private static String f18303aL = "req_addr";

        /* JADX INFO: renamed from: aM */
        private static String f18304aM = "bid_addr";

        /* JADX INFO: renamed from: aN */
        private static String f18305aN = "tk_addr";

        /* JADX INFO: renamed from: aO */
        private static String f18306aO = "ol_req_addr";

        /* JADX INFO: renamed from: aP */
        private static String f18307aP = "ofm_data";

        /* JADX INFO: renamed from: aQ */
        private static String f18308aQ = "ccpa_sw";

        /* JADX INFO: renamed from: aR */
        private static String f18309aR = "coppa_sw";

        /* JADX INFO: renamed from: aS */
        private static String f18310aS = "s2s_addr";

        /* JADX INFO: renamed from: aT */
        private static String f18311aT = "cn_req_addr";

        /* JADX INFO: renamed from: aU */
        private static String f18312aU = "cn_bid_addr";

        /* JADX INFO: renamed from: aV */
        private static String f18313aV = "cn_tk_addr";

        /* JADX INFO: renamed from: aW */
        private static String f18314aW = "cn_ol_req_addr";

        /* JADX INFO: renamed from: aX */
        private static String f18315aX = "show_delay_url";

        /* JADX INFO: renamed from: aY */
        private static String f18316aY = "show_delay_text";

        /* JADX INFO: renamed from: aZ */
        private static String f18317aZ = "store_wakup";

        /* JADX INFO: renamed from: aa */
        public static final String f18318aa = "tk_rt_t_ft";

        /* JADX INFO: renamed from: ab */
        public static final String f18319ab = "tk_smp_t_ft";

        /* JADX INFO: renamed from: ac */
        public static final String f18320ac = "da_rt_keys_ft";

        /* JADX INFO: renamed from: ad */
        public static final String f18321ad = "da_smp_keys_ft";

        /* JADX INFO: renamed from: ae */
        private static String f18322ae = "scet";

        /* JADX INFO: renamed from: af */
        private static String f18323af = "req_ver";

        /* JADX INFO: renamed from: ag */
        private static String f18324ag = "api_hf_req_int";

        /* JADX INFO: renamed from: ah */
        private static String f18325ah = "bid_i_sw";

        /* JADX INFO: renamed from: ai */
        private static String f18326ai = "gdpr_sdcs";

        /* JADX INFO: renamed from: aj */
        private static String f18327aj = "gdpr_so";

        /* JADX INFO: renamed from: ak */
        private static String f18328ak = "gdpr_nu";

        /* JADX INFO: renamed from: al */
        private static String f18329al = "gdpr_a";

        /* JADX INFO: renamed from: am */
        private static String f18330am = "gdpr_ia";

        /* JADX INFO: renamed from: an */
        private static String f18331an = "gdpr_pre_sw";

        /* JADX INFO: renamed from: ao */
        private static String f18332ao = "pl_n";

        /* JADX INFO: renamed from: ap */
        private static String f18333ap = "upid";

        /* JADX INFO: renamed from: aq */
        private static String f18334aq = "logger";

        /* JADX INFO: renamed from: ar */
        private static String f18335ar = "tk_address";

        /* JADX INFO: renamed from: as */
        private static String f18336as = "da_address";

        /* JADX INFO: renamed from: at */
        private static String f18337at = "n_psid_tm";

        /* JADX INFO: renamed from: au */
        private static String f18338au = "c_a";

        /* JADX INFO: renamed from: av */
        private static String f18339av = "n_l";

        /* JADX INFO: renamed from: aw */
        private static String f18340aw = "preinit";

        /* JADX INFO: renamed from: ax */
        private static String f18341ax = "nw_eu_def";

        /* JADX INFO: renamed from: ay */
        private static String f18342ay = "t_c";

        /* JADX INFO: renamed from: az */
        private static String f18343az = "data_level";

        /* JADX INFO: renamed from: b */
        public static String f18344b = "tk_rt_sp_ft";

        /* JADX INFO: renamed from: ba */
        private static String f18345ba = "admob_m_sw";

        /* JADX INFO: renamed from: bb */
        private static String f18346bb = "admob_init";

        /* JADX INFO: renamed from: bc */
        private static String f18347bc = "smart_wf_addr";

        /* JADX INFO: renamed from: bd */
        private static String f18348bd = "pl_st_addr";

        /* JADX INFO: renamed from: be */
        private static String f18349be = "app_sp_close";

        /* JADX INFO: renamed from: bf */
        private static String f18350bf = "mm_tk_sw";

        /* JADX INFO: renamed from: bg */
        private static String f18351bg = "adx_lc_sw";

        /* JADX INFO: renamed from: bh */
        private static String f18352bh = "om_a";

        /* JADX INFO: renamed from: bi */
        private static String f18353bi = "om_js";

        /* JADX INFO: renamed from: bj */
        private static String f18354bj = "om_c";

        /* JADX INFO: renamed from: bk */
        private static final String f18355bk = "addr_st";

        /* JADX INFO: renamed from: bl */
        private static final String f18356bl = "domain";

        /* JADX INFO: renamed from: bm */
        private static final String f18357bm = "domain_p";

        /* JADX INFO: renamed from: bn */
        private static final String f18358bn = "wv_c_sw";

        /* JADX INFO: renamed from: bo */
        private static final String f18359bo = "adx_sdk_dl";

        /* JADX INFO: renamed from: bp */
        private static final String f18360bp = "domain_http";

        /* JADX INFO: renamed from: c */
        public static String f18361c = "da_rt_sp_ft";

        /* JADX INFO: renamed from: d */
        public static String f18362d = "lrqf_interval";

        /* JADX INFO: renamed from: e */
        public static String f18363e = "a_c";

        /* JADX INFO: renamed from: f */
        public static String f18364f = "upd_alg";

        /* JADX INFO: renamed from: g */
        public static String f18365g = "device_perf_sw";

        /* JADX INFO: renamed from: h */
        public static String f18366h = "at_a_cg";

        /* JADX INFO: renamed from: i */
        public static String f18367i = "at_a_re";

        /* JADX INFO: renamed from: j */
        public static String f18368j = "at_a_rc";

        /* JADX INFO: renamed from: k */
        public static String f18369k = "s_p_data";

        /* JADX INFO: renamed from: l */
        public static String f18370l = "nw_ext";

        /* JADX INFO: renamed from: m */
        public static String f18371m = "sens_sw";

        /* JADX INFO: renamed from: n */
        public static String f18372n = "adx_getimgwh_sw";

        /* JADX INFO: renamed from: o */
        public static String f18373o = "nw_st";

        /* JADX INFO: renamed from: p */
        public static String f18374p = "job";

        /* JADX INFO: renamed from: q */
        public static String f18375q = "pub_st";

        /* JADX INFO: renamed from: r */
        public static String f18376r = "pil_fu";

        /* JADX INFO: renamed from: s */
        public static String f18377s = "pil_int";

        /* JADX INFO: renamed from: t */
        public static String f18378t = "wx_app_openid";

        /* JADX INFO: renamed from: u */
        public static String f18379u = "lrqf_interval_v2";

        /* JADX INFO: renamed from: v */
        public static String f18380v = "nw_f_s";

        /* JADX INFO: renamed from: w */
        public static String f18381w = "a_i_mode";

        /* JADX INFO: renamed from: x */
        public static String f18382x = "fd_s_sw";

        /* JADX INFO: renamed from: y */
        public static String f18383y = "d_r_ls";

        /* JADX INFO: renamed from: z */
        public static String f18384z = "td_sds";
    }

    /* JADX INFO: renamed from: h */
    private void m15137h(JSONObject jSONObject) {
        this.f18183aB = jSONObject;
    }

    /* JADX INFO: renamed from: aO */
    public final JSONObject m15221aO() {
        return this.f18183aB;
    }

    /* JADX INFO: renamed from: bw */
    private boolean m15123bw() {
        return this.f18189aH;
    }

    /* JADX INFO: renamed from: a */
    private void m15096a(boolean z) {
        this.f18189aH = z;
    }

    /* JADX INFO: renamed from: aP */
    public final String m15222aP() {
        return this.f18193aL;
    }

    /* JADX INFO: renamed from: L */
    private void m15089L(String str) {
        this.f18193aL = str;
    }

    /* JADX INFO: renamed from: g */
    private static void m15133g(Map<String, Object> map) {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        boolean z = false;
        boolean z2 = c5263bM15374b != null && c5263bM15374b.f18252n == 1;
        boolean z3 = c5263bM15374b != null && c5263bM15374b.f18159D == 1;
        C4571u c4571uM8354a = C4571u.m8354a(C4569s.m8182b().m8317g());
        map.put("gdpr_consent", Boolean.valueOf(c4571uM8354a.m8365c()));
        map.put("is_eu", Boolean.valueOf(z2));
        if (!c5263bM15374b.f18234b ? c4571uM8354a.m8357a() != 2 || (c5263bM15374b.f18252n != 0 && !z3) : c4571uM8354a.m8357a() != 2) {
            z = true;
        }
        map.put("need_set_gdpr", Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: aQ */
    public static boolean m15097aQ() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        boolean z = c5263bM15374b != null && c5263bM15374b.f18159D == 1;
        C4571u c4571uM8354a = C4571u.m8354a(C4569s.m8182b().m8317g());
        if (c5263bM15374b.f18234b) {
            if (c4571uM8354a.m8357a() == 2) {
                return false;
            }
        } else if (c4571uM8354a.m8357a() == 2 && (c5263bM15374b.f18252n == 0 || z)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: aR */
    public final boolean m15223aR() {
        return (this.f18234b || this.f18235ba == 1) ? false : true;
    }

    /* JADX INFO: renamed from: aT */
    public final int m15225aT() {
        return this.f18217aj;
    }

    /* JADX INFO: renamed from: c */
    public final void m15258c(int i) {
        this.f18217aj = i;
    }

    /* JADX INFO: renamed from: aU */
    public final int m15226aU() {
        return this.f18218ak;
    }

    /* JADX INFO: renamed from: d */
    public final void m15261d(int i) {
        this.f18218ak = i;
    }

    /* JADX INFO: renamed from: aV */
    public final C4538b m15227aV() {
        return this.f18219al;
    }

    /* JADX INFO: renamed from: a */
    public final void m15203a(C4538b c4538b) {
        this.f18219al = c4538b;
    }

    /* JADX INFO: renamed from: aW */
    public final List<C4537a> m15228aW() {
        return this.f18220am;
    }

    /* JADX INFO: renamed from: a */
    public final void m15206a(List<C4537a> list) {
        this.f18220am = list;
    }

    /* JADX INFO: renamed from: aS */
    public final boolean m15224aS() {
        return this.f18247i + this.f18245g <= System.currentTimeMillis();
    }
}
