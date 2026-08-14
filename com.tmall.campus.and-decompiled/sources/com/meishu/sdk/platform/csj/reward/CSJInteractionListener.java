package com.meishu.sdk.platform.csj.reward;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.mediation.manager.MediationAdEcpmInfo;
import com.bytedance.sdk.openadsdk.mediation.manager.MediationRewardManager;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class CSJInteractionListener implements TTRewardVideoAd.RewardAdInteractionListener {
    private static final String TAG = "CSJInteractionListenerA";

    /* JADX INFO: renamed from: ad */
    private RewardVideoAdAdapter f61135ad;
    private CSJRewardVideoAdWrapper adWrapper;
    private TTRewardVideoAd ttRewardVideoAd;

    public CSJInteractionListener(CSJRewardVideoAdWrapper cSJRewardVideoAdWrapper, RewardVideoAdAdapter rewardVideoAdAdapter, TTRewardVideoAd tTRewardVideoAd) {
        this.adWrapper = cSJRewardVideoAdWrapper;
        this.f61135ad = rewardVideoAdAdapter;
        this.ttRewardVideoAd = tTRewardVideoAd;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onAdClose() {
        try {
            if (this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                ((InterfaceC15932a) this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener()).onAdClosed();
            }
            if (this.f61135ad.getInteractionListener() != null) {
                this.f61135ad.getInteractionListener().onAdClosed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onAdShow() {
        MediationAdEcpmInfo showEcpm;
        try {
            MediationRewardManager mediationManager = this.ttRewardVideoAd.getMediationManager();
            if (mediationManager != null && (showEcpm = mediationManager.getShowEcpm()) != null) {
                this.adWrapper.getSdkAdInfo().setGmShowEcpm(showEcpm.getEcpm());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (this.f61135ad.getAdWrapper().getLoaderListener() != null) {
                this.f61135ad.getAdWrapper().getLoaderListener().onAdExposure();
            }
            if (this.f61135ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61135ad.getAdWrapper().getApiRewardAdMediaListener().onVideoStart();
            }
            if (this.f61135ad.getInteractionListener() != null) {
                this.f61135ad.getInteractionListener().onAdExposure();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onAdVideoBarClick() {
        try {
            if (this.f61135ad.getAdWrapper() != null && this.f61135ad.getAdWrapper().getSdkAdInfo() != null && !TextUtils.isEmpty(this.f61135ad.getAdWrapper().getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdVideoBarClick");
                C16063a0.m71815a(this.f61135ad.getAdWrapper().getContext(), C16078f.m71854a(this.f61135ad.getAdWrapper().getSdkAdInfo().getClk(), this.f61135ad), new C16087i());
                this.f61135ad.getAdWrapper().getSdkAdInfo().getMsLoadedTime();
                this.f61135ad.getAdWrapper().getAdLoader().getPosId();
            }
            if (this.f61135ad.getInteractionListener() != null) {
                this.f61135ad.getInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onRewardArrived(boolean z, int i, Bundle bundle) {
        try {
            if (this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                HashMap map = new HashMap();
                map.put("rewardVerify", Boolean.valueOf(z));
                map.put(MediationConstant.KEY_REWARD_TYPE, Integer.valueOf(i));
                map.put(MediationConstant.KEY_EXTRA_INFO, bundle);
                ((InterfaceC15932a) this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener()).onReward(map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onRewardVerify(boolean z, int i, String str) {
        try {
            if (this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                HashMap map = new HashMap();
                map.put("rewardVerify", Boolean.valueOf(z));
                ((InterfaceC15932a) this.f61135ad.getAdWrapper().getAdLoader().getLoaderListener()).onReward(map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onRewardVerify(boolean z, int i, String str, int i2, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onSkippedVideo() {
        try {
            LogUtil.m71801d(TAG, "onSkippedVideo: ");
            if (this.f61135ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61135ad.getAdWrapper().getApiRewardAdMediaListener().onSkippedVideo();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onVideoComplete() {
        try {
            if (this.f61135ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61135ad.getAdWrapper().getApiRewardAdMediaListener().onVideoCompleted();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public void onVideoError() {
        try {
            LogUtil.m71801d(TAG, "onVideoError: ");
            if (this.f61135ad.getAdWrapper().getApiRewardAdMediaListener() != null) {
                this.f61135ad.getAdWrapper().getApiRewardAdMediaListener().onVideoError();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
