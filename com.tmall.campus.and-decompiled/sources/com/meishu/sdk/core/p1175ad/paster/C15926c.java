package com.meishu.sdk.core.p1175ad.paster;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.paster.c */
/* JADX INFO: compiled from: PasterAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15926c implements InterfaceC15925b {

    /* JADX INFO: renamed from: a */
    public PasterAdEventListener f59787a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59788b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59789c;

    public C15926c(PasterAdLoader pasterAdLoader, PasterAdEventListener pasterAdEventListener) {
        this.f59787a = pasterAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59787a == null || this.f59788b || this.f59789c) {
            return;
        }
        this.f59788b = true;
        if (AdSdk.adConfig() == null) {
            this.f59787a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59787a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(PasterAd pasterAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(PasterAd pasterAd) {
        PasterAd pasterAd2 = pasterAd;
        PasterAdEventListener pasterAdEventListener = this.f59787a;
        if (pasterAdEventListener != null) {
            pasterAdEventListener.onAdReady(pasterAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59787a == null || this.f59788b || this.f59789c) {
            return;
        }
        this.f59789c = true;
        this.f59787a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoComplete() {
        PasterAdEventListener pasterAdEventListener = this.f59787a;
        if (pasterAdEventListener != null) {
            pasterAdEventListener.onVideoComplete();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoError() {
    }

    @Override // com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b
    public void onVideoLoaded() {
        PasterAdEventListener pasterAdEventListener = this.f59787a;
        if (pasterAdEventListener != null) {
            pasterAdEventListener.onVideoLoaded();
        }
    }
}
