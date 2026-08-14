package com.kwad.components.core.innerEc.live.p989b.p992c;

import android.content.Intent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.C13659b;
import com.kwad.components.core.innerEc.live.InterfaceC13642a;
import com.kwad.components.core.innerEc.live.base.C13676c;
import com.kwad.components.core.innerEc.live.base.C13677d;
import com.kwad.components.core.innerEc.live.base.C13678e;
import com.kwad.components.core.innerEc.live.base.InterfaceC13674a;
import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.components.core.innerEc.live.config.C13687b;
import com.kwad.components.core.innerEc.live.config.InterfaceC13686a;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.components.core.innerEc.live.end.InterfaceC13705c;
import com.kwad.components.core.innerEc.live.p988a.C13643a;
import com.kwad.components.core.innerEc.live.p988a.C13644b;
import com.kwad.components.core.innerEc.live.p988a.C13645c;
import com.kwad.components.core.innerEc.live.p988a.C13646d;
import com.kwad.components.core.innerEc.live.p988a.C13647e;
import com.kwad.components.core.innerEc.live.p988a.C13648f;
import com.kwad.components.core.innerEc.live.p988a.C13649g;
import com.kwad.components.core.innerEc.live.p988a.C13650h;
import com.kwad.components.core.innerEc.live.p988a.C13651i;
import com.kwad.components.core.innerEc.live.p988a.C13652j;
import com.kwad.components.core.innerEc.live.p988a.C13653k;
import com.kwad.components.core.innerEc.live.p988a.C13654l;
import com.kwad.components.core.innerEc.live.p988a.C13655m;
import com.kwad.components.core.innerEc.live.p988a.C13656n;
import com.kwad.components.core.innerEc.live.p988a.C13657o;
import com.kwad.components.core.innerEc.live.p988a.C13658p;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p996f.C13706a;
import com.kwad.components.core.innerEc.live.p997g.AbstractC13709b;
import com.kwad.components.core.innerEc.live.p997g.AbstractC13710c;
import com.kwad.components.core.innerEc.live.p997g.AbstractC13711d;
import com.kwad.components.core.innerEc.live.p997g.C13712e;
import com.kwad.components.core.innerEc.live.video.p1000a.C13725b;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCActivityLiveInfo;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCShopEntranceControl;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.LiveRewardInfo;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.utils.C15551af;
import com.kwad.sdk.widget.InterfaceC15648g;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13668e extends C13661a implements InterfaceC13679f, InterfaceC14178j {

    /* JADX INFO: renamed from: TD */
    private LiveInfo f58958TD;

    /* JADX INFO: renamed from: UV */
    private C13687b f58960UV;

    /* JADX INFO: renamed from: VG */
    private C14177i f58962VG;

    /* JADX INFO: renamed from: VH */
    private C13645c f58963VH;

    /* JADX INFO: renamed from: VI */
    private C13651i f58964VI;

    /* JADX INFO: renamed from: VJ */
    private C13649g f58965VJ;

    /* JADX INFO: renamed from: VK */
    private C13648f f58966VK;

    /* JADX INFO: renamed from: VL */
    private C13650h f58967VL;

    /* JADX INFO: renamed from: VM */
    private C13654l f58968VM;

    /* JADX INFO: renamed from: VN */
    private C13677d f58969VN;

    /* JADX INFO: renamed from: VO */
    private C13676c f58970VO;

    /* JADX INFO: renamed from: VP */
    private C13678e f58971VP;

    /* JADX INFO: renamed from: VQ */
    private C13706a f58972VQ;

    /* JADX INFO: renamed from: VR */
    private C13646d f58973VR;

    /* JADX INFO: renamed from: VS */
    private C13644b f58974VS;

    /* JADX INFO: renamed from: VT */
    private C13656n f58975VT;

    /* JADX INFO: renamed from: VU */
    private C13653k f58976VU;

    /* JADX INFO: renamed from: VV */
    private C13643a f58977VV;

    /* JADX INFO: renamed from: VW */
    private C13657o f58978VW;

    /* JADX INFO: renamed from: VX */
    private C13655m f58979VX;

    /* JADX INFO: renamed from: Wc */
    private AbstractC13711d f58984Wc;

    /* JADX INFO: renamed from: dG */
    private FrameLayout f58986dG;

    /* JADX INFO: renamed from: do */
    private C14059az f58987do;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: KG */
    private boolean f58957KG = false;

    /* JADX INFO: renamed from: UA */
    private final InterfaceC13674a f58959UA = new InterfaceC13674a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.1
        @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13674a
        /* JADX INFO: renamed from: c */
        public final void mo63599c(float f, float f2) {
            if (C13668e.this.f58979VX != null) {
                C13668e.this.f58979VX.mo61228a(C13655m.m63488a(C13668e.this.getContext(), f, f2));
            }
        }
    };

    /* JADX INFO: renamed from: VY */
    private final SCMessageListener f58980VY = new AbstractC13710c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.3
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo63565g(@NonNull PbSCFeedPush pbSCFeedPush) {
            if (C13668e.this.f58965VJ != null) {
                C14994c.m68247d("LiveDetailTKPresenter", "displayLikeCount:" + pbSCFeedPush.getDisplayLikeCount() + ", displayWatchingCount:" + pbSCFeedPush.getDisplayWatchingCount());
                C13668e.this.f58969VN = new C13677d();
                C13668e.this.f58969VN.f59070Tx = pbSCFeedPush.getDisplayLikeCount();
                C13668e.this.f58969VN.f59071Ty = pbSCFeedPush.getDisplayWatchingCount();
                C13668e.this.f58883Ub.f58884Tx = pbSCFeedPush.getDisplayLikeCount();
                C13668e.this.f58883Ub.f58885Ty = pbSCFeedPush.getDisplayWatchingCount();
                C13668e.this.f58965VJ.mo61228a(C13668e.this.f58969VN);
            }
        }
    };

    /* JADX INFO: renamed from: VZ */
    private final AbstractC13709b f58981VZ = new AbstractC13709b() { // from class: com.kwad.components.core.innerEc.live.b.c.e.4
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo63565g(@NonNull PbSCActivityLiveInfo pbSCActivityLiveInfo) {
            if (C13668e.this.f58966VK != null) {
                C13668e.this.f58970VO = new C13676c();
                C13668e.this.f58970VO.f59068Tv = pbSCActivityLiveInfo.getAccumulatedWatchCount();
                C13668e.this.f58970VO.f59069Tw = pbSCActivityLiveInfo.getLiteAccumulatedWatchCount();
                C13668e.this.f58966VK.mo61228a(C13668e.this.f58970VO);
            }
        }
    };

    /* JADX INFO: renamed from: Wa */
    private final C13712e f58982Wa = new C13712e() { // from class: com.kwad.components.core.innerEc.live.b.c.e.5
        @Override // com.kwad.components.core.innerEc.live.p997g.C13712e, com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
        /* JADX INFO: renamed from: a */
        public final void mo63565g(@NonNull PbSCShopEntranceControl pbSCShopEntranceControl) {
            if (C13668e.this.f58967VL != null) {
                C13668e.this.f58971VP = new C13678e();
                C13668e.this.f58971VP.f59072TA = pbSCShopEntranceControl.getOnSaleCount();
                C13668e.this.f58971VP.f59073Tz = pbSCShopEntranceControl.isShowYellowCart();
                C13668e.this.f58967VL.mo61228a(C13668e.this.f58971VP);
            }
        }
    };

    /* JADX INFO: renamed from: UY */
    private final InterfaceC13686a f58961UY = new InterfaceC13686a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.6
        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: a */
        public final void mo63512a(@NonNull C13694g c13694g) {
            C14994c.m68247d("LiveDetailTKPresenter", "onAfterConfigUpdatedLiveFail call JsHandlerLiveStartPlay");
            if (C13668e.this.f58964VI != null) {
                C13668e.this.f58964VI.mo61228a(c13694g);
            }
        }

        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: b */
        public final void mo63513b(@NonNull C13694g c13694g) {
            C14994c.m68247d("LiveDetailTKPresenter", "onAfterConfigUpdated call JsHandlerLiveStartPlay");
            if (C13668e.this.f58964VI != null) {
                C13668e.this.f58964VI.mo61228a(c13694g);
            }
        }
    };

    /* JADX INFO: renamed from: Wb */
    private final InterfaceC13705c f58983Wb = new InterfaceC13705c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.7
        @Override // com.kwad.components.core.innerEc.live.end.InterfaceC13705c
        /* JADX INFO: renamed from: sg */
        public final void mo63603sg() {
            C14994c.m68247d("LiveDetailTKPresenter", "onLiveStop");
            if (C13668e.this.f58973VR != null) {
                C13668e.this.f58973VR.mo61228a(C13646d.a.m63485rw().m63486aK(true));
            }
        }
    };

    /* JADX INFO: renamed from: Wd */
    private final InterfaceC15067c f58985Wd = new InterfaceC15067c() { // from class: com.kwad.components.core.innerEc.live.b.c.e.9
        @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bz */
        public final void mo59300bz() {
            if (C13668e.this.f58987do != null) {
                C13668e.this.f58987do.m65090yB();
            } else {
                C13668e.m63579a(C13668e.this, true);
            }
        }

        @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bA */
        public final void mo59299bA() {
            if (C13668e.this.f58987do != null) {
                C13668e.this.f58987do.m65091yC();
            }
        }
    };

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63579a(C13668e c13668e, boolean z) {
        c13668e.f58957KG = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        FrameLayout frameLayout = (FrameLayout) findViewById(C14385R.id.ksad_live_ad_container);
        this.f58986dG = frameLayout;
        frameLayout.setVisibility(0);
    }

    /* JADX INFO: renamed from: aL */
    private static LiveInfo m63580aL(AdTemplate adTemplate) {
        boolean z = C15136e.m69162eI(adTemplate) == 2;
        LiveInfo liveInfo = adTemplate.liveInfo;
        if (z && liveInfo != null) {
            LiveRewardInfo liveRewardInfo = liveInfo.rewardInfo;
            LiveDetailReward liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive;
            liveRewardInfo.rewardTimeSecond = liveDetailReward.countDownSecond;
            liveRewardInfo.rewardVerified = liveDetailReward.success;
            C14994c.m68247d("LiveDetailTKPresenter", "initLiveDetailInfo rewardTimeSecond = " + liveInfo.rewardInfo.rewardTimeSecond + ", rewardVerified:" + liveInfo.rewardInfo.rewardVerified);
        }
        return liveInfo;
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13662b c13662b = this.f58883Ub;
        this.f58960UV = c13662b.f58891UF;
        AdTemplate adTemplate = c13662b.mAdTemplate;
        this.f58958TD = m63580aL(adTemplate);
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        C13662b c13662b2 = this.f58883Ub;
        c13662b2.f58886UA = this.f58959UA;
        c13662b2.f58890UE.mo65466a(this.f58985Wd);
        this.f58883Ub.f58890UE.m65462Aa();
        m63598sf();
        this.f58960UV.m63723a(this.f58961UY);
        this.f58883Ub.f58893UH.registerSCMessageListener(this.f58980VY);
        this.f58883Ub.f58893UH.registerSCMessageListener(m63597se());
        this.f58883Ub.f58893UH.registerSCMessageListener(this.f58981VZ);
        this.f58883Ub.f58893UH.registerSCMessageListener(this.f58982Wa);
        this.f58883Ub.f58896UK.mo63743a(this.f58983Wb);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14059az c14059az = this.f58987do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f58987do.m65089yA();
        }
        this.f58883Ub.f58890UE.mo65467b(this.f58985Wd);
        C14177i c14177i = this.f58962VG;
        if (c14177i != null) {
            c14177i.mo61203kV();
        }
        this.f58960UV.m63724b(this.f58961UY);
        this.f58883Ub.f58893UH.unregisterSCMessageListener(this.f58980VY);
        this.f58883Ub.f58893UH.registerSCMessageListener(this.f58984Wc);
        this.f58883Ub.f58893UH.unregisterSCMessageListener(this.f58981VZ);
        this.f58883Ub.f58893UH.unregisterSCMessageListener(this.f58982Wa);
        this.f58883Ub.f58896UK.mo63744b(this.f58983Wb);
        this.f58969VN = null;
        this.f58972VQ = null;
        this.f58883Ub.f58900UO.clear();
    }

    /* JADX INFO: renamed from: se */
    private AbstractC13711d m63597se() {
        AbstractC13711d abstractC13711d = this.f58984Wc;
        if (abstractC13711d != null) {
            return abstractC13711d;
        }
        AbstractC13711d abstractC13711d2 = new AbstractC13711d(this.f58883Ub) { // from class: com.kwad.components.core.innerEc.live.b.c.e.8
            @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13711d
            /* JADX INFO: renamed from: a */
            public final void mo63604a(C13706a c13706a) {
                C14994c.m68247d("LiveDetailTKPresenter", "call JsHandlerProductIntroduction");
                if (C13668e.this.f58968VM != null) {
                    C13668e.this.f58972VQ = c13706a;
                    C13668e.this.f58968VM.mo61228a(C13668e.this.f58972VQ);
                }
            }
        };
        this.f58984Wc = abstractC13711d2;
        return abstractC13711d2;
    }

    /* JADX INFO: renamed from: sf */
    private void m63598sf() {
        this.f58962VG = new C14177i(getContext());
        C14994c.m68247d("LiveDetailTKPresenter", "initTKLiveAdPage LiveDetailFragment mLiveDetailInfo: " + this.f58958TD);
        this.f58977VV = new C13643a();
        this.f58978VW = new C13657o();
        this.f58963VH = new C13645c(this.f58958TD);
        this.f58964VI = new C13651i();
        this.f58965VJ = new C13649g();
        this.f58973VR = new C13646d();
        this.f58968VM = new C13654l();
        this.f58966VK = new C13648f();
        this.f58967VL = new C13650h();
        this.f58883Ub.f58903US = new C13658p();
        this.f58975VT = new C13656n(new C13656n.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.10
            @Override // com.kwad.components.core.innerEc.live.p988a.C13656n.a
            /* JADX INFO: renamed from: rx */
            public final void mo63489rx() {
                C14994c.m68247d("LiveDetailTKPresenter", "onCallShowSoftInput: ");
                C13668e.this.f58883Ub.f58899UN.apply(null);
            }
        });
        this.f58974VS = new C13644b(new C13644b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.e.2
            @Override // com.kwad.components.core.innerEc.live.p988a.C13644b.a
            /* JADX INFO: renamed from: aJ */
            public final void mo63484aJ(boolean z) {
                C14994c.m68247d("LiveDetailTKPresenter", "onExplainCardHide: " + z);
                C13668e.this.f58883Ub.f58901UQ.apply(Boolean.valueOf(z));
            }
        });
        this.f58976VU = new C13653k(getActivity());
        this.f58979VX = new C13655m();
        this.f58962VG.m65372a("cardMarginBottom", (Object) 0);
        C14994c.m68247d("LiveDetailTKPresenter", "initTKLiveAdPage mAdResultData: " + this.f58883Ub.mAdResultData);
        C13753a.m63911aV(this.f58883Ub.mAdTemplate);
        this.f58962VG.mo61195a(getActivity(), this.f58883Ub.mAdResultData, this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69102ei(this.f58883Ub.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_adinnerec_full_live_card";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f58986dG;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14994c.m68247d("LiveDetailTKPresenter", "onTkLoadFailed: " + tKRenderFailReason.name());
        C14059az c14059az = this.f58987do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f58987do.m65089yA();
        }
        this.f58986dG.setVisibility(8);
        this.f58883Ub.f58902UR.m63736b(tKRenderFailReason);
        InterfaceC13642a interfaceC13642a = C13659b.f58877Tr;
        if (interfaceC13642a != null) {
            interfaceC13642a.mo63483rt();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14059az c14059az;
        C14994c.m68247d("LiveDetailTKPresenter", "onTkLoadSuccess: ");
        C14059az c14059az2 = this.f58987do;
        if (c14059az2 != null) {
            c14059az2.m65092yx();
            this.f58987do.m65093yy();
        }
        if (this.f58957KG && (c14059az = this.f58987do) != null) {
            c14059az.m65090yB();
        }
        this.f58986dG.setVisibility(0);
        this.f58883Ub.f58902UR.m63737sJ();
        Iterator<AbstractC15342b<Object, Object>> it = this.f58883Ub.f58900UO.iterator();
        while (it.hasNext()) {
            it.next().apply(null);
        }
        InterfaceC13642a interfaceC13642a = C13659b.f58877Tr;
        if (interfaceC13642a != null) {
            interfaceC13642a.mo63482rs();
        }
        C13753a.m63912aW(this.f58883Ub.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        interfaceC14529t.mo65540c(this.f58963VH);
        interfaceC14529t.mo65540c(this.f58964VI);
        this.f58964VI.mo61228a(this.f58883Ub.f58898UM);
        C13649g c13649g = new C13649g();
        this.f58965VJ = c13649g;
        interfaceC14529t.mo65540c(c13649g);
        C13677d c13677d = this.f58969VN;
        if (c13677d != null) {
            this.f58965VJ.mo61228a(c13677d);
        }
        this.f58883Ub.f58904UT = new C13647e();
        interfaceC14529t.mo65540c(this.f58883Ub.f58904UT);
        interfaceC14529t.mo65540c(this.f58966VK);
        C13676c c13676c = this.f58970VO;
        if (c13676c != null) {
            this.f58966VK.mo61228a(c13676c);
        }
        interfaceC14529t.mo65540c(this.f58967VL);
        C13678e c13678e = this.f58971VP;
        if (c13678e != null) {
            this.f58967VL.mo61228a(c13678e);
        }
        C13654l c13654l = new C13654l();
        this.f58968VM = c13654l;
        interfaceC14529t.mo65540c(c13654l);
        C13706a c13706a = this.f58972VQ;
        if (c13706a != null) {
            this.f58968VM.mo61228a(c13706a);
        }
        interfaceC14529t.mo65540c(this.f58973VR);
        if (this.f58883Ub.f58896UK.mo63745sD()) {
            this.f58973VR.mo61228a(C13646d.a.m63485rw().m63486aK(true));
        }
        interfaceC14529t.mo65540c(this.f58975VT);
        interfaceC14529t.mo65540c(this.f58974VS);
        interfaceC14529t.mo65540c(this.f58976VU);
        interfaceC14529t.mo65540c(this.f58977VV);
        interfaceC14529t.mo65540c(this.f58978VW);
        interfaceC14529t.mo65540c(this.f58979VX);
        interfaceC14529t.mo65540c(this.f58883Ub.f58903US);
        interfaceC14529t.mo65540c(new C13652j(this));
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        aVar.width = (int) (getTKContainer().getWidth() / fM66644bB);
        aVar.height = (int) (getTKContainer().getHeight() / fM66644bB);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        getActivity().onBackPressed();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        this.f58987do = c14059az;
        c14059az.m65088bm(true);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getRegisterViewKey() {
        return "";
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        C13725b c13725b = this.f58883Ub.f58894UI;
        if (c13725b != null) {
            c13725b.destroy();
        }
    }

    @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
    /* JADX INFO: renamed from: b */
    public final void mo61743b(LiveDetailReward liveDetailReward) {
        if (liveDetailReward == null) {
            return;
        }
        C14994c.m68247d("LiveDetailTKPresenter", "onUpdateLiveDetailReward: " + liveDetailReward);
        if (liveDetailReward.success) {
            C15551af.m70832dj(getContext()).m70835i(new Intent("REWARD_LIVE_ACTION_VERIFY"));
        } else {
            Intent intent = new Intent("REWARD_LIVE_ACTION_PROGRESS");
            intent.putExtra("countDownSecond", liveDetailReward.countDownSecond);
            intent.putExtra("hasRewardTime", liveDetailReward.hasRewardTime);
            C15551af.m70832dj(getContext()).m70835i(intent);
        }
    }
}
