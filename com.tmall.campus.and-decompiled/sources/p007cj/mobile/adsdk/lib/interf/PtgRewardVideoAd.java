package p007cj.mobile.adsdk.lib.interf;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface PtgRewardVideoAd extends PtgAd {

    public interface RewardAdInteractionListener {
        void onAdClose();

        void onAdShow();

        void onAdVideoBarClick();

        void onRenderError(AdError adError);

        void onRewardVerify(boolean z, Bundle bundle);

        void onSkippedVideo();

        void onVideoComplete();

        void onVideoError(int i, String str);

        void onVideoPause();

        void onVideoProgressUpdate(long j, long j2);

        void onVideoResume();

        void onVideoStart();
    }

    NativeAdvertData getAdvertData();

    Map<String, Object> getMediaExtraInfo();

    void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener);

    void setRewardAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener);

    void showRewardVideoAd(Activity activity);
}
