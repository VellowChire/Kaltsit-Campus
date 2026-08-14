package com.kwad.components.p890ad.interstitial.p926f.p927a;

import android.app.Activity;
import android.app.Dialog;
import android.os.Vibrator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13971n;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.C13846a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14044ak;
import com.kwad.components.core.webview.jshandler.C14050aq;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14062bb;
import com.kwad.components.core.webview.jshandler.C14071bk;
import com.kwad.components.core.webview.jshandler.C14093x;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.components.core.webview.tachikoma.C14104b;
import com.kwad.components.core.webview.tachikoma.C14130c;
import com.kwad.components.core.webview.tachikoma.C14163e;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14111g;
import com.kwad.components.core.webview.tachikoma.p1043b.C14118n;
import com.kwad.components.core.webview.tachikoma.p1043b.C14121q;
import com.kwad.components.core.webview.tachikoma.p1044c.C14131a;
import com.kwad.components.core.webview.tachikoma.p1044c.C14133c;
import com.kwad.components.core.webview.tachikoma.p1044c.C14134d;
import com.kwad.components.core.webview.tachikoma.p1044c.C14142l;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.p923c.C13185b;
import com.kwad.components.p890ad.interstitial.p924d.C13187a;
import com.kwad.components.p890ad.interstitial.p924d.C13188b;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.p928g.C13202a;
import com.kwad.components.p890ad.interstitial.p928g.C13203b;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.components.p890ad.interstitial.report.C13211c;
import com.kwad.components.p890ad.p917h.p918a.p919a.C13163a;
import com.kwad.components.p890ad.p917h.p918a.p919a.C13164b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.p1120j.C15068d;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13195b extends AbstractC13194a {

    /* JADX INFO: renamed from: oe */
    private static long f55964oe = 400;

    /* JADX INFO: renamed from: dm */
    private FrameLayout f55965dm;

    /* JADX INFO: renamed from: hu */
    private C15044d f55967hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f55968hw;

    /* JADX INFO: renamed from: iY */
    private C14059az f55969iY;

    /* JADX INFO: renamed from: od */
    @Nullable
    private C13164b f55971od;

    /* JADX INFO: renamed from: og */
    private boolean f55973og;

    /* JADX INFO: renamed from: oh */
    private C14163e f55974oh;

    /* JADX INFO: renamed from: of */
    private boolean f55972of = false;

    /* JADX INFO: renamed from: nx */
    private final C13197c.b f55970nx = new C13197c.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.1
        @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.b
        /* JADX INFO: renamed from: c */
        public final void mo60319c(long j, long j2) {
            C13209a.m60492eV().m60496b(C13195b.this.f55998mN.mAdTemplate, j, j2);
            if (C13195b.this.f55974oh != null) {
                C14131a c14131a = new C14131a();
                c14131a.auh = C13195b.this.f55998mN.f56007mP ? 1 : 0;
                C13195b.this.f55974oh.m65232b(c14131a);
            }
        }
    };

    /* JADX INFO: renamed from: fF */
    private InterfaceC15067c f55966fF = new C15068d() { // from class: com.kwad.components.ad.interstitial.f.a.b.9
        @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bz */
        public final void mo59300bz() {
            if (C13195b.this.f55969iY != null && !C13195b.this.f55972of) {
                C13195b.m60275a(C13195b.this, true);
                C13195b.this.f55969iY.m65092yx();
                C13195b.this.f55969iY.m65093yy();
            }
            if (C13195b.this.f55969iY != null) {
                C13195b.this.f55969iY.m65090yB();
            }
            if (C13195b.this.f55971od != null) {
                C13195b.this.f55971od.m60101gc();
            }
            if (!C13195b.this.f55973og) {
                C13195b.this.f55998mN.f56005lx.getTimerHelper().startTiming();
            }
            if (C13195b.this.f55973og || C13195b.this.f55998mN.f56009mR || C13195b.this.f55998mN.f56004ls == null) {
                return;
            }
            C13195b.this.f55998mN.f56004ls.onAdShow();
            C13211c.m60505eZ().m60516c(C13195b.this.f55998mN.mAdTemplate, 3);
            C13195b.m60281b(C13195b.this, true);
        }

        @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bA */
        public final void mo59299bA() {
            if (C13195b.this.f55969iY != null) {
                C13195b.this.f55969iY.m65091yC();
            }
            if (C13195b.this.f55971od != null) {
                C13195b.this.f55971od.m60100gb();
            }
        }
    };

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getRegisterViewKey() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60275a(C13195b c13195b, boolean z) {
        c13195b.f55972of = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m60281b(C13195b c13195b, boolean z) {
        c13195b.f55973og = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        FrameLayout frameLayout = (FrameLayout) findViewById(C14385R.id.ksad_tk_view);
        this.f55965dm = frameLayout;
        frameLayout.setVisibility(0);
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55972of = false;
        this.f55973og = false;
        C15599by.m71277b(getContext(), this.f55968hw);
        C15044d c15044d = this.f55967hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
        C13203b c13203b = this.f55998mN.f56003lq;
        if (c13203b != null) {
            c13203b.mo65467b(this.f55966fF);
        }
        this.f55998mN.m60342b(this.f55970nx);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69116ep(this.f55998mN.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_interstitial";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f55965dm;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        this.f55965dm.setVisibility(8);
        AbstractC14174g abstractC14174g = this.f55998mN.f56012mU;
        if (abstractC14174g != null) {
            getTkTemplateId();
            abstractC14174g.mo60054x(getTKReaderScene());
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C13211c.m60505eZ().m60509F(this.f55998mN.mAdTemplate);
        AbstractC14174g abstractC14174g = this.f55998mN.f56012mU;
        if (abstractC14174g != null) {
            abstractC14174g.mo60053a(getTkTemplateId(), 0L, 0L, 0L);
        }
        if (this.f55969iY != null && this.f55998mN.f56003lq.mo59205ah()) {
            this.f55972of = true;
            this.f55969iY.m65092yx();
            this.f55969iY.m65093yy();
        }
        this.f55998mN.f56003lq.mo65466a(this.f55966fF);
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        C13164b c13164bM60094M = C13164b.m60094M(this.f55998mN.mAdTemplate);
        this.f55971od = c13164bM60094M;
        if (c13164bM60094M != null) {
            c13164bM60094M.m60098a(new C13164b.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.10
                @Override // com.kwad.components.p890ad.p917h.p918a.p919a.C13164b.b
                /* JADX INFO: renamed from: ab */
                public final void mo60102ab(int i) {
                    if (i == C13164b.f55793rg) {
                        C13195b.this.f55998mN.m60346c(C13195b.this.getContext(), C13195b.this.f55998mN.mAdTemplate);
                        C13195b.this.f55998mN.m60339a(true, -1, null);
                    }
                    C13195b.this.m60287eC();
                }
            });
            interfaceC14529t.mo65540c(this.f55971od);
            this.f55971od.m60099az();
        }
        interfaceC14529t.mo65540c(m60294eQ());
        interfaceC14529t.mo65540c(new C14050aq(getOpenNewPageListener()));
        if (C15133b.m69040dW(C15136e.m69168eO(this.f55998mN.mAdTemplate))) {
            interfaceC14529t.mo65540c(new C14062bb(new C14062bb.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.11
                @Override // com.kwad.components.core.webview.jshandler.C14062bb.a
                /* JADX INFO: renamed from: cR */
                public final void mo59859cR() {
                    C13195b.this.m60283cL();
                }
            }));
        }
        interfaceC14529t.mo65540c(m60293eP());
        interfaceC14529t.mo65540c(m60292eO());
        interfaceC14529t.mo65540c(m60290eM());
        interfaceC14529t.mo65540c(m60272a(c15229b));
        interfaceC14529t.mo65540c(m60295eR());
        interfaceC14529t.mo65540c(m60291eN());
        interfaceC14529t.mo65540c(new C14121q() { // from class: com.kwad.components.ad.interstitial.f.a.b.12
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14121q, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C13971n.m64726i(C13195b.this.getContext(), C13195b.this.f55998mN.mAdTemplate);
            }
        });
        this.f55974oh = m60289eL();
        this.f55998mN.m60336a(this.f55970nx);
        interfaceC14529t.mo65540c(this.f55974oh);
        interfaceC14529t.mo65540c(new C14104b(new C14104b.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.13
            @Override // com.kwad.components.core.webview.tachikoma.C14104b.a
            /* JADX INFO: renamed from: eU */
            public final void mo60320eU() {
                C13187a.m60233L(C13195b.this.getContext());
            }
        }));
        interfaceC14529t.mo65540c(m60288eK());
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f55969iY = c14059az;
    }

    /* JADX INFO: renamed from: eK */
    private C14130c m60288eK() {
        return new C14130c() { // from class: com.kwad.components.ad.interstitial.f.a.b.14
            @Override // com.kwad.components.core.webview.tachikoma.C14130c, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C14133c c14133c = new C14133c();
                c14133c.auj = C13187a.m60235dX();
                interfaceC15242c.mo64925b(c14133c);
            }
        };
    }

    /* JADX INFO: renamed from: eL */
    private C14163e m60289eL() {
        return new C14163e() { // from class: com.kwad.components.ad.interstitial.f.a.b.15
            @Override // com.kwad.components.core.webview.tachikoma.C14163e, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C14131a c14131a = new C14131a();
                c14131a.auh = C13195b.this.f55998mN.f56007mP ? 1 : 0;
                interfaceC15242c.mo64925b(c14131a);
            }
        };
    }

    /* JADX INFO: renamed from: eM */
    private C14111g m60290eM() {
        C14142l c14142l = new C14142l();
        c14142l.auq = this.f55998mN.f56019nb;
        return new C14111g(c14142l);
    }

    /* JADX INFO: renamed from: eN */
    private C13163a m60291eN() {
        final C13163a c13163a = new C13163a();
        this.f55998mN.f56014mW.add(new C13197c.d() { // from class: com.kwad.components.ad.interstitial.f.a.b.16
            @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.d
            /* JADX INFO: renamed from: ei */
            public final void mo60321ei() {
                c13163a.m60093ga();
            }
        });
        return c13163a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C14095z m60272a(C15229b c15229b) {
        return new C14095z(c15229b, this.f55998mN.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.interstitial.f.a.b.2
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a != null) {
                    C13209a.m60492eV().m60495a(C13195b.this.f55998mN.mAdTemplate, c15252a.bdh, c15252a.f59666nm);
                    C13195b.this.f55998mN.f56007mP = true;
                    C13195b.this.f55998mN.m60345c(c15252a.bdh, c15252a.f59666nm);
                    if (C13195b.this.f55998mN.f56005lx == null || !C13188b.m60236x(C13195b.this.f55998mN.mAdTemplate)) {
                        return;
                    }
                    C13195b.this.f55998mN.m60339a(false, -1, C13195b.this.f55998mN.f55999cB);
                    C13195b.this.f55998mN.f56005lx.dismiss();
                    C13195b.this.f55998mN.m60341ac();
                }
            }
        });
    }

    /* JADX INFO: renamed from: eO */
    private C14071bk m60292eO() {
        C14071bk c14071bk = new C14071bk(getContext(), this.f55998mN.mAdTemplate);
        c14071bk.m65113a(new C14071bk.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.3
            @Override // com.kwad.components.core.webview.jshandler.C14071bk.a
            /* JADX INFO: renamed from: eT */
            public final boolean mo60322eT() {
                C13846a.launch(C13195b.this.getContext(), C13195b.this.f55998mN.mAdTemplate);
                C13195b.this.f55998mN.m60339a(true, -1, null);
                C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.interstitial.f.a.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13195b.this.m60287eC();
                    }
                }, 0L);
                return false;
            }
        });
        return c14071bk;
    }

    @NonNull
    /* JADX INFO: renamed from: eP */
    private C14118n m60293eP() {
        return new C14118n() { // from class: com.kwad.components.ad.interstitial.f.a.b.4
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull final InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.4.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14134d c14134d = new C14134d();
                        c14134d.auk = C15562aq.isWifiConnected(C13195b.this.getContext()) || C13195b.this.f55998mN.f56000ce.isDataFlowAutoStart() || C13195b.m60317y(C13195b.this.f55998mN.mAdTemplate);
                        interfaceC15242c.mo64925b(c14134d);
                    }
                }, 0L);
            }
        };
    }

    /* JADX INFO: renamed from: y */
    public static boolean m60317y(@NonNull AdTemplate adTemplate) {
        File fileM68332cO = C15000a.m68327Lx().m68332cO(C15132a.m68775M(C15136e.m69168eO(adTemplate)));
        return fileM68332cO != null && fileM68332cO.exists();
    }

    @NonNull
    /* JADX INFO: renamed from: eQ */
    private C14044ak m60294eQ() {
        return new C14044ak(new C14044ak.b() { // from class: com.kwad.components.ad.interstitial.f.a.b.5
            @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
            /* JADX INFO: renamed from: a */
            public final void mo59365a(final C14044ak.a aVar) {
                if (C13195b.this.f55998mN.f56005lx != null) {
                    C13195b.this.f55998mN.f56001gp.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.5.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            if (aVar.type != 0 || C13195b.this.f55998mN.f56007mP || C13195b.this.f55998mN.f56008mQ || !C13202a.m60443e(C13195b.this.f55998mN)) {
                                C13195b.this.m60296eS();
                                C13197c c13197c = C13195b.this.f55998mN;
                                C14044ak.a aVar2 = aVar;
                                c13197c.m60339a(aVar2.type == 3, aVar2.aqL, null);
                                C13195b.this.m60287eC();
                                return;
                            }
                            C13195b.this.f55998mN.f56008mQ = true;
                            C13185b.m60217K(C13195b.this.getContext());
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: renamed from: eR */
    private C14093x m60295eR() {
        return new C14093x() { // from class: com.kwad.components.ad.interstitial.f.a.b.6
            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: b */
            public final void mo59963b(C14155y c14155y) {
                super.mo59963b(c14155y);
                if (C13195b.this.f55998mN.f56009mR || C13195b.this.f55998mN.f56004ls == null) {
                    return;
                }
                C13195b.this.f55998mN.f56004ls.onVideoPlayStart();
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: d */
            public final void mo60323d(C14155y c14155y) {
                super.mo60323d(c14155y);
                C13195b.this.f55998mN.mAdTemplate.setmCurPlayTime(c14155y.f59496rq);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: c */
            public final void mo59964c(C14155y c14155y) {
                super.mo59964c(c14155y);
                if (C13195b.this.f55998mN.f56009mR || C13195b.this.f55998mN.f56004ls == null) {
                    return;
                }
                C13195b.this.f55998mN.f56004ls.onVideoPlayEnd();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cL */
    public void m60283cL() {
        if (getContext() != null) {
            this.f55968hw = (Vibrator) getContext().getSystemService("vibrator");
        }
        float fM69011dI = C15133b.m69011dI(this.f55998mN.mAdTemplate);
        boolean zM69042dX = C15133b.m69042dX(C15136e.m69168eO(this.f55998mN.mAdTemplate));
        boolean zM69044dY = C15133b.m69044dY(C15136e.m69168eO(this.f55998mN.mAdTemplate));
        if (this.f55967hu == null) {
            C15044d c15044d = new C15044d(zM69042dX, fM69011dI);
            this.f55967hu = c15044d;
            c15044d.m68504bG(zM69044dY);
            this.f55967hu.m68503a(new InterfaceC15042b() { // from class: com.kwad.components.ad.interstitial.f.a.b.7
                @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
                /* JADX INFO: renamed from: cj */
                public final void mo59570cj() {
                }

                @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
                /* JADX INFO: renamed from: a */
                public final void mo59569a(double d) {
                    if (C15609cb.m71322r(C13195b.this.getTKContainer(), 100)) {
                        C13195b.this.m60285d(d);
                    }
                    C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.a.b.7.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13195b.this.f55967hu.m68502NJ();
                        }
                    }, null, 500L);
                }
            });
        }
        this.f55967hu.m68507m(fM69011dI);
        this.f55967hu.m68505cb(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m60285d(double d) {
        this.f55998mN.m60340a(new C13197c.c(getContext()).m60362m(true).m60355c(d).m60352W(2).m60354a(this.f55998mN.f56001gp.getTouchCoords()).m60353X(157));
        C15599by.vibrate(getContext(), this.f55968hw, f55964oe);
    }

    private C14050aq.a getOpenNewPageListener() {
        return new C14050aq.a() { // from class: com.kwad.components.ad.interstitial.f.a.b.8
            @Override // com.kwad.components.core.webview.jshandler.C14050aq.a
            /* JADX INFO: renamed from: a */
            public final void mo59866a(C14015b c14015b) {
                AdWebViewActivityProxy.launch(C13195b.this.getContext(), new AdWebViewActivityProxy.C13832a.a().m64179aY(c14015b.title).m64180aZ(c14015b.url).m64175aQ(true).m64183q(C13195b.this.f55998mN.mAdResultData).m64184ua());
            }
        };
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float height;
        float width;
        float fM66644bB = C14445a.m66644bB(getContext());
        FrameLayout frameLayout = this.f55965dm;
        if (frameLayout != null) {
            height = frameLayout.getHeight();
            width = this.f55965dm.getWidth();
        } else {
            height = 0.0f;
            width = 0.0f;
        }
        if (height == 0.0f || width == 0.0f) {
            aVar.width = (int) ((C15594bt.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
            aVar.height = (int) ((C15594bt.getScreenHeight(getContext()) / fM66644bB) + 0.5f);
        } else {
            aVar.width = (int) ((width / fM66644bB) + 0.5f);
            aVar.height = (int) ((height / fM66644bB) + 0.5f);
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
        super.mo59200a(c14151u);
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55998mN.f56004ls;
        if (adInteractionListener != null) {
            adInteractionListener.onSkippedAd();
        }
        C13197c.a aVar = this.f55998mN.f56010mS;
        if (aVar != null) {
            aVar.mo60179a(-1L, -1L, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eC */
    public void m60287eC() {
        C13197c c13197c = this.f55998mN;
        if (c13197c == null) {
            return;
        }
        AlertDialogC13186d alertDialogC13186d = c13197c.f56005lx;
        if (alertDialogC13186d != null && m60274a(alertDialogC13186d)) {
            this.f55998mN.f56005lx.dismiss();
        }
        try {
            KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55998mN.f56004ls;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClosed();
            }
        } catch (Throwable th) {
            C13589a.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m60274a(Dialog dialog) {
        Activity ownerActivity = dialog.getOwnerActivity();
        return (ownerActivity == null || ownerActivity.isFinishing()) ? false : true;
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.p927a.AbstractC13194a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        this.f55998mN.m60339a(webCloseStatus.closeType == 2, -1, null);
        m60287eC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eS */
    public void m60296eS() {
        C14059az c14059az = this.f55969iY;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f55969iY.m65089yA();
        }
        C13164b c13164b = this.f55971od;
        if (c13164b != null) {
            c13164b.m60100gb();
        }
    }
}
