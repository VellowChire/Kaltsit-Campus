package com.anythink.network.octopus;

import android.content.Context;
import com.anythink.core.api.ATAdConst;
import com.anythink.network.octopus.ZyATNativeAd;
import com.octopus.p1218ad.NativeAd;
import com.octopus.p1218ad.NativeAdListener;
import com.octopus.p1218ad.NativeAdResponse;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATNativeFeedAd extends ZyATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19904a = ZyATNativeFeedAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final ZyATNativeAd.AdListener f19905b;

    /* JADX INFO: renamed from: c */
    boolean f19906c;

    /* JADX INFO: renamed from: d */
    private final boolean f19907d;

    /* JADX INFO: renamed from: e */
    private NativeAd f19908e;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATNativeFeedAd$a */
    public class C5493a implements NativeAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19909a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f19910b;

        public C5493a(int i, Context context) {
            this.f19909a = i;
            this.f19910b = context;
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdFailed(int i) {
            String unused = ZyATNativeFeedAd.this.f19904a;
            if (ZyATNativeFeedAd.this.f19905b != null) {
                ZyATNativeFeedAd.this.f19905b.onNativeAdFailToLoad(String.valueOf(i), "i:" + i);
            }
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdLoaded(NativeAdResponse nativeAdResponse) {
            String unused = ZyATNativeFeedAd.this.f19904a;
            Objects.toString(nativeAdResponse);
            if (nativeAdResponse == null || ZyATNativeFeedAd.this.f19908e == null) {
                if (ZyATNativeFeedAd.this.f19905b != null) {
                    ZyATNativeFeedAd.this.f19905b.onNativeAdFailToLoad("", "onAdLoaded nativeAdResponse is null");
                    return;
                }
                return;
            }
            nativeAdResponse.setAdWidth(this.f19909a);
            ArrayList arrayList = new ArrayList();
            int price = ZyATNativeFeedAd.this.f19908e.getPrice();
            String unused2 = ZyATNativeFeedAd.this.f19904a;
            arrayList.add(ZyATNativeFeedAd.this.f19907d ? new ZyATExpressAd(ZyATNativeFeedAd.this.f19908e, nativeAdResponse) : new ZyATFeedAd(this.f19910b, ZyATNativeFeedAd.this.f19908e, nativeAdResponse));
            if (ZyATNativeFeedAd.this.f19905b != null) {
                ZyATNativeFeedAd.this.f19905b.onNativeAdLoadSuccess(arrayList, ZyATNativeFeedAd.this.f19908e, price);
            }
        }
    }

    public ZyATNativeFeedAd(boolean z, boolean z2, ZyATNativeAd.AdListener adListener) {
        this.f19905b = adListener;
        this.f19906c = z;
        this.f19907d = z2;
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
            NativeAd nativeAd = new NativeAd(context, str, new C5493a(i, context));
            this.f19908e = nativeAd;
            nativeAd.openAdInNativeBrowser(true);
            this.f19908e.loadAd();
        } catch (Throwable th) {
            ZyATNativeAd.AdListener adListener = this.f19905b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }
}
