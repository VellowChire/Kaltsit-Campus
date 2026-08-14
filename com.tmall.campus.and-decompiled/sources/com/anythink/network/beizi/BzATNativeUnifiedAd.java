package com.anythink.network.beizi;

import android.content.Context;
import com.anythink.network.beizi.BzATNativeAd;
import com.beizi.fusion.NativeUnifiedAd;
import com.beizi.fusion.NativeUnifiedAdListener;
import com.beizi.fusion.NativeUnifiedAdResponse;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATNativeUnifiedAd extends BzATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19293a = BzATNativeExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final BzATNativeAd.AdListener f19294b;

    /* JADX INFO: renamed from: c */
    boolean f19295c;

    /* JADX INFO: renamed from: d */
    NativeUnifiedAd f19296d;

    /* JADX INFO: renamed from: e */
    private final int f19297e;

    /* JADX INFO: renamed from: f */
    private BzATFeedAd f19298f;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATNativeUnifiedAd$a */
    public class C5372a implements NativeUnifiedAdListener {
        public C5372a() {
        }

        @Override // com.beizi.fusion.NativeUnifiedAdListener
        public void onAdClick() {
            String unused = BzATNativeUnifiedAd.this.f19293a;
            if (BzATNativeUnifiedAd.this.f19298f != null) {
                BzATNativeUnifiedAd.this.f19298f.notifyAdClicked();
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdListener
        public void onAdFailed(int i) {
            String unused = BzATNativeUnifiedAd.this.f19293a;
            if (BzATNativeUnifiedAd.this.f19294b != null) {
                BzATNativeUnifiedAd.this.f19294b.onNativeAdFailToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdListener
        public void onAdLoaded(NativeUnifiedAdResponse nativeUnifiedAdResponse) {
            String unused = BzATNativeUnifiedAd.this.f19293a;
            Objects.toString(nativeUnifiedAdResponse);
            BzATNativeUnifiedAd bzATNativeUnifiedAd = BzATNativeUnifiedAd.this;
            if (bzATNativeUnifiedAd.f19296d == null || nativeUnifiedAdResponse == null) {
                if (bzATNativeUnifiedAd.f19294b != null) {
                    BzATNativeUnifiedAd.this.f19294b.onNativeAdFailToLoad("", "onAdLoaded nativeUnifiedAdResponse is null");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            BzATNativeUnifiedAd.this.f19298f = new BzATFeedAd(BzATNativeUnifiedAd.this.f19296d, nativeUnifiedAdResponse);
            arrayList.add(BzATNativeUnifiedAd.this.f19298f);
            String unused2 = BzATNativeUnifiedAd.this.f19293a;
            BzATNativeUnifiedAd.this.f19296d.getECPM();
            int ecpm = BzATNativeUnifiedAd.this.f19296d.getECPM();
            if (BzATNativeUnifiedAd.this.f19294b != null) {
                BzATNativeUnifiedAd.this.f19294b.onNativeAdLoadSuccess(arrayList, BzATNativeUnifiedAd.this.f19296d, ecpm);
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdListener
        public void onAdShown() {
            String unused = BzATNativeUnifiedAd.this.f19293a;
            if (BzATNativeUnifiedAd.this.f19298f != null) {
                BzATNativeUnifiedAd.this.f19298f.notifyAdImpression();
            }
        }
    }

    public BzATNativeUnifiedAd(boolean z, BzATNativeAd.AdListener adListener, int i) {
        this.f19294b = adListener;
        this.f19295c = z;
        this.f19297e = i;
    }

    @Override // com.anythink.network.beizi.BzATNativeAd
    public void destroy() {
    }

    @Override // com.anythink.network.beizi.BzATNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            Thread.currentThread().getName();
            NativeUnifiedAd nativeUnifiedAd = new NativeUnifiedAd(context, str, new C5372a(), this.f19297e, 1);
            this.f19296d = nativeUnifiedAd;
            nativeUnifiedAd.loadAd();
        } catch (Throwable th) {
            BzATNativeAd.AdListener adListener = this.f19294b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }
}
