package com.meishu.sdk.core.p1175ad.interstitial;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.interstitial.a */
/* JADX INFO: compiled from: InsterstitialAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15918a implements InterfaceC15919b {

    /* JADX INFO: renamed from: a */
    public InterstitialAdEventListener f59782a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59783b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59784c;

    public C15918a(InterstitialAdLoader interstitialAdLoader, InterstitialAdEventListener interstitialAdEventListener) {
        this.f59782a = interstitialAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59782a == null || this.f59783b || this.f59784c) {
            return;
        }
        this.f59783b = true;
        if (AdSdk.adConfig() == null) {
            this.f59782a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59782a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(InterstitialAd interstitialAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        InterstitialAdEventListener interstitialAdEventListener = this.f59782a;
        if (interstitialAdEventListener != null) {
            interstitialAdEventListener.onAdReady(interstitialAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59782a == null || this.f59783b || this.f59784c) {
            return;
        }
        this.f59784c = true;
        this.f59782a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }
}
