package com.meishu.sdk.platform.p1178ks.interstitial;

import android.text.TextUtils;
import com.kwad.sdk.api.KsInterstitialAd;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class KsIntersititialListener implements KsInterstitialAd.AdInteractionListener {
    private static final String TAG = "KsIntersititialListener";

    /* JADX INFO: renamed from: ad */
    private KsIntersititialAd f61138ad;

    public KsIntersititialListener(KsIntersititialAd ksIntersititialAd) {
        this.f61138ad = ksIntersititialAd;
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onAdClicked() {
        try {
            if (this.f61138ad.getAdWrapper() != null && this.f61138ad.getAdWrapper().getSdkAdInfo() != null && !TextUtils.isEmpty(this.f61138ad.getAdWrapper().getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClicked");
                C16063a0.m71815a(this.f61138ad.getAdWrapper().getContext(), C16078f.m71854a(this.f61138ad.getAdWrapper().getSdkAdInfo().getClk(), this.f61138ad), new C16087i());
                this.f61138ad.getAdWrapper().getSdkAdInfo().getMsLoadedTime();
                this.f61138ad.getAdWrapper().getAdLoader().getPosId();
            }
            if (this.f61138ad.getInteractionListener() != null) {
                this.f61138ad.getInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onAdClosed() {
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onAdShow() {
        try {
            if (this.f61138ad.getAdWrapper().getLoaderListener() != null) {
                this.f61138ad.getAdWrapper().getLoaderListener().onAdExposure();
            }
            if (this.f61138ad.getInteractionListener() != null) {
                this.f61138ad.getInteractionListener().onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onPageDismiss() {
        try {
            if (this.f61138ad.getAdWrapper().getAdLoader().getLoaderListener() != null) {
                this.f61138ad.getAdWrapper().getAdLoader().getLoaderListener().onAdClosed();
            }
            if (this.f61138ad.getInteractionListener() != null) {
                this.f61138ad.getInteractionListener().onAdClosed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onSkippedAd() {
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onVideoPlayEnd() {
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onVideoPlayError(int i, int i2) {
        LogUtil.m71801d(TAG, "onVideoError: " + i);
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onVideoPlayStart() {
    }
}
