package com.meishu.sdk.platform.p1176bd.splash;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1176bd.BDPlatformError;

/* JADX INFO: loaded from: classes5.dex */
public class BDSplashListener implements SplashInteractionListener {
    private static final String TAG = "BDSplashListener";
    private boolean isAdLoaded;
    private boolean isExposed = false;
    public BDSplashAdLoader loader;
    public InterfaceC15938d meishuListener;
    public BDSplashAd splashAd;

    public BDSplashListener(BDSplashAdLoader bDSplashAdLoader, InterfaceC15938d interfaceC15938d, BDSplashAd bDSplashAd) {
        this.loader = bDSplashAdLoader;
        this.meishuListener = interfaceC15938d;
        this.splashAd = bDSplashAd;
    }

    @Override // com.baidu.mobads.sdk.api.SplashAdListener
    public void onADLoaded() {
        LogUtil.m71802e(TAG, "bd onADLoaded------------------------");
        LogUtil.m71802e(TAG, "currentThread=" + Thread.currentThread().getName());
        try {
            if (this.meishuListener != null) {
                try {
                    this.loader.getSdkAdInfo().setEcpm(this.splashAd.getSplashAd().getECPMLevel());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.isAdLoaded = true;
                this.meishuListener.onAdLoaded(this.splashAd);
                this.meishuListener.onAdReady(this.splashAd);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdCacheFailed() {
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdCacheSuccess() {
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdClick() {
        try {
            if (this.loader.getSdkAdInfo() != null && !TextUtils.isEmpty(this.loader.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClick");
                C16063a0.m71815a(this.loader.getContext(), C16078f.m71854a(this.loader.getSdkAdInfo().getClk(), this.splashAd), new C16087i());
                this.loader.getSdkAdInfo().getMsLoadedTime();
                this.loader.getAdLoader().getPosId();
            }
            BDSplashAd bDSplashAd = this.splashAd;
            if (bDSplashAd == null || bDSplashAd.getInteractionListener() == null) {
                return;
            }
            this.splashAd.getInteractionListener().onAdClicked();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdDismissed() {
        try {
            InterfaceC15938d interfaceC15938d = this.meishuListener;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdClosed();
            }
            BDSplashAd bDSplashAd = this.splashAd;
            if (bDSplashAd == null || bDSplashAd.getInteractionListener() == null) {
                return;
            }
            this.splashAd.getInteractionListener().onAdClosed();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdExposed() {
        try {
            C16088i0.m71907a(this.loader.getSdkAdInfo(), this.loader.getAdLoader().getAdContainer());
            if (this.isExposed) {
                return;
            }
            InterfaceC15938d interfaceC15938d = this.meishuListener;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdPresent(this.splashAd);
                this.meishuListener.onAdExposure();
            }
            BDSplashAd bDSplashAd = this.splashAd;
            if (bDSplashAd != null && bDSplashAd.getInteractionListener() != null) {
                this.splashAd.getInteractionListener().onAdExposure();
            }
            this.isExposed = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashAdListener
    public void onAdFailed(String str) {
        try {
            LogUtil.m71802e(TAG, "onAdFailed, msg: " + str);
            if (this.isAdLoaded) {
                InterfaceC15938d interfaceC15938d = this.meishuListener;
                if (interfaceC15938d != null) {
                    interfaceC15938d.onAdRenderFail(str, -1);
                }
            } else if (str != null && !str.startsWith("exception")) {
                new BDPlatformError(str, this.loader.getSdkAdInfo()).post(this.meishuListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdPresent() {
        try {
            C16088i0.m71907a(this.loader.getSdkAdInfo(), this.loader.getAdLoader().getAdContainer());
            if (this.isExposed) {
                return;
            }
            InterfaceC15938d interfaceC15938d = this.meishuListener;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdPresent(this.splashAd);
                this.meishuListener.onAdExposure();
            }
            BDSplashAd bDSplashAd = this.splashAd;
            if (bDSplashAd != null && bDSplashAd.getInteractionListener() != null) {
                this.splashAd.getInteractionListener().onAdExposure();
            }
            this.isExposed = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onAdSkip() {
    }

    @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
    public void onLpClosed() {
    }
}
