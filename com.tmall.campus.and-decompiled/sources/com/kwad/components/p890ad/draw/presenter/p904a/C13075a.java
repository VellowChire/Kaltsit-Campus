package com.kwad.components.p890ad.draw.presenter.p904a;

import android.view.View;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.utils.C15627o;
import com.kwad.sdk.widget.InterfaceC15653l;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13075a extends C13069a {

    /* JADX INFO: renamed from: cv */
    private List<Integer> f55141cv;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: eU */
    private boolean f55142eU = false;

    /* JADX INFO: renamed from: eV */
    private volatile boolean f55143eV = false;

    /* JADX INFO: renamed from: eW */
    private InterfaceC15653l f55144eW = new InterfaceC15653l() { // from class: com.kwad.components.ad.draw.presenter.a.a.1
        @Override // com.kwad.sdk.widget.InterfaceC15653l
        /* JADX INFO: renamed from: aZ */
        public final void mo59322aZ() {
            C15627o.m71408fr(C13075a.this.mAdTemplate);
        }
    };
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.a.a.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            C13075a.this.f55143eV = false;
            if (!C13075a.this.mAdTemplate.mPvReported && C13075a.this.f55094dQ.f55095dB != null) {
                C13075a.this.f55094dQ.f55095dB.onAdShow();
                C13066d.m59256g(C13075a.this.mAdTemplate, 1, C15133b.m69008dF(C13075a.this.mAdTemplate) ? 2 : 1);
                C13066d.m59244a(C13075a.this.mAdTemplate, 1);
            }
            if (C13075a.this.f55094dQ.f55095dB != null) {
                try {
                    C13075a.this.f55094dQ.f55095dB.onVideoPlayStart();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
                C13075a.this.f55142eU = false;
            }
            C14554b c14554b = new C14554b();
            c14554b.m67223b(new C14543a.a());
            C13959b.m64682wF().m64683a(C13075a.this.mAdTemplate, null, c14554b);
            C14552c.m67160ct(C13075a.this.mAdTemplate);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            C13075a.this.m59309c(j2);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            C14552c.m67161cu(C13075a.this.mAdTemplate);
            if (C13075a.this.f55094dQ.f55095dB != null) {
                try {
                    C13075a.this.f55094dQ.f55095dB.onVideoPlayEnd();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            if (C13075a.this.f55142eU) {
                C13075a.this.f55142eU = false;
                if (C13075a.this.f55094dQ.f55095dB != null) {
                    try {
                        C13075a.this.f55094dQ.f55095dB.onVideoPlayResume();
                        return;
                    } catch (Throwable th) {
                        C14994c.printStackTraceOnly(th);
                        return;
                    }
                }
                return;
            }
            if (C13075a.this.f55143eV) {
                return;
            }
            C13075a.this.f55143eV = true;
            C13823a.m64115vL().m64118a(C13075a.this.mAdTemplate, System.currentTimeMillis(), 1);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            if (C13075a.this.f55094dQ.f55095dB != null) {
                try {
                    C13075a.this.f55094dQ.f55095dB.onVideoPlayPause();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
            C13075a.this.f55142eU = true;
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            super.onMediaPlayError(i, i2);
            if (C13075a.this.f55094dQ.f55095dB != null) {
                try {
                    C13075a.this.f55094dQ.f55095dB.onVideoPlayError();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }
    };

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f55094dQ.mAdTemplate;
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f55141cv = C15132a.m68892bv(adInfoM69168eO);
        this.f55094dQ.f55097dS.mo60550b(this.mVideoPlayStateListener);
        m59304a(this.f55144eW);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55094dQ.f55097dS.mo60549a(this.mVideoPlayStateListener);
        m59304a((InterfaceC15653l) null);
    }

    /* JADX INFO: renamed from: a */
    private void m59304a(InterfaceC15653l interfaceC15653l) {
        View rootView = getRootView();
        if (rootView instanceof AdBasePvFrameLayout) {
            ((AdBasePvFrameLayout) rootView).setVisibleListener(interfaceC15653l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59309c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f55141cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.f55141cv) {
            if (iCeil >= num.intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, (JSONObject) null);
                this.f55141cv.remove(num);
                return;
            }
        }
    }
}
