package com.kwad.components.p890ad.reward.presenter.p962f;

import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.components.core.innerEc.live.p988a.C13652j;
import com.kwad.components.core.p1001j.C13761a;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.core.webview.tachikoma.C14104b;
import com.kwad.components.core.webview.tachikoma.C14130c;
import com.kwad.components.core.webview.tachikoma.C14163e;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1044c.C14131a;
import com.kwad.components.core.webview.tachikoma.p1044c.C14133c;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14168a;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.model.C13344b;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p940c.C13267f;
import com.kwad.components.p890ad.reward.p940c.InterfaceC13265d;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13274b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.p948k.C13320l;
import com.kwad.components.p890ad.reward.p948k.C13329u;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13304a;
import com.kwad.components.p890ad.reward.p948k.p949a.C13308d;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.local.C15069a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.f */
/* JADX INFO: loaded from: classes5.dex */
public class C13409f extends AbstractC13404a implements InterfaceC13282j, InterfaceC13679f, C13761a.a {

    /* JADX INFO: renamed from: AC */
    protected FrameLayout f57293AC;

    /* JADX INFO: renamed from: AF */
    private C13329u f57295AF;

    /* JADX INFO: renamed from: bT */
    private List<C13763c> f57296bT;

    /* JADX INFO: renamed from: oh */
    private C14163e f57297oh;

    /* JADX INFO: renamed from: AE */
    private boolean f57294AE = false;

    /* JADX INFO: renamed from: zE */
    private InterfaceC13679f f57299zE = new InterfaceC13679f() { // from class: com.kwad.components.ad.reward.presenter.f.f.1
        @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
        /* JADX INFO: renamed from: b */
        public final void mo61743b(LiveDetailReward liveDetailReward) {
            C14994c.m68256w("TkRewardPagePresenter", "jky TKLivePresenter onUpdateLiveDetailReward: " + liveDetailReward);
            if (C13409f.this.f57295AF != null) {
                C13409f.this.f57295AF.mo61228a(liveDetailReward);
            }
        }
    };

    /* JADX INFO: renamed from: sK */
    private final InterfaceC14168a f57298sK = new InterfaceC14168a() { // from class: com.kwad.components.ad.reward.presenter.f.f.2
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14168a
        /* JADX INFO: renamed from: kw */
        public final void mo61825kw() {
            if (C13409f.this.f57297oh != null) {
                C14131a c14131a = new C14131a();
                c14131a.auh = C13409f.this.f57143uj.f56602jh ? 1 : 0;
                C13409f.this.f57297oh.m65232b(c14131a);
            }
        }
    };

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onError(int i, String str) {
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onRequestResult(int i) {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57293AC = (FrameLayout) findViewById(mo60062dA());
    }

    @IdRes
    /* JADX INFO: renamed from: dA */
    public int mo60062dA() {
        return C14385R.id.ksad_js_reward_card;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (!this.f57294AE) {
            m61813X(true);
        }
        C13290g c13290g = this.f57143uj;
        c13290g.f56620sP = true ^ this.f57294AE;
        c13290g.m61059a((C13761a.a) this);
        C13254a.m60886gs().m60888a(this);
        this.f57143uj.m61058a(this.f57299zE);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61075b((C13761a.a) this);
        C13254a.m60886gs().m60890b(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f57143uj.m61074b(this.f57299zE);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        if (c15252a == null || C15136e.m69159b(this.f57143uj.mAdResultData.getProceedTemplateList(), c15252a.creativeId, c15252a.adStyle)) {
            this.f57143uj.f56632sy.mo60066dc();
            return;
        }
        if (c15252a.adTemplate != null && !c15252a.bdj) {
            this.f57143uj.f56632sy.mo60066dc();
            return;
        }
        C13763c c13763cM61017a = C13290g.m61017a(this.f57296bT, c15252a.creativeId);
        if (c13763cM61017a != null) {
            this.f57143uj.m61060a(c13763cM61017a);
        }
    }

    /* JADX INFO: renamed from: hJ */
    public final BackPressHandleResult m61824hJ() {
        C13308d c13308d = this.f57258AI;
        if (c13308d == null) {
            return BackPressHandleResult.NOT_HANDLED;
        }
        return c13308d.m61200hJ();
    }

    /* JADX INFO: renamed from: X */
    private void m61813X(boolean z) {
        C14994c.m68247d("TkRewardPagePresenter", "fullTK: " + z);
        FrameLayout frameLayout = this.f57293AC;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(z ? 0 : 8);
    }

    public String getTkTemplateId() {
        return C15133b.m69098eg(this.f57143uj.mAdTemplate);
    }

    public String getTKReaderScene() {
        return "tk_reward";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public FrameLayout getTKContainer() {
        return this.f57293AC;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        super.mo59189a(tKRenderFailReason);
        C13349c.m61326a(this.mAdTemplate, tKRenderFailReason);
        C14994c.m68247d("TkRewardPagePresenter", "onTkLoadFailed");
        this.f57294AE = true;
        this.f57143uj.f56620sP = false;
        m61813X(false);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13404a, com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(new C13267f(new InterfaceC13265d() { // from class: com.kwad.components.ad.reward.presenter.f.f.3
            @Override // com.kwad.components.p890ad.reward.p940c.InterfaceC13265d
            /* JADX INFO: renamed from: a */
            public final void mo60872a(C13263b c13263b) {
                C14994c.m68247d("TkRewardPagePresenter", "onUpdateExtraReward : " + c13263b.m60962ik());
                C13409f.this.m61803a(c13263b);
            }
        }));
        this.f57297oh = m61821eL();
        this.f57143uj.m61061a(this.f57298sK);
        interfaceC14529t.mo65540c(this.f57297oh);
        interfaceC14529t.mo65540c(new C14104b(new C14104b.a() { // from class: com.kwad.components.ad.reward.presenter.f.f.4
            @Override // com.kwad.components.core.webview.tachikoma.C14104b.a
            /* JADX INFO: renamed from: eU */
            public final void mo60320eU() {
                C13344b.m61309L(C13409f.this.f57143uj.mContext);
            }
        }));
        interfaceC14529t.mo65540c(m61820eK());
        interfaceC14529t.mo65540c(new C14079j(new InterfaceC14085p() { // from class: com.kwad.components.ad.reward.presenter.f.f.5
            @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
            /* JADX INFO: renamed from: a */
            public final void mo60733a(C14079j c14079j, String str) {
                if (TextUtils.equals(str, "autoCallApp")) {
                    c14079j.m65122bk(C13290g.m61032g(C15136e.m69168eO(C13409f.this.f57143uj.mAdTemplate)) && C15069a.m68550LZ() && C13409f.this.f57143uj.mScreenOrientation == 0);
                }
            }
        }));
        interfaceC14529t.mo65540c(new C13652j(this));
        C13329u c13329u = new C13329u();
        this.f57295AF = c13329u;
        interfaceC14529t.mo65540c(c13329u);
    }

    /* JADX INFO: renamed from: eL */
    private C14163e m61821eL() {
        return new C14163e() { // from class: com.kwad.components.ad.reward.presenter.f.f.6
            @Override // com.kwad.components.core.webview.tachikoma.C14163e, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C14131a c14131a = new C14131a();
                c14131a.auh = C13409f.this.f57143uj.f56602jh ? 1 : 0;
                interfaceC15242c.mo64925b(c14131a);
            }
        };
    }

    /* JADX INFO: renamed from: eK */
    private C14130c m61820eK() {
        return new C14130c() { // from class: com.kwad.components.ad.reward.presenter.f.f.7
            @Override // com.kwad.components.core.webview.tachikoma.C14130c, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C14133c c14133c = new C14133c();
                c14133c.auj = C13344b.m61311dX();
                interfaceC15242c.mo64925b(c14133c);
            }
        };
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    /* JADX INFO: renamed from: e */
    public final void mo60131e(@Nullable List<C13763c> list) {
        if (list == null || list.size() == 0 || this.f57258AI == null) {
            return;
        }
        this.f57296bT = list;
        List<AdTemplate> listM61815a = m61815a(list, this.f57143uj.mAdTemplate);
        C15229b c15229bM65374yM = this.f57258AI.m65374yM();
        if (c15229bM65374yM != null) {
            c15229bM65374yM.setAdTemplateList(listM61815a);
        }
        C13320l c13320lM61202kU = this.f57258AI.m61202kU();
        if (c13320lM61202kU != null) {
            c13320lM61202kU.m61216g(listM61815a);
        } else {
            this.f57258AI.m61199h(listM61815a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<AdTemplate> m61815a(List<C13763c> list, AdTemplate adTemplate) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adTemplate);
        arrayList.addAll(C13763c.m63952q(list));
        return arrayList;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
        FrameLayout frameLayout;
        if (this.f57294AE || (frameLayout = this.f57293AC) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
        InterfaceC13274b interfaceC13274b;
        C14994c.m68247d("TkRewardPagePresenter", "onSkipClick: " + c14151u.apv);
        C13290g c13290g = this.f57143uj;
        if (c13290g != null && (interfaceC13274b = c13290g.f56632sy) != null) {
            interfaceC13274b.onVideoSkipToEnd(c14151u.apv * 1000);
        }
        C13403f.m61693u(this.f57143uj);
        C13290g.m61023a(this.f57143uj.f56611sG, new InterfaceC15341a<InterfaceC13304a>() { // from class: com.kwad.components.ad.reward.presenter.f.f.8
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC13304a interfaceC13304a) {
                m61826c(interfaceC13304a);
            }

            /* JADX INFO: renamed from: c */
            private static void m61826c(InterfaceC13304a interfaceC13304a) {
                interfaceC13304a.mo61182kh();
            }
        });
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        super.mo59191a(webCloseStatus);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
        FrameLayout frameLayout;
        if (this.f57294AE || (frameLayout = this.f57293AC) == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13404a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float height;
        float width;
        float fM66644bB = C14445a.m66644bB(getContext());
        FrameLayout frameLayout = this.f57293AC;
        if (frameLayout != null) {
            height = frameLayout.getHeight();
            width = this.f57293AC.getWidth();
        } else {
            height = 0.0f;
            width = 0.0f;
        }
        if (height == 0.0f || width == 0.0f) {
            super.mo59187a(aVar);
        } else {
            aVar.width = (int) ((width / fM66644bB) + 0.5f);
            aVar.height = (int) ((height / fM66644bB) + 0.5f);
        }
    }

    @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
    /* JADX INFO: renamed from: b */
    public final void mo61743b(LiveDetailReward liveDetailReward) {
        C14994c.m68256w("TkRewardPagePresenter", "jky neo TK onUpdateLiveDetailReward: " + liveDetailReward);
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mLiveDetailRewardFromAdLive != null) {
            adTemplate.updateLiveDetailRewardFromAdLive(liveDetailReward);
        }
    }
}
