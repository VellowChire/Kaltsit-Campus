package com.anythink.network.lingye;

import android.content.Context;
import com.anythink.network.lingye.LyATNativeAd;
import java.util.ArrayList;
import java.util.Map;
import p007cj.mobile.CJRenderNative;
import p007cj.mobile.listener.CJRenderListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATNativeUnifiedAd extends LyATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19671a = LyATInterstitialAdapter.TAG;

    /* JADX INFO: renamed from: b */
    private final LyATNativeAd.AdListener f19672b;

    /* JADX INFO: renamed from: c */
    boolean f19673c;

    /* JADX INFO: renamed from: d */
    private CJRenderNative f19674d;

    /* JADX INFO: renamed from: e */
    private LyATFeedAd f19675e;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATNativeUnifiedAd$a */
    public class C5442a implements CJRenderListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19676a;

        public C5442a(Context context) {
            this.f19676a = context;
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onClick() {
            if (LyATNativeUnifiedAd.this.f19675e != null) {
                LyATNativeUnifiedAd.this.f19675e.notifyAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onLoad() {
            if (LyATNativeUnifiedAd.this.f19674d == null) {
                if (LyATNativeUnifiedAd.this.f19672b != null) {
                    LyATNativeUnifiedAd.this.f19672b.onNativeAdFailToLoad("", "onAdLoaded nativeUnifiedAd is null");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            LyATNativeUnifiedAd.this.f19675e = new LyATFeedAd(this.f19676a, LyATNativeUnifiedAd.this.f19674d);
            arrayList.add(LyATNativeUnifiedAd.this.f19675e);
            LyATNativeUnifiedAd.this.f19674d.getEcpm();
            int ecpm = LyATNativeUnifiedAd.this.f19674d.getEcpm();
            if (LyATNativeUnifiedAd.this.f19672b != null) {
                LyATNativeUnifiedAd.this.f19672b.onNativeAdLoadSuccess(arrayList, LyATNativeUnifiedAd.this.f19674d, ecpm);
            }
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onShow() {
            if (LyATNativeUnifiedAd.this.f19675e != null) {
                LyATNativeUnifiedAd.this.f19675e.notifyAdImpression();
            }
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onError(String str, String str2) {
            if (LyATNativeUnifiedAd.this.f19672b != null) {
                LyATNativeUnifiedAd.this.f19672b.onNativeAdFailToLoad(str, str2);
            }
        }
    }

    public LyATNativeUnifiedAd(boolean z, LyATNativeAd.AdListener adListener) {
        this.f19672b = adListener;
        this.f19673c = z;
    }

    @Override // com.anythink.network.lingye.LyATNativeAd
    public void destroy() {
    }

    @Override // com.anythink.network.lingye.LyATNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            Thread.currentThread().getName();
            CJRenderNative cJRenderNative = new CJRenderNative();
            this.f19674d = cJRenderNative;
            cJRenderNative.loadAd(context, str, new C5442a(context));
        } catch (Throwable th) {
            LyATNativeAd.AdListener adListener = this.f19672b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }
}
