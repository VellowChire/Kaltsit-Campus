package com.ubix.ssp.p1504ad.p1508d;

import android.graphics.Rect;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.accs.common.Constants;
import java.math.BigDecimal;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.l */
/* JADX INFO: loaded from: classes7.dex */
public class C23168l {

    /* JADX INFO: renamed from: B */
    private boolean f71934B;

    /* JADX INFO: renamed from: y */
    private a f71986y;

    /* JADX INFO: renamed from: a */
    private boolean f71959a = true;

    /* JADX INFO: renamed from: b */
    private boolean f71961b = false;

    /* JADX INFO: renamed from: c */
    private boolean f71963c = false;

    /* JADX INFO: renamed from: d */
    private int f71965d = 0;

    /* JADX INFO: renamed from: e */
    private int f71966e = 3;

    /* JADX INFO: renamed from: f */
    private int f71967f = 0;

    /* JADX INFO: renamed from: g */
    private double f71968g = 3.0d;

    /* JADX INFO: renamed from: h */
    private double f71969h = 0.2d;

    /* JADX INFO: renamed from: i */
    private int f71970i = 1;

    /* JADX INFO: renamed from: j */
    private int f71971j = 0;

    /* JADX INFO: renamed from: k */
    private String f71972k = "";

    /* JADX INFO: renamed from: l */
    private boolean f71973l = false;

    /* JADX INFO: renamed from: m */
    private int f71974m = 2;

    /* JADX INFO: renamed from: n */
    private boolean f71975n = true;

    /* JADX INFO: renamed from: o */
    private int f71976o = 30;

    /* JADX INFO: renamed from: p */
    private int f71977p = 150;

    /* JADX INFO: renamed from: q */
    private int f71978q = 0;

    /* JADX INFO: renamed from: r */
    private boolean f71979r = false;

    /* JADX INFO: renamed from: s */
    private double f71980s = 0.2d;

    /* JADX INFO: renamed from: t */
    private int f71981t = 35;

    /* JADX INFO: renamed from: u */
    private String f71982u = "";

    /* JADX INFO: renamed from: v */
    private String f71983v = "";

    /* JADX INFO: renamed from: w */
    private boolean f71984w = false;

    /* JADX INFO: renamed from: x */
    private boolean f71985x = false;

    /* JADX INFO: renamed from: z */
    private int f71987z = 0;

    /* JADX INFO: renamed from: A */
    private int f71933A = 0;

    /* JADX INFO: renamed from: C */
    private boolean f71935C = false;

    /* JADX INFO: renamed from: D */
    private int f71936D = 0;

    /* JADX INFO: renamed from: E */
    private boolean f71937E = true;

    /* JADX INFO: renamed from: F */
    private boolean f71938F = false;

    /* JADX INFO: renamed from: G */
    private int f71939G = 100;

    /* JADX INFO: renamed from: H */
    private int f71940H = 0;

    /* JADX INFO: renamed from: I */
    private int[] f71941I = {35, 35};

    /* JADX INFO: renamed from: J */
    private int f71942J = 5000;

    /* JADX INFO: renamed from: K */
    private boolean f71943K = false;

    /* JADX INFO: renamed from: L */
    private boolean f71944L = false;

    /* JADX INFO: renamed from: M */
    private int f71945M = 100;

    /* JADX INFO: renamed from: N */
    private int f71946N = -1;

    /* JADX INFO: renamed from: O */
    private int f71947O = 50;

    /* JADX INFO: renamed from: P */
    private int f71948P = 0;

    /* JADX INFO: renamed from: Q */
    private int f71949Q = 5;

    /* JADX INFO: renamed from: R */
    private boolean f71950R = true;

    /* JADX INFO: renamed from: S */
    private int f71951S = 1;

    /* JADX INFO: renamed from: T */
    private double f71952T = 1.0d;

    /* JADX INFO: renamed from: U */
    private int f71953U = 0;

    /* JADX INFO: renamed from: V */
    private int f71954V = -999;

    /* JADX INFO: renamed from: W */
    private String f71955W = "";

    /* JADX INFO: renamed from: X */
    private boolean f71956X = true;

    /* JADX INFO: renamed from: Y */
    private int f71957Y = 0;

    /* JADX INFO: renamed from: Z */
    private int f71958Z = -1;

    /* JADX INFO: renamed from: a0 */
    private int f71960a0 = 1;

    /* JADX INFO: renamed from: b0 */
    private int f71962b0 = 90;

    /* JADX INFO: renamed from: c0 */
    private int f71964c0 = 5;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.d.l$a */
    public class a {

        /* JADX INFO: renamed from: a */
        private boolean f71988a;

        /* JADX INFO: renamed from: c */
        private String f71990c;

        /* JADX INFO: renamed from: e */
        private boolean f71992e;

        /* JADX INFO: renamed from: f */
        private int f71993f;

        /* JADX INFO: renamed from: g */
        private int f71994g;

        /* JADX INFO: renamed from: b */
        private int f71989b = 1;

        /* JADX INFO: renamed from: d */
        private int f71991d = 5;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public int m79134a() {
            return this.f71991d;
        }

        /* JADX INFO: renamed from: b */
        public int m79135b() {
            return this.f71994g;
        }

        /* JADX INFO: renamed from: c */
        public int m79136c() {
            return this.f71989b;
        }

        /* JADX INFO: renamed from: d */
        public int m79137d() {
            return this.f71993f;
        }

        /* JADX INFO: renamed from: e */
        public String m79138e() {
            return this.f71990c;
        }

        /* JADX INFO: renamed from: f */
        public boolean m79139f() {
            return this.f71992e;
        }

        /* JADX INFO: renamed from: g */
        public boolean m79140g() {
            return this.f71988a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m79141h() {
            int i = this.f71989b;
            return i >= 1 && i <= 3;
        }
    }

    /* JADX INFO: renamed from: A */
    public int m79023A() {
        return this.f71942J;
    }

    /* JADX INFO: renamed from: A */
    public void m79024A(int i) {
        int i2 = 30;
        if (i <= 30) {
            i2 = 3;
            if (i >= 3) {
                this.f71964c0 = i;
                return;
            }
        }
        this.f71964c0 = i2;
    }

    /* JADX INFO: renamed from: B */
    public double m79025B() {
        return new BigDecimal(this.f71968g).setScale(3, 4).doubleValue();
    }

    /* JADX INFO: renamed from: B */
    public void m79026B(int i) {
        this.f71949Q = i;
    }

    /* JADX INFO: renamed from: C */
    public int m79027C() {
        return this.f71977p;
    }

    /* JADX INFO: renamed from: C */
    public void m79028C(int i) {
        this.f71960a0 = i;
    }

    /* JADX INFO: renamed from: D */
    public int m79029D() {
        return this.f71978q;
    }

    /* JADX INFO: renamed from: E */
    public int m79030E() {
        return this.f71940H;
    }

    /* JADX INFO: renamed from: F */
    public int m79031F() {
        return this.f71965d;
    }

    /* JADX INFO: renamed from: G */
    public int m79032G() {
        return this.f71966e;
    }

    /* JADX INFO: renamed from: H */
    public int m79033H() {
        return this.f71964c0;
    }

    /* JADX INFO: renamed from: I */
    public int m79034I() {
        return this.f71949Q;
    }

    /* JADX INFO: renamed from: J */
    public double m79035J() {
        return new BigDecimal(this.f71969h).setScale(3, 4).doubleValue();
    }

    /* JADX INFO: renamed from: K */
    public int m79036K() {
        return this.f71960a0;
    }

    /* JADX INFO: renamed from: L */
    public boolean m79037L() {
        return this.f71956X;
    }

    /* JADX INFO: renamed from: M */
    public boolean m79038M() {
        return this.f71979r;
    }

    /* JADX INFO: renamed from: N */
    public boolean m79039N() {
        return this.f71944L;
    }

    /* JADX INFO: renamed from: O */
    public boolean m79040O() {
        return this.f71985x;
    }

    /* JADX INFO: renamed from: P */
    public boolean m79041P() {
        return this.f71984w;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m79042Q() {
        return this.f71938F;
    }

    /* JADX INFO: renamed from: R */
    public boolean m79043R() {
        return this.f71950R;
    }

    /* JADX INFO: renamed from: S */
    public boolean m79044S() {
        a aVar = this.f71986y;
        if (aVar != null) {
            return aVar.m79140g();
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public boolean m79045T() {
        return this.f71943K;
    }

    /* JADX INFO: renamed from: U */
    public boolean m79046U() {
        return this.f71959a;
    }

    /* JADX INFO: renamed from: V */
    public boolean m79047V() {
        return this.f71973l;
    }

    /* JADX INFO: renamed from: W */
    public double m79048W() {
        return this.f71952T;
    }

    /* JADX INFO: renamed from: a */
    public void m79049a(double d) {
        this.f71952T = d;
    }

    /* JADX INFO: renamed from: a */
    public void m79050a(int i) {
        this.f71974m = i;
    }

    /* JADX INFO: renamed from: a */
    public void m79051a(String str) {
        this.f71972k = str;
    }

    /* JADX INFO: renamed from: a */
    public void m79052a(boolean z) {
        this.f71934B = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m79053a() {
        return this.f71935C;
    }

    /* JADX INFO: renamed from: b */
    public void m79054b(double d) {
        this.f71980s = d;
    }

    /* JADX INFO: renamed from: b */
    public void m79055b(int i) {
        this.f71976o = i;
    }

    /* JADX INFO: renamed from: b */
    public void m79056b(String str) {
        this.f71983v = str;
    }

    /* JADX INFO: renamed from: b */
    public void m79057b(boolean z) {
        this.f71956X = z;
    }

    /* JADX INFO: renamed from: b */
    public boolean m79058b() {
        return this.f71934B;
    }

    /* JADX INFO: renamed from: c */
    public int m79059c() {
        return this.f71974m;
    }

    /* JADX INFO: renamed from: c */
    public void m79060c(double d) {
        this.f71968g = d;
    }

    /* JADX INFO: renamed from: c */
    public void m79061c(int i) {
        this.f71987z = i;
    }

    /* JADX INFO: renamed from: c */
    public void m79062c(String str) {
        this.f71982u = str;
    }

    /* JADX INFO: renamed from: c */
    public void m79063c(boolean z) {
        this.f71979r = z;
    }

    /* JADX INFO: renamed from: d */
    public int m79064d() {
        return this.f71976o;
    }

    /* JADX INFO: renamed from: d */
    public void m79065d(double d) {
        this.f71969h = d;
    }

    /* JADX INFO: renamed from: d */
    public void m79066d(int i) {
        this.f71933A = i;
    }

    /* JADX INFO: renamed from: d */
    public void m79067d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f71986y = new a();
            if (jSONObject.has("enable")) {
                this.f71986y.f71988a = jSONObject.optBoolean("enable");
            }
            if (jSONObject.has("style")) {
                this.f71986y.f71989b = jSONObject.optInt("style");
            }
            if (jSONObject.has("url")) {
                this.f71986y.f71990c = jSONObject.optString("url");
            }
            if (jSONObject.has("duration")) {
                this.f71986y.f71991d = jSONObject.optInt("duration");
            }
            if (jSONObject.has("clickable")) {
                this.f71986y.f71992e = jSONObject.optBoolean("clickable");
            }
            if (jSONObject.has(Constants.KEY_TIMES)) {
                this.f71986y.f71993f = jSONObject.optInt(Constants.KEY_TIMES);
            }
            if (jSONObject.has("interval")) {
                this.f71986y.f71994g = jSONObject.optInt("interval");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m79068d(boolean z) {
        this.f71944L = z;
    }

    /* JADX INFO: renamed from: e */
    public int m79069e() {
        return this.f71987z;
    }

    /* JADX INFO: renamed from: e */
    public void m79070e(int i) {
        this.f71936D = i;
    }

    /* JADX INFO: renamed from: e */
    public void m79071e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length > 0) {
                int[] iArr = new int[strArrSplit.length];
                for (int i = 0; i < strArrSplit.length; i++) {
                    iArr[i] = Integer.parseInt(strArrSplit[i]);
                }
                this.f71941I = iArr;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m79072e(boolean z) {
        this.f71985x = z;
    }

    /* JADX INFO: renamed from: f */
    public int m79073f() {
        return this.f71933A;
    }

    /* JADX INFO: renamed from: f */
    public void m79074f(int i) {
        this.f71939G = i;
    }

    /* JADX INFO: renamed from: f */
    public void m79075f(String str) {
        this.f71955W = str;
    }

    /* JADX INFO: renamed from: f */
    public void m79076f(boolean z) {
        this.f71984w = z;
    }

    /* JADX INFO: renamed from: g */
    public int m79077g() {
        return this.f71936D;
    }

    /* JADX INFO: renamed from: g */
    public void m79078g(int i) {
        this.f71957Y = i;
    }

    /* JADX INFO: renamed from: g */
    public void m79079g(boolean z) {
        this.f71937E = z;
    }

    /* JADX INFO: renamed from: h */
    public int m79080h() {
        return this.f71939G;
    }

    /* JADX INFO: renamed from: h */
    public void m79081h(int i) {
        this.f71948P = i;
    }

    /* JADX INFO: renamed from: h */
    public void m79082h(boolean z) {
        this.f71938F = z;
    }

    /* JADX INFO: renamed from: i */
    public int m79083i() {
        return this.f71948P;
    }

    /* JADX INFO: renamed from: i */
    public void m79084i(int i) {
        this.f71945M = i;
    }

    /* JADX INFO: renamed from: i */
    public void m79085i(boolean z) {
        this.f71950R = z;
    }

    /* JADX INFO: renamed from: j */
    public float m79086j() {
        return (100 - this.f71947O) / 100.0f;
    }

    /* JADX INFO: renamed from: j */
    public void m79087j(int i) {
        this.f71946N = i;
    }

    /* JADX INFO: renamed from: j */
    public void m79088j(boolean z) {
        this.f71975n = z;
    }

    /* JADX INFO: renamed from: k */
    public double m79089k() {
        return this.f71980s;
    }

    /* JADX INFO: renamed from: k */
    public void m79090k(int i) {
        if (i > 100 || i < 0) {
            i = 50;
        }
        this.f71947O = i;
    }

    /* JADX INFO: renamed from: k */
    public void m79091k(boolean z) {
        this.f71963c = z;
    }

    /* JADX INFO: renamed from: l */
    public Rect m79092l() {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        try {
            if (TextUtils.isEmpty(this.f71972k)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(this.f71972k);
            int iOptInt4 = jSONObject.optInt("l", -1);
            if (iOptInt4 >= 0 && (iOptInt = jSONObject.optInt("t", -1)) >= 0 && (iOptInt2 = jSONObject.optInt(C13009t.f54750k, -1)) >= 0 && (iOptInt3 = jSONObject.optInt("b", -1)) >= 0) {
                return new Rect(iOptInt4, iOptInt, iOptInt2, iOptInt3);
            }
            this.f71972k = "";
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m79093l(int i) {
        this.f71970i = i;
    }

    /* JADX INFO: renamed from: l */
    public void m79094l(boolean z) {
        this.f71943K = z;
    }

    /* JADX INFO: renamed from: m */
    public String m79095m() {
        return this.f71983v;
    }

    /* JADX INFO: renamed from: m */
    public void m79096m(int i) {
        this.f71967f = i;
    }

    /* JADX INFO: renamed from: m */
    public void m79097m(boolean z) {
        this.f71935C = z;
    }

    /* JADX INFO: renamed from: n */
    public String m79098n() {
        return this.f71982u;
    }

    /* JADX INFO: renamed from: n */
    public void m79099n(int i) {
        this.f71971j = i;
    }

    /* JADX INFO: renamed from: n */
    public void m79100n(boolean z) {
        this.f71961b = z;
    }

    /* JADX INFO: renamed from: o */
    public int m79101o() {
        return this.f71970i;
    }

    /* JADX INFO: renamed from: o */
    public void m79102o(int i) {
        this.f71958Z = i;
    }

    /* JADX INFO: renamed from: o */
    public void m79103o(boolean z) {
        this.f71959a = z;
    }

    /* JADX INFO: renamed from: p */
    public int m79104p() {
        return this.f71967f;
    }

    /* JADX INFO: renamed from: p */
    public void m79105p(int i) {
        this.f71951S = i;
    }

    /* JADX INFO: renamed from: p */
    public void m79106p(boolean z) {
        this.f71973l = z;
    }

    /* JADX INFO: renamed from: q */
    public a m79107q() {
        a aVar = this.f71986y;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f71986y = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: q */
    public void m79108q(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f71954V = i;
    }

    /* JADX INFO: renamed from: r */
    public void m79109r(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > 100) {
            i = 100;
        }
        this.f71962b0 = i;
    }

    /* JADX INFO: renamed from: r */
    public int[] m79110r() {
        return this.f71941I;
    }

    /* JADX INFO: renamed from: s */
    public int m79111s() {
        return this.f71971j;
    }

    /* JADX INFO: renamed from: s */
    public void m79112s(int i) {
        if (i > 4) {
            i = 0;
        }
        this.f71953U = i;
    }

    /* JADX INFO: renamed from: t */
    public int m79113t() {
        return this.f71958Z;
    }

    /* JADX INFO: renamed from: t */
    public void m79114t(int i) {
        this.f71981t = i;
    }

    /* JADX INFO: renamed from: u */
    public int m79115u() {
        return this.f71951S;
    }

    /* JADX INFO: renamed from: u */
    public void m79116u(int i) {
        this.f71942J = i;
    }

    /* JADX INFO: renamed from: v */
    public String m79117v() {
        return this.f71955W;
    }

    /* JADX INFO: renamed from: v */
    public void m79118v(int i) {
        if (i < 150) {
            i = 150;
        }
        this.f71977p = i;
    }

    /* JADX INFO: renamed from: w */
    public int m79119w() {
        return this.f71954V;
    }

    /* JADX INFO: renamed from: w */
    public void m79120w(int i) {
        int iRandom = (int) (Math.random() * ((double) i));
        if (iRandom < 50) {
            iRandom = 0;
        }
        this.f71978q = iRandom;
    }

    /* JADX INFO: renamed from: x */
    public int m79121x() {
        return this.f71962b0;
    }

    /* JADX INFO: renamed from: x */
    public void m79122x(int i) {
        this.f71940H = i;
    }

    /* JADX INFO: renamed from: y */
    public int m79123y() {
        return this.f71953U;
    }

    /* JADX INFO: renamed from: y */
    public void m79124y(int i) {
        this.f71965d = i;
    }

    /* JADX INFO: renamed from: z */
    public int m79125z() {
        return this.f71981t;
    }

    /* JADX INFO: renamed from: z */
    public void m79126z(int i) {
        this.f71966e = i;
    }
}
