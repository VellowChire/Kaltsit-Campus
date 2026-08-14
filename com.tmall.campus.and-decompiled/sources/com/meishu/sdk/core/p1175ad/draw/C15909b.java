package com.meishu.sdk.core.p1175ad.draw;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.draw.b */
/* JADX INFO: compiled from: DrawAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15909b implements InterfaceC15908a {

    /* JADX INFO: renamed from: a */
    public DrawAdEventListener f59776a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59777b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59778c;

    public C15909b(DrawAdLoader drawAdLoader, DrawAdEventListener drawAdEventListener) {
        this.f59776a = drawAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59776a == null || this.f59777b || this.f59778c) {
            return;
        }
        this.f59777b = true;
        if (AdSdk.adConfig() == null) {
            this.f59776a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59776a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(IDrawAd iDrawAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(IDrawAd iDrawAd) {
        IDrawAd iDrawAd2 = iDrawAd;
        DrawAdEventListener drawAdEventListener = this.f59776a;
        if (drawAdEventListener != null) {
            drawAdEventListener.onAdReady(iDrawAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59776a == null || this.f59777b || this.f59778c) {
            return;
        }
        this.f59778c = true;
        this.f59776a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }
}
