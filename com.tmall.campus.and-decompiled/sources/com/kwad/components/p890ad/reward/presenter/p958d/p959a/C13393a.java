package com.kwad.components.p890ad.reward.presenter.p958d.p959a;

import android.widget.FrameLayout;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.p932l.C13220a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13393a extends C13385b implements C13220a.b {

    /* JADX INFO: renamed from: fu */
    private FrameLayout f57178fu;

    /* JADX INFO: renamed from: wO */
    private C14012m f57180wO;

    /* JADX INFO: renamed from: zV */
    private volatile long f57182zV = 0;

    /* JADX INFO: renamed from: zW */
    private volatile boolean f57183zW = false;

    /* JADX INFO: renamed from: wP */
    private C14012m f57181wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.d.a.a.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13393a.this.f57182zV = j2;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            C13393a.this.f57183zW = true;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13393a.this.f57183zW = false;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayResume() {
            super.onLivePlayResume();
            C13393a.this.f57183zW = false;
        }
    };

    /* JADX INFO: renamed from: kf */
    private C14012m f57179kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.d.a.a.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13393a.this.f57182zV = j2;
            C13393a.this.f57183zW = j - j2 < 800;
        }
    };
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.d.a.a.4
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            if (C13393a.this.f57143uj.f56641th || C13393a.this.f57143uj.f56608sD == null) {
                return;
            }
            C13393a.this.f57143uj.f56608sD.m60585bc();
        }
    };

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f57177fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.reward.presenter.d.a.a.5
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            C13393a.this.f57143uj.f56632sy.mo60066dc();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57178fu = (FrameLayout) findViewById(C14385R.id.ksad_landing_page_container);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57182zV = 0L;
        this.f57183zW = false;
        C13290g c13290g = this.f57143uj;
        AdTemplate adTemplate = c13290g.mAdTemplate;
        C13220a c13220a = c13290g.f56608sD;
        this.f57180wO = c13290g.f56633sz.m61287ls() ? this.f57181wP : this.f57179kf;
        if (c13220a != null) {
            this.f57143uj.f56635tb = true;
            c13220a.m60582a(this);
            c13220a.m60583a(this.f57177fl);
            c13220a.m60580a(this.f57178fu, this.f57143uj.mRootContainer, adTemplate);
            c13220a.m60581a(new C13220a.a() { // from class: com.kwad.components.ad.reward.presenter.d.a.a.3
                @Override // com.kwad.components.p890ad.p932l.C13220a.a
                /* JADX INFO: renamed from: T */
                public final void mo60587T(boolean z) {
                    C13393a.this.f57143uj.f56635tb = z;
                }
            });
            c13220a.setActivity(this.f57143uj.getActivity());
            c13220a.m60586bj();
            this.f57143uj.m61068b(this.mPlayEndPageListener);
            this.f57143uj.f56633sz.m61281a(this.f57180wO);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        this.f57143uj.f56633sz.m61283b(this.f57180wO);
    }

    @Override // com.kwad.components.p890ad.p932l.C13220a.b
    /* JADX INFO: renamed from: jS */
    public final void mo60588jS() {
        C13403f.m61692t(this.f57143uj);
    }
}
