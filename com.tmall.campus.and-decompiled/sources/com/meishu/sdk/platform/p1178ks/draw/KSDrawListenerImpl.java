package com.meishu.sdk.platform.p1178ks.draw;

import android.text.TextUtils;
import com.kwad.sdk.api.KsDrawAd;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class KSDrawListenerImpl implements KsDrawAd.AdInteractionListener {
    private static final String TAG = "KSDrawListenerImpl";
    private KSDrawAdWrapper adNativeWrapper;
    private boolean hasExposed;
    private KSDrawAd ksDrawAd;

    public KSDrawListenerImpl(KSDrawAdWrapper kSDrawAdWrapper, KSDrawAd kSDrawAd) {
        this.adNativeWrapper = kSDrawAdWrapper;
        this.ksDrawAd = kSDrawAd;
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onAdClicked() {
        try {
            KSDrawAdWrapper kSDrawAdWrapper = this.adNativeWrapper;
            if (kSDrawAdWrapper != null && !TextUtils.isEmpty(kSDrawAdWrapper.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onAdClicked");
                C16063a0.m71815a(this.adNativeWrapper.getContext(), C16078f.m71854a(this.adNativeWrapper.getSdkAdInfo().getClk(), this.ksDrawAd), new C16087i());
                this.adNativeWrapper.getSdkAdInfo().getMsLoadedTime();
                this.adNativeWrapper.getAdLoader().getPosId();
            }
            if (this.ksDrawAd.getInteractionListener() != null) {
                this.ksDrawAd.getInteractionListener().onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onAdShow() {
        if (this.hasExposed || this.adNativeWrapper.getLoaderListener() == null) {
            return;
        }
        this.hasExposed = true;
        this.adNativeWrapper.getLoaderListener().onAdExposure();
        if (this.ksDrawAd.getInteractionListener() != null) {
            this.ksDrawAd.getInteractionListener().onAdExposure();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onVideoPlayEnd() {
        if (this.ksDrawAd.getDrawVideoListener() != null) {
            this.ksDrawAd.getDrawVideoListener().playCompletion();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onVideoPlayError() {
        if (this.ksDrawAd.getDrawVideoListener() != null) {
            this.ksDrawAd.getDrawVideoListener().playError();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onVideoPlayPause() {
        if (this.ksDrawAd.getDrawVideoListener() != null) {
            this.ksDrawAd.getDrawVideoListener().playPause();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onVideoPlayResume() {
        if (this.ksDrawAd.getDrawVideoListener() != null) {
            this.ksDrawAd.getDrawVideoListener().playResume();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
    public void onVideoPlayStart() {
        if (this.ksDrawAd.getDrawVideoListener() != null) {
            this.ksDrawAd.getDrawVideoListener().playRenderingStart();
        }
    }
}
