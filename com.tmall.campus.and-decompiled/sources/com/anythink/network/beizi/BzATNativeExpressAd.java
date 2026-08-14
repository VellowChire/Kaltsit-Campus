package com.anythink.network.beizi;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATAdConst;
import com.anythink.network.beizi.BzATNativeAd;
import com.beizi.fusion.NativeAd;
import com.beizi.fusion.NativeAdListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATNativeExpressAd extends BzATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19285a = BzATNativeExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final BzATNativeAd.AdListener f19286b;

    /* JADX INFO: renamed from: c */
    boolean f19287c;

    /* JADX INFO: renamed from: d */
    NativeAd f19288d;

    /* JADX INFO: renamed from: e */
    private final int f19289e;

    /* JADX INFO: renamed from: f */
    private final int f19290f;

    /* JADX INFO: renamed from: g */
    private BzATExpressAd f19291g;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATNativeExpressAd$a */
    public class C5371a implements NativeAdListener {
        public C5371a() {
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdClick() {
            String unused = BzATNativeExpressAd.this.f19285a;
            if (BzATNativeExpressAd.this.f19291g != null) {
                BzATNativeExpressAd.this.f19291g.notifyAdClicked();
            }
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdClosed() {
            String unused = BzATNativeExpressAd.this.f19285a;
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdFailed(int i) {
            String unused = BzATNativeExpressAd.this.f19285a;
            if (BzATNativeExpressAd.this.f19286b != null) {
                BzATNativeExpressAd.this.f19286b.onNativeAdFailToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdLoaded(View view) {
            String unused = BzATNativeExpressAd.this.f19285a;
            Objects.toString(view);
            BzATNativeExpressAd bzATNativeExpressAd = BzATNativeExpressAd.this;
            if (bzATNativeExpressAd.f19288d == null || view == null) {
                if (bzATNativeExpressAd.f19286b != null) {
                    BzATNativeExpressAd.this.f19286b.onNativeAdFailToLoad("", "onAdLoaded view is null");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            BzATNativeExpressAd.this.f19291g = new BzATExpressAd(BzATNativeExpressAd.this.f19288d, view);
            arrayList.add(BzATNativeExpressAd.this.f19291g);
            String unused2 = BzATNativeExpressAd.this.f19285a;
            BzATNativeExpressAd.this.f19288d.getECPM();
            int ecpm = BzATNativeExpressAd.this.f19288d.getECPM();
            if (BzATNativeExpressAd.this.f19286b != null) {
                BzATNativeExpressAd.this.f19286b.onNativeAdLoadSuccess(arrayList, BzATNativeExpressAd.this.f19288d, ecpm);
            }
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdShown() {
            String unused = BzATNativeExpressAd.this.f19285a;
            if (BzATNativeExpressAd.this.f19291g != null) {
                BzATNativeExpressAd.this.f19291g.notifyAdImpression();
            }
        }

        @Override // com.beizi.fusion.NativeAdListener
        public void onAdClosed(View view) {
            String unused = BzATNativeExpressAd.this.f19285a;
            Objects.toString(view);
            if (BzATNativeExpressAd.this.f19291g != null) {
                BzATNativeExpressAd.this.f19291g.notifyAdDislikeClick();
            }
        }
    }

    public BzATNativeExpressAd(boolean z, BzATNativeAd.AdListener adListener, int i, int i2) {
        this.f19286b = adListener;
        this.f19287c = z;
        this.f19289e = i;
        this.f19290f = i2;
    }

    @Override // com.anythink.network.beizi.BzATNativeAd
    public void destroy() {
    }

    @Override // com.anythink.network.beizi.BzATNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            int iM16156a = m16156a(context, context.getResources().getDisplayMetrics().widthPixels);
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                    iM16156a = m16156a(context, Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()));
                }
            } catch (Throwable unused) {
            }
            int iM16156a2 = map2.containsKey(ATAdConst.KEY.AD_HEIGHT) ? m16156a(context, Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString())) : 0;
            Thread.currentThread().getName();
            NativeAd nativeAd = new NativeAd(context, str, new C5371a(), this.f19290f, this.f19289e);
            this.f19288d = nativeAd;
            nativeAd.loadAd(iM16156a, iM16156a2);
        } catch (Throwable th) {
            BzATNativeAd.AdListener adListener = this.f19286b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m16156a(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }
}
