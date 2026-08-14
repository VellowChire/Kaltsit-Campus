package com.anythink.network.octopus;

import android.app.Activity;
import android.content.Context;
import com.anythink.network.octopus.ZyATInterstitial;
import com.octopus.p1218ad.FullScreenVideoAd;
import com.octopus.p1218ad.FullScreenVideoAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATFullScreenVideoAd extends ZyATInterstitial {

    /* JADX INFO: renamed from: a */
    private final ZyATInterstitial.AdListener f19877a;

    /* JADX INFO: renamed from: b */
    private FullScreenVideoAd f19878b;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATFullScreenVideoAd$a */
    public class C5488a implements FullScreenVideoAdListener {
        public C5488a() {
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdCacheLoaded(boolean z) {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdCacheLoaded(z);
            }
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdClicked() {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdClicked();
            }
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdClosed() {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdClosed();
            }
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdFailedToLoad(int i) {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdFailedToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdLoaded() {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdLoaded(ZyATFullScreenVideoAd.this.f19878b);
            }
        }

        @Override // com.octopus.p1218ad.FullScreenVideoAdListener
        public void onAdShown() {
            if (ZyATFullScreenVideoAd.this.f19877a != null) {
                ZyATFullScreenVideoAd.this.f19877a.onAdShown();
            }
        }
    }

    public ZyATFullScreenVideoAd(ZyATInterstitial.AdListener adListener) {
        this.f19877a = adListener;
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void destroy() {
        FullScreenVideoAd fullScreenVideoAd = this.f19878b;
        if (fullScreenVideoAd != null) {
            fullScreenVideoAd.destroy();
            this.f19878b = null;
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public boolean isReady() {
        FullScreenVideoAd fullScreenVideoAd = this.f19878b;
        return fullScreenVideoAd != null && fullScreenVideoAd.isValid();
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void loadAd(Context context, String str, Map<String, Object> map) {
        FullScreenVideoAd fullScreenVideoAd = new FullScreenVideoAd(context, str, new C5488a());
        this.f19878b = fullScreenVideoAd;
        fullScreenVideoAd.openAdInNativeBrowser(true);
        this.f19878b.loadAd();
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial
    public void showAd(Activity activity) {
        FullScreenVideoAd fullScreenVideoAd = this.f19878b;
        if (fullScreenVideoAd != null && fullScreenVideoAd.isValid()) {
            this.f19878b.show(activity);
            return;
        }
        ZyATInterstitial.AdListener adListener = this.f19877a;
        if (adListener != null) {
            adListener.onAdFailedToPLay("", "fullScreenVideoAd is null or is not ready");
        }
    }
}
