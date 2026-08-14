package com.meishu.sdk.platform.gdt.interstitial;

import android.app.Activity;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.lifecycle.C16218c;
import com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: loaded from: classes5.dex */
public class GDTInterstitialAd extends InterstitialAd {
    private static final String TAG = "GDTInterstitialAd";
    private GDTInterstitialAdWrapper adWrapper;
    private boolean isClick;
    private C16218c lifecycleHelper;
    private InterfaceC16219d lifecycleListener;
    private UnifiedInterstitialAD unifiedInterstitialAD;

    public GDTInterstitialAd(UnifiedInterstitialAD unifiedInterstitialAD, GDTInterstitialAdWrapper gDTInterstitialAdWrapper) {
        super(gDTInterstitialAdWrapper, "GDT");
        this.lifecycleListener = new InterfaceC16219d() { // from class: com.meishu.sdk.platform.gdt.interstitial.GDTInterstitialAd.1
            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onDestroy() {
                LogUtil.m71802e(GDTInterstitialAd.TAG, MessageID.onDestroy);
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onPause() {
                LogUtil.m71802e(GDTInterstitialAd.TAG, MessageID.onPause);
                if (GDTInterstitialAd.this.unifiedInterstitialAD == null || GDTInterstitialAd.this.isClick) {
                    return;
                }
                GDTInterstitialAd.this.unifiedInterstitialAD.close();
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onResume() {
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onStart() {
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onStop() {
                LogUtil.m71802e(GDTInterstitialAd.TAG, MessageID.onStop);
            }
        };
        this.unifiedInterstitialAD = unifiedInterstitialAD;
        this.adWrapper = gDTInterstitialAdWrapper;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        return this.unifiedInterstitialAD;
    }

    public void setClick() {
        this.isClick = true;
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        try {
            if (AdSdk.adConfig().getEnableInterstitialAutoClose()) {
                if (this.lifecycleHelper == null) {
                    this.lifecycleHelper = new C16218c();
                }
                if (this.adWrapper.getContext() != null) {
                    this.lifecycleHelper.f60595b = (Activity) this.adWrapper.getContext();
                    this.lifecycleHelper.m72075a(this.lifecycleListener);
                }
            }
            this.unifiedInterstitialAD.show();
            super.showAd();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
        try {
            if (AdSdk.adConfig().getEnableInterstitialAutoClose()) {
                if (this.lifecycleHelper == null) {
                    this.lifecycleHelper = new C16218c();
                }
                if (activity != null) {
                    C16218c c16218c = this.lifecycleHelper;
                    c16218c.f60595b = activity;
                    c16218c.m72075a(this.lifecycleListener);
                }
            }
            this.unifiedInterstitialAD.show(activity);
            super.showAd(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
