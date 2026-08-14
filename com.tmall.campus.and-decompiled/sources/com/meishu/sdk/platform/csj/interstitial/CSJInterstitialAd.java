package com.meishu.sdk.platform.csj.interstitial;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.lifecycle.C16218c;
import com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: loaded from: classes5.dex */
public class CSJInterstitialAd extends InterstitialAd {
    private static final String TAG = "CSJInterstitialAd";

    /* JADX INFO: renamed from: ad */
    private final TTNativeExpressAd f61132ad;
    private InterfaceC15919b adListener;
    private CSJInterstitialAdWrapper adWrapper;
    private boolean isClick;
    private C16218c lifecycleHelper;
    private InterfaceC16219d lifecycleListener;

    public CSJInterstitialAd(CSJInterstitialAdWrapper cSJInterstitialAdWrapper, InterfaceC15919b interfaceC15919b, TTNativeExpressAd tTNativeExpressAd) {
        super(cSJInterstitialAdWrapper, "CSJ");
        this.lifecycleListener = new InterfaceC16219d() { // from class: com.meishu.sdk.platform.csj.interstitial.CSJInterstitialAd.1
            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onDestroy() {
                LogUtil.m71802e(CSJInterstitialAd.TAG, MessageID.onDestroy);
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onPause() {
                LogUtil.m71802e(CSJInterstitialAd.TAG, MessageID.onPause);
                try {
                    if (CSJInterstitialAd.this.f61132ad == null || CSJInterstitialAd.this.isClick) {
                        CSJInterstitialAd.this.isClick = false;
                    } else {
                        View expressAdView = CSJInterstitialAd.this.f61132ad.getExpressAdView();
                        if (expressAdView != null && (expressAdView instanceof ViewGroup) && expressAdView.getParent() != null && expressAdView.getParent().getParent() != null) {
                            ViewGroup viewGroup = (ViewGroup) expressAdView.getParent().getParent();
                            if (viewGroup.getChildCount() > 2) {
                                viewGroup.getChildAt(2).performClick();
                                LogUtil.m71802e(CSJInterstitialAd.TAG, "closeView=" + viewGroup.getChildAt(2));
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onResume() {
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onStart() {
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onStop() {
                LogUtil.m71802e(CSJInterstitialAd.TAG, MessageID.onStop);
            }
        };
        this.adWrapper = cSJInterstitialAdWrapper;
        this.adListener = interfaceC15919b;
        this.f61132ad = tTNativeExpressAd;
    }

    public InterfaceC15919b getAdListener() {
        return this.adListener;
    }

    public CSJInterstitialAdWrapper getAdWrapper() {
        return this.adWrapper;
    }

    public void setClick() {
        this.isClick = true;
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        if (AdSdk.adConfig().getEnableInterstitialAutoClose()) {
            if (this.lifecycleHelper == null) {
                this.lifecycleHelper = new C16218c();
            }
            if (this.adWrapper.getContext() != null) {
                this.lifecycleHelper.f60595b = (Activity) this.adWrapper.getContext();
                this.lifecycleHelper.m72075a(this.lifecycleListener);
            }
        }
        this.f61132ad.showInteractionExpressAd((Activity) this.adWrapper.getContext());
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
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
        this.f61132ad.showInteractionExpressAd(activity);
        super.showAd(activity);
    }
}
