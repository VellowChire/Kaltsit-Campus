package com.meishu.sdk.platform.custom.reward;

import android.text.TextUtils;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MsCustomRewardAdapter extends BasePlatformLoader<RewardVideoLoader, InterfaceC15932a> {
    private static final String TAG = "MsCustomRewardAdapter";

    public MsCustomRewardAdapter(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo) {
        super(rewardVideoLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((RewardVideoLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        loadCustomAd(getSdkAdInfo().getApp_id(), getSdkAdInfo().getApp_key(), getSdkAdInfo().getPid(), getSdkAdInfo().getCustom_ext());
    }

    public abstract void loadCustomAd(String str, String str2, String str3, String str4);

    public void onAdClick(MsCustomRewardAd msCustomRewardAd) {
        if (!TextUtils.isEmpty(getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onAdClicked");
            C15973a.m71710a(getContext(), C16078f.m71854a(getSdkAdInfo().getClk(), msCustomRewardAd));
        }
        if (msCustomRewardAd.getInteractionListener() != null) {
            msCustomRewardAd.getInteractionListener().onAdClicked();
        }
    }

    public void onAdClosed(MsCustomRewardAd msCustomRewardAd) {
        if (getLoaderListener() != null) {
            getLoaderListener().onAdClosed();
        }
        if (msCustomRewardAd.getInteractionListener() != null) {
            msCustomRewardAd.getInteractionListener().onAdClosed();
        }
    }

    public void onAdExposure(MsCustomRewardAd msCustomRewardAd) {
        C16088i0.m71907a(getSdkAdInfo(), msCustomRewardAd.getAdView());
        if (getLoaderListener() != null) {
            getLoaderListener().onAdExposure();
        }
        if (msCustomRewardAd.getInteractionListener() != null) {
            msCustomRewardAd.getInteractionListener().onAdExposure();
        }
    }

    public void onError(int i, String str) {
        getLoaderListener().onAdPlatformError(new AdPlatformError(str, Integer.valueOf(i)));
    }

    public void onRenderFail(int i, String str) {
        if (getLoaderListener() != null) {
            getLoaderListener().onAdError();
            getLoaderListener().onAdRenderFail(str, i);
        }
    }

    public void onRenderSuccess(MsCustomRewardAd msCustomRewardAd) {
        if (getLoaderListener() != null) {
            getLoaderListener().onAdLoaded(msCustomRewardAd);
            getLoaderListener().onAdReady(msCustomRewardAd);
        }
    }

    public void onReward(MsCustomRewardAd msCustomRewardAd, Map<String, Object> map) {
        if (getLoaderListener() != null) {
            getLoaderListener().onReward(map);
        }
    }

    public void onSkippedVideo(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onSkippedVideo();
    }

    public void onVideoCached(MsCustomRewardAd msCustomRewardAd) {
        if (getLoaderListener() != null) {
            getLoaderListener().onVideoCached(msCustomRewardAd);
        }
    }

    public void onVideoCompleted(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onVideoCompleted();
    }

    public void onVideoError(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onVideoError();
    }

    public void onVideoPause(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onVideoPause();
    }

    public void onVideoResume(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onVideoResume();
    }

    public void onVideoStart(MsCustomRewardAd msCustomRewardAd) {
        if (msCustomRewardAd == null || msCustomRewardAd.getRewardAdMediaListener() == null) {
            return;
        }
        msCustomRewardAd.getRewardAdMediaListener().onVideoStart();
    }

    public void setEcpm(int i) {
        if (getSdkAdInfo() == null || !"bidding".equals(getSdkAdInfo().getOtype())) {
            return;
        }
        getSdkAdInfo().setEcpm(String.valueOf(i));
    }
}
