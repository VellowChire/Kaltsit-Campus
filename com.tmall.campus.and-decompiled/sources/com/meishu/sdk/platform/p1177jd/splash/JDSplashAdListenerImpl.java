package com.meishu.sdk.platform.p1177jd.splash;

import android.text.TextUtils;
import android.view.View;
import com.jd.ad.sdk.splash.JADSplash;
import com.jd.ad.sdk.splash.JADSplashListener;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1177jd.JDPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class JDSplashAdListenerImpl implements JADSplashListener {
    private static final String TAG = "JDSplashAdListenerImpl";
    private boolean autoShow;
    private JDSplashAdWrapper jdSplashAdWrapper;
    private boolean loadSuccess;
    private InterfaceC15938d splashADListener;
    private JDSplashAd splashAd;

    public JDSplashAdListenerImpl(JDSplashAdWrapper jDSplashAdWrapper, InterfaceC15938d interfaceC15938d, JDSplashAd jDSplashAd, boolean z) {
        this.jdSplashAdWrapper = jDSplashAdWrapper;
        this.splashADListener = interfaceC15938d;
        this.splashAd = jDSplashAd;
        this.autoShow = z;
    }

    public void onClick() {
        if (this.jdSplashAdWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.jdSplashAdWrapper.getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onADClicked");
            C15973a.m71710a(this.jdSplashAdWrapper.getContext(), C16078f.m71854a(this.jdSplashAdWrapper.getSdkAdInfo().getClk(), this.splashAd));
        }
        JDSplashAd jDSplashAd = this.splashAd;
        if (jDSplashAd == null || jDSplashAd.getInteractionListener() == null) {
            return;
        }
        this.splashAd.getInteractionListener().onAdClicked();
    }

    public void onClose() {
        LogUtil.m71801d(TAG, "onADDismissed: ");
        InterfaceC15938d interfaceC15938d = this.splashADListener;
        if (interfaceC15938d != null && this.loadSuccess) {
            interfaceC15938d.onAdClosed();
        }
        JDSplashAd jDSplashAd = this.splashAd;
        if (jDSplashAd == null || jDSplashAd.getInteractionListener() == null) {
            return;
        }
        this.splashAd.getInteractionListener().onAdClosed();
    }

    public void onExposure() {
        C16088i0.m71907a(this.jdSplashAdWrapper.getSdkAdInfo(), this.splashAd.getAdView());
        InterfaceC15938d interfaceC15938d = this.splashADListener;
        if (interfaceC15938d != null) {
            interfaceC15938d.onAdExposure();
        }
        JDSplashAd jDSplashAd = this.splashAd;
        if (jDSplashAd == null || jDSplashAd.getInteractionListener() == null) {
            return;
        }
        this.splashAd.getInteractionListener().onAdExposure();
    }

    public void onLoadFailure(int i, String str) {
        new JDPlatformError(str, Integer.valueOf(i), this.jdSplashAdWrapper.getSdkAdInfo()).post(this.splashADListener);
    }

    public void onLoadSuccess() {
        JDSplashAd jDSplashAd = this.splashAd;
        if (jDSplashAd == null || jDSplashAd.getSplashAd() == null) {
            return;
        }
        this.loadSuccess = true;
        JADSplash splashAd = this.splashAd.getSplashAd();
        if (splashAd.getJADExtra() != null) {
            this.jdSplashAdWrapper.getSdkAdInfo().setEcpm(String.valueOf(splashAd.getJADExtra().getPrice()));
        }
    }

    public void onRenderFailure(int i, String str) {
        InterfaceC15938d interfaceC15938d = this.splashADListener;
        if (interfaceC15938d != null) {
            interfaceC15938d.onAdRenderFail(str, i);
        }
        new JDPlatformError(str, Integer.valueOf(i), this.jdSplashAdWrapper.getSdkAdInfo()).post(this.splashADListener);
    }

    public void onRenderSuccess(View view) {
        this.splashAd.setAdView(view);
        InterfaceC15938d interfaceC15938d = this.splashADListener;
        if (interfaceC15938d != null) {
            interfaceC15938d.onAdLoaded(this.splashAd);
            this.splashADListener.onAdReady(this.splashAd);
            this.splashADListener.onAdPresent(this.splashAd);
        }
    }
}
