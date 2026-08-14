package com.meishu.sdk.platform.mimo.banner;

import android.app.Activity;
import android.view.ViewGroup;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.banner.AbstractC15904a;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.LogUtil;
import com.miui.zeus.mimo.sdk.BannerAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoBannerAd extends AbstractC15904a {
    private static final String TAG = "MimoBannerAd";
    private MimoBannerAdWrapper adWrapper;
    private BannerAd bannerAd;
    private boolean isAdShowed;

    public MimoBannerAd(BannerAd bannerAd, MimoBannerAdWrapper mimoBannerAdWrapper) {
        super(mimoBannerAdWrapper, "MIMO");
        this.bannerAd = bannerAd;
        this.adWrapper = mimoBannerAdWrapper;
        this.isAdShowed = false;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        this.bannerAd.showAd((Activity) this.adWrapper.getContext(), viewGroup, new BannerAd.BannerInteractionListener() { // from class: com.meishu.sdk.platform.mimo.banner.MimoBannerAd.1
            public void onAdClick() {
                LogUtil.m71801d(MimoBannerAd.TAG, "send onAdClick");
                C15973a.m71710a(MimoBannerAd.this.adWrapper.getContext(), C16078f.m71854a(MimoBannerAd.this.adWrapper.getSdkAdInfo().getClk(), MimoBannerAd.this));
                if (MimoBannerAd.this.getInteractionListener() != null) {
                    MimoBannerAd.this.getInteractionListener().onAdClicked();
                }
            }

            public void onAdDismiss() {
                LogUtil.m71801d(MimoBannerAd.TAG, "send onAdClick");
                if (MimoBannerAd.this.adWrapper.getLoaderListener() != null) {
                    MimoBannerAd.this.adWrapper.getLoaderListener().onAdClosed();
                }
                if (MimoBannerAd.this.getInteractionListener() != null) {
                    MimoBannerAd.this.getInteractionListener().onAdClosed();
                }
            }

            public void onAdShow() {
                LogUtil.m71801d(MimoBannerAd.TAG, "send onAdShow");
                if (MimoBannerAd.this.isAdShowed) {
                    return;
                }
                MimoBannerAd.this.isAdShowed = true;
                if (MimoBannerAd.this.adWrapper.getLoaderListener() != null) {
                    MimoBannerAd.this.adWrapper.getLoaderListener().onAdExposure();
                }
                if (MimoBannerAd.this.getInteractionListener() != null) {
                    MimoBannerAd.this.getInteractionListener().onAdExposure();
                }
            }

            public void onRenderFail(int i, String str) {
                if (MimoBannerAd.this.adWrapper.getLoaderListener() != null) {
                    MimoBannerAd.this.adWrapper.getLoaderListener().onAdRenderFail(str, i);
                }
                LogUtil.m71802e(MimoBannerAd.TAG, "onRenderFail, code: " + i + ", msg: " + str);
            }

            public void onRenderSuccess() {
                LogUtil.m71801d(MimoBannerAd.TAG, "onRenderSuccess");
            }
        });
        super.showAd(viewGroup);
    }
}
