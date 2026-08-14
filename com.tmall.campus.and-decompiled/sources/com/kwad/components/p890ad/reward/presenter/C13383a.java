package com.kwad.components.p890ad.reward.presenter;

import android.view.ViewStub;
import android.widget.FrameLayout;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.RewardRenderResult;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p953m.C13339b;
import com.kwad.components.p890ad.reward.p953m.C13341d;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13383a extends C13385b {

    /* JADX INFO: renamed from: kf */
    private C14012m f57131kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.a.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13383a.this.f57143uj.f56638te = j2;
        }
    };
    private DetailVideoView mDetailVideoView;

    public C13383a(C13290g c13290g) {
        this.f57143uj = c13290g;
        this.mAdTemplate = c13290g.mAdTemplate;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_native_container_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.mDetailVideoView = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
        m61522n(this.f57143uj);
        if (RewardRenderResult.DEFAULT.equals(this.f57143uj.m61093he())) {
            C13290g.m61020a(getContext(), this.f57143uj, (FrameLayout) findViewById(C14385R.id.ksad_reward_play_layout));
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        getContext();
        boolean z = !C15564as.m71004VM();
        if ((m61520iF() || m61521iG()) && z) {
            this.mDetailVideoView.setForce(true);
        }
        this.mDetailVideoView.m64787g(true, C14969e.m68199Ky());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.m61283b(this.f57131kf);
        }
    }

    /* JADX INFO: renamed from: iF */
    private boolean m61520iF() {
        return C15136e.m69193n(this.mAdTemplate, C13256b.m60913l(C15136e.m69168eO(this.mAdTemplate)));
    }

    /* JADX INFO: renamed from: iG */
    private boolean m61521iG() {
        return C15136e.m69156S(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: n */
    private void m61522n(C13290g c13290g) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        C13342e c13342e = c13290g.f56633sz;
        if (C15132a.m68880bj(adInfoM69168eO)) {
            C13339b c13339b = new C13339b(this.mAdTemplate);
            c13342e.m61280a(3, c13339b);
            c13290g.m61053a(c13339b);
        } else {
            C13341d c13341d = new C13341d(c13290g, this.mDetailVideoView);
            c13342e.m61280a(1, c13341d);
            c13290g.m61053a(c13341d);
        }
        c13342e.m61281a(this.f57131kf);
    }
}
