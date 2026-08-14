package com.meishu.sdk.platform.gdt.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;
import com.p1274qq.p1275e.ads.splash.SplashAD;

/* JADX INFO: loaded from: classes5.dex */
public class GDTSplashAd extends AbstractC15937c {
    private static final String TAG = "GDTSplashAd";
    private GDTSplashAdWrapper adWrapper;
    private boolean autoShow;
    private boolean showed;
    private SplashAD splashAD;

    public GDTSplashAd(GDTSplashAdWrapper gDTSplashAdWrapper, boolean z) {
        super(gDTSplashAdWrapper, "GDT");
        this.adWrapper = gDTSplashAdWrapper;
        this.autoShow = z;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        return this.splashAD;
    }

    public SplashAD getSplashAd() {
        return this.splashAD;
    }

    public void setSplashAD(SplashAD splashAD) {
        this.splashAD = splashAD;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        try {
            if (this.showed) {
                return;
            }
            viewGroup.removeAllViews();
            if (this.adWrapper.getAdLoader().isSplashFullScreen()) {
                this.splashAD.showFullScreenAd(viewGroup);
            } else {
                this.splashAD.showAd(viewGroup);
            }
            this.showed = true;
            super.showAd(viewGroup);
            C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void splashAnimationFinish() {
        SplashAD splashAD = this.splashAD;
        if (splashAD != null) {
            splashAD.zoomOutAnimationFinish();
        }
    }
}
