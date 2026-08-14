package com.kwad.components.p890ad.fullscreen;

import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.InterfaceC13347a;
import com.kwad.components.p890ad.reward.monitor.RewardInteractionCallbackType;
import com.kwad.components.p890ad.reward.monitor.RewardMonitorInfo;
import com.kwad.components.p890ad.reward.p942e.C13275c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13156d extends C13275c {

    /* JADX INFO: renamed from: jO */
    private boolean f55764jO = false;
    private AdTemplate mAdTemplate;
    private C13142c mInteractionListener;

    /* JADX INFO: renamed from: a */
    public final void m60065a(C13142c c13142c) {
        this.mInteractionListener = c13142c;
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    /* JADX INFO: renamed from: dc */
    public final void mo60066dc() {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onAdClicked();
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.AD_CLICK, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoSkipToEnd(long j) {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onSkippedVideo();
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_SKIP_TO_END, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayStart() {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onVideoPlayStart();
        }
        if (!this.f55764jO) {
            this.f55764jO = true;
            onAdShow();
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_START, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayError(int i, int i2) {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onVideoPlayError(i, i2);
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_ERROR, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayEnd() {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onVideoPlayEnd();
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_END, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    /* JADX INFO: renamed from: i */
    public void mo59969i(boolean z) {
        onAdClosed();
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onPageDismiss();
        }
        C13350d.m61341a(false, (InterfaceC13347a) RewardInteractionCallbackType.PAGE_DISMISS, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    private void onAdShow() {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onAdShow();
        }
    }

    private void onAdClosed() {
        C13142c c13142c = this.mInteractionListener;
        if (c13142c != null) {
            c13142c.onAdClosed();
        }
    }
}
