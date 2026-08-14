package com.meishu.sdk.core.p1175ad.splash;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.splash.e */
/* JADX INFO: compiled from: SplashAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15939e implements InterfaceC15938d {

    /* JADX INFO: renamed from: a */
    public SplashAdEventListener f59798a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59799b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59800c;

    public C15939e(SplashAdLoader splashAdLoader, SplashAdEventListener splashAdEventListener) {
        this.f59798a = splashAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59798a == null || this.f59800c || this.f59799b) {
            return;
        }
        this.f59799b = true;
        if (AdSdk.adConfig() == null) {
            this.f59798a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59798a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(ISplashAd iSplashAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(ISplashAd iSplashAd) {
        ISplashAd iSplashAd2 = iSplashAd;
        SplashAdEventListener splashAdEventListener = this.f59798a;
        if (splashAdEventListener != null) {
            splashAdEventListener.onAdReady(iSplashAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59798a == null || this.f59799b || this.f59800c) {
            return;
        }
        this.f59800c = true;
        this.f59798a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdSkip(ISplashAd iSplashAd) {
        SplashAdEventListener splashAdEventListener = this.f59798a;
        if (splashAdEventListener != null) {
            splashAdEventListener.onAdSkip(iSplashAd);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdTick(long j) {
        SplashAdEventListener splashAdEventListener = this.f59798a;
        if (splashAdEventListener != null) {
            splashAdEventListener.onAdTick(j);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d
    public void onAdTimeOver(ISplashAd iSplashAd) {
        SplashAdEventListener splashAdEventListener = this.f59798a;
        if (splashAdEventListener != null) {
            splashAdEventListener.onAdTimeOver(iSplashAd);
        }
    }
}
