package com.meishu.sdk.platform.mimo.insterstitial;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.mimo.MimoPlatformError;
import com.miui.zeus.mimo.sdk.InterstitialAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoInterstitialAdLoader extends BasePlatformLoader<InterstitialAdLoader, InterfaceC15919b> {
    private static final String TAG = "MimoInterstitialAdLoader";
    private InterstitialAd nativeInterstitialAd;

    public MimoInterstitialAdLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo) {
        super(interstitialAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        InterstitialAd interstitialAd = this.nativeInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((InterstitialAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        InterstitialAd interstitialAd = new InterstitialAd();
        this.nativeInterstitialAd = interstitialAd;
        interstitialAd.loadAd(this.sdkAdInfo.getPid(), new InterstitialAd.InterstitialAdLoadListener() { // from class: com.meishu.sdk.platform.mimo.insterstitial.MimoInterstitialAdLoader.1
            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71802e(MimoInterstitialAdLoader.TAG, "onAdLoadFailed, code: " + i + ", msg: " + str);
                new MimoPlatformError(str, Integer.valueOf(i), MimoInterstitialAdLoader.this.getSdkAdInfo()).post(MimoInterstitialAdLoader.this.loadListener);
            }

            public void onAdLoadSuccess() {
                LogUtil.m71801d(MimoInterstitialAdLoader.TAG, "send onAdLoadSuccess");
                if (MimoInterstitialAdLoader.this.loadListener != null) {
                    MimoInterstitialAd mimoInterstitialAd = new MimoInterstitialAd(MimoInterstitialAdLoader.this.nativeInterstitialAd, MimoInterstitialAdLoader.this);
                    ((InterfaceC15919b) MimoInterstitialAdLoader.this.loadListener).onAdLoaded(mimoInterstitialAd);
                    ((InterfaceC15919b) MimoInterstitialAdLoader.this.loadListener).onAdReady(mimoInterstitialAd);
                }
            }

            public void onAdRequestSuccess() {
            }
        });
    }
}
