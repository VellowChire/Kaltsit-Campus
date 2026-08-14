package com.kwad.components.p890ad.reward.presenter.p962f;

import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.components.core.innerEc.live.p988a.C13652j;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14093x;
import com.kwad.components.core.webview.tachikoma.C14104b;
import com.kwad.components.core.webview.tachikoma.C14130c;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1044c.C14133c;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.components.p890ad.reward.model.C13344b;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p948k.C13329u;
import com.kwad.components.p890ad.reward.p948k.p949a.C13308d;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13405b extends AbstractDialogInterfaceOnDismissListenerC13407d implements InterfaceC13679f {

    /* JADX INFO: renamed from: AC */
    private FrameLayout f57248AC;

    /* JADX INFO: renamed from: AF */
    private C13329u f57250AF;

    /* JADX INFO: renamed from: AE */
    private boolean f57249AE = false;

    /* JADX INFO: renamed from: zE */
    private InterfaceC13679f f57251zE = new InterfaceC13679f() { // from class: com.kwad.components.ad.reward.presenter.f.b.1
        @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
        /* JADX INFO: renamed from: b */
        public final void mo61743b(LiveDetailReward liveDetailReward) {
            C14994c.m68256w("TKLivePresenter", "jky TKLivePresenter onUpdateLiveDetailReward: " + liveDetailReward);
            if (C13405b.this.f57250AF != null) {
                C13405b.this.f57250AF.mo61228a(liveDetailReward);
            }
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d
    /* JADX INFO: renamed from: ki */
    public final boolean mo61719ki() {
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57248AC = (FrameLayout) findViewById(mo60064dA());
    }

    @IdRes
    /* JADX INFO: renamed from: dA */
    public int mo60064dA() {
        return C14385R.id.ksad_js_reward_card;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.m61058a(this.f57251zE);
        if (this.f57249AE) {
            return;
        }
        m61721V(true);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f57143uj.m61074b(this.f57251zE);
    }

    /* JADX INFO: renamed from: hJ */
    public final BackPressHandleResult m61744hJ() {
        C13308d c13308d = this.f57258AI;
        if (c13308d == null) {
            return BackPressHandleResult.NOT_HANDLED;
        }
        return c13308d.m61200hJ();
    }

    /* JADX INFO: renamed from: eK */
    private C14130c m61727eK() {
        return new C14130c() { // from class: com.kwad.components.ad.reward.presenter.f.b.2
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

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(m61727eK());
        interfaceC14529t.mo65540c(new C14104b(new C14104b.a() { // from class: com.kwad.components.ad.reward.presenter.f.b.3
            @Override // com.kwad.components.core.webview.tachikoma.C14104b.a
            /* JADX INFO: renamed from: eU */
            public final void mo60320eU() {
                C13344b.m61309L(C13405b.this.f57143uj.mContext);
            }
        }));
        interfaceC14529t.mo65540c(new C14093x() { // from class: com.kwad.components.ad.reward.presenter.f.b.4
            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: b */
            public final void mo59963b(C14155y c14155y) {
                super.mo59963b(c14155y);
                C13405b.this.f57143uj.f56632sy.onVideoPlayStart();
                C13350d.m61353b(C13405b.this.f57143uj.f56619sO, C13405b.this.f57143uj.mAdTemplate, C13405b.this.f57143uj.mPageEnterTime);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: c */
            public final void mo59964c(C14155y c14155y) {
                super.mo59964c(c14155y);
                C13405b.this.f57143uj.f56632sy.onVideoPlayEnd();
                C13405b.this.f57143uj.mAdTemplate.setmCurPlayTime(-1L);
                C13403f.m61693u(C13405b.this.f57143uj);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: d */
            public final void mo60323d(C14155y c14155y) {
                super.mo60323d(c14155y);
                C13405b.this.f57143uj.mAdTemplate.setmCurPlayTime(c14155y.f59496rq);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: a */
            public final void mo59962a(C14155y c14155y) {
                super.mo59962a(c14155y);
                long jM65198zw = c14155y.m65198zw();
                C13405b.this.f57143uj.f56632sy.onVideoPlayError(c14155y.errorCode, (int) jM65198zw);
                C13350d.m61344a(C13405b.this.f57143uj.f56619sO, C13405b.this.f57143uj.mAdTemplate, C13405b.this.f57143uj.f56647tn, c14155y.errorCode, jM65198zw);
                C13349c.m61331c(C13405b.this.f57143uj.f56619sO, C13405b.this.mAdTemplate);
            }
        });
        interfaceC14529t.mo65540c(new C13652j(this));
        C13329u c13329u = new C13329u();
        this.f57250AF = c13329u;
        interfaceC14529t.mo65540c(c13329u);
    }

    /* JADX INFO: renamed from: V */
    private void m61721V(boolean z) {
        this.f57248AC.setVisibility(z ? 0 : 8);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getTkTemplateId() {
        return C15133b.m69100eh(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getTKReaderScene() {
        return "tk_live_video";
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(final C14151u c14151u) {
        C14994c.m68247d("TKLivePresenter", "onSkipClick: " + c14151u.apv);
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.f.b.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13405b.this.f57143uj != null && C13405b.this.f57143uj.f56632sy != null) {
                    C13405b.this.f57143uj.f56632sy.onVideoSkipToEnd(c14151u.apv * 1000);
                }
                C13403f.m61693u(C13405b.this.f57143uj);
            }
        });
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public FrameLayout getTKContainer() {
        return this.f57248AC;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        super.mo59189a(tKRenderFailReason);
        C13349c.m61326a(this.mAdTemplate, tKRenderFailReason);
        this.f57249AE = true;
        m61721V(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float screenHeight;
        float screenWidth;
        float fM66644bB = C14445a.m66644bB(getContext());
        FrameLayout frameLayout = this.f57248AC;
        if (frameLayout != null) {
            screenHeight = frameLayout.getHeight();
            screenWidth = this.f57248AC.getWidth();
        } else {
            screenHeight = 0.0f;
            screenWidth = 0.0f;
        }
        if (screenHeight == 0.0f || screenWidth == 0.0f) {
            screenHeight = C14445a.getScreenHeight(getContext());
            screenWidth = C14445a.getScreenWidth(getContext());
        }
        aVar.width = (int) ((screenWidth / fM66644bB) + 0.5f);
        aVar.height = (int) ((screenHeight / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
    /* JADX INFO: renamed from: b */
    public final void mo61743b(LiveDetailReward liveDetailReward) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mLiveDetailRewardFromAdLive != null) {
            adTemplate.updateLiveDetailRewardFromAdLive(liveDetailReward);
        }
    }
}
