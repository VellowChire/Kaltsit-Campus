package com.meishu.sdk.platform.p1177jd.interstitial;

import android.text.TextUtils;
import android.view.View;
import com.jd.ad.sdk.interstitial.JADInterstitial;
import com.jd.ad.sdk.interstitial.JADInterstitialListener;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1177jd.JDPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class JDInterstitialAdListenerImpl implements JADInterstitialListener {
    private static final String TAG = "JDInterstitialAdListene";
    private JDIntersititialAd jdIntersititialAd;
    private JDInterstitialAdWrapper jdInterstitialAdWrapper;
    private InterfaceC15919b loadListener;

    public JDInterstitialAdListenerImpl(JDInterstitialAdWrapper jDInterstitialAdWrapper, InterfaceC15919b interfaceC15919b, JDIntersititialAd jDIntersititialAd) {
        this.jdInterstitialAdWrapper = jDInterstitialAdWrapper;
        this.loadListener = interfaceC15919b;
        this.jdIntersititialAd = jDIntersititialAd;
    }

    public void onClick() {
        try {
            if (this.jdInterstitialAdWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.jdInterstitialAdWrapper.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onADClicked");
                C16063a0.m71815a(this.jdInterstitialAdWrapper.getContext(), C16078f.m71854a(this.jdInterstitialAdWrapper.getSdkAdInfo().getClk(), this.jdIntersititialAd), new C16087i());
            }
            JDIntersititialAd jDIntersititialAd = this.jdIntersititialAd;
            if (jDIntersititialAd == null || jDIntersititialAd.getInteractionListener() == null) {
                return;
            }
            this.jdIntersititialAd.getInteractionListener().onAdClicked();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onClose() {
        try {
            InterfaceC15919b interfaceC15919b = this.loadListener;
            if (interfaceC15919b != null) {
                interfaceC15919b.onAdClosed();
            }
            JDIntersititialAd jDIntersititialAd = this.jdIntersititialAd;
            if (jDIntersititialAd == null || jDIntersititialAd.getInteractionListener() == null) {
                return;
            }
            this.jdIntersititialAd.getInteractionListener().onAdClosed();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onExposure() {
        try {
            C16088i0.m71907a(this.jdInterstitialAdWrapper.getSdkAdInfo(), this.jdIntersititialAd.getAdView());
            InterfaceC15919b interfaceC15919b = this.loadListener;
            if (interfaceC15919b != null) {
                interfaceC15919b.onAdExposure();
            }
            JDIntersititialAd jDIntersititialAd = this.jdIntersititialAd;
            if (jDIntersititialAd == null || jDIntersititialAd.getInteractionListener() == null) {
                return;
            }
            this.jdIntersititialAd.getInteractionListener().onAdExposure();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onLoadFailure(int i, String str) {
        new JDPlatformError(str, Integer.valueOf(i), this.jdInterstitialAdWrapper.getSdkAdInfo()).post(this.loadListener);
    }

    public void onLoadSuccess() {
        try {
            JDIntersititialAd jDIntersititialAd = this.jdIntersititialAd;
            if (jDIntersititialAd != null && jDIntersititialAd.getInterstitialAd() != null) {
                this.jdInterstitialAdWrapper.getSdkAdInfo().getRsp();
                this.jdInterstitialAdWrapper.getSdkAdInfo().getImp();
                JADInterstitial interstitialAd = this.jdIntersititialAd.getInterstitialAd();
                if (interstitialAd.getExtra() != null) {
                    this.jdInterstitialAdWrapper.getSdkAdInfo().setEcpm(String.valueOf(interstitialAd.getExtra().getPrice()));
                }
            }
            InterfaceC15919b interfaceC15919b = this.loadListener;
            if (interfaceC15919b != null) {
                interfaceC15919b.onAdLoaded(this.jdIntersititialAd);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onRenderFailure(int i, String str) {
        try {
            InterfaceC15919b interfaceC15919b = this.loadListener;
            if (interfaceC15919b != null) {
                interfaceC15919b.onAdRenderFail(str, i);
            }
            new JDPlatformError(str, Integer.valueOf(i), this.jdInterstitialAdWrapper.getSdkAdInfo()).post(this.loadListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onRenderSuccess(View view) {
        try {
            this.jdIntersititialAd.setAdView(view);
            InterfaceC15919b interfaceC15919b = this.loadListener;
            if (interfaceC15919b != null) {
                interfaceC15919b.onAdReady(this.jdIntersititialAd);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
