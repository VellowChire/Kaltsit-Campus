package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5273l;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bw */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4651bw {

    /* JADX INFO: renamed from: X */
    public static final String f12891X = "ofm_tid_key";

    /* JADX INFO: renamed from: Y */
    public static final int f12892Y = 1;

    /* JADX INFO: renamed from: Z */
    public static final int f12893Z = 2;

    /* JADX INFO: renamed from: aA */
    public static final int f12894aA = 0;

    /* JADX INFO: renamed from: aB */
    public static final int f12895aB = 1;

    /* JADX INFO: renamed from: aC */
    public static final int f12896aC = 2;

    /* JADX INFO: renamed from: aD */
    public static final int f12897aD = 8;

    /* JADX INFO: renamed from: aE */
    public static final int f12898aE = 9;

    /* JADX INFO: renamed from: aF */
    public static final int f12899aF = 10;

    /* JADX INFO: renamed from: aG */
    public static final int f12900aG = 11;

    /* JADX INFO: renamed from: aH */
    public static final int f12901aH = 3;

    /* JADX INFO: renamed from: aI */
    public static final int f12902aI = 12;

    /* JADX INFO: renamed from: aJ */
    public static final int f12903aJ = 13;

    /* JADX INFO: renamed from: aK */
    public static final int f12904aK = 4;

    /* JADX INFO: renamed from: aL */
    public static final int f12905aL = 5;

    /* JADX INFO: renamed from: aM */
    public static final int f12906aM = 8;

    /* JADX INFO: renamed from: aN */
    public static final int f12907aN = 5;

    /* JADX INFO: renamed from: aO */
    public static final int f12908aO = 6;

    /* JADX INFO: renamed from: aP */
    public static final int f12909aP = 7;

    /* JADX INFO: renamed from: aQ */
    public static final String f12910aQ = "0";

    /* JADX INFO: renamed from: aR */
    public static final String f12911aR = "1";

    /* JADX INFO: renamed from: aS */
    public static final String f12912aS = "2";

    /* JADX INFO: renamed from: aT */
    public static final String f12913aT = "3";

    /* JADX INFO: renamed from: aU */
    public static final String f12914aU = "4";

    /* JADX INFO: renamed from: aV */
    public static final String f12915aV = "50";

    /* JADX INFO: renamed from: aa */
    public static final int f12916aa = 3;

    /* JADX INFO: renamed from: ab */
    public static final int f12917ab = 4;

    /* JADX INFO: renamed from: ac */
    public static final int f12918ac = 5;

    /* JADX INFO: renamed from: ad */
    public static final int f12919ad = 6;

    /* JADX INFO: renamed from: ae */
    public static final int f12920ae = 7;

    /* JADX INFO: renamed from: af */
    public static final int f12921af = 8;

    /* JADX INFO: renamed from: ag */
    public static final int f12922ag = 9;

    /* JADX INFO: renamed from: ah */
    public static final int f12923ah = 10;

    /* JADX INFO: renamed from: ai */
    public static final int f12924ai = 11;

    /* JADX INFO: renamed from: aj */
    public static final int f12925aj = 18;

    /* JADX INFO: renamed from: ak */
    public static final int f12926ak = 21;

    /* JADX INFO: renamed from: al */
    public static final int f12927al = 25;

    /* JADX INFO: renamed from: am */
    public static final int f12928am = 26;

    /* JADX INFO: renamed from: an */
    public static final int f12929an = 27;

    /* JADX INFO: renamed from: ao */
    public static final int f12930ao = 28;

    /* JADX INFO: renamed from: ap */
    public static final int f12931ap = 29;

    /* JADX INFO: renamed from: aq */
    public static final int f12932aq = 30;

    /* JADX INFO: renamed from: ar */
    public static final int f12933ar = 31;

    /* JADX INFO: renamed from: as */
    public static final int f12934as = 32;

    /* JADX INFO: renamed from: at */
    public static final int f12935at = 33;

    /* JADX INFO: renamed from: au */
    public static final int f12936au = 34;

    /* JADX INFO: renamed from: av */
    public static final int f12937av = 35;

    /* JADX INFO: renamed from: aw */
    public static final int f12938aw = 36;

    /* JADX INFO: renamed from: ax */
    public static final int f12939ax = 37;

    /* JADX INFO: renamed from: ay */
    public static final int f12940ay = 38;

    /* JADX INFO: renamed from: az */
    public static final int f12941az = 39;

    /* JADX INFO: renamed from: a */
    private String f12942a;

    /* JADX INFO: renamed from: aW */
    protected String f12943aW;

    /* JADX INFO: renamed from: aX */
    protected String f12944aX;

    /* JADX INFO: renamed from: aY */
    protected String f12945aY;

    /* JADX INFO: renamed from: aZ */
    protected String f12946aZ;

    /* JADX INFO: renamed from: b */
    private String f12947b;

    /* JADX INFO: renamed from: ba */
    public String f12948ba;

    /* JADX INFO: renamed from: bb */
    public int f12949bb;

    /* JADX INFO: renamed from: bc */
    public int f12950bc;

    /* JADX INFO: renamed from: bd */
    protected String f12951bd;

    /* JADX INFO: renamed from: be */
    protected int f12952be;

    /* JADX INFO: renamed from: bf */
    protected int f12953bf;

    /* JADX INFO: renamed from: bg */
    protected int f12954bg;

    /* JADX INFO: renamed from: bh */
    protected Map<Integer, Integer> f12955bh = new ConcurrentHashMap();

    /* JADX INFO: renamed from: bi */
    protected int f12956bi = -1;

    /* JADX INFO: renamed from: c */
    private int f12957c;

    /* JADX INFO: renamed from: d */
    private JSONObject f12958d;

    /* JADX INFO: renamed from: e */
    private int f12959e;

    /* JADX INFO: renamed from: f */
    private Object f12960f;

    /* JADX INFO: renamed from: g */
    private JSONObject f12961g;

    /* JADX INFO: renamed from: h */
    private String f12962h;

    /* JADX INFO: renamed from: i */
    private String f12963i;

    /* JADX INFO: renamed from: b */
    public final void m9542b(int i, int i2) {
        Map<Integer, Integer> map = this.f12955bh;
        if (map != null) {
            map.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    /* JADX INFO: renamed from: aD */
    public final JSONObject m9521aD() {
        return this.f12961g;
    }

    /* JADX INFO: renamed from: a */
    public final void m9520a(JSONObject jSONObject) {
        this.f12961g = jSONObject;
    }

    /* JADX INFO: renamed from: aE */
    public final Object m9522aE() {
        return this.f12960f;
    }

    /* JADX INFO: renamed from: a */
    public final void m9519a(Object obj) {
        this.f12960f = obj;
    }

    /* JADX INFO: renamed from: aq */
    public final void m9537aq(int i) {
        this.f12959e = i;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m9500a() {
        return this.f12958d;
    }

    /* JADX INFO: renamed from: b */
    public final void m9543b(JSONObject jSONObject) {
        this.f12958d = jSONObject;
    }

    /* JADX INFO: renamed from: aF */
    public final String m9523aF() {
        return this.f12962h;
    }

    /* JADX INFO: renamed from: E */
    public final void m9509E(String str) {
        this.f12962h = str;
    }

    /* JADX INFO: renamed from: aG */
    public final int m9524aG() {
        return this.f12957c;
    }

    /* JADX INFO: renamed from: ar */
    public final void m9538ar(int i) {
        this.f12957c = i;
    }

    /* JADX INFO: renamed from: F */
    public final void m9510F(String str) {
        this.f12942a = str;
    }

    /* JADX INFO: renamed from: G */
    public final void m9511G(String str) {
        this.f12947b = str;
    }

    /* JADX INFO: renamed from: aH */
    public final String m9525aH() {
        return this.f12942a;
    }

    /* JADX INFO: renamed from: aI */
    public final String m9526aI() {
        return this.f12947b;
    }

    /* JADX INFO: renamed from: as */
    public final void m9539as(int i) {
        this.f12954bg = i;
    }

    /* JADX INFO: renamed from: b */
    private int m9503b() {
        return this.f12954bg;
    }

    /* JADX INFO: renamed from: c */
    private int m9505c() {
        return this.f12952be;
    }

    /* JADX INFO: renamed from: aJ */
    public final void m9527aJ() {
        this.f12952be = 1;
    }

    /* JADX INFO: renamed from: aK */
    public final int m9528aK() {
        return this.f12953bf;
    }

    /* JADX INFO: renamed from: at */
    public final void m9540at(int i) {
        this.f12953bf = i;
    }

    /* JADX INFO: renamed from: aL */
    public final String m9529aL() {
        return this.f12951bd;
    }

    /* JADX INFO: renamed from: H */
    public final void m9512H(String str) {
        this.f12951bd = str;
    }

    /* JADX INFO: renamed from: d */
    private String m9506d() {
        return this.f12948ba;
    }

    /* JADX INFO: renamed from: a */
    private void m9502a(String str) {
        this.f12948ba = str;
    }

    /* JADX INFO: renamed from: e */
    private int m9507e() {
        return this.f12949bb;
    }

    /* JADX INFO: renamed from: a */
    private void m9501a(int i) {
        this.f12949bb = i;
    }

    /* JADX INFO: renamed from: f */
    private int m9508f() {
        return this.f12950bc;
    }

    /* JADX INFO: renamed from: b */
    private void m9504b(int i) {
        this.f12950bc = i;
    }

    /* JADX INFO: renamed from: aM */
    public final int m9530aM() {
        return this.f12956bi;
    }

    /* JADX INFO: renamed from: au */
    public final void m9541au(int i) {
        this.f12956bi = i;
    }

    /* JADX INFO: renamed from: aN */
    public final String m9531aN() {
        return this.f12946aZ;
    }

    /* JADX INFO: renamed from: I */
    public final void m9513I(String str) {
        this.f12946aZ = str;
    }

    /* JADX INFO: renamed from: aO */
    public final String m9532aO() {
        return this.f12943aW;
    }

    /* JADX INFO: renamed from: J */
    public final void m9514J(String str) {
        this.f12943aW = str;
    }

    /* JADX INFO: renamed from: aP */
    public final String m9533aP() {
        return this.f12944aX;
    }

    /* JADX INFO: renamed from: K */
    public final void m9515K(String str) {
        this.f12944aX = str;
    }

    /* JADX INFO: renamed from: aQ */
    public final String m9534aQ() {
        return this.f12945aY;
    }

    /* JADX INFO: renamed from: aR */
    public final String m9535aR() {
        String str = this.f12945aY;
        str.hashCode();
        switch (str) {
            case "0":
                return "native";
            case "1":
                return "reward";
            case "2":
                return "banner";
            case "3":
                return "inter";
            case "4":
                return MediationConstant.RIT_TYPE_SPLASH;
            case "50":
                return "media_video";
            default:
                return "none";
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m9516L(String str) {
        this.f12945aY = str;
    }

    /* JADX INFO: renamed from: O */
    public JSONObject mo9518O(int i) {
        Integer num;
        JSONObject jSONObject = new JSONObject();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            jSONObject.put(C4902f.f15221br, sb.toString());
            jSONObject.put("type", i);
            jSONObject.put(C4902f.f15217bn, this.f12943aW);
            jSONObject.put("req_id", this.f12944aX);
            if (!TextUtils.isEmpty(this.f12945aY)) {
                jSONObject.put("format", Integer.parseInt(this.f12945aY));
            }
            jSONObject.put("ps_id", C4569s.m8182b().m8338r());
            String strM8318g = C4569s.m8182b().m8318g(this.f12943aW);
            if (!TextUtils.isEmpty(strM8318g)) {
                jSONObject.put("sessionid", strM8318g);
            }
            int i2 = this.f12956bi;
            if (i2 != -1) {
                jSONObject.put("traffic_group_id", i2);
            }
            if (this.f12954bg == 1) {
                jSONObject.put("ofm_tid", this.f12953bf);
                jSONObject.put("ofm_system", this.f12952be);
                jSONObject.put(C4902f.f15111N, this.f12954bg);
            }
            jSONObject.put("asid", this.f12946aZ);
            jSONObject.put(C5273l.a.f18651T, this.f12942a);
            jSONObject.put(C4902f.f15160aj, this.f12947b);
            JSONObject jSONObject2 = this.f12958d;
            if (jSONObject2 != null) {
                jSONObject.put(C5273l.a.f18685aa, jSONObject2);
            }
            int i3 = this.f12959e;
            if (i3 > 0) {
                jSONObject.put("wf2_mode", i3);
            }
            JSONObject jSONObject3 = this.f12961g;
            if (jSONObject3 != null) {
                jSONObject.put("adap_c", jSONObject3);
            }
            if (!TextUtils.isEmpty(this.f12962h)) {
                jSONObject.put("x_c", new JSONArray(this.f12962h));
            }
            if (!TextUtils.isEmpty(m9536aS())) {
                jSONObject.put("o_r", m9536aS());
            }
            Map<Integer, Integer> map = this.f12955bh;
            if (map != null && !map.isEmpty() && (num = this.f12955bh.get(Integer.valueOf(i))) != null && num.intValue() > 0) {
                jSONObject.put("smp_rate", num);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: aS */
    public final String m9536aS() {
        if (TextUtils.isEmpty(this.f12963i)) {
            return this.f12944aX;
        }
        return this.f12963i;
    }

    /* JADX INFO: renamed from: M */
    public final void m9517M(String str) {
        this.f12963i = str;
    }
}
