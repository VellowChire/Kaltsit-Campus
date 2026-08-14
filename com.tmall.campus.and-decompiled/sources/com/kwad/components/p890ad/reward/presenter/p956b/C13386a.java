package com.kwad.components.p890ad.reward.presenter.p956b;

import com.alibaba.wireless.security.SecExceptionCode;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener;
import com.kwad.components.p890ad.reward.presenter.C13385b;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13386a extends C13385b {

    /* JADX INFO: renamed from: er */
    private AdLiveHandleClickListener f57144er = new AdLiveHandleClickListener() { // from class: com.kwad.components.ad.reward.presenter.b.a.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveHandleClickListener
        public final void handleAdLiveClick(int i) {
            if (i == 1) {
                C13386a.this.f57143uj.m61046a(1, C13386a.this.getContext(), SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 1);
            } else if (i == 2) {
                C13386a.this.f57143uj.m61046a(1, C13386a.this.getContext(), SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 1);
            }
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        IAdLiveOfflineView iAdLiveOfflineView = this.f57143uj.f56600dU;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.registerClickListener(this.f57144er);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        IAdLiveOfflineView iAdLiveOfflineView = this.f57143uj.f56600dU;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.unRegisterClickListener(this.f57144er);
        }
    }
}
