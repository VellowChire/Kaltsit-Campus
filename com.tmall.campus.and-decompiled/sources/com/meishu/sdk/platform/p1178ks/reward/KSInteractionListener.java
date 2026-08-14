package com.meishu.sdk.platform.p1178ks.reward;

import android.text.TextUtils;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class KSInteractionListener implements KsRewardVideoAd.RewardAdInteractionListener {
    private static final String TAG = "KSInteractionListener";

    /* JADX INFO: renamed from: ad */
    private KSRewardAd f61139ad;

    public KSInteractionListener(KSRewardAd kSRewardAd) {
        this.f61139ad = kSRewardAd;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onAdClicked() {
        try {
            if (this.f61139ad.getAdWrapper() != null && this.f61139ad.getAdWrapper().getSdkAdInfo() != null && !TextUtils.isEmpty(this.f61139ad.getAdWrapper().getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClicked");
                C16063a0.m71815a(this.f61139ad.getAdWrapper().getContext(), C16078f.m71854a(this.f61139ad.getAdWrapper().getSdkAdInfo().getClk(), this.f61139ad), new C16087i());
            }
            if (this.f61139ad.getInteractionListener() != null) {
                this.f61139ad.getInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onExtraRewardVerify(int i) {
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onPageDismiss() {
        try {
            if (this.f61139ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                ((InterfaceC15932a) this.f61139ad.getAdWrapper().getAdLoader().getLoaderListener()).onAdClosed();
            }
            if (this.f61139ad.getInteractionListener() != null) {
                this.f61139ad.getInteractionListener().onAdClosed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onRewardStepVerify(int i, int i2) {
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onRewardVerify() {
        try {
            if (this.f61139ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                ((InterfaceC15932a) this.f61139ad.getAdWrapper().getAdLoader().getLoaderListener()).onReward(null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onRewardVerify(Map<String, Object> map) {
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onVideoPlayEnd() {
        try {
            if (this.f61139ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61139ad.getAdWrapper().getApiRewardAdMediaListener().onVideoCompleted();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onVideoPlayError(int i, int i2) {
        try {
            LogUtil.m71801d(TAG, "onVideoError: " + i);
            if (this.f61139ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61139ad.getAdWrapper().getApiRewardAdMediaListener().onVideoError();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onVideoPlayStart() {
        try {
            if (this.f61139ad.getAdWrapper().getLoaderListener() != null) {
                this.f61139ad.getAdWrapper().getLoaderListener().onAdExposure();
            }
            if (this.f61139ad.getInteractionListener() != null) {
                this.f61139ad.getInteractionListener().onAdExposure();
            }
            if (this.f61139ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61139ad.getAdWrapper().getApiRewardAdMediaListener().onVideoStart();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
    public void onVideoSkipToEnd(long j) {
        try {
            if (this.f61139ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61139ad.getAdWrapper().getApiRewardAdMediaListener().onSkippedVideo();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
