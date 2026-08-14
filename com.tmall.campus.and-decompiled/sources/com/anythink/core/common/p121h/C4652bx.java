package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.AnyThinkBaseAdapter;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bx */
/* JADX INFO: loaded from: classes2.dex */
public class C4652bx implements Comparable<C4652bx> {

    /* JADX INFO: renamed from: u */
    public static final int f12964u = 1;

    /* JADX INFO: renamed from: v */
    public static final int f12965v = 2;

    /* JADX INFO: renamed from: w */
    public static final int f12966w = 3;

    /* JADX INFO: renamed from: x */
    public static final int f12967x = 1;

    /* JADX INFO: renamed from: y */
    public static final int f12968y = 1;

    /* JADX INFO: renamed from: A */
    double f12969A;

    /* JADX INFO: renamed from: B */
    public String f12970B;

    /* JADX INFO: renamed from: C */
    public String f12971C;

    /* JADX INFO: renamed from: D */
    private int f12972D;

    /* JADX INFO: renamed from: E */
    private String f12973E;

    /* JADX INFO: renamed from: F */
    private int f12974F;

    /* JADX INFO: renamed from: G */
    private int f12975G;

    /* JADX INFO: renamed from: H */
    private String f12976H;

    /* JADX INFO: renamed from: I */
    private Map<String, Object> f12977I;

    /* JADX INFO: renamed from: J */
    private String f12978J;

    /* JADX INFO: renamed from: K */
    private String f12979K;

    /* JADX INFO: renamed from: L */
    private String f12980L;

    /* JADX INFO: renamed from: M */
    private long f12981M;

    /* JADX INFO: renamed from: N */
    private String f12982N;

    /* JADX INFO: renamed from: O */
    private int f12983O;

    /* JADX INFO: renamed from: P */
    private int f12984P;

    /* JADX INFO: renamed from: Q */
    private double f12985Q;

    /* JADX INFO: renamed from: R */
    private int f12986R;

    /* JADX INFO: renamed from: S */
    private String f12987S;

    /* JADX INFO: renamed from: T */
    private String f12988T;

    /* JADX INFO: renamed from: U */
    private int f12989U;

    /* JADX INFO: renamed from: V */
    private long f12990V;

    /* JADX INFO: renamed from: W */
    private long f12991W;

    /* JADX INFO: renamed from: X */
    private long f12992X;

    /* JADX INFO: renamed from: Y */
    private long f12993Y;

    /* JADX INFO: renamed from: Z */
    private int f12994Z;

    /* JADX INFO: renamed from: a */
    int f12995a;

    /* JADX INFO: renamed from: aA */
    private C4670l f12996aA;

    /* JADX INFO: renamed from: aB */
    private long f12997aB;

    /* JADX INFO: renamed from: aC */
    private long f12998aC;

    /* JADX INFO: renamed from: aD */
    private long f12999aD;

    /* JADX INFO: renamed from: aE */
    private String f13000aE;

    /* JADX INFO: renamed from: aG */
    private int f13002aG;

    /* JADX INFO: renamed from: aJ */
    private int[] f13005aJ;

    /* JADX INFO: renamed from: aM */
    private JSONArray f13008aM;

    /* JADX INFO: renamed from: aN */
    private int f13009aN;

    /* JADX INFO: renamed from: aP */
    private int f13011aP;

    /* JADX INFO: renamed from: aQ */
    private int f13012aQ;

    /* JADX INFO: renamed from: aR */
    private int f13013aR;

    /* JADX INFO: renamed from: aS */
    private int f13014aS;

    /* JADX INFO: renamed from: aT */
    private double f13015aT;

    /* JADX INFO: renamed from: aU */
    private double f13016aU;

    /* JADX INFO: renamed from: aV */
    private JSONObject f13017aV;

    /* JADX INFO: renamed from: aW */
    private int f13018aW;

    /* JADX INFO: renamed from: aX */
    private int f13019aX;

    /* JADX INFO: renamed from: aY */
    private Map<String, Object> f13020aY;

    /* JADX INFO: renamed from: aZ */
    private C4617ap f13021aZ;

    /* JADX INFO: renamed from: aa */
    private String f13022aa;

    /* JADX INFO: renamed from: ab */
    private long f13023ab;

    /* JADX INFO: renamed from: ac */
    private long f13024ac;

    /* JADX INFO: renamed from: ad */
    private long f13025ad;

    /* JADX INFO: renamed from: ae */
    private long f13026ae;

    /* JADX INFO: renamed from: af */
    private int f13027af;

    /* JADX INFO: renamed from: ag */
    private int f13028ag;

    /* JADX INFO: renamed from: ah */
    private int f13029ah;

    /* JADX INFO: renamed from: ai */
    private int f13030ai;

    /* JADX INFO: renamed from: aj */
    private String f13031aj;

    /* JADX INFO: renamed from: ak */
    private long f13032ak;

    /* JADX INFO: renamed from: al */
    private long f13033al;

    /* JADX INFO: renamed from: am */
    private double f13034am;

    /* JADX INFO: renamed from: an */
    private int f13035an;

    /* JADX INFO: renamed from: ao */
    private int f13036ao;

    /* JADX INFO: renamed from: ap */
    private int f13037ap;

    /* JADX INFO: renamed from: aq */
    private int f13038aq;

    /* JADX INFO: renamed from: ar */
    private int f13039ar;

    /* JADX INFO: renamed from: as */
    private int f13040as;

    /* JADX INFO: renamed from: at */
    private C4605ad f13041at;

    /* JADX INFO: renamed from: au */
    private int f13042au;

    /* JADX INFO: renamed from: av */
    private int f13043av;

    /* JADX INFO: renamed from: aw */
    private String f13044aw;

    /* JADX INFO: renamed from: ax */
    private int f13045ax;

    /* JADX INFO: renamed from: ay */
    private int f13046ay;

    /* JADX INFO: renamed from: az */
    private long f13047az;

    /* JADX INFO: renamed from: bA */
    private int f13049bA;

    /* JADX INFO: renamed from: bB */
    private long f13050bB;

    /* JADX INFO: renamed from: bC */
    private int f13051bC;

    /* JADX INFO: renamed from: bD */
    private int f13052bD;

    /* JADX INFO: renamed from: bE */
    private int f13053bE;

    /* JADX INFO: renamed from: bF */
    private int f13054bF;

    /* JADX INFO: renamed from: bG */
    private long f13055bG;

    /* JADX INFO: renamed from: bH */
    private AnyThinkBaseAdapter f13056bH;

    /* JADX INFO: renamed from: bI */
    private C4605ad f13057bI;

    /* JADX INFO: renamed from: bJ */
    private long f13058bJ;

    /* JADX INFO: renamed from: bL */
    private String f13060bL;

    /* JADX INFO: renamed from: bM */
    private double f13061bM;

    /* JADX INFO: renamed from: bb */
    private int f13063bb;

    /* JADX INFO: renamed from: bc */
    private long f13064bc;

    /* JADX INFO: renamed from: bd */
    private C4602aa f13065bd;

    /* JADX INFO: renamed from: be */
    private int f13066be;

    /* JADX INFO: renamed from: bf */
    private long f13067bf;

    /* JADX INFO: renamed from: bg */
    private int f13068bg;

    /* JADX INFO: renamed from: bh */
    private int f13069bh;

    /* JADX INFO: renamed from: bi */
    private String f13070bi;

    /* JADX INFO: renamed from: bj */
    private JSONArray f13071bj;

    /* JADX INFO: renamed from: bk */
    private JSONArray f13072bk;

    /* JADX INFO: renamed from: bl */
    private JSONArray f13073bl;

    /* JADX INFO: renamed from: bm */
    private int f13074bm;

    /* JADX INFO: renamed from: bn */
    private JSONArray f13075bn;

    /* JADX INFO: renamed from: bo */
    private JSONArray f13076bo;

    /* JADX INFO: renamed from: bp */
    private int f13077bp;

    /* JADX INFO: renamed from: bq */
    private long f13078bq;

    /* JADX INFO: renamed from: br */
    private double f13079br;

    /* JADX INFO: renamed from: bs */
    private long f13080bs;

    /* JADX INFO: renamed from: bt */
    private int f13081bt;

    /* JADX INFO: renamed from: bu */
    private int f13082bu;

    /* JADX INFO: renamed from: bv */
    private int f13083bv;

    /* JADX INFO: renamed from: bw */
    private String f13084bw;

    /* JADX INFO: renamed from: bx */
    private int f13085bx;

    /* JADX INFO: renamed from: by */
    private int f13086by;

    /* JADX INFO: renamed from: bz */
    private int f13087bz;

    /* JADX INFO: renamed from: c */
    int f13088c;

    /* JADX INFO: renamed from: d */
    int f13089d;

    /* JADX INFO: renamed from: e */
    String f13090e;

    /* JADX INFO: renamed from: f */
    int f13091f;

    /* JADX INFO: renamed from: g */
    int f13092g;

    /* JADX INFO: renamed from: h */
    double f13093h;

    /* JADX INFO: renamed from: i */
    int f13094i;

    /* JADX INFO: renamed from: j */
    double f13095j;

    /* JADX INFO: renamed from: k */
    String f13096k;

    /* JADX INFO: renamed from: l */
    protected int f13097l;

    /* JADX INFO: renamed from: m */
    int f13098m;

    /* JADX INFO: renamed from: n */
    int f13099n;

    /* JADX INFO: renamed from: o */
    int f13100o;

    /* JADX INFO: renamed from: s */
    String f13104s;

    /* JADX INFO: renamed from: t */
    long f13105t;

    /* JADX INFO: renamed from: z */
    ATAdRequest f13106z;

    /* JADX INFO: renamed from: aF */
    private int f13001aF = 1;

    /* JADX INFO: renamed from: b */
    int f13048b = 0;

    /* JADX INFO: renamed from: aH */
    private int f13003aH = -1;

    /* JADX INFO: renamed from: aI */
    private ATAdConst.CURRENCY f13004aI = ATAdConst.CURRENCY.USD;

    /* JADX INFO: renamed from: p */
    int f13101p = 2;

    /* JADX INFO: renamed from: q */
    boolean f13102q = false;

    /* JADX INFO: renamed from: r */
    double f13103r = -1.0d;

    /* JADX INFO: renamed from: aK */
    private int f13006aK = 1;

    /* JADX INFO: renamed from: aL */
    private int f13007aL = 1;

    /* JADX INFO: renamed from: aO */
    private int f13010aO = 1;

    /* JADX INFO: renamed from: ba */
    private int f13062ba = 2;

    /* JADX INFO: renamed from: bK */
    private int f13059bK = 0;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(C4652bx c4652bx) {
        return C5197k.m14479a(this, c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public final long m9616a() {
        return this.f12997aB;
    }

    /* JADX INFO: renamed from: a */
    public final void m9619a(long j) {
        this.f12997aB = j;
    }

    /* JADX INFO: renamed from: b */
    public final long m9696b() {
        return this.f12998aC;
    }

    /* JADX INFO: renamed from: b */
    public final void m9699b(long j) {
        this.f12998aC = j;
    }

    /* JADX INFO: renamed from: c */
    public final long m9739c() {
        return this.f12999aD;
    }

    /* JADX INFO: renamed from: c */
    public final void m9742c(long j) {
        this.f12999aD = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m9623a(AnyThinkBaseAdapter anyThinkBaseAdapter) {
        this.f13056bH = anyThinkBaseAdapter;
    }

    /* JADX INFO: renamed from: d */
    public final AnyThinkBaseAdapter m9745d() {
        return this.f13056bH;
    }

    /* JADX INFO: renamed from: e */
    public final int m9751e() {
        return this.f13052bD;
    }

    /* JADX INFO: renamed from: a */
    public final void m9618a(int i) {
        this.f13052bD = i;
    }

    /* JADX INFO: renamed from: f */
    public final int m9757f() {
        return this.f13049bA;
    }

    /* JADX INFO: renamed from: b */
    public final void m9698b(int i) {
        this.f13049bA = i;
    }

    /* JADX INFO: renamed from: g */
    public final int m9763g() {
        return this.f13087bz;
    }

    /* JADX INFO: renamed from: c */
    public final void m9741c(int i) {
        this.f13087bz = i;
    }

    /* JADX INFO: renamed from: h */
    public final long m9768h() {
        return this.f13050bB;
    }

    /* JADX INFO: renamed from: d */
    public final void m9748d(long j) {
        this.f13050bB = j;
    }

    /* JADX INFO: renamed from: i */
    public final int m9773i() {
        return this.f13051bC;
    }

    /* JADX INFO: renamed from: d */
    public final void m9747d(int i) {
        this.f13051bC = i;
    }

    /* JADX INFO: renamed from: j */
    public final double m9778j() {
        return this.f12969A;
    }

    /* JADX INFO: renamed from: a */
    public final void m9617a(double d) {
        this.f12969A = d;
    }

    /* JADX INFO: renamed from: bL */
    private ATAdRequest m9548bL() {
        return this.f13106z;
    }

    /* JADX INFO: renamed from: a */
    public final void m9621a(ATAdRequest aTAdRequest) {
        this.f13106z = aTAdRequest;
    }

    public C4652bx(int i) {
        this.f13046ay = i;
    }

    /* JADX INFO: renamed from: k */
    public final int m9783k() {
        return this.f13046ay;
    }

    /* JADX INFO: renamed from: l */
    public final int m9787l() {
        return this.f13039ar;
    }

    /* JADX INFO: renamed from: m */
    public final void m9791m() {
        this.f13039ar = -1;
    }

    /* JADX INFO: renamed from: n */
    public final int m9795n() {
        return this.f12972D;
    }

    /* JADX INFO: renamed from: e */
    public final void m9753e(int i) {
        this.f12972D = i;
    }

    /* JADX INFO: renamed from: o */
    public final String m9799o() {
        return this.f12973E;
    }

    /* JADX INFO: renamed from: a */
    public final void m9630a(String str) {
        this.f12973E = str;
    }

    /* JADX INFO: renamed from: p */
    public final int m9803p() {
        return this.f12974F;
    }

    /* JADX INFO: renamed from: f */
    public final void m9759f(int i) {
        this.f12974F = i;
    }

    /* JADX INFO: renamed from: q */
    public final int m9807q() {
        return this.f12975G;
    }

    /* JADX INFO: renamed from: g */
    public final void m9765g(int i) {
        this.f12975G = i;
    }

    /* JADX INFO: renamed from: r */
    public final String m9811r() {
        return this.f12976H;
    }

    /* JADX INFO: renamed from: b */
    public final void m9700b(String str) {
        this.f12976H = str;
    }

    /* JADX INFO: renamed from: s */
    public final Map<String, Object> m9814s() {
        return this.f12977I;
    }

    /* JADX INFO: renamed from: a */
    public final void m9631a(Map<String, Object> map) {
        this.f12977I = map;
    }

    /* JADX INFO: renamed from: t */
    public final String m9817t() {
        return this.f12978J;
    }

    /* JADX INFO: renamed from: c */
    public final void m9743c(String str) {
        this.f12978J = str;
    }

    /* JADX INFO: renamed from: u */
    public final String m9820u() {
        if (!TextUtils.isEmpty(this.f12979K)) {
            return this.f12979K;
        }
        return this.f12978J;
    }

    /* JADX INFO: renamed from: d */
    public final void m9749d(String str) {
        this.f12979K = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m9755e(String str) {
        this.f12980L = str;
    }

    /* JADX INFO: renamed from: v */
    public final int m9823v() {
        return this.f12986R;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m9827w() {
        return this.f12986R == 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m9770h(int i) {
        this.f12986R = i;
    }

    /* JADX INFO: renamed from: x */
    public final long m9828x() {
        return this.f12991W;
    }

    /* JADX INFO: renamed from: e */
    public final void m9754e(long j) {
        this.f12991W = j;
    }

    @Deprecated
    /* JADX INFO: renamed from: y */
    public final int m9830y() {
        return this.f13040as;
    }

    /* JADX INFO: renamed from: i */
    public final void m9775i(int i) {
        this.f13040as = i;
    }

    /* JADX INFO: renamed from: z */
    public final int m9832z() {
        return this.f13038aq;
    }

    /* JADX INFO: renamed from: j */
    public final void m9780j(int i) {
        this.f13038aq = i;
    }

    /* JADX INFO: renamed from: A */
    public final long m9564A() {
        return this.f13026ae;
    }

    /* JADX INFO: renamed from: f */
    public final void m9760f(long j) {
        this.f13026ae = j;
    }

    /* JADX INFO: renamed from: B */
    public final int m9566B() {
        return this.f12989U;
    }

    /* JADX INFO: renamed from: k */
    public final void m9784k(int i) {
        this.f12989U = i;
    }

    /* JADX INFO: renamed from: bM */
    private long m9549bM() {
        return C5178ai.m14352c(this);
    }

    /* JADX INFO: renamed from: C */
    public final long m9568C() {
        return this.f12992X;
    }

    /* JADX INFO: renamed from: g */
    public final void m9766g(long j) {
        this.f12992X = j;
    }

    /* JADX INFO: renamed from: D */
    public final long m9570D() {
        return this.f12993Y;
    }

    /* JADX INFO: renamed from: h */
    public final void m9771h(long j) {
        this.f12993Y = j;
    }

    /* JADX INFO: renamed from: E */
    public final int m9572E() {
        return this.f12994Z;
    }

    /* JADX INFO: renamed from: l */
    public final void m9788l(int i) {
        this.f12994Z = i;
    }

    /* JADX INFO: renamed from: F */
    public final long m9574F() {
        return this.f12981M;
    }

    /* JADX INFO: renamed from: i */
    public final void m9776i(long j) {
        this.f12981M = j;
    }

    /* JADX INFO: renamed from: G */
    public final String m9576G() {
        return this.f13022aa;
    }

    /* JADX INFO: renamed from: f */
    public final void m9761f(String str) {
        this.f13022aa = str;
    }

    /* JADX INFO: renamed from: H */
    public final String m9578H() {
        return this.f12982N;
    }

    /* JADX INFO: renamed from: g */
    public final void m9767g(String str) {
        this.f12982N = str;
    }

    /* JADX INFO: renamed from: I */
    public final int m9580I() {
        return this.f12983O;
    }

    /* JADX INFO: renamed from: m */
    public final void m9792m(int i) {
        this.f12983O = i;
    }

    /* JADX INFO: renamed from: J */
    public final int m9582J() {
        return this.f12984P;
    }

    /* JADX INFO: renamed from: n */
    public final void m9796n(int i) {
        this.f12984P = i;
    }

    /* JADX INFO: renamed from: K */
    public final double m9584K() {
        return this.f12985Q;
    }

    /* JADX INFO: renamed from: b */
    public final void m9697b(double d) {
        this.f12985Q = d;
    }

    /* JADX INFO: renamed from: bN */
    private long m9550bN() {
        return this.f13023ab;
    }

    /* JADX INFO: renamed from: j */
    public final void m9781j(long j) {
        this.f13023ab = j;
    }

    /* JADX INFO: renamed from: L */
    public final String m9586L() {
        return this.f12987S;
    }

    /* JADX INFO: renamed from: h */
    public final void m9772h(String str) {
        this.f12987S = str;
    }

    /* JADX INFO: renamed from: M */
    public final String m9588M() {
        return this.f12988T;
    }

    /* JADX INFO: renamed from: i */
    public final void m9777i(String str) {
        this.f12988T = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m9785k(long j) {
        this.f13024ac = j;
    }

    /* JADX INFO: renamed from: N */
    public final long m9590N() {
        return this.f13024ac;
    }

    /* JADX INFO: renamed from: l */
    public final void m9789l(long j) {
        this.f13025ad = j;
    }

    /* JADX INFO: renamed from: O */
    public final long m9592O() {
        return this.f13025ad;
    }

    /* JADX INFO: renamed from: P */
    public final int m9594P() {
        return this.f13027af;
    }

    /* JADX INFO: renamed from: o */
    public final void m9800o(int i) {
        this.f13027af = i;
    }

    /* JADX INFO: renamed from: Q */
    public final int m9596Q() {
        return this.f13028ag;
    }

    /* JADX INFO: renamed from: p */
    public final void m9804p(int i) {
        this.f13028ag = i;
    }

    /* JADX INFO: renamed from: bO */
    private int m9551bO() {
        return this.f13029ah;
    }

    /* JADX INFO: renamed from: aj */
    private void m9545aj(int i) {
        this.f13029ah = i;
    }

    /* JADX INFO: renamed from: R */
    public final int m9598R() {
        return this.f13030ai;
    }

    /* JADX INFO: renamed from: q */
    public final void m9808q(int i) {
        this.f13030ai = i;
    }

    /* JADX INFO: renamed from: S */
    public final String m9600S() {
        return this.f13031aj;
    }

    /* JADX INFO: renamed from: j */
    public final void m9782j(String str) {
        this.f13031aj = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m9793m(long j) {
        this.f13032ak = j;
    }

    /* JADX INFO: renamed from: T */
    public final long m9602T() {
        return this.f13032ak;
    }

    /* JADX INFO: renamed from: U */
    public final long m9604U() {
        return this.f13033al;
    }

    /* JADX INFO: renamed from: n */
    public final void m9797n(long j) {
        this.f13033al = j;
    }

    /* JADX INFO: renamed from: V */
    public final double m9606V() {
        return this.f13034am;
    }

    /* JADX INFO: renamed from: c */
    public final void m9740c(double d) {
        this.f13034am = d;
    }

    /* JADX INFO: renamed from: bP */
    private int m9552bP() {
        return this.f13035an;
    }

    /* JADX INFO: renamed from: r */
    public final void m9812r(int i) {
        this.f13035an = i;
    }

    /* JADX INFO: renamed from: W */
    public final int m9608W() {
        return this.f13036ao;
    }

    /* JADX INFO: renamed from: s */
    public final void m9815s(int i) {
        this.f13036ao = i;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m9611X() {
        return this.f13037ap == 2;
    }

    /* JADX INFO: renamed from: t */
    public final void m9818t(int i) {
        this.f13037ap = i;
    }

    /* JADX INFO: renamed from: Y */
    public final C4605ad m9612Y() {
        return this.f13041at;
    }

    /* JADX INFO: renamed from: b */
    private void m9547b(C4605ad c4605ad) {
        this.f13041at = c4605ad;
    }

    /* JADX INFO: renamed from: Z */
    public final C4605ad m9614Z() {
        return this.f13057bI;
    }

    /* JADX INFO: renamed from: a */
    public final void m9625a(C4605ad c4605ad) {
        this.f13057bI = c4605ad;
    }

    /* JADX INFO: renamed from: aa */
    public final int m9661aa() {
        return this.f13042au;
    }

    /* JADX INFO: renamed from: ak */
    private void m9546ak(int i) {
        this.f13042au = i;
    }

    /* JADX INFO: renamed from: ab */
    public final int m9663ab() {
        return this.f13043av;
    }

    /* JADX INFO: renamed from: ac */
    public final void m9665ac() {
        this.f13043av = 1;
    }

    /* JADX INFO: renamed from: ad */
    public final String m9667ad() {
        return this.f13044aw;
    }

    /* JADX INFO: renamed from: r */
    private void m9561r(String str) {
        this.f13044aw = str;
    }

    /* JADX INFO: renamed from: ae */
    public final long m9669ae() {
        return this.f13047az;
    }

    /* JADX INFO: renamed from: o */
    public final void m9801o(long j) {
        this.f13047az = j;
    }

    /* JADX INFO: renamed from: af */
    public final String m9671af() {
        return this.f13000aE;
    }

    /* JADX INFO: renamed from: k */
    public final void m9786k(String str) {
        this.f13000aE = str;
    }

    /* JADX INFO: renamed from: bQ */
    private int m9553bQ() {
        return this.f13002aG;
    }

    /* JADX INFO: renamed from: u */
    public final void m9821u(int i) {
        this.f13002aG = i;
    }

    /* JADX INFO: renamed from: v */
    public final void m9824v(int i) {
        this.f13048b = i;
    }

    /* JADX INFO: renamed from: ag */
    public final int m9673ag() {
        int i = this.f13048b;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: w */
    public final void m9826w(int i) {
        this.f13088c = i;
    }

    /* JADX INFO: renamed from: ah */
    public final int m9675ah() {
        return this.f13088c;
    }

    /* JADX INFO: renamed from: ai */
    public final int m9677ai() {
        return this.f13089d;
    }

    /* JADX INFO: renamed from: x */
    public final void m9829x(int i) {
        this.f13089d = i;
    }

    /* JADX INFO: renamed from: bR */
    private String m9554bR() {
        return this.f13090e;
    }

    /* JADX INFO: renamed from: l */
    public final void m9790l(String str) {
        this.f13090e = str;
    }

    /* JADX INFO: renamed from: aj */
    public final int m9679aj() {
        return this.f12995a;
    }

    /* JADX INFO: renamed from: y */
    public final void m9831y(int i) {
        this.f12995a = i;
    }

    /* JADX INFO: renamed from: ak */
    public final int m9680ak() {
        return this.f13003aH;
    }

    /* JADX INFO: renamed from: z */
    public final void m9833z(int i) {
        this.f13003aH = i;
    }

    /* JADX INFO: renamed from: al */
    public final int m9681al() {
        int i;
        C4605ad c4605ad = this.f13041at;
        return (c4605ad == null || (i = c4605ad.f12464n) == 0) ? this.f13091f : i;
    }

    /* JADX INFO: renamed from: A */
    public final void m9565A(int i) {
        this.f13091f = i;
    }

    /* JADX INFO: renamed from: am */
    public final int m9682am() {
        return this.f13081bt;
    }

    /* JADX INFO: renamed from: B */
    public final void m9567B(int i) {
        this.f13081bt = i;
    }

    /* JADX INFO: renamed from: an */
    public final int m9683an() {
        return this.f13082bu;
    }

    /* JADX INFO: renamed from: C */
    public final void m9569C(int i) {
        this.f13082bu = i;
    }

    /* JADX INFO: renamed from: ao */
    public final int m9684ao() {
        return this.f13083bv;
    }

    /* JADX INFO: renamed from: D */
    public final void m9571D(int i) {
        this.f13083bv = i;
    }

    /* JADX INFO: renamed from: ap */
    public final String m9685ap() {
        return this.f13084bw;
    }

    /* JADX INFO: renamed from: m */
    public final void m9794m(String str) {
        this.f13084bw = str;
    }

    /* JADX INFO: renamed from: aq */
    public final int m9686aq() {
        return this.f13085bx;
    }

    /* JADX INFO: renamed from: E */
    public final void m9573E(int i) {
        this.f13085bx = i;
    }

    /* JADX INFO: renamed from: ar */
    public final int m9687ar() {
        return this.f13086by;
    }

    /* JADX INFO: renamed from: F */
    public final void m9575F(int i) {
        this.f13086by = i;
    }

    /* JADX INFO: renamed from: at */
    public final boolean m9689at() {
        if (m9688as()) {
            return true;
        }
        return this.f13053bE == 2 && C5201o.m14630c(this.f13046ay);
    }

    /* JADX INFO: renamed from: au */
    public final boolean m9690au() {
        return !m9688as() && this.f13053bE == 2 && C5201o.m14630c(this.f13046ay);
    }

    /* JADX INFO: renamed from: a */
    private int m9544a(C4652bx c4652bx) {
        return C5197k.m14479a(this, c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9628a(C4652bx c4652bx, int i, int i2, int i3) {
        try {
            if (c4652bx.f13022aa.equals(this.f13022aa)) {
                this.f12985Q = c4652bx.f12985Q;
                this.f13095j = c4652bx.f13095j;
                this.f12969A = c4652bx.f12969A;
                this.f13004aI = c4652bx.f13004aI;
                this.f12989U = i2;
                this.f12987S = c4652bx.f12987S;
                this.f13044aw = c4652bx.f13044aw;
                this.f13039ar = 0;
                if (i == 0) {
                    this.f13042au = c4652bx.f13042au;
                } else {
                    this.f13042au = i;
                }
                this.f12988T = c4652bx.f12988T;
                this.f13041at = c4652bx.f13041at;
                this.f13043av = i3;
                this.f13021aZ = c4652bx.f13021aZ;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m9560c(C4605ad c4605ad) {
        this.f12985Q = c4605ad.getPrice();
        this.f13095j = c4605ad.getSortPrice();
        this.f12969A = c4605ad.getRmbPrice();
        this.f13004aI = c4605ad.getCurrency();
        if (this.f13021aZ != null) {
            String strM8871l = c4605ad.m8871l();
            int iM8873n = c4605ad.m8873n();
            String strM8872m = c4605ad.m8872m();
            this.f13021aZ.m9061b(strM8871l);
            this.f13021aZ.m9065d(strM8872m);
            this.f13021aZ.m9057a(iM8873n);
        }
    }

    /* JADX INFO: renamed from: av */
    public final boolean m9691av() {
        return this.f12972D == 1 && this.f13040as == 1;
    }

    /* JADX INFO: renamed from: aw */
    public final int m9692aw() {
        return this.f13045ax;
    }

    /* JADX INFO: renamed from: G */
    public final void m9577G(int i) {
        this.f13045ax = i;
    }

    /* JADX INFO: renamed from: ax */
    public final ATAdConst.CURRENCY m9693ax() {
        return this.f13004aI;
    }

    /* JADX INFO: renamed from: a */
    public final void m9620a(ATAdConst.CURRENCY currency) {
        this.f13004aI = currency;
    }

    /* JADX INFO: renamed from: ay */
    public final int m9694ay() {
        return this.f13092g;
    }

    /* JADX INFO: renamed from: H */
    public final void m9579H(int i) {
        this.f13092g = i;
    }

    /* JADX INFO: renamed from: az */
    public final double m9695az() {
        return this.f13093h;
    }

    /* JADX INFO: renamed from: d */
    public final void m9746d(double d) {
        this.f13093h = d;
    }

    /* JADX INFO: renamed from: aA */
    public final int m9635aA() {
        return this.f13094i;
    }

    /* JADX INFO: renamed from: I */
    public final void m9581I(int i) {
        this.f13094i = i;
    }

    /* JADX INFO: renamed from: aB */
    public final double m9636aB() {
        return this.f13095j;
    }

    /* JADX INFO: renamed from: e */
    public final void m9752e(double d) {
        this.f13095j = d;
    }

    /* JADX INFO: renamed from: aC */
    public final String m9637aC() {
        return this.f13096k;
    }

    /* JADX INFO: renamed from: n */
    public final void m9798n(String str) {
        this.f13096k = str;
    }

    /* JADX INFO: renamed from: aD */
    public final int m9638aD() {
        return this.f13097l;
    }

    /* JADX INFO: renamed from: J */
    public final void m9583J(int i) {
        this.f13097l = i;
    }

    /* JADX INFO: renamed from: aE */
    public final int m9639aE() {
        return this.f13098m;
    }

    /* JADX INFO: renamed from: K */
    public final void m9585K(int i) {
        this.f13098m = i;
    }

    /* JADX INFO: renamed from: aF */
    public final int m9640aF() {
        return this.f13099n;
    }

    /* JADX INFO: renamed from: L */
    public final void m9587L(int i) {
        this.f13099n = i;
    }

    /* JADX INFO: renamed from: aG */
    public final int m9641aG() {
        int i = this.f13100o;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: M */
    public final void m9589M(int i) {
        this.f13100o = i;
    }

    /* JADX INFO: renamed from: aH */
    public final int m9642aH() {
        return this.f13101p;
    }

    /* JADX INFO: renamed from: N */
    public final void m9591N(int i) {
        this.f13101p = i;
    }

    /* JADX INFO: renamed from: aI */
    public final boolean m9643aI() {
        return this.f13102q;
    }

    /* JADX INFO: renamed from: aJ */
    public final void m9644aJ() {
        this.f13102q = true;
    }

    /* JADX INFO: renamed from: aK */
    public final double m9645aK() {
        return this.f13103r;
    }

    /* JADX INFO: renamed from: f */
    public final void m9758f(double d) {
        this.f13103r = d;
    }

    /* JADX INFO: renamed from: aL */
    public final String m9646aL() {
        return this.f13104s;
    }

    /* JADX INFO: renamed from: o */
    public final void m9802o(String str) {
        this.f13104s = str;
    }

    /* JADX INFO: renamed from: aM */
    public final long m9647aM() {
        return this.f13105t;
    }

    /* JADX INFO: renamed from: p */
    public final void m9805p(long j) {
        this.f13105t = j;
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m9634a(int[] iArr) {
        this.f13005aJ = iArr;
    }

    /* JADX INFO: renamed from: aN */
    public final int[] m9648aN() {
        return this.f13005aJ;
    }

    /* JADX INFO: renamed from: aO */
    public final int m9649aO() {
        return this.f13006aK;
    }

    /* JADX INFO: renamed from: O */
    public final void m9593O(int i) {
        this.f13006aK = i;
    }

    /* JADX INFO: renamed from: aP */
    public final int m9650aP() {
        return this.f13007aL;
    }

    /* JADX INFO: renamed from: P */
    public final void m9595P(int i) {
        this.f13007aL = i;
    }

    /* JADX INFO: renamed from: bS */
    private boolean m9555bS() {
        return this.f13007aL == 1;
    }

    /* JADX INFO: renamed from: aQ */
    public final JSONArray m9651aQ() {
        return this.f13008aM;
    }

    /* JADX INFO: renamed from: a */
    public final void m9632a(JSONArray jSONArray) {
        this.f13008aM = jSONArray;
    }

    /* JADX INFO: renamed from: aR */
    public final int m9652aR() {
        return this.f13009aN;
    }

    /* JADX INFO: renamed from: Q */
    public final void m9597Q(int i) {
        this.f13009aN = i;
    }

    /* JADX INFO: renamed from: aS */
    public final int m9653aS() {
        return this.f13010aO;
    }

    /* JADX INFO: renamed from: R */
    public final void m9599R(int i) {
        this.f13010aO = i;
    }

    /* JADX INFO: renamed from: aT */
    public final int m9654aT() {
        return this.f13011aP;
    }

    /* JADX INFO: renamed from: S */
    public final void m9601S(int i) {
        this.f13011aP = i;
    }

    /* JADX INFO: renamed from: aU */
    public final int m9655aU() {
        return this.f13012aQ;
    }

    /* JADX INFO: renamed from: T */
    public final void m9603T(int i) {
        this.f13012aQ = i;
    }

    /* JADX INFO: renamed from: aV */
    public final int m9656aV() {
        return this.f13013aR;
    }

    /* JADX INFO: renamed from: U */
    public final void m9605U(int i) {
        this.f13013aR = i;
    }

    /* JADX INFO: renamed from: aW */
    public final int m9657aW() {
        return this.f13014aS;
    }

    /* JADX INFO: renamed from: V */
    public final void m9607V(int i) {
        this.f13014aS = i;
    }

    /* JADX INFO: renamed from: aX */
    public final double m9658aX() {
        return this.f13015aT;
    }

    /* JADX INFO: renamed from: g */
    public final void m9764g(double d) {
        this.f13015aT = d;
    }

    /* JADX INFO: renamed from: aY */
    public final double m9659aY() {
        return this.f13016aU;
    }

    /* JADX INFO: renamed from: h */
    public final void m9769h(double d) {
        this.f13016aU = d;
    }

    /* JADX INFO: renamed from: aZ */
    public final JSONObject m9660aZ() {
        return this.f13017aV;
    }

    /* JADX INFO: renamed from: a */
    public final void m9633a(JSONObject jSONObject) {
        this.f13017aV = jSONObject;
    }

    /* JADX INFO: renamed from: ba */
    public final int m9713ba() {
        return this.f13018aW;
    }

    /* JADX INFO: renamed from: W */
    public final void m9609W(int i) {
        this.f13018aW = i;
    }

    /* JADX INFO: renamed from: bb */
    public final int m9714bb() {
        return this.f13019aX;
    }

    /* JADX INFO: renamed from: X */
    public final void m9610X(int i) {
        this.f13019aX = i;
    }

    /* JADX INFO: renamed from: bc */
    public final boolean m9715bc() {
        return C5201o.m14624b(this.f13046ay);
    }

    /* JADX INFO: renamed from: bd */
    public final boolean m9716bd() {
        return C5201o.m14630c(this.f13046ay);
    }

    /* JADX INFO: renamed from: bT */
    private boolean m9556bT() {
        return C5201o.m14636d(this.f13046ay);
    }

    /* JADX INFO: renamed from: be */
    public final C4617ap m9717be() {
        return this.f13021aZ;
    }

    /* JADX INFO: renamed from: a */
    public final void m9627a(C4617ap c4617ap) {
        this.f13021aZ = c4617ap;
    }

    /* JADX INFO: renamed from: bf */
    public final Map<String, Object> m9718bf() {
        return this.f13020aY;
    }

    /* JADX INFO: renamed from: a */
    public final void m9622a(BaseAd baseAd) {
        int nativeAdInteractionType;
        String str;
        String appPackageName;
        int i = 0;
        String descriptionText = "";
        if (baseAd == null) {
            nativeAdInteractionType = 0;
            str = "";
            appPackageName = str;
        } else {
            String title = baseAd.getTitle();
            nativeAdInteractionType = baseAd.getNativeAdInteractionType();
            ATAdAppInfo adAppInfo = baseAd.getAdAppInfo();
            if (adAppInfo == null) {
                appPackageName = "";
            } else {
                descriptionText = adAppInfo.getPublisher();
                appPackageName = adAppInfo.getAppPackageName();
            }
            if (TextUtils.isEmpty(descriptionText)) {
                descriptionText = baseAd.getDescriptionText();
            }
            if (TextUtils.equals(baseAd.getAdType(), "1")) {
                i = baseAd.getVideoWidth() > baseAd.getVideoHeight() ? 3 : 4;
            } else if (TextUtils.equals(baseAd.getAdType(), "2")) {
                if (baseAd.getImageUrlList() != null && baseAd.getImageUrlList().size() > 1) {
                    i = 5;
                } else if (baseAd.getMainImageWidth() > baseAd.getMainImageHeight()) {
                    str = descriptionText;
                    descriptionText = title;
                    i = 1;
                } else {
                    i = 2;
                }
            }
            str = descriptionText;
            descriptionText = title;
        }
        HashMap map = new HashMap();
        this.f13020aY = map;
        map.put("native_material_type", Integer.valueOf(i));
        this.f13020aY.put("native_material_tittle", descriptionText);
        this.f13020aY.put("native_material_publisher_name", str);
        this.f13020aY.put("native_material_package_name", appPackageName);
        this.f13020aY.put("native_material_interaction_type", Integer.valueOf(nativeAdInteractionType));
    }

    /* JADX INFO: renamed from: bg */
    public final int m9719bg() {
        return this.f13062ba;
    }

    /* JADX INFO: renamed from: Y */
    public final void m9613Y(int i) {
        this.f13062ba = i;
    }

    /* JADX INFO: renamed from: bh */
    public final int m9720bh() {
        return this.f13063bb;
    }

    /* JADX INFO: renamed from: Z */
    public final void m9615Z(int i) {
        this.f13063bb = i;
    }

    /* JADX INFO: renamed from: q */
    public final void m9809q(long j) {
        this.f13064bc = j;
    }

    /* JADX INFO: renamed from: bi */
    public final long m9721bi() {
        return this.f13064bc;
    }

    /* JADX INFO: renamed from: bj */
    public final C4602aa m9722bj() {
        return this.f13065bd;
    }

    /* JADX INFO: renamed from: a */
    public final void m9624a(C4602aa c4602aa) {
        this.f13065bd = c4602aa;
    }

    /* JADX INFO: renamed from: bk */
    public final boolean m9723bk() {
        if (this.f13066be != 2 || this.f13067bf <= 0 || this.f13068bg != 4) {
            return false;
        }
        int i = this.f13003aH;
        return i == -1 || i == 4;
    }

    /* JADX INFO: renamed from: aa */
    public final void m9662aa(int i) {
        this.f13066be = i;
    }

    /* JADX INFO: renamed from: bl */
    public final int m9724bl() {
        return this.f13066be;
    }

    /* JADX INFO: renamed from: bm */
    public final long m9725bm() {
        return this.f13067bf;
    }

    /* JADX INFO: renamed from: r */
    public final void m9813r(long j) {
        this.f13067bf = j;
    }

    /* JADX INFO: renamed from: ab */
    public final void m9664ab(int i) {
        this.f13068bg = i;
    }

    /* JADX INFO: renamed from: bn */
    public final int m9726bn() {
        return this.f13068bg;
    }

    /* JADX INFO: renamed from: bo */
    public final int m9727bo() {
        return this.f13069bh;
    }

    /* JADX INFO: renamed from: ac */
    public final void m9666ac(int i) {
        this.f13069bh = i;
    }

    /* JADX INFO: renamed from: bU */
    private String m9557bU() {
        return this.f13070bi;
    }

    /* JADX INFO: renamed from: p */
    public final void m9806p(String str) {
        this.f13070bi = str;
    }

    /* JADX INFO: renamed from: bp */
    public final JSONArray m9728bp() {
        return this.f13072bk;
    }

    /* JADX INFO: renamed from: b */
    public final void m9701b(JSONArray jSONArray) {
        this.f13072bk = jSONArray;
    }

    /* JADX INFO: renamed from: bq */
    public final JSONArray m9729bq() {
        return this.f13073bl;
    }

    /* JADX INFO: renamed from: c */
    public final void m9744c(JSONArray jSONArray) {
        this.f13073bl = jSONArray;
    }

    /* JADX INFO: renamed from: br */
    public final int m9730br() {
        return this.f13074bm;
    }

    /* JADX INFO: renamed from: ad */
    public final void m9668ad(int i) {
        this.f13074bm = i;
    }

    /* JADX INFO: renamed from: bs */
    public final JSONArray m9731bs() {
        return this.f13075bn;
    }

    /* JADX INFO: renamed from: d */
    public final void m9750d(JSONArray jSONArray) {
        this.f13075bn = jSONArray;
    }

    /* JADX INFO: renamed from: bt */
    public final JSONArray m9732bt() {
        return this.f13076bo;
    }

    /* JADX INFO: renamed from: e */
    public final void m9756e(JSONArray jSONArray) {
        this.f13076bo = jSONArray;
    }

    /* JADX INFO: renamed from: bu */
    public final JSONArray m9733bu() {
        return this.f13071bj;
    }

    /* JADX INFO: renamed from: f */
    public final void m9762f(JSONArray jSONArray) {
        this.f13071bj = jSONArray;
    }

    /* JADX INFO: renamed from: bv */
    public final int m9734bv() {
        return this.f13077bp;
    }

    /* JADX INFO: renamed from: ae */
    public final void m9670ae(int i) {
        this.f13077bp = i;
    }

    /* JADX INFO: renamed from: bw */
    public final long m9735bw() {
        return this.f13078bq;
    }

    /* JADX INFO: renamed from: s */
    public final void m9816s(long j) {
        this.f13078bq = j;
    }

    /* JADX INFO: renamed from: bx */
    public final double m9736bx() {
        return this.f13079br;
    }

    /* JADX INFO: renamed from: i */
    public final void m9774i(double d) {
        this.f13079br = d;
    }

    /* JADX INFO: renamed from: by */
    public final long m9737by() {
        return this.f13080bs;
    }

    /* JADX INFO: renamed from: t */
    public final void m9819t(long j) {
        this.f13080bs = j;
    }

    /* JADX INFO: renamed from: bz */
    public final boolean m9738bz() {
        C4605ad c4605ad = this.f13041at;
        if (c4605ad != null) {
            return c4605ad.m8877r();
        }
        return false;
    }

    /* JADX INFO: renamed from: bA */
    public final int m9702bA() {
        return this.f13001aF;
    }

    /* JADX INFO: renamed from: af */
    public final void m9672af(int i) {
        this.f13001aF = i;
    }

    /* JADX INFO: renamed from: bB */
    public final String m9703bB() {
        C4605ad c4605ad = this.f13041at;
        if (c4605ad != null) {
            return c4605ad.m8882w();
        }
        return "";
    }

    /* JADX INFO: renamed from: bC */
    public final String m9704bC() {
        C4605ad c4605ad = this.f13041at;
        if (c4605ad != null) {
            return c4605ad.getOriginRequestId();
        }
        return "";
    }

    /* JADX INFO: renamed from: u */
    public final void m9822u(long j) {
        this.f13058bJ = j;
    }

    /* JADX INFO: renamed from: bD */
    public final long m9705bD() {
        return this.f13058bJ;
    }

    /* JADX INFO: renamed from: ag */
    public final void m9674ag(int i) {
        this.f13059bK = i;
    }

    /* JADX INFO: renamed from: bE */
    public final int m9706bE() {
        return this.f13059bK;
    }

    /* JADX INFO: renamed from: bF */
    public final double m9707bF() {
        return this.f13061bM;
    }

    /* JADX INFO: renamed from: j */
    public final void m9779j(double d) {
        this.f13061bM = d;
    }

    /* JADX INFO: renamed from: bG */
    public final String m9708bG() {
        return this.f13060bL;
    }

    /* JADX INFO: renamed from: q */
    public final void m9810q(String str) {
        this.f13060bL = str;
    }

    /* JADX INFO: renamed from: bV */
    private String m9558bV() {
        return this.f12970B;
    }

    /* JADX INFO: renamed from: s */
    private void m9562s(String str) {
        this.f12970B = str;
    }

    /* JADX INFO: renamed from: bW */
    private String m9559bW() {
        return this.f12971C;
    }

    /* JADX INFO: renamed from: t */
    private void m9563t(String str) {
        this.f12971C = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m9629a(C4670l c4670l) {
        this.f12996aA = c4670l;
    }

    /* JADX INFO: renamed from: bH */
    public final C4670l m9709bH() {
        return this.f12996aA;
    }

    /* JADX INFO: renamed from: bI */
    public final int m9710bI() {
        return this.f13053bE;
    }

    /* JADX INFO: renamed from: ah */
    public final void m9676ah(int i) {
        this.f13053bE = i;
    }

    /* JADX INFO: renamed from: bJ */
    public final boolean m9711bJ() {
        return this.f13054bF == 1;
    }

    /* JADX INFO: renamed from: ai */
    public final void m9678ai(int i) {
        this.f13054bF = i;
    }

    /* JADX INFO: renamed from: bK */
    public final long m9712bK() {
        return this.f13055bG;
    }

    /* JADX INFO: renamed from: v */
    public final void m9825v(long j) {
        this.f13055bG = j;
    }

    /* JADX INFO: renamed from: as */
    public final boolean m9688as() {
        int i = this.f12972D;
        return i == 66 || i == 67;
    }

    /* JADX INFO: renamed from: a */
    public final void m9626a(C4605ad c4605ad, int i, int i2, int i3) {
        this.f12989U = i2;
        this.f12985Q = c4605ad.getPrice();
        this.f13095j = c4605ad.getSortPrice();
        this.f12969A = c4605ad.getRmbPrice();
        this.f13004aI = c4605ad.getCurrency();
        this.f12987S = c4605ad.token;
        this.f13044aw = c4605ad.f12463m;
        this.f13039ar = 0;
        this.f13042au = i;
        this.f13041at = c4605ad;
        this.f13043av = i3;
        if (i3 == 1) {
            this.f12988T = "";
        }
        if (this.f13021aZ != null) {
            String strM8871l = c4605ad.m8871l();
            int iM8873n = c4605ad.m8873n();
            String strM8872m = c4605ad.m8872m();
            this.f13021aZ.m9061b(strM8871l);
            this.f13021aZ.m9065d(strM8872m);
            this.f13021aZ.m9057a(iM8873n);
        }
    }
}
