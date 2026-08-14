package com.anythink.interstitial.p219a;

import android.content.Context;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATNetworkConfirmInfo;

/* JADX INFO: renamed from: com.anythink.interstitial.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5290c implements ATCommonImpressionListener {

    /* JADX INFO: renamed from: c */
    C5293f f18934c;

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdReward() {
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdRewardFailed() {
    }

    public C5290c(C5293f c5293f) {
        this.f18934c = c5293f;
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdImpression() {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdShow();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdShowFail(String str, String str2) {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdVideoError(str, str2);
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdClick() {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdClicked();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdDismiss() {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdClose();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdVideoPlayStart() {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdVideoStart();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdVideoPlayEnd() {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onInterstitialAdVideoEnd();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onDeeplinkCallback(boolean z) {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onDeeplinkCallback(z);
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        C5293f c5293f = this.f18934c;
        if (c5293f != null) {
            c5293f.onDownloadConfirm(context, aTNetworkConfirmInfo);
        }
    }
}
