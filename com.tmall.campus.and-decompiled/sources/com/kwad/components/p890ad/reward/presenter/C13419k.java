package com.kwad.components.p890ad.reward.presenter;

import com.kwad.components.core.p1005n.p1006a.AbstractC13773b;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveCallerContextListener;
import com.kwad.components.p890ad.reward.C13290g;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13419k extends C13385b {

    /* JADX INFO: renamed from: wG */
    private final AdLiveCallerContextListener f57361wG = new AdLiveCallerContextListener() { // from class: com.kwad.components.ad.reward.presenter.k.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveCallerContextListener
        public final boolean isCloseDialogShowing() {
            return C13290g.m61025b(C13419k.this.f57143uj);
        }
    };

    /* JADX INFO: renamed from: wH */
    private final InterfaceC13772a f57362wH = new AbstractC13773b() { // from class: com.kwad.components.ad.reward.presenter.k.2
        @Override // com.kwad.components.core.p1005n.p1006a.AbstractC13773b, com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: c */
        public final void mo61099c(AbstractC13916f abstractC13916f) {
            super.mo61099c(abstractC13916f);
            if (C13419k.this.f57143uj.f56633sz.m61287ls()) {
                C13419k.this.f57143uj.f56633sz.m61288lt().onResume();
                if (C13958a.m64675aO(C13419k.this.f57143uj.mContext).m64679wD()) {
                    C13419k.this.f57143uj.m61080e(false, false);
                }
            }
        }

        @Override // com.kwad.components.core.p1005n.p1006a.AbstractC13773b, com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: d */
        public final void mo61100d(AbstractC13916f abstractC13916f) {
            super.mo61100d(abstractC13916f);
            if (C13419k.this.f57143uj.f56633sz.m61287ls()) {
                C13419k.this.f57143uj.f56633sz.m61288lt().onPause();
            }
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57143uj.f56633sz.m61287ls()) {
            this.f57143uj.f56633sz.m61288lt().registerAdLiveCallerContextListener(this.f57361wG);
            this.f57143uj.abk.add(this.f57362wH);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        if (this.f57143uj.f56633sz.m61287ls()) {
            this.f57143uj.f56633sz.m61288lt().unRegisterAdLiveCallerContextListener(this.f57361wG);
            this.f57143uj.abk.remove(this.f57362wH);
        }
    }
}
