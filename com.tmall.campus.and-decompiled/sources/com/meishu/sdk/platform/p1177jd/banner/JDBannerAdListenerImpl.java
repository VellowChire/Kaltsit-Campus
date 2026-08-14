package com.meishu.sdk.platform.p1177jd.banner;

import android.text.TextUtils;
import android.view.View;
import com.jd.ad.sdk.banner.JADBanner;
import com.jd.ad.sdk.banner.JADBannerListener;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1177jd.JDPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class JDBannerAdListenerImpl implements JADBannerListener {
    private static final String TAG = "JDBannerAdListenerImpl";
    private JDBannerAd jdBannerAd;
    private JDBannerAdWrapper jdBannerAdWrapper;
    private InterfaceC15905b loadListener;

    public JDBannerAdListenerImpl(JDBannerAdWrapper jDBannerAdWrapper, InterfaceC15905b interfaceC15905b, JDBannerAd jDBannerAd) {
        this.jdBannerAdWrapper = jDBannerAdWrapper;
        this.loadListener = interfaceC15905b;
        this.jdBannerAd = jDBannerAd;
    }

    public void onClick() {
        if (this.jdBannerAdWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.jdBannerAdWrapper.getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onADClicked");
            C15973a.m71710a(this.jdBannerAdWrapper.getContext(), C16078f.m71854a(this.jdBannerAdWrapper.getSdkAdInfo().getClk(), this.jdBannerAd));
        }
        JDBannerAd jDBannerAd = this.jdBannerAd;
        if (jDBannerAd == null || jDBannerAd.getInteractionListener() == null) {
            return;
        }
        this.jdBannerAd.getInteractionListener().onAdClicked();
    }

    public void onClose() {
        InterfaceC15905b interfaceC15905b = this.loadListener;
        if (interfaceC15905b != null) {
            interfaceC15905b.onAdClosed();
        }
        JDBannerAd jDBannerAd = this.jdBannerAd;
        if (jDBannerAd == null || jDBannerAd.getInteractionListener() == null) {
            return;
        }
        this.jdBannerAd.getInteractionListener().onAdClosed();
    }

    public void onExposure() {
        C16088i0.m71907a(this.jdBannerAdWrapper.getSdkAdInfo(), this.jdBannerAd.getAdView());
        InterfaceC15905b interfaceC15905b = this.loadListener;
        if (interfaceC15905b != null) {
            interfaceC15905b.onAdExposure();
        }
        JDBannerAd jDBannerAd = this.jdBannerAd;
        if (jDBannerAd == null || jDBannerAd.getInteractionListener() == null) {
            return;
        }
        this.jdBannerAd.getInteractionListener().onAdExposure();
    }

    public void onLoadFailure(int i, String str) {
        new JDPlatformError(str, Integer.valueOf(i), this.jdBannerAdWrapper.getSdkAdInfo()).post(this.loadListener);
    }

    public void onLoadSuccess() {
        try {
            JDBannerAd jDBannerAd = this.jdBannerAd;
            if (jDBannerAd != null && jDBannerAd.getBannerAd() != null) {
                this.jdBannerAdWrapper.getSdkAdInfo().getRsp();
                this.jdBannerAdWrapper.getSdkAdInfo().getImp();
                JADBanner bannerAd = this.jdBannerAd.getBannerAd();
                if (bannerAd.getExtra() != null) {
                    int price = bannerAd.getExtra().getPrice();
                    this.jdBannerAdWrapper.getSdkAdInfo().setEcpm(price + "");
                }
            }
            InterfaceC15905b interfaceC15905b = this.loadListener;
            if (interfaceC15905b != null) {
                interfaceC15905b.onAdLoaded(this.jdBannerAd);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onRenderFailure(int i, String str) {
        InterfaceC15905b interfaceC15905b = this.loadListener;
        if (interfaceC15905b != null) {
            interfaceC15905b.onAdRenderFail(str, i);
        }
        new JDPlatformError(str, Integer.valueOf(i), this.jdBannerAdWrapper.getSdkAdInfo()).post(this.loadListener);
    }

    public void onRenderSuccess(View view) {
        this.jdBannerAd.setAdView(view);
        InterfaceC15905b interfaceC15905b = this.loadListener;
        if (interfaceC15905b != null) {
            interfaceC15905b.onAdReady(this.jdBannerAd);
        }
    }
}
