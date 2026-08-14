package com.meishu.sdk.platform.p1178ks.recycler;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.api.KsFeedAd;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class KSExpressListener implements KsFeedAd.AdInteractionListener {
    private static final String TAG = "KSExpressListener";
    private KSRecyclerAdWrapper adWrapper;
    private KSExpressFeedAd ksExpressFeedAd;

    public KSExpressListener(KSRecyclerAdWrapper kSRecyclerAdWrapper, KSExpressFeedAd kSExpressFeedAd) {
        this.adWrapper = kSRecyclerAdWrapper;
        this.ksExpressFeedAd = kSExpressFeedAd;
    }

    @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
    public void onAdClicked() {
        try {
            if (this.adWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.adWrapper.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onADClicked");
                C16063a0.m71815a(this.adWrapper.getContext(), C16078f.m71854a(this.adWrapper.getSdkAdInfo().getClk(), this.ksExpressFeedAd), new C16087i());
                this.adWrapper.getSdkAdInfo().getMsLoadedTime();
                this.adWrapper.getAdLoader().getPosId();
            }
            KSExpressFeedAd kSExpressFeedAd = this.ksExpressFeedAd;
            if (kSExpressFeedAd == null || kSExpressFeedAd.getRecylcerAdInteractionListener() == null) {
                return;
            }
            this.ksExpressFeedAd.getRecylcerAdInteractionListener().onAdClicked();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
    public void onAdShow() {
        try {
            C16088i0.m71907a(this.adWrapper.getSdkAdInfo(), this.ksExpressFeedAd.getAdView());
            if (this.adWrapper.getLoaderListener() != null) {
                this.adWrapper.getLoaderListener().onAdExposure();
            }
            KSExpressFeedAd kSExpressFeedAd = this.ksExpressFeedAd;
            if (kSExpressFeedAd == null || kSExpressFeedAd.getRecylcerAdInteractionListener() == null) {
                return;
            }
            this.ksExpressFeedAd.getRecylcerAdInteractionListener().onAdExposure();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
    public void onDislikeClicked() {
        try {
            if (this.adWrapper.getLoaderListener() != null) {
                this.adWrapper.getLoaderListener().onAdClosed();
            }
            KSExpressFeedAd kSExpressFeedAd = this.ksExpressFeedAd;
            if (kSExpressFeedAd != null && kSExpressFeedAd.getRecylcerAdInteractionListener() != null) {
                this.ksExpressFeedAd.getRecylcerAdInteractionListener().onAdClosed();
            }
            View adView = this.ksExpressFeedAd.getAdView();
            if (adView != null && adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) adView.getParent()).removeView(adView);
            }
            this.ksExpressFeedAd.destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
    public void onDownloadTipsDialogDismiss() {
    }

    @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
    public void onDownloadTipsDialogShow() {
    }
}
