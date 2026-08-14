package com.meishu.sdk.platform.mimo.insterstitial;

import android.app.Activity;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.lifecycle.C16218c;
import com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d;
import com.miui.zeus.mimo.sdk.InterstitialAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoInterstitialAd extends InterstitialAd {
    private static final String TAG = "MimoInterstitialAd";
    private MimoInterstitialAdLoader adWrapper;
    private boolean isClick;
    private C16218c lifecycleHelper;
    private InterfaceC16219d lifecycleListener;
    private com.miui.zeus.mimo.sdk.InterstitialAd nativeInterstitialAd;

    public MimoInterstitialAd(com.miui.zeus.mimo.sdk.InterstitialAd interstitialAd, MimoInterstitialAdLoader mimoInterstitialAdLoader) {
        super(mimoInterstitialAdLoader, "MIMO");
        this.lifecycleListener = new InterfaceC16219d() { // from class: com.meishu.sdk.platform.mimo.insterstitial.MimoInterstitialAd.3
            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onDestroy() {
            }

            @Override // com.meishu.sdk.meishu_ad.lifecycle.InterfaceC16219d
            public void onPause() {
                if (MimoInterstitialAd.this.nativeInterstitialAd == null || MimoInterstitialAd.this.isClick) {
                    MimoInterstitialAd.this.isClick = false;
                } else {
                    MimoInterstitialAd.this.nativeInterstitialAd.destroy();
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
            }
        };
        this.nativeInterstitialAd = interstitialAd;
        this.adWrapper = mimoInterstitialAdLoader;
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
        this.nativeInterstitialAd.show((Activity) this.adWrapper.getContext(), new InterstitialAd.InterstitialAdInteractionListener() { // from class: com.meishu.sdk.platform.mimo.insterstitial.MimoInterstitialAd.1
            public void onAdClick() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdClick");
                MimoInterstitialAd.this.setClick();
                C15973a.m71710a(MimoInterstitialAd.this.adWrapper.getContext(), C16078f.m71854a(MimoInterstitialAd.this.adWrapper.getSdkAdInfo().getClk(), MimoInterstitialAd.this));
                if (MimoInterstitialAd.this.getInteractionListener() != null) {
                    MimoInterstitialAd.this.getInteractionListener().onAdClicked();
                }
            }

            public void onAdClosed() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdClosed");
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdClosed();
                }
                if (MimoInterstitialAd.this.getInteractionListener() != null) {
                    MimoInterstitialAd.this.getInteractionListener().onAdClosed();
                }
            }

            public void onAdShow() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdShow");
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdExposure();
                }
                if (MimoInterstitialAd.this.getInteractionListener() != null) {
                    MimoInterstitialAd.this.getInteractionListener().onAdExposure();
                }
            }

            public void onRenderFail(int i, String str) {
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdRenderFail(str, i);
                }
                LogUtil.m71802e(MimoInterstitialAd.TAG, "onRenderFail, code: " + i + ", msg: " + str);
            }

            public void onVideoEnd() {
            }

            public void onVideoPause() {
            }

            public void onVideoResume() {
            }

            public void onVideoStart() {
            }
        });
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
        this.nativeInterstitialAd.show(activity, new InterstitialAd.InterstitialAdInteractionListener() { // from class: com.meishu.sdk.platform.mimo.insterstitial.MimoInterstitialAd.2
            public void onAdClick() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdClick");
                MimoInterstitialAd.this.setClick();
                C15973a.m71710a(MimoInterstitialAd.this.adWrapper.getContext(), C16078f.m71854a(MimoInterstitialAd.this.adWrapper.getSdkAdInfo().getClk(), MimoInterstitialAd.this));
                if (MimoInterstitialAd.this.getInteractionListener() != null) {
                    MimoInterstitialAd.this.getInteractionListener().onAdClicked();
                }
            }

            public void onAdClosed() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdClosed");
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdClosed();
                }
            }

            public void onAdShow() {
                LogUtil.m71801d(MimoInterstitialAd.TAG, "send onAdShow");
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdExposure();
                }
            }

            public void onRenderFail(int i, String str) {
                if (MimoInterstitialAd.this.adWrapper.getLoaderListener() != null) {
                    MimoInterstitialAd.this.adWrapper.getLoaderListener().onAdRenderFail(str, i);
                }
                LogUtil.m71802e(MimoInterstitialAd.TAG, "onRenderFail, code: " + i + ", msg: " + str);
            }

            public void onVideoEnd() {
            }

            public void onVideoPause() {
            }

            public void onVideoResume() {
            }

            public void onVideoStart() {
            }
        });
    }
}
