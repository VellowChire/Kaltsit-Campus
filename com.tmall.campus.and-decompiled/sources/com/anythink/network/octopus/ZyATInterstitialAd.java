package com.anythink.network.octopus;

import android.app.Activity;
import android.content.Context;
import com.anythink.network.octopus.ZyATInterstitial;
import com.octopus.p1218ad.InterstitialAd;
import com.octopus.p1218ad.InterstitialAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATInterstitialAd extends ZyATInterstitial {

    /* JADX INFO: renamed from: a */
    private final ZyATInterstitial.AdListener f19888a;

    /* JADX INFO: renamed from: b */
    private InterstitialAd f19889b;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATInterstitialAd$a */
    public class C5490a implements InterstitialAdListener {
        public C5490a() {
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdCacheLoaded(boolean z) {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdCacheLoaded(z);
            }
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdClicked() {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdClicked();
            }
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdClosed() {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdClosed();
            }
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdFailedToLoad(int i) {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdFailedToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdLoaded() {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdLoaded(ZyATInterstitialAd.this.f19889b);
            }
        }

        @Override // com.octopus.p1218ad.InterstitialAdListener
        public void onAdShown() {
            if (ZyATInterstitialAd.this.f19888a != null) {
                ZyATInterstitialAd.this.f19888a.onAdShown();
            }
        }
    }

    public ZyATInterstitialAd(ZyATInterstitial.AdListener adListener) {
        this.f19888a = adListener;
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void destroy() {
        InterstitialAd interstitialAd = this.f19889b;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.f19889b = null;
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public boolean isReady() {
        InterstitialAd interstitialAd = this.f19889b;
        return interstitialAd != null && interstitialAd.isValid();
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void loadAd(Context context, String str, Map<String, Object> map) {
        InterstitialAd interstitialAd = new InterstitialAd(context, str, new C5490a());
        this.f19889b = interstitialAd;
        interstitialAd.openAdInNativeBrowser(true);
        this.f19889b.loadAd();
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void showAd(Activity activity) {
        InterstitialAd interstitialAd = this.f19889b;
        if (interstitialAd != null && interstitialAd.isValid()) {
            this.f19889b.show(activity);
            return;
        }
        ZyATInterstitial.AdListener adListener = this.f19888a;
        if (adListener != null) {
            adListener.onAdFailedToPLay("", "interstitialAd is null or is not ready");
        }
    }
}
