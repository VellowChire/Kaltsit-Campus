package com.kwad.components.p890ad.reward.presenter;

import androidx.annotation.NonNull;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13330l;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13274b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13421m extends C13385b {

    /* JADX INFO: renamed from: ky */
    private long f57374ky;

    /* JADX INFO: renamed from: sy */
    @NonNull
    private InterfaceC13274b f57375sy;

    /* JADX INFO: renamed from: wO */
    private C14012m f57376wO;

    /* JADX INFO: renamed from: wP */
    private C14012m f57377wP = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.m.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13421m.this.f57375sy.onVideoPlayStart();
            C13421m.this.f57143uj.f56648to = false;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            C13421m c13421m = C13421m.this;
            C13290g c13290g = c13421m.f57143uj;
            if (c13290g.f56619sO && c13290g.f56624sT) {
                c13421m.f57375sy.onVideoSkipToEnd(C13421m.this.f57374ky);
            } else {
                c13290g.f56648to = true;
                c13421m.f57375sy.onVideoPlayEnd();
            }
            AdInfo adInfoM69168eO = C15136e.m69168eO(C13421m.this.f57143uj.mAdTemplate);
            if (C15132a.m68811aU(adInfoM69168eO) && C15132a.m68810aT(adInfoM69168eO) == 1) {
                return;
            }
            C13403f.m61693u(C13421m.this.f57143uj);
            C13290g c13290g2 = C13421m.this.f57143uj;
            if (c13290g2.f56648to) {
                C13330l.m61229j(c13290g2);
            }
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            C13421m c13421m = C13421m.this;
            C13290g c13290g = c13421m.f57143uj;
            c13290g.f56647tn = j2;
            if (c13290g.f56624sT) {
                return;
            }
            c13421m.f57374ky = j2;
        }
    };

    /* JADX INFO: renamed from: kf */
    private final C14012m f57373kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.m.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            C13421m.this.f57375sy.onVideoPlayStart();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13421m c13421m = C13421m.this;
            C13290g c13290g = c13421m.f57143uj;
            c13290g.f56647tn = j2;
            c13290g.f56648to = j - j2 < 800;
            if (c13290g.f56624sT) {
                return;
            }
            c13421m.f57374ky = j2;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            C13421m.this.f57375sy.onVideoPlayError(i, i2);
            C13421m.this.m61537iM();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            C13421m c13421m = C13421m.this;
            if (c13421m.f57143uj.f56624sT) {
                c13421m.f57375sy.onVideoSkipToEnd(C13421m.this.f57374ky);
            } else {
                c13421m.f57375sy.onVideoPlayEnd();
            }
            AdInfo adInfoM69168eO = C15136e.m69168eO(C13421m.this.f57143uj.mAdTemplate);
            if (C15132a.m68811aU(adInfoM69168eO) && C15132a.m68810aT(adInfoM69168eO) == 1) {
                return;
            }
            C13403f.m61693u(C13421m.this.f57143uj);
            C13290g c13290g = C13421m.this.f57143uj;
            if (c13290g.f56648to) {
                C13330l.m61229j(c13290g);
            }
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        c13290g.f56647tn = 0L;
        c13290g.f56648to = false;
        this.f57375sy = c13290g.f56632sy;
        if (c13290g.f56633sz.m61287ls()) {
            this.f57376wO = this.f57377wP;
        } else {
            this.f57376wO = this.f57373kf;
        }
        this.f57143uj.f56633sz.m61281a(this.f57376wO);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57376wO);
    }
}
