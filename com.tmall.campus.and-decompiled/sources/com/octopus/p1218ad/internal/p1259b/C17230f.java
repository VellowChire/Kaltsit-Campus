package com.octopus.p1218ad.internal.p1259b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.ali.user.mobile.login.model.LoginConstant;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.InterfaceC17084a;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17298i;
import com.octopus.p1218ad.internal.C17300k;
import com.octopus.p1218ad.internal.C17301l;
import com.octopus.p1218ad.internal.C17304o;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.C17309t;
import com.octopus.p1218ad.internal.C17310u;
import com.octopus.p1218ad.internal.EnumC17299j;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1260c.C17249q;
import com.octopus.p1218ad.internal.p1260c.C17252t;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.listener.OnCpaListener;
import com.octopus.p1218ad.model.AdLogoInfo;
import com.octopus.p1218ad.model.ComplianceInfo;
import com.octopus.p1218ad.model.ShakeValue;
import com.octopus.p1218ad.p1219a.C17085a;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1219a.C17089e;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1219a.C17092h;
import com.octopus.p1218ad.p1219a.C17093i;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1232d.C17139a;
import com.octopus.p1218ad.p1232d.C17171b;
import com.octopus.p1218ad.p1232d.C17181c;
import com.octopus.p1218ad.p1232d.p1256b.C17174c;
import com.octopus.p1218ad.p1232d.p1256b.C17175d;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.OctUtil;
import com.octopus.p1218ad.utils.ThreadUtils;
import com.p1574uc.crashsdk.export.LogType;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.f */
/* JADX INFO: compiled from: ServerResponse.java */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"NewApi"})
public class C17230f {

    /* JADX INFO: renamed from: A */
    private boolean f63502A;

    /* JADX INFO: renamed from: B */
    private int f63503B;

    /* JADX INFO: renamed from: C */
    private int f63504C;

    /* JADX INFO: renamed from: D */
    private boolean f63505D;

    /* JADX INFO: renamed from: E */
    private int f63506E;

    /* JADX INFO: renamed from: F */
    private AdLogoInfo f63507F;

    /* JADX INFO: renamed from: G */
    private AdLogoInfo f63508G;

    /* JADX INFO: renamed from: H */
    private boolean f63509H;

    /* JADX INFO: renamed from: I */
    private boolean f63510I;

    /* JADX INFO: renamed from: J */
    private boolean f63511J;

    /* JADX INFO: renamed from: K */
    private boolean f63512K;

    /* JADX INFO: renamed from: L */
    private int f63513L;

    /* JADX INFO: renamed from: M */
    private int f63514M;

    /* JADX INFO: renamed from: N */
    private String f63515N;

    /* JADX INFO: renamed from: O */
    private String f63516O;

    /* JADX INFO: renamed from: P */
    private int f63517P;

    /* JADX INFO: renamed from: Q */
    private int f63518Q;

    /* JADX INFO: renamed from: R */
    private int f63519R;

    /* JADX INFO: renamed from: S */
    private int f63520S;

    /* JADX INFO: renamed from: T */
    private int f63521T;

    /* JADX INFO: renamed from: U */
    private int f63522U;

    /* JADX INFO: renamed from: V */
    private int f63523V;

    /* JADX INFO: renamed from: W */
    private boolean f63524W;

    /* JADX INFO: renamed from: X */
    private boolean f63525X;

    /* JADX INFO: renamed from: Y */
    private boolean f63526Y;

    /* JADX INFO: renamed from: Z */
    private boolean f63527Z;

    /* JADX INFO: renamed from: a */
    public String f63528a;

    /* JADX INFO: renamed from: aA */
    private int f63529aA;

    /* JADX INFO: renamed from: aB */
    private String f63530aB;

    /* JADX INFO: renamed from: aC */
    private String f63531aC;

    /* JADX INFO: renamed from: aD */
    private String f63532aD;

    /* JADX INFO: renamed from: aE */
    private String f63533aE;

    /* JADX INFO: renamed from: aF */
    private ComplianceInfo f63534aF;

    /* JADX INFO: renamed from: aG */
    private C17093i f63535aG;

    /* JADX INFO: renamed from: aH */
    private C17087c.b f63536aH;

    /* JADX INFO: renamed from: aI */
    private C17087c.p f63537aI;

    /* JADX INFO: renamed from: aJ */
    private C17087c.x f63538aJ;

    /* JADX INFO: renamed from: aK */
    private List<C17087c.i> f63539aK;

    /* JADX INFO: renamed from: aL */
    private String f63540aL;

    /* JADX INFO: renamed from: aM */
    private String f63541aM;

    /* JADX INFO: renamed from: aN */
    private long f63542aN;

    /* JADX INFO: renamed from: aO */
    private EnumC17305p f63543aO;

    /* JADX INFO: renamed from: aP */
    private C17253d f63544aP;

    /* JADX INFO: renamed from: aQ */
    private List<Pair<EnumC17299j, String>> f63545aQ;

    /* JADX INFO: renamed from: aR */
    private String f63546aR;

    /* JADX INFO: renamed from: aS */
    private String f63547aS;

    /* JADX INFO: renamed from: aT */
    private String f63548aT;

    /* JADX INFO: renamed from: aU */
    private String f63549aU;

    /* JADX INFO: renamed from: aV */
    private String f63550aV;

    /* JADX INFO: renamed from: aW */
    private String f63551aW;

    /* JADX INFO: renamed from: aX */
    private boolean f63552aX;

    /* JADX INFO: renamed from: aY */
    private boolean f63553aY;

    /* JADX INFO: renamed from: aZ */
    private boolean f63554aZ;

    /* JADX INFO: renamed from: aa */
    private Boolean f63555aa;

    /* JADX INFO: renamed from: ab */
    private boolean f63556ab;

    /* JADX INFO: renamed from: ac */
    private boolean f63557ac;

    /* JADX INFO: renamed from: ad */
    private boolean f63558ad;

    /* JADX INFO: renamed from: ae */
    private boolean f63559ae;

    /* JADX INFO: renamed from: af */
    private boolean f63560af;

    /* JADX INFO: renamed from: ag */
    private String f63561ag;

    /* JADX INFO: renamed from: ah */
    private String f63562ah;

    /* JADX INFO: renamed from: ai */
    private String f63563ai;

    /* JADX INFO: renamed from: aj */
    private String f63564aj;

    /* JADX INFO: renamed from: ak */
    private String f63565ak;

    /* JADX INFO: renamed from: al */
    private String f63566al;

    /* JADX INFO: renamed from: am */
    private String f63567am;

    /* JADX INFO: renamed from: an */
    private int f63568an;

    /* JADX INFO: renamed from: ao */
    private Map<String, Object> f63569ao;

    /* JADX INFO: renamed from: ap */
    private C17095a f63570ap;

    /* JADX INFO: renamed from: aq */
    private C17229e f63571aq;

    /* JADX INFO: renamed from: ar */
    private C17087c.k f63572ar;

    /* JADX INFO: renamed from: as */
    private C17087c.l f63573as;

    /* JADX INFO: renamed from: at */
    private C17087c.z f63574at;

    /* JADX INFO: renamed from: au */
    private C17092h f63575au;

    /* JADX INFO: renamed from: av */
    private ShakeValue f63576av;

    /* JADX INFO: renamed from: aw */
    private WebView f63577aw;

    /* JADX INFO: renamed from: ax */
    private C17089e f63578ax;

    /* JADX INFO: renamed from: ay */
    private C17300k.a f63579ay;

    /* JADX INFO: renamed from: az */
    private C17087c.b.a f63580az;

    /* JADX INFO: renamed from: b */
    public String f63581b;

    /* JADX INFO: renamed from: ba */
    private boolean f63582ba;

    /* JADX INFO: renamed from: bb */
    private LinkedList<String> f63583bb;

    /* JADX INFO: renamed from: bc */
    private HashMap<String, Object> f63584bc;

    /* JADX INFO: renamed from: bd */
    private boolean f63585bd;

    /* JADX INFO: renamed from: be */
    private boolean f63586be;

    /* JADX INFO: renamed from: bf */
    private boolean f63587bf;

    /* JADX INFO: renamed from: bg */
    private long f63588bg;

    /* JADX INFO: renamed from: bh */
    private long f63589bh;

    /* JADX INFO: renamed from: bi */
    private boolean f63590bi;

    /* JADX INFO: renamed from: bj */
    private int f63591bj;

    /* JADX INFO: renamed from: bk */
    private boolean f63592bk;

    /* JADX INFO: renamed from: bl */
    private boolean f63593bl;

    /* JADX INFO: renamed from: c */
    private C17091g.a f63594c;

    /* JADX INFO: renamed from: d */
    private int f63595d;

    /* JADX INFO: renamed from: e */
    private int f63596e;

    /* JADX INFO: renamed from: f */
    private int f63597f;

    /* JADX INFO: renamed from: g */
    private int f63598g;

    /* JADX INFO: renamed from: h */
    private int f63599h;

    /* JADX INFO: renamed from: i */
    private int f63600i;

    /* JADX INFO: renamed from: j */
    private int f63601j;

    /* JADX INFO: renamed from: k */
    private boolean f63602k;

    /* JADX INFO: renamed from: l */
    private boolean f63603l;

    /* JADX INFO: renamed from: m */
    private boolean f63604m;

    /* JADX INFO: renamed from: n */
    private boolean f63605n;

    /* JADX INFO: renamed from: o */
    private boolean f63606o;

    /* JADX INFO: renamed from: p */
    private boolean f63607p;

    /* JADX INFO: renamed from: q */
    private boolean f63608q;

    /* JADX INFO: renamed from: r */
    private boolean f63609r;

    /* JADX INFO: renamed from: s */
    private boolean f63610s;

    /* JADX INFO: renamed from: t */
    private boolean f63611t;

    /* JADX INFO: renamed from: u */
    private boolean f63612u;

    /* JADX INFO: renamed from: v */
    private boolean f63613v;

    /* JADX INFO: renamed from: w */
    private boolean f63614w;

    /* JADX INFO: renamed from: x */
    private boolean f63615x;

    /* JADX INFO: renamed from: y */
    private boolean f63616y;

    /* JADX INFO: renamed from: z */
    private boolean f63617z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m74933c(String str) {
    }

    /* JADX INFO: renamed from: b */
    public void m74999b() {
    }

    /* JADX INFO: renamed from: b */
    public void m75002b(boolean z) {
    }

    /* JADX INFO: renamed from: d */
    public void m75006d() {
    }

    /* JADX INFO: renamed from: a */
    public void m74981a(boolean z) {
        this.f63509H = z;
    }

    /* JADX INFO: renamed from: a */
    public C17087c.b m74971a() {
        return this.f63536aH;
    }

    /* JADX INFO: renamed from: a */
    private void m74916a(C17087c.b bVar) {
        this.f63536aH = bVar;
        this.f63539aK = bVar.m73590v();
        this.f63580az = bVar.m73584p();
        this.f63578ax = bVar.m73586r();
        this.f63529aA = bVar.m73566d();
        this.f63530aB = bVar.m73569e();
        this.f63531aC = bVar.m73571f();
        this.f63532aD = bVar.m73573g();
        this.f63533aE = bVar.m73575h();
        this.f63534aF = bVar.m73577i();
        this.f63535aG = bVar.m73585q();
        this.f63546aR = bVar.m73546a();
        this.f63547aS = bVar.m73557b();
        this.f63550aV = bVar.m73563c();
        this.f63552aX = bVar.m73581m();
        this.f63553aY = bVar.m73580l();
        this.f63554aZ = bVar.m73582n();
        this.f63582ba = bVar.m73583o();
        this.f63551aW = bVar.m73578j();
        if (TextUtils.isEmpty(this.f63531aC)) {
            this.f63531aC = "OctopusAd";
        }
        if (TextUtils.isEmpty(this.f63530aB)) {
            this.f63530aB = "OctopusAd";
        }
        if (TextUtils.isEmpty(this.f63532aD)) {
            this.f63532aD = "Ad Download";
        }
        if (!TextUtils.isEmpty(this.f63564aj)) {
            if (this.f63564aj.startsWith("https://") || this.f63564aj.startsWith("http://")) {
                new C17309t(this.f63564aj).m75611a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.b.f.1
                    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
                    /* JADX INFO: renamed from: a */
                    public void mo74910a(int i, boolean z, String str) {
                        if (!z || TextUtils.isEmpty(str)) {
                            return;
                        }
                        try {
                            C17230f.this.m74933c(new JSONObject(str).optString("data"));
                        } catch (Exception e) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                        }
                    }
                }).m75079b();
            } else {
                m74933c(this.f63564aj);
            }
        }
        if (this.f63582ba) {
            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.f.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (TextUtils.isEmpty(C17230f.this.f63546aR)) {
                            return;
                        }
                        Context contextM75598l = C17306q.m75560a().m75598l();
                        C17230f.this.f63577aw = new WebView(new MutableContextWrapper(contextM75598l));
                        C17252t.m75161a(C17230f.this.f63577aw);
                        C17230f.this.f63577aw.loadUrl(C17230f.this.f63546aR);
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74978a(final OnCpaListener onCpaListener) {
        try {
            if (this.f63558ad || this.f63523V <= 0 || onCpaListener == null) {
                return;
            }
            this.f63558ad = true;
            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.f.4
                @Override // java.lang.Runnable
                public void run() {
                    new C17309t(C17306q.m75560a().m75600n() + "/sdk/cpa/callback?requestId=" + C17230f.this.f63563ai).m75611a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.b.f.4.1
                        @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
                        /* JADX INFO: renamed from: a */
                        public void mo74910a(int i, boolean z, String str) {
                            if (!z || TextUtils.isEmpty(str)) {
                                return;
                            }
                            onCpaListener.onCpaResult(str.equals("true"));
                        }
                    }).m75079b();
                }
            }, ((long) this.f63523V) * 1000);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74976a(C17085a c17085a, boolean z) {
        C17253d c17253d = this.f63544aP;
        if (c17253d != null) {
            c17253d.m75177c(System.currentTimeMillis());
            if (c17085a != null) {
                c17085a.m73457c(System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74979a(String str) {
        C17253d c17253d = this.f63544aP;
        if (c17253d != null) {
            C17304o.m75556a(new C17301l("RENDERFAIL", c17253d.m75175c(), this.f63544aP.m75164a(), System.currentTimeMillis() - this.f63544aP.m75187h(), str));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75003c() {
        if (this.f63544aP != null) {
            C17304o.m75556a(new C17301l("FEEDBACK", m75008e(), this.f63563ai, System.currentTimeMillis() - this.f63544aP.m75188i()));
        }
    }

    public C17230f(C17087c.u uVar, C17253d c17253d, EnumC17305p enumC17305p, String str, String str2) {
        this.f63595d = 0;
        this.f63596e = 1;
        this.f63597f = 0;
        this.f63598g = 0;
        this.f63599h = 0;
        this.f63600i = 0;
        this.f63601j = 0;
        this.f63602k = false;
        this.f63603l = false;
        this.f63604m = false;
        this.f63605n = false;
        this.f63606o = false;
        this.f63607p = false;
        this.f63608q = false;
        this.f63609r = true;
        this.f63610s = false;
        this.f63611t = true;
        this.f63612u = false;
        this.f63613v = false;
        this.f63614w = false;
        this.f63615x = false;
        this.f63616y = false;
        this.f63617z = false;
        this.f63502A = false;
        this.f63503B = 0;
        this.f63504C = 0;
        this.f63505D = false;
        this.f63506E = 0;
        this.f63507F = new AdLogoInfo();
        this.f63508G = new AdLogoInfo();
        this.f63509H = false;
        this.f63520S = 0;
        this.f63522U = 1;
        this.f63524W = false;
        this.f63525X = false;
        this.f63526Y = true;
        this.f63527Z = true;
        this.f63545aQ = new LinkedList();
        this.f63583bb = new LinkedList<>();
        this.f63584bc = new HashMap<>();
        this.f63585bd = false;
        this.f63586be = false;
        this.f63591bj = 0;
        if (uVar == null) {
            C17238f.m75090a();
            return;
        }
        C17238f.m75094a(uVar.toString());
        this.f63544aP = c17253d;
        this.f63543aO = enumC17305p;
        this.f63563ai = str;
        this.f63548aT = str2;
        m74917a(uVar);
    }

    public C17230f(boolean z) {
        this.f63595d = 0;
        this.f63596e = 1;
        this.f63597f = 0;
        this.f63598g = 0;
        this.f63599h = 0;
        this.f63600i = 0;
        this.f63601j = 0;
        this.f63602k = false;
        this.f63603l = false;
        this.f63604m = false;
        this.f63605n = false;
        this.f63606o = false;
        this.f63607p = false;
        this.f63608q = false;
        this.f63609r = true;
        this.f63610s = false;
        this.f63611t = true;
        this.f63612u = false;
        this.f63613v = false;
        this.f63614w = false;
        this.f63615x = false;
        this.f63616y = false;
        this.f63617z = false;
        this.f63502A = false;
        this.f63503B = 0;
        this.f63504C = 0;
        this.f63505D = false;
        this.f63506E = 0;
        this.f63507F = new AdLogoInfo();
        this.f63508G = new AdLogoInfo();
        this.f63509H = false;
        this.f63520S = 0;
        this.f63522U = 1;
        this.f63524W = false;
        this.f63525X = false;
        this.f63526Y = true;
        this.f63527Z = true;
        this.f63545aQ = new LinkedList();
        this.f63583bb = new LinkedList<>();
        this.f63584bc = new HashMap<>();
        this.f63585bd = false;
        this.f63591bj = 0;
        this.f63586be = z;
    }

    /* JADX INFO: renamed from: e */
    public String m75008e() {
        return this.f63515N;
    }

    /* JADX INFO: renamed from: f */
    public String m75009f() {
        return this.f63561ag;
    }

    /* JADX INFO: renamed from: g */
    public String m75010g() {
        return this.f63562ah;
    }

    /* JADX INFO: renamed from: h */
    public String m75011h() {
        return this.f63565ak;
    }

    /* JADX INFO: renamed from: i */
    public String m75012i() {
        return this.f63548aT;
    }

    /* JADX INFO: renamed from: j */
    public C17087c.l m75013j() {
        return this.f63573as;
    }

    /* JADX INFO: renamed from: k */
    public C17087c.z m75014k() {
        return this.f63574at;
    }

    /* JADX INFO: renamed from: a */
    private void m74917a(C17087c.u uVar) {
        this.f63561ag = uVar.m73776i();
        this.f63562ah = uVar.m73777j();
        this.f63566al = uVar.m73779l();
        this.f63522U = uVar.m73767e();
        this.f63523V = uVar.m73770f();
        this.f63527Z = uVar.m73780m();
        this.f63555aa = uVar.m73781n();
        this.f63556ab = uVar.m73782o();
        this.f63557ac = uVar.m73783p();
        this.f63572ar = uVar.m73784q();
        this.f63573as = uVar.m73785r();
        this.f63574at = uVar.m73786s();
        this.f63565ak = uVar.m73778k();
        this.f63575au = uVar.m73787t();
        this.f63569ao = uVar.m73789v();
        this.f63576av = uVar.m73788u();
        if (m74930b(uVar)) {
            EnumC17305p enumC17305p = this.f63543aO;
            if (enumC17305p == EnumC17305p.PREFETCH) {
                if (m74936d(uVar)) {
                    return;
                }
            } else if (enumC17305p == EnumC17305p.NATIVE || enumC17305p == EnumC17305p.BANNER || enumC17305p == EnumC17305p.DRAW) {
                if (m74938e(uVar)) {
                    return;
                }
            } else if (m74934c(uVar)) {
                return;
            }
            m74939f(uVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m74930b(C17087c.u uVar) {
        return uVar.m73756b() == 0;
    }

    /* JADX INFO: renamed from: c */
    private boolean m74934c(C17087c.u uVar) {
        if (uVar.m73742a() > 0) {
            C17087c.w wVar = uVar.m73790w().get(0);
            this.f63594c = wVar.m73839c();
            this.f63595d = wVar.m73843d();
            this.f63564aj = wVar.m73847e();
            this.f63596e = wVar.m73851f() == C17091g.h.PORTRAIT ? 1 : 2;
            this.f63600i = Integer.parseInt(wVar.m73859h());
            this.f63599h = Integer.parseInt(wVar.m73862i());
            if (wVar.m73865j() != null && m74988af() == C17091g.a.ADP_INTERSTITIAL) {
                C17087c.f fVarM73865j = wVar.m73865j();
                this.f63597f = Integer.parseInt(fVarM73865j.m73650a());
                this.f63598g = Integer.parseInt(fVarM73865j.m73652b());
            } else if (!C17248p.m75148a(wVar.m73835b()) && m74988af() == C17091g.a.ADP_REWARD) {
                m74980a("REWARD_ITEM", (Object) wVar.m73835b());
            }
            this.f63515N = wVar.m73825a();
            this.f63602k = wVar.m73891y();
            this.f63603l = wVar.m73892z();
            this.f63604m = wVar.m73810A();
            this.f63519R = wVar.m73811B();
            this.f63521T = wVar.m73812C();
            this.f63605n = wVar.m73813D();
            this.f63606o = wVar.m73814E();
            this.f63607p = wVar.m73815F();
            this.f63567am = wVar.m73820K();
            this.f63568an = wVar.m73821L();
            this.f63608q = wVar.m73816G();
            this.f63609r = wVar.m73889w();
            this.f63610s = wVar.m73818I();
            this.f63611t = wVar.m73890x();
            this.f63612u = wVar.m73874m();
            this.f63613v = wVar.m73876n();
            this.f63614w = wVar.m73878o();
            this.f63615x = wVar.m73880p();
            this.f63616y = wVar.m73882q();
            this.f63617z = wVar.m73884r();
            this.f63502A = wVar.m73885s();
            this.f63503B = wVar.m73887u();
            this.f63504C = wVar.m73886t();
            this.f63505D = wVar.m73817H();
            this.f63537aI = wVar.m73868k();
            this.f63538aJ = wVar.m73871l();
            this.f63517P = wVar.m73822M();
            this.f63514M = wVar.m73855g();
            this.f63601j = wVar.m73888v();
            List<C17087c.d> listM73823N = wVar.m73823N();
            if (listM73823N != null && !listM73823N.isEmpty()) {
                this.f63513L = listM73823N.get(0).m73643j();
                this.f63516O = listM73823N.get(0).m73644k();
                this.f63542aN = listM73823N.get(0).m73635c();
            }
            if (this.f63602k && this.f63600i == 0 && this.f63599h == 0) {
                this.f63600i = LoginConstant.RESULT_WINDWANE_CLOSEW;
                this.f63599h = LogType.UNEXP_ANR;
            }
            if (wVar.m73824O() > 0) {
                int i = 0;
                for (C17087c.d dVar : wVar.m73823N()) {
                    if (i == 0) {
                        this.f63541aM = dVar.m73633b();
                        C17177f.m74449a("OctopusAd", "mAdid = " + this.f63541aM);
                    }
                    if (dVar.m73642i() <= 0 || dVar.m73641h().get(0) == null) {
                        this.f63540aL = dVar.m73626a();
                        C17087c.c cVarM73639f = dVar.m73639f();
                        if (cVarM73639f != null) {
                            if (!TextUtils.isEmpty(cVarM73639f.m73618a())) {
                                this.f63507F.setAdurl(cVarM73639f.m73618a());
                                this.f63507F.setType(AdLogoInfo.TYPE_PIC);
                            } else {
                                this.f63507F.setAdurl(cVarM73639f.m73620b());
                                this.f63507F.setType(AdLogoInfo.TYPE_TEXT);
                            }
                            if (!TextUtils.isEmpty(cVarM73639f.m73622c())) {
                                this.f63508G.setAdurl(cVarM73639f.m73622c());
                                this.f63508G.setType(AdLogoInfo.TYPE_PIC);
                            } else {
                                this.f63508G.setAdurl(cVarM73639f.m73624d());
                                this.f63508G.setType(AdLogoInfo.TYPE_TEXT);
                            }
                        }
                        if (dVar.m73638e() > 0) {
                            for (C17087c.a aVar : dVar.m73640g()) {
                                if (this.f63609r) {
                                    for (int i2 = 0; i2 < aVar.m73531d(); i2++) {
                                        if (!C17248p.m75148a(aVar.m73530c().get(i2).m73645a())) {
                                            this.f63583bb.add(aVar.m73530c().get(i2).m73645a());
                                        }
                                    }
                                }
                                if (aVar.m73531d() > 0) {
                                    String strM73645a = aVar.m73530c().get(0).m73645a();
                                    if (aVar.m73524a() == C17091g.f.RENDER_VIDEO || aVar.m73524a() == C17091g.f.RENDER_VAST_VIDEO) {
                                        this.f63545aQ.add(Pair.create(EnumC17299j.VIDEO, strM73645a));
                                    } else {
                                        this.f63545aQ.add(Pair.create(EnumC17299j.IMAGE, strM73645a));
                                    }
                                }
                            }
                        }
                        if (dVar.m73637d() != null) {
                            C17087c.b bVarM73637d = dVar.m73637d();
                            m74916a(bVarM73637d);
                            C17087c.i iVarM73579k = bVarM73637d.m73579k();
                            if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73663a())) {
                                this.f63528a = iVarM73579k.m73663a();
                            }
                            if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73665b())) {
                                this.f63581b = iVarM73579k.m73665b();
                            }
                        }
                    }
                    i++;
                    if (!this.f63545aQ.isEmpty()) {
                        break;
                    }
                }
            }
        } else {
            C17238f.m75102e(C17238f.f63736e, C17238f.m75089a(C17080R.string.blank_ad));
        }
        if (this.f63545aQ.isEmpty()) {
            return false;
        }
        this.f63585bd = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m74936d(C17087c.u uVar) {
        if (uVar.m73742a() > 0) {
            for (C17087c.w wVar : uVar.m73790w()) {
                this.f63609r = wVar.m73889w();
                if (wVar.m73824O() > 0) {
                    for (C17087c.d dVar : wVar.m73823N()) {
                        if (dVar.m73642i() <= 0 || dVar.m73641h().get(0) == null) {
                            if (dVar.m73638e() > 0) {
                                for (C17087c.a aVar : dVar.m73640g()) {
                                    if (this.f63609r) {
                                        for (int i = 0; i < aVar.m73531d(); i++) {
                                            if (!C17248p.m75148a(aVar.m73530c().get(i).m73645a())) {
                                                this.f63583bb.add(aVar.m73530c().get(i).m73645a());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.f63583bb.isEmpty()) {
            return false;
        }
        this.f63585bd = true;
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m74938e(C17087c.u uVar) {
        if (uVar.m73742a() > 0) {
            C17087c.w wVar = uVar.m73790w().get(0);
            this.f63594c = wVar.m73839c();
            this.f63595d = wVar.m73843d();
            this.f63564aj = wVar.m73847e();
            this.f63596e = wVar.m73851f() == C17091g.h.PORTRAIT ? 1 : 2;
            this.f63600i = Integer.parseInt(wVar.m73859h());
            this.f63599h = Integer.parseInt(wVar.m73862i());
            this.f63514M = wVar.m73855g();
            List<C17087c.d> listM73823N = wVar.m73823N();
            if (listM73823N != null && !listM73823N.isEmpty()) {
                this.f63513L = listM73823N.get(0).m73643j();
                this.f63516O = listM73823N.get(0).m73644k();
                this.f63542aN = listM73823N.get(0).m73635c();
            }
            this.f63515N = wVar.m73825a();
            this.f63602k = wVar.m73891y();
            this.f63603l = wVar.m73892z();
            this.f63604m = wVar.m73810A();
            this.f63519R = wVar.m73811B();
            this.f63521T = wVar.m73812C();
            this.f63605n = wVar.m73813D();
            this.f63606o = wVar.m73814E();
            this.f63607p = wVar.m73815F();
            this.f63567am = wVar.m73820K();
            this.f63568an = wVar.m73821L();
            this.f63608q = wVar.m73816G();
            this.f63609r = wVar.m73889w();
            this.f63610s = wVar.m73818I();
            this.f63611t = wVar.m73890x();
            this.f63612u = wVar.m73874m();
            this.f63613v = wVar.m73876n();
            this.f63614w = wVar.m73878o();
            this.f63615x = wVar.m73880p();
            this.f63616y = wVar.m73882q();
            this.f63617z = wVar.m73884r();
            this.f63502A = wVar.m73885s();
            this.f63503B = wVar.m73887u();
            this.f63504C = wVar.m73886t();
            this.f63505D = wVar.m73817H();
            this.f63537aI = wVar.m73868k();
            this.f63538aJ = wVar.m73871l();
            this.f63517P = wVar.m73822M();
            this.f63601j = wVar.m73888v();
            if (this.f63602k && this.f63600i == 0 && this.f63599h == 0) {
                this.f63600i = LoginConstant.RESULT_WINDWANE_CLOSEW;
                this.f63599h = LogType.UNEXP_ANR;
            }
            if (wVar.m73824O() > 0) {
                for (C17087c.d dVar : wVar.m73823N()) {
                    if (dVar.m73642i() <= 0 || dVar.m73641h().get(0) == null) {
                        this.f63540aL = dVar.m73626a();
                        if (dVar.m73638e() >= 0) {
                            for (C17087c.a aVar : dVar.m73640g()) {
                                if (this.f63609r) {
                                    for (int i = 0; i < aVar.m73531d(); i++) {
                                        if (!C17248p.m75148a(aVar.m73530c().get(i).m73645a())) {
                                            this.f63583bb.add(aVar.m73530c().get(i).m73645a());
                                        }
                                    }
                                }
                                if (aVar.m73524a() == C17091g.f.RENDER_JSON || aVar.m73524a() == C17091g.f.RENDER_VIDEO) {
                                    if (aVar.m73531d() > 0) {
                                        try {
                                            C17087c.c cVarM73639f = dVar.m73639f();
                                            if (cVarM73639f != null) {
                                                if (!TextUtils.isEmpty(cVarM73639f.m73618a())) {
                                                    this.f63507F.setAdurl(cVarM73639f.m73618a());
                                                    this.f63507F.setType(AdLogoInfo.TYPE_PIC);
                                                } else {
                                                    this.f63507F.setAdurl(cVarM73639f.m73620b());
                                                    this.f63507F.setType(AdLogoInfo.TYPE_TEXT);
                                                }
                                                if (!TextUtils.isEmpty(cVarM73639f.m73622c())) {
                                                    this.f63508G.setAdurl(cVarM73639f.m73622c());
                                                    this.f63508G.setType(AdLogoInfo.TYPE_PIC);
                                                } else {
                                                    this.f63508G.setAdurl(cVarM73639f.m73624d());
                                                    this.f63508G.setType(AdLogoInfo.TYPE_TEXT);
                                                }
                                            }
                                            C17229e c17229eM74806a = C17229e.m74806a(new JSONObject(aVar.m73528b()));
                                            this.f63571aq = c17229eM74806a;
                                            c17229eM74806a.m74886a(this);
                                            this.f63571aq.m74897c(m74960P());
                                            this.f63571aq.m74880a(m75021r());
                                            this.f63571aq.m74892b(m74996an());
                                            this.f63571aq.m74887a(m74995am());
                                            this.f63571aq.m74894b(wVar.m73819J());
                                            if (aVar.m73524a() == C17091g.f.RENDER_VIDEO) {
                                                this.f63571aq.m74889a(true);
                                            }
                                            if (dVar.m73637d() != null) {
                                                m74916a(dVar.m73637d());
                                                C17087c.b bVarM73637d = dVar.m73637d();
                                                this.f63571aq.m74893b(!C17248p.m75148a(this.f63546aR) ? this.f63546aR : this.f63551aW);
                                                this.f63571aq.m74884a(dVar.m73637d());
                                                C17087c.i iVarM73579k = bVarM73637d.m73579k();
                                                if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73663a())) {
                                                    this.f63571aq.m74896c(iVarM73579k.m73663a());
                                                }
                                                if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73665b())) {
                                                    this.f63571aq.m74899d(iVarM73579k.m73665b());
                                                }
                                                List<C17087c.i> listM73590v = bVarM73637d.m73590v();
                                                if (listM73590v != null && !listM73590v.isEmpty()) {
                                                    for (int i2 = 0; i2 < listM73590v.size(); i2++) {
                                                        String strM73665b = listM73590v.get(i2).m73665b();
                                                        if (!TextUtils.isEmpty(strM73665b)) {
                                                            this.f63571aq.m74899d(strM73665b);
                                                        }
                                                        String strM73663a = listM73590v.get(i2).m73663a();
                                                        if (!TextUtils.isEmpty(strM73663a)) {
                                                            this.f63571aq.m74896c(strM73663a);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                                        }
                                        if (this.f63571aq != null) {
                                            this.f63585bd = true;
                                            return true;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } else {
            C17238f.m75102e(C17238f.f63736e, C17238f.m75089a(C17080R.string.blank_ad));
        }
        if (this.f63545aQ.isEmpty()) {
            return false;
        }
        this.f63585bd = true;
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m74939f(C17087c.u uVar) {
        if (uVar.m73742a() > 0) {
            C17087c.w wVar = uVar.m73790w().get(0);
            List<C17087c.d> listM73823N = wVar.m73823N();
            if (listM73823N != null && !listM73823N.isEmpty()) {
                C17087c.d dVar = listM73823N.get(0);
                if (dVar.m73637d() != null) {
                    C17087c.b bVarM73637d = dVar.m73637d();
                    m74916a(bVarM73637d);
                    C17087c.i iVarM73579k = bVarM73637d.m73579k();
                    if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73663a())) {
                        this.f63528a = iVarM73579k.m73663a();
                    }
                    if (iVarM73579k != null && !TextUtils.isEmpty(iVarM73579k.m73665b())) {
                        this.f63581b = iVarM73579k.m73665b();
                    }
                }
            }
            this.f63594c = wVar.m73839c();
            this.f63595d = wVar.m73843d();
            this.f63564aj = wVar.m73847e();
            this.f63596e = wVar.m73851f() == C17091g.h.PORTRAIT ? 1 : 2;
            this.f63599h = Integer.parseInt(wVar.m73859h());
            this.f63600i = Integer.parseInt(wVar.m73862i());
            this.f63514M = wVar.m73855g();
            List<C17087c.d> listM73823N2 = wVar.m73823N();
            if (listM73823N2 != null && !listM73823N2.isEmpty()) {
                this.f63513L = listM73823N2.get(0).m73643j();
                this.f63516O = listM73823N2.get(0).m73644k();
                this.f63542aN = listM73823N2.get(0).m73635c();
            }
            this.f63597f = 0;
            this.f63598g = 0;
            if (wVar.m73865j() != null && m74988af() == C17091g.a.ADP_INTERSTITIAL) {
                C17087c.f fVarM73865j = wVar.m73865j();
                this.f63597f = Integer.parseInt(fVarM73865j.m73650a());
                this.f63598g = Integer.parseInt(fVarM73865j.m73652b());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public NativeAdResponse m75015l() {
        return this.f63571aq;
    }

    /* JADX INFO: renamed from: m */
    public EnumC17305p m75016m() {
        return this.f63543aO;
    }

    /* JADX INFO: renamed from: n */
    public List<Pair<EnumC17299j, String>> m75017n() {
        return this.f63545aQ;
    }

    /* JADX INFO: renamed from: o */
    public int m75018o() {
        return this.f63599h;
    }

    /* JADX INFO: renamed from: p */
    public int m75019p() {
        return this.f63600i;
    }

    /* JADX INFO: renamed from: q */
    public int m75020q() {
        return this.f63513L;
    }

    /* JADX INFO: renamed from: r */
    public int m75021r() {
        return this.f63514M;
    }

    /* JADX INFO: renamed from: s */
    public String m75022s() {
        return this.f63516O;
    }

    /* JADX INFO: renamed from: t */
    public long m75023t() {
        return this.f63542aN;
    }

    /* JADX INFO: renamed from: u */
    public boolean m75024u() {
        return this.f63585bd;
    }

    /* JADX INFO: renamed from: v */
    public boolean m75025v() {
        return this.f63586be;
    }

    /* JADX INFO: renamed from: w */
    public HashMap<String, Object> m75026w() {
        return this.f63584bc;
    }

    /* JADX INFO: renamed from: a */
    public void m74980a(String str, Object obj) {
        this.f63584bc.put(str, obj);
    }

    /* JADX INFO: renamed from: x */
    public boolean m75027x() {
        return this.f63602k;
    }

    /* JADX INFO: renamed from: y */
    public boolean m75028y() {
        return this.f63608q;
    }

    /* JADX INFO: renamed from: z */
    public boolean m75029z() {
        return this.f63609r;
    }

    /* JADX INFO: renamed from: A */
    public boolean m74945A() {
        return this.f63611t;
    }

    /* JADX INFO: renamed from: B */
    public int m74946B() {
        return this.f63522U;
    }

    /* JADX INFO: renamed from: C */
    public boolean m74947C() {
        return this.f63612u;
    }

    /* JADX INFO: renamed from: D */
    public boolean m74948D() {
        return this.f63613v;
    }

    /* JADX INFO: renamed from: E */
    public int m74949E() {
        return this.f63503B;
    }

    /* JADX INFO: renamed from: F */
    public int m74950F() {
        return this.f63504C;
    }

    /* JADX INFO: renamed from: G */
    public int m74951G() {
        return this.f63598g;
    }

    /* JADX INFO: renamed from: H */
    public int m74952H() {
        return this.f63597f;
    }

    /* JADX INFO: renamed from: I */
    public int m74953I() {
        return this.f63596e;
    }

    /* JADX INFO: renamed from: J */
    public int m74954J() {
        return this.f63595d;
    }

    /* JADX INFO: renamed from: K */
    public C17087c.p m74955K() {
        return this.f63537aI;
    }

    /* JADX INFO: renamed from: L */
    public C17087c.x m74956L() {
        return this.f63538aJ;
    }

    /* JADX INFO: renamed from: M */
    public boolean m74957M() {
        return this.f63614w;
    }

    /* JADX INFO: renamed from: N */
    public boolean m74958N() {
        return this.f63615x;
    }

    /* JADX INFO: renamed from: O */
    public boolean m74959O() {
        return this.f63616y;
    }

    /* JADX INFO: renamed from: P */
    public boolean m74960P() {
        return this.f63617z;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m74961Q() {
        return this.f63502A;
    }

    /* JADX INFO: renamed from: R */
    public boolean m74962R() {
        return this.f63527Z;
    }

    /* JADX INFO: renamed from: S */
    public Boolean m74963S() {
        return this.f63555aa;
    }

    /* JADX INFO: renamed from: T */
    public boolean m74964T() {
        return this.f63556ab;
    }

    /* JADX INFO: renamed from: U */
    public boolean m74965U() {
        return this.f63557ac;
    }

    /* JADX INFO: renamed from: V */
    public boolean m74966V() {
        return this.f63604m;
    }

    /* JADX INFO: renamed from: W */
    public boolean m74967W() {
        return this.f63607p;
    }

    /* JADX INFO: renamed from: X */
    public boolean m74968X() {
        return this.f63606o;
    }

    /* JADX INFO: renamed from: Y */
    public String m74969Y() {
        return this.f63547aS;
    }

    /* JADX INFO: renamed from: Z */
    public String m74970Z() {
        return this.f63550aV;
    }

    /* JADX INFO: renamed from: aa */
    public ShakeValue m74983aa() {
        return this.f63576av;
    }

    /* JADX INFO: renamed from: ab */
    public Map<String, Object> m74984ab() {
        return this.f63569ao;
    }

    /* JADX INFO: renamed from: a */
    public void m74982a(final boolean z, final InterfaceC17084a interfaceC17084a) {
        List<C17087c.i> listM73590v;
        this.f63526Y = z;
        int i = this.f63506E;
        if (i <= 0) {
            this.f63506E = i + 1;
            if (!C17248p.m75148a(this.f63528a)) {
                new C17298i(this.f63528a).m75079b();
                this.f63528a = "";
            }
            C17087c.b bVar = this.f63536aH;
            if (bVar == null || (listM73590v = bVar.m73590v()) == null) {
                return;
            }
            for (int i2 = 0; i2 < listM73590v.size(); i2++) {
                C17087c.i iVar = listM73590v.get(i2);
                if (iVar != null && !TextUtils.isEmpty(iVar.m73663a())) {
                    String strReplace = iVar.m73663a().replace("__oct_ms_time__", String.valueOf(System.currentTimeMillis())).replace("__oct_s_time__", String.valueOf(System.currentTimeMillis() / 1000));
                    if (strReplace.contains("?rv=1")) {
                        ViewUtil.openLocalBrowser(strReplace, this.f63601j);
                    } else {
                        if (strReplace.contains("track=oct")) {
                            if (this.f63524W) {
                                strReplace = strReplace + "&opt=10";
                            } else if (this.f63525X) {
                                strReplace = strReplace + "&opt=1";
                            } else if (!z) {
                                strReplace = strReplace + "&opt=4";
                            } else if (!this.f63527Z) {
                                strReplace = strReplace + "&opt=11";
                            }
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C17253d c17253d = this.f63544aP;
                        if (c17253d != null) {
                            jCurrentTimeMillis = c17253d.m75187h();
                        }
                        C17310u c17310u = new C17310u("imp", this.f63515N, this.f63563ai, jCurrentTimeMillis, strReplace, m74997ao(), this.f63552aX);
                        if (strReplace.contains("track=octimp")) {
                            c17310u.m75621a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.b.f.5
                                @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
                                /* JADX INFO: renamed from: a */
                                public void mo74910a(int i3, boolean z2, String str) {
                                    InterfaceC17084a interfaceC17084a2 = interfaceC17084a;
                                    if (interfaceC17084a2 != null) {
                                        if (z2) {
                                            z2 = z;
                                        }
                                        interfaceC17084a2.mo73445a(z2);
                                    }
                                }
                            });
                        }
                        c17310u.m75620a();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74913a(int i, String str, int i2) {
        List<C17087c.i> listM73590v;
        Context contextM75598l;
        C17087c.k kVar;
        try {
            C17087c.b bVar = this.f63536aH;
            if (bVar == null || i2 != 1 || (listM73590v = bVar.m73590v()) == null) {
                return;
            }
            for (int i3 = 0; i3 < listM73590v.size(); i3++) {
                C17087c.i iVar = listM73590v.get(i3);
                if (iVar != null && !TextUtils.isEmpty(iVar.m73667c())) {
                    String strM73667c = iVar.m73667c();
                    if (strM73667c.contains("track=oct")) {
                        int iM74925aq = m74925aq();
                        if (iM74925aq != 0) {
                            strM73667c = strM73667c + "&opt=" + iM74925aq;
                        }
                        String str2 = strM73667c + "&result=" + i;
                        if (i == 0 && (contextM75598l = C17306q.m75560a().m75598l()) != null && (kVar = this.f63572ar) != null && kVar.m73680a() == 1) {
                            new C17139a().m74315a(contextM75598l, this.f63572ar.m73686c(), this.f63572ar.m73687d(), this.f63572ar.m73683b());
                        }
                        m74922a(str2, str);
                    } else if (i == 0) {
                        new C17298i(strM73667c).m75079b();
                    }
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74922a(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.octopus.ad.internal.b.f.6
            @Override // java.lang.Runnable
            public void run() {
                byte[] bytes;
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("message", str2);
                        bytes = jSONObject.toString().getBytes();
                    } else {
                        bytes = new byte[0];
                    }
                    C17175d.m74447a(str, bytes);
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    public void m74972a(int i) {
        C17253d c17253d;
        if (this.f63511J || (c17253d = this.f63544aP) == null) {
            return;
        }
        this.f63511J = true;
        C17304o.m75556a(new C17301l("CHANGECONFIG", c17253d.m75175c(), this.f63544aP.m75183e(), i, System.currentTimeMillis() - this.f63544aP.m75188i()));
    }

    /* JADX INFO: renamed from: ac */
    public void m74985ac() {
        if (this.f63511J || this.f63544aP == null) {
            return;
        }
        this.f63511J = true;
    }

    /* JADX INFO: renamed from: b */
    public void m75000b(int i) {
        if (this.f63512K) {
            return;
        }
        this.f63512K = true;
        new C17298i(C17249q.m75151a(C17306q.m75560a().m75601o() + "/sdk/nurl?second_price=${SECOND_PRICE}&slot_id=${SLOT_ID}&adx_code=zysdk2", i, this.f63515N)).m75079b();
    }

    /* JADX INFO: renamed from: a */
    public void m74973a(int i, String str, String str2) {
        List<C17087c.i> listM73590v;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || (listM73590v = bVar.m73590v()) == null) {
            return;
        }
        for (int i2 = 0; i2 < listM73590v.size(); i2++) {
            C17087c.i iVar = listM73590v.get(i2);
            if (iVar != null && !TextUtils.isEmpty(iVar.m73671e())) {
                new C17298i(C17249q.m75152a(iVar.m73671e(), i, str, str2)).m75079b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75005c(boolean z) {
        this.f63525X = z;
    }

    /* JADX INFO: renamed from: d */
    public void m75007d(boolean z) {
        this.f63524W = z;
    }

    /* JADX INFO: renamed from: a */
    public void m74975a(View view, int i, boolean z, C17088d c17088d) {
        Context context;
        if (view == null) {
            context = C17306q.m75560a().m75598l();
        } else {
            context = view.getContext();
        }
        Context context2 = context;
        int i2 = this.f63520S + 1;
        this.f63520S = i2;
        m74974a(context2, i, this.f63524W, this.f63525X, z, c17088d, i2);
    }

    /* JADX INFO: renamed from: a */
    private void m74918a(C17088d c17088d) {
        int iM74925aq;
        if (this.f63536aH == null || this.f63539aK == null) {
            return;
        }
        for (int i = 0; i < this.f63539aK.size(); i++) {
            C17087c.i iVar = this.f63539aK.get(i);
            if (iVar != null && !TextUtils.isEmpty(iVar.m73665b())) {
                String strM73665b = iVar.m73665b();
                if (strM73665b.contains("?rv=1")) {
                    ViewUtil.openLocalBrowser(strM73665b, this.f63601j);
                } else {
                    if (strM73665b.contains("track=oct") && (iM74925aq = m74925aq()) != 0) {
                        strM73665b = strM73665b + "&opt=" + iM74925aq;
                    }
                    String strM75153a = C17249q.m75153a(strM73665b, c17088d, this.f63578ax);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C17253d c17253d = this.f63544aP;
                    if (c17253d != null) {
                        jCurrentTimeMillis = c17253d.m75188i();
                    }
                    new C17310u("clk", this.f63515N, this.f63563ai, jCurrentTimeMillis, strM75153a, m74998ap(), this.f63552aX).m75620a();
                }
            }
        }
        this.f63539aK = null;
    }

    /* JADX INFO: renamed from: aq */
    private int m74925aq() {
        if (this.f63524W) {
            return 10;
        }
        if (this.f63525X) {
            return 1;
        }
        if (!this.f63526Y) {
            return 4;
        }
        if (!this.f63527Z) {
            return 11;
        }
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.f63555aa;
        if (bool != bool2) {
            int i = this.f63518Q;
            if (i != 0) {
                return i;
            }
            if (this.f63556ab) {
                return 12;
            }
            if (Boolean.FALSE == bool2) {
                return 8;
            }
        }
        return 0;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public void m74974a(final Context context, int i, boolean z, boolean z2, boolean z3, C17088d c17088d, final int i2) {
        boolean z4;
        int i3 = i;
        if (!TextUtils.isEmpty(this.f63567am)) {
            this.f63559ae = true;
            OctUtil.m75641a().m75647a(this.f63567am);
            m74972a(OctUtil.m75641a().m75651d());
        }
        this.f63518Q = i3;
        this.f63524W = z;
        this.f63525X = z2;
        this.f63526Y = z3;
        if (z) {
            this.f63518Q = 10;
        } else if (z2) {
            this.f63518Q = 1;
        }
        C17177f.m74449a("OctopusAd", "handleClick========" + this.f63510I);
        if (!this.f63510I) {
            this.f63510I = true;
            m74918a(c17088d);
        }
        C17177f.m74449a("OctopusAd", "mDeepLinkUrl:" + this.f63547aS + ",appDownloadURL = " + this.f63533aE + ",mLandingPageUrl = " + this.f63546aR);
        boolean zM74478d = C17180i.m74478d(context, this.f63531aC);
        if ((!this.f63603l || zM74478d || this.f63529aA == 3) && !TextUtils.isEmpty(this.f63547aS)) {
            try {
                if (C17306q.m75560a().m75592f() && ((z4 = this.f63604m) || this.f63605n)) {
                    if (!z4) {
                        this.f63550aV = null;
                    }
                    if ((i3 != 0 || z2 || z) && z4 && !this.f63605n) {
                        this.f63560af = true;
                        OctUtil.m75641a().m75642a(context, 1008);
                    }
                    this.f63549aU = this.f63547aS;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("packageName", this.f63531aC);
                        jSONObject.put("link", this.f63547aS);
                        this.f63549aU = jSONObject.toString();
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    }
                    if (this.f63521T > 0 && Build.MANUFACTURER.equalsIgnoreCase("vivo") && !C17306q.m75560a().f64265z) {
                        C17306q.m75560a().f64265z = true;
                        OctUtil.m75641a().m75642a(context.getApplicationContext(), 1003);
                        new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.f.7
                            @Override // java.lang.Runnable
                            public void run() {
                                OctUtil.m75641a().m75649b(context, C17230f.this.f63549aU, C17230f.this.f63550aV, C17230f.this.f63605n, new OctUtil.InterfaceC17340C() { // from class: com.octopus.ad.internal.b.f.7.1
                                    @Override // com.octopus.p1218ad.utils.OctUtil.InterfaceC17340C
                                    /* JADX INFO: renamed from: e */
                                    public String mo75030e(String str) {
                                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                        C17230f.this.m74915a(context, str, i2);
                                        return null;
                                    }
                                });
                            }
                        }, this.f63521T);
                    } else {
                        OctUtil.m75641a().m75649b(context, this.f63549aU, this.f63550aV, this.f63605n, new OctUtil.InterfaceC17340C() { // from class: com.octopus.ad.internal.b.f.8
                            @Override // com.octopus.p1218ad.utils.OctUtil.InterfaceC17340C
                            /* JADX INFO: renamed from: e */
                            public String mo75030e(String str) {
                                C17230f.this.m74915a(context, str, i2);
                                return null;
                            }
                        });
                    }
                } else {
                    m74914a(context, i2);
                }
                C17300k.m75534a().m75535a(new C17300k.a() { // from class: com.octopus.ad.internal.b.f.9
                    @Override // com.octopus.p1218ad.internal.C17300k.a
                    /* JADX INFO: renamed from: a */
                    public void mo74909a(String str) {
                        if ("AppSelfForeground".equals(str)) {
                            if (C17230f.this.f63559ae) {
                                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.b.f.9.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            OctUtil.m75641a().m75652e();
                                            C17230f.this.f63559ae = false;
                                        } catch (Throwable th) {
                                            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                                        }
                                        if (C17230f.this.f63560af) {
                                            return;
                                        }
                                        C17300k.m75534a().m75537b(this);
                                    }
                                }, C17230f.this.f63568an);
                            }
                            if (C17230f.this.f63560af) {
                                OctUtil.m75641a().m75642a(context, 1009);
                                C17230f.this.f63560af = false;
                                if (C17230f.this.f63559ae) {
                                    return;
                                }
                                C17300k.m75534a().m75537b(this);
                            }
                        }
                    }
                });
                m74926ar();
                this.f63579ay = new C17300k.a() { // from class: com.octopus.ad.internal.b.f.10
                    @Override // com.octopus.p1218ad.internal.C17300k.a
                    /* JADX INFO: renamed from: a */
                    public void mo74909a(String str) {
                        if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                            C17230f.this.m74913a(0, "", i2);
                            C17230f.this.m74926ar();
                        }
                    }
                };
                C17300k.m75534a().m75535a(this.f63579ay);
                m74913a(9, "", i2);
                return;
            } catch (Throwable th) {
                m74929b(context);
                m74913a(-9, th.getMessage(), i2);
                return;
            }
        }
        if (TextUtils.isEmpty(this.f63533aE) || this.f63529aA != 2) {
            if (this.f63529aA == 6) {
                boolean zM74923a = m74923a(context);
                m74913a(zM74923a ? 0 : -2, "", i2);
                if (zM74923a) {
                    return;
                }
                m74929b(context);
                return;
            }
            m74929b(context);
            return;
        }
        if (zM74478d) {
            C17174c.m74443a(context, this.f63531aC);
            return;
        }
        if (m74986ad() && i3 == 0) {
            i3 = 6;
        }
        File fileM74442a = C17174c.m74442a(context);
        String absolutePath = fileM74442a != null ? fileM74442a.getAbsolutePath() : "";
        C17181c.m74498a(context).m74508b(context).m74506a(this.f63563ai).m74503a(this.f63570ap).m74505a(this.f63534aF).m74507a(m74986ad()).m74501a(i3).m74502a(this.f63536aH).m74504a(new C17171b(this.f63533aE, this.f63531aC + ".apk", this.f63531aC, absolutePath, this.f63530aB, this.f63532aD, context.getPackageName() + ".octopus.provider", this.f63580az)).m74511c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ar */
    public void m74926ar() {
        if (this.f63579ay != null) {
            C17300k.m75534a().m75537b(this.f63579ay);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74915a(Context context, String str, int i) {
        int i2;
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strSubstring = "";
                if (str.equals("1")) {
                    i2 = 1;
                } else if (str.equals(BiddingConst.ADN_ID.OTHER)) {
                    i2 = -1;
                } else if (str.startsWith("-2,")) {
                    strSubstring = str.substring(3);
                    i2 = -2;
                } else if (str.equals("-3")) {
                    i2 = -3;
                } else if (str.equals("-4")) {
                    if (this.f63554aZ) {
                        m74929b(context);
                    }
                    i2 = -4;
                } else {
                    strSubstring = str;
                    i2 = -5;
                }
                if (i2 == -1 || i2 == -2 || i2 == -3) {
                    m74914a(context, i);
                }
                m74913a(i2, strSubstring, i);
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m74923a(Context context) {
        if (this.f63535aG == null || !C17180i.m74471b("com.tencent.mm.opensdk.openapi.IWXAPI")) {
            return false;
        }
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, this.f63535aG.m74080b());
        if (!iwxapiCreateWXAPI.isWXAppInstalled()) {
            return false;
        }
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = this.f63535aG.m74082c();
        req.path = this.f63535aG.m74078a();
        req.miniprogramType = 0;
        return iwxapiCreateWXAPI.sendReq(req);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    private void m74914a(Context context, int i) {
        try {
            if (TextUtils.isEmpty(this.f63547aS)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f63547aS));
            intent.setFlags(268500993);
            context.startActivity(intent);
        } catch (Exception e) {
            m74929b(context);
            m74913a(-9, e.getMessage(), i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74929b(Context context) {
        WebView webView;
        if (TextUtils.isEmpty(this.f63546aR)) {
            return;
        }
        if (this.f63553aY && this.f63509H) {
            if (this.f63546aR.startsWith("http")) {
                m74927as();
                if (this.f63582ba && (webView = this.f63577aw) != null) {
                    ViewUtil.openLocalBrowser(webView, this.f63601j);
                    return;
                } else {
                    ViewUtil.openLocalBrowser(this.f63546aR, this.f63601j);
                    return;
                }
            }
            return;
        }
        ViewUtil.openSystemBrowser(context, this.f63546aR);
    }

    /* JADX INFO: renamed from: as */
    private void m74927as() {
        if (!C17306q.m75560a().m75592f() || TextUtils.isEmpty(this.f63566al)) {
            return;
        }
        C17306q.m75560a().m75578a(this.f63519R);
        C17085a c17085a = new C17085a();
        c17085a.m73466g(this.f63515N);
        c17085a.m73449a(this.f63563ai);
        c17085a.m73464f(this.f63566al);
        C17306q.m75560a().f64258m.put("dpForbid", c17085a);
    }

    /* JADX INFO: renamed from: ad */
    public boolean m74986ad() {
        C17087c.x xVar = this.f63538aJ;
        return (xVar == null || xVar.m73904b() == null || this.f63538aJ.m73904b().m73678a() != 1) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public void m74977a(C17095a c17095a) {
        this.f63570ap = c17095a;
    }

    /* JADX INFO: renamed from: ae */
    public LinkedList<String> m74987ae() {
        return this.f63583bb;
    }

    /* JADX INFO: renamed from: af */
    public C17091g.a m74988af() {
        return this.f63594c;
    }

    /* JADX INFO: renamed from: ag */
    public int m74989ag() {
        return this.f63519R;
    }

    /* JADX INFO: renamed from: ah */
    public void m74990ah() {
        List<C17087c.aa> listM73589u;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || this.f63587bf || (listM73589u = bVar.m73589u()) == null) {
            return;
        }
        this.f63588bg = System.currentTimeMillis();
        for (int i = 0; i < listM73589u.size(); i++) {
            m75001b(listM73589u.get(i).m73532a());
            this.f63587bf = true;
        }
    }

    /* JADX INFO: renamed from: ai */
    public void m74991ai() {
        List<C17087c.aa> listM73589u;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || this.f63590bi || !this.f63587bf || (listM73589u = bVar.m73589u()) == null) {
            return;
        }
        for (int i = 0; i < listM73589u.size(); i++) {
            m75001b(listM73589u.get(i).m73534b());
            this.f63590bi = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75004c(int i) {
        List<C17087c.aa> listM73589u;
        String strM73540e;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || this.f63591bj == i || !this.f63587bf || (listM73589u = bVar.m73589u()) == null) {
            return;
        }
        for (int i2 = 0; i2 < listM73589u.size(); i2++) {
            C17087c.aa aaVar = listM73589u.get(i2);
            if (i == 1) {
                strM73540e = aaVar.m73536c();
            } else if (i == 2) {
                strM73540e = aaVar.m73538d();
            } else if (i != 3) {
                strM73540e = "";
            } else {
                strM73540e = aaVar.m73540e();
            }
            m75001b(strM73540e);
            this.f63591bj = i;
        }
    }

    /* JADX INFO: renamed from: aj */
    public void m74992aj() {
        List<C17087c.aa> listM73589u;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || this.f63592bk || !this.f63587bf || (listM73589u = bVar.m73589u()) == null) {
            return;
        }
        this.f63589bh = System.currentTimeMillis();
        for (int i = 0; i < listM73589u.size(); i++) {
            m75001b(listM73589u.get(i).m73542f());
            this.f63592bk = true;
        }
    }

    /* JADX INFO: renamed from: ak */
    public void m74993ak() {
        List<C17087c.aa> listM73589u;
        C17087c.b bVar = this.f63536aH;
        if (bVar == null || this.f63593bl || !this.f63587bf || (listM73589u = bVar.m73589u()) == null) {
            return;
        }
        for (int i = 0; i < listM73589u.size(); i++) {
            m75001b(listM73589u.get(i).m73544g());
            this.f63593bl = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75001b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new C17298i(C17249q.m75154a(str, this.f63575au, this.f63588bg, this.f63589bh)).m75079b();
    }

    /* JADX INFO: renamed from: al */
    public void m74994al() {
        m75006d();
        m74926ar();
        if (this.f63577aw != null) {
            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.f.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C17230f.this.f63577aw != null) {
                            C17230f.this.f63577aw.destroy();
                            C17230f.this.f63577aw = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        } else {
            m74993ak();
        }
    }

    /* JADX INFO: renamed from: am */
    public AdLogoInfo m74995am() {
        return this.f63507F;
    }

    /* JADX INFO: renamed from: an */
    public AdLogoInfo m74996an() {
        return this.f63508G;
    }

    /* JADX INFO: renamed from: ao */
    public ArrayList<String> m74997ao() {
        C17087c.b bVar = this.f63536aH;
        if (bVar != null) {
            return bVar.m73587s();
        }
        return null;
    }

    /* JADX INFO: renamed from: ap */
    public ArrayList<String> m74998ap() {
        C17087c.b bVar = this.f63536aH;
        if (bVar != null) {
            return bVar.m73588t();
        }
        return null;
    }
}
