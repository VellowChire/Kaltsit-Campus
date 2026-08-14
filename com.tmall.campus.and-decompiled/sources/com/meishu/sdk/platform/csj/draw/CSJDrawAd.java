package com.meishu.sdk.platform.csj.draw;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.draw.DrawAd;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class CSJDrawAd extends DrawAd {

    /* JADX INFO: renamed from: ad */
    private TTNativeExpressAd f61130ad;
    private CSJDrawAdWrapper adNativeWrapper;
    private InterfaceC15908a drawAdListener;
    private SdkAdInfo sdkAdInfo;

    public CSJDrawAd(SdkAdInfo sdkAdInfo, InterfaceC15908a interfaceC15908a, CSJDrawAdWrapper cSJDrawAdWrapper, TTNativeExpressAd tTNativeExpressAd) {
        super(cSJDrawAdWrapper, "CSJ");
        this.sdkAdInfo = sdkAdInfo;
        this.drawAdListener = interfaceC15908a;
        this.adNativeWrapper = cSJDrawAdWrapper;
        this.f61130ad = tTNativeExpressAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void destroy() {
        try {
            CSJDrawAdWrapper cSJDrawAdWrapper = this.adNativeWrapper;
            if (cSJDrawAdWrapper != null) {
                cSJDrawAdWrapper.destroy();
            }
            TTNativeExpressAd tTNativeExpressAd = this.f61130ad;
            if (tTNativeExpressAd != null) {
                tTNativeExpressAd.destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public InterfaceC15908a getDrawAdListener() {
        return this.drawAdListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public int getDrawType() {
        return 2;
    }

    public SdkAdInfo getSdkAdInfo() {
        return this.sdkAdInfo;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void showAd(ViewGroup viewGroup) {
        try {
            this.f61130ad.setDislikeCallback((Activity) this.adNativeWrapper.getContext(), new CSJDrawDisLikeCallback(this.adNativeWrapper, this.f61130ad, this));
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                View adView = getAdView();
                if (adView == null) {
                    return;
                }
                if (adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) adView.getParent()).removeView(adView);
                }
                viewGroup.addView(adView);
            }
            super.showAd(viewGroup);
            C16110p1.m71946a(viewGroup, this.adNativeWrapper.getAdLoader().getPosId(), this.sdkAdInfo.getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        try {
            TTNativeExpressAd tTNativeExpressAd = this.f61130ad;
            tTNativeExpressAd.setDislikeCallback(activity, new CSJDrawDisLikeCallback(this.adNativeWrapper, tTNativeExpressAd, this));
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                View adView = getAdView();
                if (adView == null) {
                    return;
                }
                if (adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) adView.getParent()).removeView(adView);
                }
                viewGroup.addView(adView);
            }
            super.showAd(activity, viewGroup);
            C16110p1.m71946a(viewGroup, this.adNativeWrapper.getAdLoader().getPosId(), this.sdkAdInfo.getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
