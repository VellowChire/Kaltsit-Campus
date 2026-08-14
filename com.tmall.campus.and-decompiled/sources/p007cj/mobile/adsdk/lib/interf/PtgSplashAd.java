package p007cj.mobile.adsdk.lib.interf;

import android.app.Activity;
import android.view.ViewGroup;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface PtgSplashAd extends PtgAd {

    public interface AdInteractionListener {
        void onAdClicked();

        void onAdShow();

        void onAdSkip();

        void onAdTimeOver();

        void onDismiss(int i);

        void onRenderError(AdError adError);

        void onRenderSuccess();
    }

    NativeAdvertData getAdvertData();

    void load();

    void preload();

    void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener);

    void setSplashInteractionListener(AdInteractionListener adInteractionListener);

    void showAd(ViewGroup viewGroup);

    void showAd(ViewGroup viewGroup, Activity activity);
}
