package com.kwad.components.p890ad.reward.presenter.p958d.p959a;

import android.widget.FrameLayout;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13300j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13395c extends C13385b implements C13221b.a {

    /* JADX INFO: renamed from: dW */
    private C13221b f57201dW;

    /* JADX INFO: renamed from: fu */
    private FrameLayout f57203fu;
    private DetailVideoView mDetailVideoView;

    /* JADX INFO: renamed from: xA */
    private int f57204xA = Integer.MIN_VALUE;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.d.a.c.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (C13395c.this.f57201dW == null || !C13290g.m61016T(C13395c.this.f57143uj.mAdTemplate)) {
                return;
            }
            C13395c.this.f57201dW.m60603aj(true);
        }
    };

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f57202fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.reward.presenter.d.a.c.2
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            C13395c.this.f57143uj.f56632sy.mo60066dc();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57203fu = (FrameLayout) findViewById(C14385R.id.ksad_web_card_container);
        this.mDetailVideoView = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        C13300j c13300j = c13290g.f56607sC;
        this.f57201dW = c13300j;
        if (c13300j == null) {
            return;
        }
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.f57201dW.m60602a(this.f57202fl);
        C13221b c13221b = this.f57201dW;
        FrameLayout frameLayout = this.f57203fu;
        C13290g c13290g2 = this.f57143uj;
        c13221b.mo60597a(frameLayout, c13290g2.mRootContainer, adTemplate, c13290g2.mApkDownloadHelper, c13290g2.mScreenOrientation);
        this.f57201dW.m60600a((C13221b.b) null);
        C13221b c13221b2 = this.f57201dW;
        if (c13221b2 != null) {
            c13221b2.m60599a(this);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        int i;
        super.onUnbind();
        C13221b c13221b = this.f57201dW;
        if (c13221b != null) {
            c13221b.m60613os();
            this.f57201dW.m60612oe();
        }
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView == null || (i = this.f57204xA) == Integer.MIN_VALUE) {
            return;
        }
        C14445a.m66665q(detailVideoView, i);
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b.a
    /* JADX INFO: renamed from: jX */
    public final void mo60615jX() {
        m61537iM();
    }
}
