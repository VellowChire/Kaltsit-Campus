package com.kwad.components.p890ad.draw.presenter.livecard;

import com.alibaba.wireless.security.SecExceptionCode;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener;
import com.kwad.components.p890ad.draw.p902b.C13069a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.livecard.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13087a extends C13069a {

    /* JADX INFO: renamed from: er */
    private AdLiveHandleClickListener f55230er = new AdLiveHandleClickListener() { // from class: com.kwad.components.ad.draw.presenter.livecard.a.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener
        public final void handleAdLiveClick(int i) {
            if (i == 1) {
                C13087a.this.f55094dQ.m59268a(1, C13087a.this.getContext(), SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 1);
            } else if (i == 2) {
                C13087a.this.f55094dQ.m59268a(1, C13087a.this.getContext(), SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 2);
            }
        }
    };

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        IAdLiveOfflineView iAdLiveOfflineView = this.f55094dQ.f55099dU;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.registerClickListener(this.f55230er);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        IAdLiveOfflineView iAdLiveOfflineView = this.f55094dQ.f55099dU;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.unRegisterClickListener(this.f55230er);
        }
    }
}
