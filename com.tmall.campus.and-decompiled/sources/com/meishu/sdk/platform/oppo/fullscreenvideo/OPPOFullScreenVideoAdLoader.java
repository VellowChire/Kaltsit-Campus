package com.meishu.sdk.platform.oppo.fullscreenvideo;

import android.app.Activity;
import android.text.TextUtils;
import com.heytap.msp.mobad.api.ad.InterstitialVideoAd;
import com.heytap.msp.mobad.api.listener.IInterstitialVideoAdListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.InterfaceC15913c;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOFullScreenVideoAdLoader extends BasePlatformLoader<FullScreenVideoAdLoader, InterfaceC15913c> {
    private static final String TAG = "OPPOInterstitialAdLoader";
    private InterstitialVideoAd interstitialVideoAd;

    public OPPOFullScreenVideoAdLoader(FullScreenVideoAdLoader fullScreenVideoAdLoader, SdkAdInfo sdkAdInfo) {
        super(fullScreenVideoAdLoader, sdkAdInfo);
    }

    private void loadVideo() {
        final OPPOFullScreenVideoAd oPPOFullScreenVideoAd = new OPPOFullScreenVideoAd(this);
        InterstitialVideoAd interstitialVideoAd = new InterstitialVideoAd((Activity) getContext(), this.sdkAdInfo.getPid(), new IInterstitialVideoAdListener() { // from class: com.meishu.sdk.platform.oppo.fullscreenvideo.OPPOFullScreenVideoAdLoader.1
            public void onAdClick() {
                OPPOFullScreenVideoAdLoader.this.onClick(oPPOFullScreenVideoAd);
            }

            public void onAdClose() {
                if (OPPOFullScreenVideoAdLoader.this.getLoaderListener() != null) {
                    OPPOFullScreenVideoAdLoader.this.getLoaderListener().onAdClosed();
                }
            }

            public void onAdFailed(int i, String str) {
                OPPOFullScreenVideoAdLoader.this.onFailed(i, str);
            }

            @Deprecated
            public void onAdFailed(String str) {
            }

            public void onAdReady() {
                if (OPPOFullScreenVideoAdLoader.this.getLoaderListener() != null) {
                    OPPOFullScreenVideoAdLoader.this.getLoaderListener().onAdLoaded(oPPOFullScreenVideoAd);
                }
            }

            public void onAdShow() {
                if (OPPOFullScreenVideoAdLoader.this.getLoaderListener() != null) {
                    OPPOFullScreenVideoAdLoader.this.getLoaderListener().onAdExposure();
                }
            }

            public void onVideoPlayComplete() {
                if (oPPOFullScreenVideoAd.getMediaListener() != null) {
                    oPPOFullScreenVideoAd.getMediaListener().onVideoCompleted();
                }
            }
        });
        this.interstitialVideoAd = interstitialVideoAd;
        oPPOFullScreenVideoAd.setInterstitialVideoAd(interstitialVideoAd);
        this.interstitialVideoAd.loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(OPPOFullScreenVideoAd oPPOFullScreenVideoAd) {
        if (getSdkAdInfo() != null && !TextUtils.isEmpty(getSdkAdInfo().getClk())) {
            LogUtil.m71801d(TAG, "send onAdClick");
            C15973a.m71710a(getContext(), C16078f.m71854a(getSdkAdInfo().getClk(), oPPOFullScreenVideoAd));
        }
        if (oPPOFullScreenVideoAd.getInteractionListener() != null) {
            oPPOFullScreenVideoAd.getInteractionListener().onAdClicked();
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
        InterstitialVideoAd interstitialVideoAd = this.interstitialVideoAd;
        if (interstitialVideoAd != null) {
            interstitialVideoAd.destroyAd();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C15973a.m71710a(((FullScreenVideoAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()));
        loadVideo();
    }
}
