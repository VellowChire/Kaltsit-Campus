package com.anythink.network.lingye;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATAdConst;
import com.anythink.network.lingye.LyATNativeAd;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.listener.CJNativeExpressListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATNativeExpressAd extends LyATNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19665a = LyATNativeExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final LyATNativeAd.AdListener f19666b;

    /* JADX INFO: renamed from: c */
    boolean f19667c;

    /* JADX INFO: renamed from: d */
    private CJNativeExpress f19668d;

    /* JADX INFO: renamed from: e */
    private LyATExpressAd f19669e;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATNativeExpressAd$a */
    public class C5441a implements CJNativeExpressListener {
        public C5441a() {
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void loadSuccess(View view) {
            String unused = LyATNativeExpressAd.this.f19665a;
            Objects.toString(view);
            if (LyATNativeExpressAd.this.f19668d == null || view == null) {
                if (LyATNativeExpressAd.this.f19666b != null) {
                    LyATNativeExpressAd.this.f19666b.onNativeAdFailToLoad("", "onAdLoaded view is null");
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            LyATNativeExpressAd.this.f19669e = new LyATExpressAd(LyATNativeExpressAd.this.f19668d, view);
            arrayList.add(LyATNativeExpressAd.this.f19669e);
            String unused2 = LyATNativeExpressAd.this.f19665a;
            LyATNativeExpressAd.this.f19668d.getEcpm();
            int ecpm = LyATNativeExpressAd.this.f19668d.getEcpm();
            if (LyATNativeExpressAd.this.f19666b != null) {
                LyATNativeExpressAd.this.f19666b.onNativeAdLoadSuccess(arrayList, LyATNativeExpressAd.this.f19668d, ecpm);
            }
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onClick(View view) {
            String unused = LyATNativeExpressAd.this.f19665a;
            if (LyATNativeExpressAd.this.f19669e != null) {
                LyATNativeExpressAd.this.f19669e.notifyAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onClose(View view) {
            String unused = LyATNativeExpressAd.this.f19665a;
            Objects.toString(view);
            if (LyATNativeExpressAd.this.f19669e != null) {
                LyATNativeExpressAd.this.f19669e.notifyAdDislikeClick();
            }
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onError(String str, String str2) {
            String unused = LyATNativeExpressAd.this.f19665a;
            if (LyATNativeExpressAd.this.f19666b != null) {
                LyATNativeExpressAd.this.f19666b.onNativeAdFailToLoad(str, str2);
            }
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onShow(View view) {
            String unused = LyATNativeExpressAd.this.f19665a;
            if (LyATNativeExpressAd.this.f19669e != null) {
                LyATNativeExpressAd.this.f19669e.notifyAdImpression();
            }
        }
    }

    public LyATNativeExpressAd(boolean z, LyATNativeAd.AdListener adListener) {
        this.f19666b = adListener;
        this.f19667c = z;
    }

    @Override // com.anythink.network.lingye.LyATNativeAd
    public void destroy() {
    }

    @Override // com.anythink.network.lingye.LyATNativeAd
    public void loadAd(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        try {
            int i = context.getResources().getDisplayMetrics().widthPixels;
            int i2 = 0;
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                    i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString());
                }
                if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                    i2 = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            int i3 = i;
            int i4 = i2;
            Thread.currentThread().getName();
            CJNativeExpress cJNativeExpress = new CJNativeExpress();
            this.f19668d = cJNativeExpress;
            cJNativeExpress.loadAd(context, i3, i4, str, new C5441a());
        } catch (Throwable th) {
            LyATNativeAd.AdListener adListener = this.f19666b;
            if (adListener != null) {
                adListener.onNativeAdFailToLoad("", "loadAd with exception:" + th.getMessage());
            }
        }
    }
}
