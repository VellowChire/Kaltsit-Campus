package com.meishu.sdk.core.p1175ad.fullscreenvideo;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.fullscreenvideo.a */
/* JADX INFO: compiled from: FullScreenAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15911a implements InterfaceC15913c {

    /* JADX INFO: renamed from: a */
    public FullScreenAdEventListener f59779a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59780b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59781c;

    public C15911a(FullScreenVideoAdLoader fullScreenVideoAdLoader, FullScreenAdEventListener fullScreenAdEventListener) {
        this.f59779a = fullScreenAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59779a == null || this.f59780b || this.f59781c) {
            return;
        }
        this.f59780b = true;
        if (AdSdk.adConfig() == null) {
            this.f59779a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59779a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(IFullScreenVideoAd iFullScreenVideoAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(IFullScreenVideoAd iFullScreenVideoAd) {
        IFullScreenVideoAd iFullScreenVideoAd2 = iFullScreenVideoAd;
        FullScreenAdEventListener fullScreenAdEventListener = this.f59779a;
        if (fullScreenAdEventListener != null) {
            fullScreenAdEventListener.onAdReady(iFullScreenVideoAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59779a == null || this.f59780b || this.f59781c) {
            return;
        }
        this.f59781c = true;
        this.f59779a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }
}
