package com.meishu.sdk.platform.gdt.reward;

import android.text.TextUtils;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.gdt.GDTPlatformError;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class RewardVideoAdListenerAdapter implements RewardVideoADListener {
    private static final String TAG = "RewardVideoAdListenerAd";
    private GDTRewardVideoAdWrapper adWrapper;
    private InterfaceC15932a apiAdListener;
    private boolean isAdLoaded;
    private RewardVideoAdAdapter rewardVideoAdAdapter;

    public RewardVideoAdListenerAdapter(GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper, InterfaceC15932a interfaceC15932a) {
        this.adWrapper = gDTRewardVideoAdWrapper;
        this.apiAdListener = interfaceC15932a;
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onADClick() {
        try {
            if (this.adWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.adWrapper.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onADClick");
                C16063a0.m71815a(this.adWrapper.getContext(), C16078f.m71854a(this.adWrapper.getSdkAdInfo().getClk(), this.rewardVideoAdAdapter), new C16087i());
                this.adWrapper.getSdkAdInfo().getMsLoadedTime();
                this.adWrapper.getAdLoader().getPosId();
            }
            if (this.adWrapper.getApiInteractionListener() != null) {
                this.adWrapper.getApiInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onADClose() {
        try {
            InterfaceC15932a interfaceC15932a = this.apiAdListener;
            if (interfaceC15932a != null) {
                interfaceC15932a.onAdClosed();
            }
            if (this.adWrapper.getApiInteractionListener() != null) {
                this.adWrapper.getApiInteractionListener().onAdClosed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onADExpose() {
        InterfaceC15932a interfaceC15932a = this.apiAdListener;
        if (interfaceC15932a != null) {
            interfaceC15932a.onAdExposure();
        }
        if (this.adWrapper.getApiInteractionListener() != null) {
            this.adWrapper.getApiInteractionListener().onAdExposure();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onADLoad() {
        try {
            this.rewardVideoAdAdapter = new RewardVideoAdAdapter(this.adWrapper);
            if (this.apiAdListener != null) {
                this.adWrapper.setEcpm();
                this.apiAdListener.onAdLoaded(this.rewardVideoAdAdapter);
                this.apiAdListener.onAdReady(this.rewardVideoAdAdapter);
                this.isAdLoaded = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onADShow() {
        LogUtil.m71801d(TAG, "onADShow: ");
        if (this.adWrapper.getApiRewardAdMediaListener() != null) {
            this.adWrapper.getApiRewardAdMediaListener().onVideoStart();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onError(AdError adError) {
        try {
            LogUtil.m71802e(TAG, "onError, code: " + adError.getErrorCode() + ", msg: " + adError.getErrorMsg());
            if (adError.getErrorCode() == 4015) {
                return;
            }
            if (!this.isAdLoaded) {
                if (this.adWrapper.getApiRewardAdMediaListener() != null) {
                    this.adWrapper.getApiRewardAdMediaListener().onVideoError();
                }
                new GDTPlatformError(adError, this.adWrapper.getSdkAdInfo()).post(this.apiAdListener);
            } else {
                InterfaceC15932a interfaceC15932a = this.apiAdListener;
                if (interfaceC15932a != null) {
                    interfaceC15932a.onAdRenderFail(adError.getErrorMsg(), adError.getErrorCode());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onReward(Map<String, Object> map) {
        InterfaceC15932a interfaceC15932a = this.apiAdListener;
        if (interfaceC15932a != null) {
            interfaceC15932a.onReward(map);
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onVideoCached() {
        InterfaceC15932a interfaceC15932a = this.apiAdListener;
        if (interfaceC15932a != null) {
            interfaceC15932a.onVideoCached(this.rewardVideoAdAdapter);
        }
    }

    @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
    public void onVideoComplete() {
        if (this.adWrapper.getApiRewardAdMediaListener() != null) {
            this.adWrapper.getApiRewardAdMediaListener().onVideoCompleted();
        }
    }

    public void onReward() {
        InterfaceC15932a interfaceC15932a = this.apiAdListener;
        if (interfaceC15932a != null) {
            interfaceC15932a.onReward(null);
        }
    }
}
