package com.meishu.sdk.platform.custom.banner;

import android.text.TextUtils;
import android.view.View;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MsCustomBannerAdapter extends BasePlatformLoader<BannerAdLoader, InterfaceC15905b> {
    private static final String TAG = "MsCustomBannerAdapter";

    public MsCustomBannerAdapter(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo) {
        super(bannerAdLoader, sdkAdInfo);
    }

    public abstract void destory();

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((BannerAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        loadCustomAd(getSdkAdInfo().getApp_id(), getSdkAdInfo().getApp_key(), getSdkAdInfo().getPid(), getSdkAdInfo().getCustom_ext());
    }

    public abstract void loadCustomAd(String str, String str2, String str3, String str4);

    public void onAdClick(MsCustomBannerAd msCustomBannerAd) {
        if (!TextUtils.isEmpty(getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onAdClicked");
            C15973a.m71710a(getContext(), C16078f.m71854a(getSdkAdInfo().getClk(), msCustomBannerAd));
        }
        if (msCustomBannerAd.getInteractionListener() != null) {
            msCustomBannerAd.getInteractionListener().onAdClicked();
        }
    }

    public void onAdClosed(MsCustomBannerAd msCustomBannerAd) {
        if (getLoaderListener() != null) {
            getLoaderListener().onAdClosed();
        }
        if (msCustomBannerAd.getInteractionListener() != null) {
            msCustomBannerAd.getInteractionListener().onAdClosed();
        }
    }

    public void onAdExposure(MsCustomBannerAd msCustomBannerAd) {
        C16088i0.m71907a(getSdkAdInfo(), msCustomBannerAd.getAdView());
        if (getLoaderListener() != null) {
            getLoaderListener().onAdExposure();
        }
        if (msCustomBannerAd.getInteractionListener() != null) {
            msCustomBannerAd.getInteractionListener().onAdExposure();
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

    public void onRenderSuccess(View view, MsCustomBannerAd msCustomBannerAd) {
        msCustomBannerAd.setAdView(view);
        if (getLoaderListener() != null) {
            getLoaderListener().onAdLoaded(msCustomBannerAd);
            getLoaderListener().onAdReady(msCustomBannerAd);
        }
    }

    public void setEcpm(int i) {
        if (getSdkAdInfo() == null || !"bidding".equals(getSdkAdInfo().getOtype())) {
            return;
        }
        getSdkAdInfo().setEcpm(String.valueOf(i));
    }
}
