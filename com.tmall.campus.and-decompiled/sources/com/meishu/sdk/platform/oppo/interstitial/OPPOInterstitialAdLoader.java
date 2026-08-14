package com.meishu.sdk.platform.oppo.interstitial;

import android.app.Activity;
import android.text.TextUtils;
import com.heytap.msp.mobad.api.ad.InterstitialAd;
import com.heytap.msp.mobad.api.listener.IInterstitialAdListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOInterstitialAdLoader extends BasePlatformLoader<InterstitialAdLoader, InterfaceC15919b> {
    private static final String TAG = "OPPOInterstitialAdLoader";
    private InterstitialAd interstitialAd;

    public OPPOInterstitialAdLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo) {
        super(interstitialAdLoader, sdkAdInfo);
    }

    private void loadNormal() {
        final OPPOInterstitialAd oPPOInterstitialAd = new OPPOInterstitialAd(this);
        InterstitialAd interstitialAd = new InterstitialAd((Activity) getContext(), this.sdkAdInfo.getPid());
        this.interstitialAd = interstitialAd;
        oPPOInterstitialAd.setInterstitialAd(interstitialAd);
        this.interstitialAd.setAdListener(new IInterstitialAdListener() { // from class: com.meishu.sdk.platform.oppo.interstitial.OPPOInterstitialAdLoader.1
            public void onAdClick() {
                OPPOInterstitialAdLoader.this.onClick(oPPOInterstitialAd);
            }

            public void onAdClose() {
                if (OPPOInterstitialAdLoader.this.getLoaderListener() != null) {
                    OPPOInterstitialAdLoader.this.getLoaderListener().onAdClosed();
                }
            }

            public void onAdFailed(int i, String str) {
                OPPOInterstitialAdLoader.this.onFailed(i, str);
            }

            @Deprecated
            public void onAdFailed(String str) {
            }

            public void onAdReady() {
                if (OPPOInterstitialAdLoader.this.getLoaderListener() != null) {
                    OPPOInterstitialAdLoader.this.getLoaderListener().onAdLoaded(oPPOInterstitialAd);
                }
            }

            public void onAdShow() {
                if (OPPOInterstitialAdLoader.this.getLoaderListener() != null) {
                    OPPOInterstitialAdLoader.this.getLoaderListener().onAdExposure();
                }
            }
        });
        this.interstitialAd.loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd interstitialAd) {
        if (getSdkAdInfo() != null && !TextUtils.isEmpty(getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onAdClick");
            C15973a.m71710a(getContext(), C16078f.m71854a(getSdkAdInfo().getClk(), interstitialAd));
        }
        if (interstitialAd.getInteractionListener() != null) {
            interstitialAd.getInteractionListener().onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailed(int i, String str) {
        LogUtil.m71802e(TAG, str + TextNode.PADDING_TEXT + i);
        if (i == 10008) {
            return;
        }
        C16063a0.m71819a(getSdkAdInfo().getErr(), Integer.valueOf(i), str);
        if (getLoaderListener() != null) {
            getLoaderListener().onAdError();
        }
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroyAd();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C15973a.m71710a(((InterstitialAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()));
        loadNormal();
    }
}
