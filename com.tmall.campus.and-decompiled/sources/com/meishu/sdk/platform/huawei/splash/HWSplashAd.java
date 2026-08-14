package com.meishu.sdk.platform.huawei.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class HWSplashAd extends AbstractC15937c {
    private HWSplashAdWrapper adWrapper;
    private IAdShowListener listener;
    private boolean showed;

    public interface IAdShowListener {
        void onShow();
    }

    public HWSplashAd(HWSplashAdWrapper hWSplashAdWrapper) {
        super(hWSplashAdWrapper, "HW");
        this.adWrapper = hWSplashAdWrapper;
    }

    public void setOnAdShowListener(IAdShowListener iAdShowListener) {
        this.listener = iAdShowListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        if (this.showed || this.adView == null) {
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(this.adView, -1, -1);
        this.showed = true;
        IAdShowListener iAdShowListener = this.listener;
        if (iAdShowListener != null) {
            iAdShowListener.onShow();
        }
        if (this.adWrapper.getLoaderListener() != null) {
            this.adWrapper.getLoaderListener().onAdExposure();
        }
        if (getInteractionListener() != null) {
            getInteractionListener().onAdExposure();
        }
        super.showAd(viewGroup);
        C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
    }
}
