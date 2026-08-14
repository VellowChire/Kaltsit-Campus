package com.meishu.sdk.platform.p1178ks.fullscreenvideo;

import android.text.TextUtils;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.InterfaceC15913c;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class KSFullScreenVideoAdInteractionListener implements KsFullScreenVideoAd.FullScreenVideoAdInteractionListener {
    private static final String TAG = "[KSFullScreenVideoAdInte";

    /* JADX INFO: renamed from: ad */
    private KsFullScreenAd f61137ad;

    public KSFullScreenVideoAdInteractionListener(KsFullScreenAd ksFullScreenAd) {
        this.f61137ad = ksFullScreenAd;
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onAdClicked() {
        try {
            if (this.f61137ad.getAdWrapper() != null && this.f61137ad.getAdWrapper().getSdkAdInfo() != null && !TextUtils.isEmpty(this.f61137ad.getAdWrapper().getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClicked");
                C16063a0.m71815a(this.f61137ad.getAdWrapper().getContext(), C16078f.m71854a(this.f61137ad.getAdWrapper().getSdkAdInfo().getClk(), this.f61137ad), new C16087i());
                this.f61137ad.getAdWrapper().getSdkAdInfo().getMsLoadedTime();
                this.f61137ad.getAdWrapper().getAdLoader().getPosId();
            }
            if (this.f61137ad.getInteractionListener() != null) {
                this.f61137ad.getInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onPageDismiss() {
        try {
            if (this.f61137ad.getAdWrapper().getAdLoader().getLoaderListener() != 0) {
                ((InterfaceC15913c) this.f61137ad.getAdWrapper().getAdLoader().getLoaderListener()).onAdClosed();
            }
            if (this.f61137ad.getInteractionListener() != null) {
                this.f61137ad.getInteractionListener().onAdClosed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onSkippedVideo() {
        try {
            if (this.f61137ad.getMediaListener() != null) {
                this.f61137ad.getMediaListener().onSkippedVideo();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayEnd() {
        if (this.f61137ad.getMediaListener() != null) {
            this.f61137ad.getMediaListener().onVideoCompleted();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayError(int i, int i2) {
        LogUtil.m71801d(TAG, "onVideoError: " + i);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayStart() {
        try {
            if (this.f61137ad.getAdWrapper().getLoaderListener() != null) {
                this.f61137ad.getAdWrapper().getLoaderListener().onAdExposure();
            }
            if (this.f61137ad.getInteractionListener() != null) {
                this.f61137ad.getInteractionListener().onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
