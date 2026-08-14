package com.meishu.sdk.platform.mimo.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;

/* JADX INFO: loaded from: classes5.dex */
public class MimoSplashAd extends AbstractC15937c {
    private static final String TAG = "MimoSplashAd";
    private MimoSplashAdWrapper adWrapper;

    public MimoSplashAd(MimoSplashAdWrapper mimoSplashAdWrapper) {
        super(mimoSplashAdWrapper, "MIMO");
        this.adWrapper = mimoSplashAdWrapper;
    }

    public SdkAdInfo getSdkAdInfo() {
        return this.adWrapper.getSdkAdInfo();
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
    }
}
