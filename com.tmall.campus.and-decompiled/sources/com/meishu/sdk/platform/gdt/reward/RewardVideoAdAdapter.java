package com.meishu.sdk.platform.gdt.reward;

import android.app.Activity;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class RewardVideoAdAdapter extends AbstractC15902a implements RewardVideoAd {
    private GDTRewardVideoAdWrapper adWrapper;

    public RewardVideoAdAdapter(GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper) {
        super(gDTRewardVideoAdWrapper, "GDT");
        this.adWrapper = gDTRewardVideoAdWrapper;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void destroy() {
        try {
            this.adWrapper.destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper = this.adWrapper;
        return gDTRewardVideoAdWrapper != null ? gDTRewardVideoAdWrapper.getRewardVideoAd() : super.getSdkAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper = this.adWrapper;
        return gDTRewardVideoAdWrapper != null ? gDTRewardVideoAdWrapper.isValid() : super.isAdValid();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        try {
            this.adWrapper.setApiInteractionListener(interactionListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void setMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        try {
            this.adWrapper.setApiRewardAdMediaListener(rewardAdMediaListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd() {
        try {
            this.adWrapper.showAd();
            GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper = this.adWrapper;
            if (gDTRewardVideoAdWrapper == null || gDTRewardVideoAdWrapper.getSdkAdInfo() == null) {
                return;
            }
            C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd(Activity activity) {
        try {
            this.adWrapper.showAd(activity);
            GDTRewardVideoAdWrapper gDTRewardVideoAdWrapper = this.adWrapper;
            if (gDTRewardVideoAdWrapper == null || gDTRewardVideoAdWrapper.getSdkAdInfo() == null) {
                return;
            }
            C16110p1.m71953b(this.adWrapper.getSdkAdInfo().getEventUrl());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
