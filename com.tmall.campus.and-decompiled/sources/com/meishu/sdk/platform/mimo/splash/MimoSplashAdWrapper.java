package com.meishu.sdk.platform.mimo.splash;

import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.mimo.MimoPlatformError;
import com.miui.zeus.mimo.sdk.SplashAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoSplashAdWrapper extends BasePlatformLoader<SplashAdLoader, InterfaceC15938d> {
    private static final String TAG = "MimoSplashAdWrapper";

    public MimoSplashAdWrapper(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo) {
        super(splashAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        LoaderListener loaderlistener;
        if (!((Boolean) this.localParams.get(SplashAdLoader.KEY_AUTO_SHOW)).booleanValue() && (loaderlistener = this.loadListener) != 0) {
            ((InterfaceC15938d) loaderlistener).onAdError();
            return;
        }
        C16063a0.m71815a(((SplashAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        final MimoSplashAd mimoSplashAd = new MimoSplashAd(this);
        ViewGroup adContainer = ((SplashAdLoader) this.adLoader).getAdContainer();
        SplashAd splashAd = new SplashAd();
        getSdkAdInfo().getPid();
        splashAd.loadAndShow(adContainer, getSdkAdInfo().getPid(), new SplashAd.SplashAdListener() { // from class: com.meishu.sdk.platform.mimo.splash.MimoSplashAdWrapper.1
            public void onAdClick() {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, IAdInterListener.AdCommandType.AD_CLICK);
                C15973a.m71710a(((SplashAdLoader) MimoSplashAdWrapper.this.adLoader).getContext(), C16078f.m71854a(MimoSplashAdWrapper.this.getSdkAdInfo().getClk(), mimoSplashAd));
                InteractionListener interactionListener = mimoSplashAd.getInteractionListener();
                if (interactionListener != null) {
                    interactionListener.onAdClicked();
                }
            }

            public void onAdDismissed() {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, "onAdDismissed");
                if (MimoSplashAdWrapper.this.getLoaderListener() != null) {
                    MimoSplashAdWrapper.this.getLoaderListener().onAdClosed();
                }
                InteractionListener interactionListener = mimoSplashAd.getInteractionListener();
                if (interactionListener != null) {
                    interactionListener.onAdClosed();
                }
            }

            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, "onAdLoadFailed");
                new MimoPlatformError(str, Integer.valueOf(i), MimoSplashAdWrapper.this.getSdkAdInfo()).post(MimoSplashAdWrapper.this.loadListener);
            }

            public void onAdLoaded() {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, "onAdLoaded");
                if (MimoSplashAdWrapper.this.getLoaderListener() != null) {
                    MimoSplashAdWrapper.this.getLoaderListener().onAdLoaded(mimoSplashAd);
                    MimoSplashAdWrapper.this.getLoaderListener().onAdReady(mimoSplashAd);
                }
            }

            public void onAdRenderFailed() {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, "onAdRenderFailed");
                if (MimoSplashAdWrapper.this.getLoaderListener() != null) {
                    MimoSplashAdWrapper.this.getLoaderListener().onAdError();
                    MimoSplashAdWrapper.this.getLoaderListener().onAdRenderFail("miAdRenderFailed", -1);
                }
            }

            public void onAdShow() {
                LogUtil.m71804i(MimoSplashAdWrapper.TAG, "onAdShow");
                if (MimoSplashAdWrapper.this.getLoaderListener() != null) {
                    MimoSplashAdWrapper.this.getLoaderListener().onAdExposure();
                }
                InteractionListener interactionListener = mimoSplashAd.getInteractionListener();
                if (interactionListener != null) {
                    interactionListener.onAdExposure();
                }
            }
        });
    }
}
