package com.kwad.components.p890ad.reward.p942e;

import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.InterfaceC13347a;
import com.kwad.components.p890ad.reward.monitor.RewardInteractionCallbackType;
import com.kwad.components.p890ad.reward.monitor.RewardMonitorInfo;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.e.i */
/* JADX INFO: loaded from: classes5.dex */
public class C13281i extends C13275c {

    /* JADX INFO: renamed from: vt */
    private static String f56577vt = "IS_FRAUD";

    /* JADX INFO: renamed from: vu */
    private static String f56578vu = "IS_FRAUD_ERROR_CODE";
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: uj */
    private C13290g f56579uj;

    /* JADX INFO: renamed from: vr */
    private String f56580vr;

    /* JADX INFO: renamed from: vs */
    private Map<String, Object> f56581vs = new HashMap();

    public final void setCallerContext(C13290g c13290g) {
        this.f56579uj = c13290g;
    }

    /* JADX INFO: renamed from: S */
    public final void m60996S(String str) {
        this.f56580vr = str;
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    /* JADX INFO: renamed from: dc */
    public void mo60066dc() {
        super.mo60066dc();
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onAdClicked();
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.AD_CLICK, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayStart() {
        super.onVideoPlayStart();
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onVideoPlayStart();
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_START, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayError(int i, int i2) {
        super.onVideoPlayError(i, i2);
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onVideoPlayError(i, i2);
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_ERROR, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoPlayEnd() {
        super.onVideoPlayEnd();
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onVideoPlayEnd();
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_PLAY_END, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public final void onVideoSkipToEnd(long j) {
        super.onVideoSkipToEnd(j);
        try {
            KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
            if (rewardAdInteractionListenerM60995io != null) {
                rewardAdInteractionListenerM60995io.onVideoSkipToEnd(j);
            }
            C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.VIDEO_SKIP_TO_END, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    public void onRewardVerify() {
        super.onRewardVerify();
    }

    @Override // com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
    /* JADX INFO: renamed from: i */
    public void mo59969i(boolean z) {
        super.mo59969i(z);
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onPageDismiss();
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.PAGE_DISMISS, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    /* JADX INFO: renamed from: in */
    public final boolean m60998in() {
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            if (C15132a.m68975do(C15136e.m69168eO(this.f56579uj.mAdTemplate))) {
                this.f56581vs.put(f56577vt, Boolean.valueOf(this.f56579uj.f56627sW == 3));
                this.f56581vs.put(f56578vu, Integer.valueOf(this.f56579uj.f56628sX));
                C13290g c13290g = this.f56579uj;
                C13350d.m61368j(c13290g.mAdTemplate, c13290g.f56627sW, c13290g.f56628sX);
            }
            try {
                rewardAdInteractionListenerM60995io.onRewardVerify(this.f56581vs);
            } catch (Throwable unused) {
            }
            rewardAdInteractionListenerM60995io.onRewardVerify();
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.REWARD_VERIFY, this.mAdTemplate, (InterfaceC15341a<RewardMonitorInfo>) null);
        return rewardAdInteractionListenerM60995io != null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m60997i(final int i, final int i2) {
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListenerM60995io = m60995io();
        if (rewardAdInteractionListenerM60995io != null) {
            rewardAdInteractionListenerM60995io.onRewardStepVerify(i, i2);
        }
        C13350d.m61341a(true, (InterfaceC13347a) RewardInteractionCallbackType.REWARD_STEP_VERIFY, this.mAdTemplate, new InterfaceC15341a<RewardMonitorInfo>() { // from class: com.kwad.components.ad.reward.e.i.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(RewardMonitorInfo rewardMonitorInfo) {
                rewardMonitorInfo.setTaskType(i).setTaskStep(i2);
            }
        });
        return rewardAdInteractionListenerM60995io != null;
    }

    /* JADX INFO: renamed from: io */
    private KsRewardVideoAd.RewardAdInteractionListener m60995io() {
        return C13278f.m60989O(getUniqueId());
    }

    private String getUniqueId() {
        return this.f56580vr;
    }
}
