package com.meishu.sdk.platform.huawei.banner;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.ads.AdListener;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BannerAdSize;
import com.huawei.hms.ads.banner.BannerView;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.huawei.HWPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class HWBannerAdWrapper extends BasePlatformLoader<BannerAdLoader, InterfaceC15905b> {
    private static final String TAG = "HWBannerAdWrapper";
    private HWBannerAd hwBannerAd;
    private boolean isExposured;

    public HWBannerAdWrapper(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo) {
        super(bannerAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((BannerAdLoader) this.adLoader).getContext().getApplicationContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        SdkHandler.runOnMainThread(new Runnable() { // from class: com.meishu.sdk.platform.huawei.banner.HWBannerAdWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                final BannerView bannerView = new BannerView(((BannerAdLoader) HWBannerAdWrapper.this.adLoader).getContext());
                bannerView.setAdId(HWBannerAdWrapper.this.getSdkAdInfo().getPid());
                bannerView.setBannerAdSize(BannerAdSize.BANNER_SIZE_360_57);
                bannerView.setBannerRefresh(0L);
                AdParam adParamBuild = new AdParam.Builder().build();
                bannerView.setAdListener(new AdListener() { // from class: com.meishu.sdk.platform.huawei.banner.HWBannerAdWrapper.1.1
                    public void onAdClicked() {
                        Log.e(HWBannerAdWrapper.TAG, "onAdClicked: ");
                        if (!TextUtils.isEmpty(HWBannerAdWrapper.this.getSdkAdInfo().getClk()) && HWBannerAdWrapper.this.hwBannerAd != null) {
                            LogUtil.m71801d(HWBannerAdWrapper.TAG, "send onAdClicked");
                            C15973a.m71710a(HWBannerAdWrapper.this.getContext(), C16078f.m71854a(HWBannerAdWrapper.this.getSdkAdInfo().getClk(), HWBannerAdWrapper.this.hwBannerAd));
                        }
                        if (HWBannerAdWrapper.this.hwBannerAd.getInteractionListener() != null) {
                            HWBannerAdWrapper.this.hwBannerAd.getInteractionListener().onAdClicked();
                        }
                    }

                    public void onAdClosed() {
                        Log.e(HWBannerAdWrapper.TAG, "onAdClosed: ");
                        if (HWBannerAdWrapper.this.getLoaderListener() != null) {
                            HWBannerAdWrapper.this.getLoaderListener().onAdClosed();
                        }
                        if (HWBannerAdWrapper.this.hwBannerAd.getInteractionListener() != null) {
                            HWBannerAdWrapper.this.hwBannerAd.getInteractionListener().onAdClosed();
                        }
                    }

                    public void onAdFailed(int i) {
                        LogUtil.m71802e(HWBannerAdWrapper.TAG, "onAdFailed: errorCode=" + i);
                        new HWPlatformError("加载出错", i, HWBannerAdWrapper.this.getSdkAdInfo()).post(HWBannerAdWrapper.this.loadListener);
                    }

                    public void onAdImpression() {
                        if (HWBannerAdWrapper.this.getLoaderListener() == null || HWBannerAdWrapper.this.isExposured) {
                            return;
                        }
                        HWBannerAdWrapper.this.isExposured = true;
                        HWBannerAdWrapper.this.getLoaderListener().onAdExposure();
                        if (HWBannerAdWrapper.this.hwBannerAd.getInteractionListener() != null) {
                            HWBannerAdWrapper.this.hwBannerAd.getInteractionListener().onAdExposure();
                        }
                    }

                    public void onAdLeave() {
                    }

                    public void onAdLoaded() {
                        HWBannerAdWrapper hWBannerAdWrapper = HWBannerAdWrapper.this;
                        hWBannerAdWrapper.hwBannerAd = new HWBannerAd(hWBannerAdWrapper, bannerView);
                        HWBannerAdWrapper.this.hwBannerAd.setAdView(bannerView);
                        if (HWBannerAdWrapper.this.getLoaderListener() != null) {
                            HWBannerAdWrapper.this.getLoaderListener().onAdLoaded(HWBannerAdWrapper.this.hwBannerAd);
                            HWBannerAdWrapper.this.getLoaderListener().onAdReady(HWBannerAdWrapper.this.hwBannerAd);
                        }
                    }

                    public void onAdOpened() {
                    }
                });
                bannerView.loadAd(adParamBuild);
            }
        });
    }
}
