package com.anythink.splashad.p228a;

import android.content.Context;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ErrorCode;

/* JADX INFO: renamed from: com.anythink.splashad.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5595e implements ATCommonImpressionListener {

    /* JADX INFO: renamed from: a */
    C5596f f20445a;

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdReward() {
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdRewardFailed() {
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdVideoPlayEnd() {
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdVideoPlayStart() {
    }

    public C5595e(C5596f c5596f) {
        this.f20445a = c5596f;
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdImpression() {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onSplashAdShow();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdShowFail(String str, String str2) {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, str, str2));
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdClick() {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onSplashAdClicked();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onAdDismiss() {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onSplashAdDismiss();
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onDeeplinkCallback(boolean z) {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onDeeplinkCallback(z);
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public final void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.onDownloadConfirm(context, aTNetworkConfirmInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17224a(int i) {
        C5596f c5596f = this.f20445a;
        if (c5596f != null) {
            c5596f.m17231a(i);
        }
    }
}
