package com.anythink.network.lingye;

import android.app.Activity;
import android.content.Context;
import com.anythink.network.lingye.LyATInterstitial;
import java.util.Map;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.listener.CJInterstitialListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATInterstitialAd extends LyATInterstitial {

    /* JADX INFO: renamed from: a */
    private final LyATInterstitial.AdListener f19656a;

    /* JADX INFO: renamed from: b */
    private CJInterstitial f19657b = new CJInterstitial();

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATInterstitialAd$a */
    public class C5439a implements CJInterstitialListener {
        public C5439a() {
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onClick() {
            if (LyATInterstitialAd.this.f19656a != null) {
                LyATInterstitialAd.this.f19656a.onAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onClose() {
            if (LyATInterstitialAd.this.f19656a != null) {
                LyATInterstitialAd.this.f19656a.onAdClosed();
            }
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onError(String str, String str2) {
            if (LyATInterstitialAd.this.f19656a != null) {
                LyATInterstitialAd.this.f19656a.onAdFailedToLoad(str, str2);
            }
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onLoad() {
            if (LyATInterstitialAd.this.f19656a != null) {
                LyATInterstitialAd.this.f19656a.onAdLoaded(LyATInterstitialAd.this.f19657b);
            }
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onShow() {
            if (LyATInterstitialAd.this.f19656a != null) {
                LyATInterstitialAd.this.f19656a.onAdShown();
            }
        }
    }

    public LyATInterstitialAd(LyATInterstitial.AdListener adListener) {
        this.f19656a = adListener;
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void destroy() {
        CJInterstitial cJInterstitial = this.f19657b;
        if (cJInterstitial != null) {
            cJInterstitial.destroy();
            this.f19657b = null;
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public boolean isReady() {
        CJInterstitial cJInterstitial = this.f19657b;
        return cJInterstitial != null && cJInterstitial.isValid();
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void loadAd(Context context, String str, Map<String, Object> map) {
        this.f19657b.loadAd(context, str, new C5439a());
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void showAd(Activity activity) {
        CJInterstitial cJInterstitial = this.f19657b;
        if (cJInterstitial != null && cJInterstitial.isValid()) {
            this.f19657b.showAd(activity);
            return;
        }
        LyATInterstitial.AdListener adListener = this.f19656a;
        if (adListener != null) {
            adListener.onAdFailedToPLay("", "interstitialAd is null or is not ready");
        }
    }
}
