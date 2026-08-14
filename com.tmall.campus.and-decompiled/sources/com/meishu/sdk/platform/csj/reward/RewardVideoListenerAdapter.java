package com.meishu.sdk.platform.csj.reward;

import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.csj.CSJPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class RewardVideoListenerAdapter implements TTAdNative.RewardVideoAdListener {
    private static final String TAG = "RewardVideoListenerAdapter";
    private CSJRewardVideoAdWrapper adWrapper;
    private InterfaceC15932a apiAdListener;
    private RewardVideoAdAdapter rewardVideoAdAdapter;

    public RewardVideoListenerAdapter(CSJRewardVideoAdWrapper cSJRewardVideoAdWrapper, InterfaceC15932a interfaceC15932a) {
        this.adWrapper = cSJRewardVideoAdWrapper;
        this.apiAdListener = interfaceC15932a;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
    public void onError(int i, String str) {
        try {
            LogUtil.m71802e(TAG, "onError, code: " + i + ", msg: " + str);
            new CSJPlatformError(str, Integer.valueOf(i), this.adWrapper.getSdkAdInfo()).post(this.apiAdListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
    public void onRewardVideoAdLoad(final TTRewardVideoAd tTRewardVideoAd) {
        SdkHandler.getInstance().runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.platform.csj.reward.RewardVideoListenerAdapter.1
            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    RewardVideoListenerAdapter rewardVideoListenerAdapter = RewardVideoListenerAdapter.this;
                    rewardVideoListenerAdapter.rewardVideoAdAdapter = new RewardVideoAdAdapter(rewardVideoListenerAdapter.adWrapper, tTRewardVideoAd);
                    tTRewardVideoAd.setRewardAdInteractionListener(new CSJInteractionListener(RewardVideoListenerAdapter.this.adWrapper, RewardVideoListenerAdapter.this.rewardVideoAdAdapter, tTRewardVideoAd));
                    if (RewardVideoListenerAdapter.this.apiAdListener != null) {
                        RewardVideoListenerAdapter.this.apiAdListener.onAdLoaded(RewardVideoListenerAdapter.this.rewardVideoAdAdapter);
                        RewardVideoListenerAdapter.this.apiAdListener.onAdReady(RewardVideoListenerAdapter.this.rewardVideoAdAdapter);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
    public void onRewardVideoCached() {
        InterfaceC15932a interfaceC15932a = this.apiAdListener;
        if (interfaceC15932a != null) {
            interfaceC15932a.onVideoCached(this.rewardVideoAdAdapter);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
    public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
    }
}
