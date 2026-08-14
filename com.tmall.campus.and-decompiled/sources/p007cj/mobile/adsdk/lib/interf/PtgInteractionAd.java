package p007cj.mobile.adsdk.lib.interf;

import android.app.Activity;
import java.util.Map;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface PtgInteractionAd extends PtgAd {

    public interface AdInteractionListener {
        void onAdClicked();

        void onAdDismiss();

        void onAdShow();

        void onRenderError(AdError adError);
    }

    void closureInterstitialAd();

    NativeAdvertData getAdvertData();

    Map<String, Object> getMediaExtraInfo();

    void setAdInteractionListener(AdInteractionListener adInteractionListener);

    void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener);

    void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener);

    void showInteractionAd(Activity activity);
}
