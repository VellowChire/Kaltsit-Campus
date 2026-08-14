package com.kwad.components.p890ad.interstitial.p926f;

import androidx.annotation.Nullable;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.interstitial.p929h.C13207d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13199e extends C13196b implements ViewOnClickListenerC13995a.c {

    /* JADX INFO: renamed from: nF */
    private static long f56067nF = 1000;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: mN */
    private C13197c f56068mN;

    /* JADX INFO: renamed from: nG */
    @Nullable
    private a f56069nG;

    /* JADX INFO: renamed from: nH */
    private int f56070nH;

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
    /* JADX INFO: renamed from: as */
    public final void mo59084as() {
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
    public final void onVideoPlayStart() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14994c.m68247d("InterstitialPlayablePresenter", this + " onBind");
        C13197c c13197c = (C13197c) m70400SB();
        this.f56068mN = c13197c;
        AdTemplate adTemplate = c13197c.mAdTemplate;
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        long j = adInfoM69168eO.adInsertScreenInfo.autoCloseTime;
        if (j > 0) {
            this.f56070nH = (int) Math.min(C13182b.m60207b(adInfoM69168eO), j);
        } else {
            this.f56070nH = C13182b.m60207b(adInfoM69168eO);
        }
        C13207d c13207d = this.f56068mN.f56006mO;
        if (c13207d != null) {
            c13207d.m60471b(true, this.f56070nH);
        }
        if (C15132a.m68879bi(adInfoM69168eO)) {
            this.f56069nG = null;
            this.f56068mN.m60337a(this);
        } else {
            a aVar = new a(this, (byte) 0);
            this.f56069nG = aVar;
            C15599by.m71276a(aVar, null, 1000L);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("InterstitialPlayablePresenter", this + " onUnbind");
        this.f56068mN.m60344b(this);
        a aVar = this.f56069nG;
        if (aVar != null) {
            aVar.m60409r(true);
            C15599by.m71278b(this.f56069nG);
            this.f56069nG = null;
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b
    /* JADX INFO: renamed from: dY */
    public final void mo60324dY() {
        super.mo60324dY();
        a aVar = this.f56069nG;
        if (aVar != null) {
            aVar.m60410s(false);
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b
    /* JADX INFO: renamed from: dZ */
    public final void mo60325dZ() {
        super.mo60325dZ();
        a aVar = this.f56069nG;
        if (aVar != null) {
            aVar.m60410s(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aa */
    public void m60406aa(int i) {
        C13197c c13197c = this.f56068mN;
        C13207d c13207d = c13197c.f56006mO;
        if (c13207d == null) {
            return;
        }
        if (i == 0) {
            if (c13197c.m60349ec()) {
                return;
            }
            this.f56068mN.m60346c(getContext(), this.mAdTemplate);
            m60407eC();
            C13197c c13197c2 = this.f56068mN;
            c13197c2.m60339a(true, -1, c13197c2.f55999cB);
            return;
        }
        c13207d.m60471b(true, i);
    }

    /* JADX INFO: renamed from: eC */
    private void m60407eC() {
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f56068mN.f55999cB;
        if (textureViewSurfaceTextureListenerC15175a != null) {
            textureViewSurfaceTextureListenerC15175a.release();
        }
        this.f56068mN.f56005lx.dismiss();
        this.f56068mN.m60341ac();
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
    /* JADX INFO: renamed from: d */
    public final void mo59086d(long j) {
        m60406aa(this.f56070nH - ((int) (j / 1000)));
    }

    @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
    /* JADX INFO: renamed from: at */
    public final void mo59085at() {
        if (this.f56068mN.m60349ec()) {
            return;
        }
        this.f56068mN.m60346c(getContext(), this.mAdTemplate);
        m60407eC();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.e$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: nI */
        private int f56071nI;

        /* JADX INFO: renamed from: nJ */
        private boolean f56072nJ;

        /* JADX INFO: renamed from: nK */
        private boolean f56073nK;

        private a() {
            this.f56071nI = Integer.MIN_VALUE;
            this.f56072nJ = false;
            this.f56073nK = false;
        }

        public /* synthetic */ a(C13199e c13199e, byte b) {
            this();
        }

        /* JADX INFO: renamed from: r */
        public final void m60409r(boolean z) {
            this.f56073nK = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f56073nK) {
                return;
            }
            if (this.f56072nJ) {
                C15599by.m71276a(this, null, C13199e.f56067nF);
                return;
            }
            if (this.f56071nI == Integer.MIN_VALUE) {
                this.f56071nI = C13199e.this.f56070nH;
            }
            if (this.f56071nI < 0) {
                return;
            }
            C14994c.m68247d("InterstitialPlayablePresenter", C13199e.this.toString() + ", this: " + toString() + " PlayableTimerRunnable run : " + this.f56071nI);
            C13199e.this.m60406aa(this.f56071nI);
            this.f56071nI = this.f56071nI + (-1);
            C15599by.m71276a(this, null, C13199e.f56067nF);
        }

        /* JADX INFO: renamed from: s */
        public final void m60410s(boolean z) {
            this.f56072nJ = z;
        }
    }
}
