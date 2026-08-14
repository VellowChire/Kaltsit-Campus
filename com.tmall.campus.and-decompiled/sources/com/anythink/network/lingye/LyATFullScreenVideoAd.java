package com.anythink.network.lingye;

import android.app.Activity;
import android.content.Context;
import com.anythink.network.lingye.LyATInterstitial;
import java.util.Map;
import p007cj.mobile.CJFullScreenVideo;
import p007cj.mobile.listener.CJFullListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATFullScreenVideoAd extends LyATInterstitial {

    /* JADX INFO: renamed from: a */
    private final LyATInterstitial.AdListener f19643a;

    /* JADX INFO: renamed from: b */
    private CJFullScreenVideo f19644b = new CJFullScreenVideo();

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATFullScreenVideoAd$a */
    public class C5437a implements CJFullListener {
        public C5437a() {
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onClick() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onClose() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdClosed();
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onError(String str, String str2) {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdFailedToLoad(str, str2);
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onLoad() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdLoaded(LyATFullScreenVideoAd.this.f19644b);
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onShow() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdShown();
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onVideoEnd() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdVideoEnd();
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onVideoStart() {
            if (LyATFullScreenVideoAd.this.f19643a != null) {
                LyATFullScreenVideoAd.this.f19643a.onAdVideoStart();
            }
        }
    }

    public LyATFullScreenVideoAd(LyATInterstitial.AdListener adListener) {
        this.f19643a = adListener;
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void destroy() {
        CJFullScreenVideo cJFullScreenVideo = this.f19644b;
        if (cJFullScreenVideo != null) {
            cJFullScreenVideo.destroy();
            this.f19644b = null;
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public boolean isReady() {
        CJFullScreenVideo cJFullScreenVideo = this.f19644b;
        return cJFullScreenVideo != null && cJFullScreenVideo.isValid();
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void loadAd(Context context, String str, Map<String, Object> map) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            this.f19644b.loadAd(activity, str, new C5437a());
            return;
        }
        LyATInterstitial.AdListener adListener = this.f19643a;
        if (adListener != null) {
            adListener.onAdFailedToLoad("", "context is not instanceof Activity");
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial
    public void showAd(Activity activity) {
        CJFullScreenVideo cJFullScreenVideo = this.f19644b;
        if (cJFullScreenVideo != null && cJFullScreenVideo.isValid()) {
            this.f19644b.showAd(activity);
            return;
        }
        LyATInterstitial.AdListener adListener = this.f19643a;
        if (adListener != null) {
            adListener.onAdFailedToPLay("", "fullScreenVideoAd is null or is not ready");
        }
    }
}
