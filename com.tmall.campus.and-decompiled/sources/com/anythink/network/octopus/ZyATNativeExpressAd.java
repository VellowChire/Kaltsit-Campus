package com.anythink.network.octopus;

import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.network.octopus.ZyATNativeAd;
import com.octopus.p1218ad.DrawAd;
import com.octopus.p1218ad.DrawAdListener;
import com.octopus.p1218ad.NativeAdResponse;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATNativeExpressAd extends ZyATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19898a = ZyATNativeExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final ZyATNativeAd.AdListener f19899b;

    /* JADX INFO: renamed from: c */
    boolean f19900c;

    /* JADX INFO: renamed from: d */
    private DrawAd f19901d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATNativeExpressAd$a */
    public class C5492a implements DrawAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19902a;

        public C5492a(int i) {
            this.f19902a = i;
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdFailed(int i) {
            String unused = ZyATNativeExpressAd.this.f19898a;
            if (ZyATNativeExpressAd.this.f19899b != null) {
                ZyATNativeExpressAd.this.f19899b.onNativeAdFailToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdLoaded(NativeAdResponse nativeAdResponse) {
            String unused = ZyATNativeExpressAd.this.f19898a;
            Objects.toString(nativeAdResponse);
            if (nativeAdResponse == null || ZyATNativeExpressAd.this.f19901d == null) {
                if (ZyATNativeExpressAd.this.f19899b != null) {
                    ZyATNativeExpressAd.this.f19899b.onNativeAdFailToLoad("", "onAdLoaded nativeAdResponse is null");
                    return;
                }
                return;
            }
            nativeAdResponse.setAdWidth(this.f19902a);
            int price = ZyATNativeExpressAd.this.f19901d.getPrice();
            String unused2 = ZyATNativeExpressAd.this.f19898a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ZyATDrawExpressAd(ZyATNativeExpressAd.this.f19901d, nativeAdResponse));
            if (ZyATNativeExpressAd.this.f19899b != null) {
                ZyATNativeExpressAd.this.f19899b.onNativeAdLoadSuccess(arrayList, ZyATNativeExpressAd.this.f19901d, price);
            }
        }
    }

    public ZyATNativeExpressAd(boolean z, ZyATNativeAd.AdListener adListener) {
        this.f19899b = adListener;
        this.f19900c = z;
    }

    @Override // com.anythink.network.octopus.ZyATNativeAd
    public void destroy() {
    }

    @Override // com.anythink.network.octopus.ZyATNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            int i = context.getResources().getDisplayMetrics().widthPixels;
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                    i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString());
                }
            } catch (Throwable unused) {
            }
            Thread.currentThread().getName();
            DrawAd drawAd = new DrawAd(context, str, new C5492a(i));
            this.f19901d = drawAd;
            drawAd.openAdInNativeBrowser(true);
            this.f19901d.loadAd();
        } catch (Throwable th) {
            ZyATNativeAd.AdListener adListener = this.f19899b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }
}
