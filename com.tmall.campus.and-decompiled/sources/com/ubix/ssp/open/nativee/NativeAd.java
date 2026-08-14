package com.ubix.ssp.open.nativee;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.open.UBiXAdLossInfo;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface NativeAd {

    public interface CustomizeVideo {
        public static final int VIDEO_STATUS_PLAY_COMPLETE = 100;
        public static final int VIDEO_STATUS_PLAY_MIDDLE = 50;
        public static final int VIDEO_STATUS_PLAY_ONE_QUARTER = 25;
        public static final int VIDEO_STATUS_PLAY_START = 0;
        public static final int VIDEO_STATUS_PLAY_TERMINAL = 200;
        public static final int VIDEO_STATUS_PLAY_THREE_QUARTER = 75;

        String getCoverUrl();

        String getVideoUrl();

        void reportVideoComplete();

        void reportVideoError();

        void reportVideoPause();

        void reportVideoProgress(long j, long j2);

        void reportVideoResume();

        void reportVideoStart();
    }

    void destroy();

    String getActionButtonText();

    Drawable getAdLogo();

    String getAdSource();

    long getAppDownloadSize();

    String getAppICPNumber();

    String getAppIcon();

    String getAppIntroduceLink();

    @Deprecated
    String getAppLCPNumber();

    String getAppName();

    String getAppPackageName();

    String getAppPermissionLink();

    String getAppPrivacyLink();

    String getAppPublisher();

    String getAppSuitableAge();

    String getAppVersion();

    String getCreativeId();

    int getCreativeType();

    CustomizeVideo getCustomizeVideo();

    String getDesc();

    List<UBiXImage> getImageList();

    String getImageUrl();

    View getMediaView();

    long getPrice();

    String getTitle();

    long getVideoDuration();

    boolean isDownloadAd();

    boolean isSupportShake();

    boolean isValid();

    boolean isVideoAd();

    void lossNotice(UBiXAdLossInfo uBiXAdLossInfo);

    void pauseVideo();

    void registerViews(ViewGroup viewGroup, List<View> list, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener);

    void registerViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener);

    void setAutoPlay(boolean z);

    void setDownloadListener(UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener);

    void setVideoListener(UBiXNativeVideoListener uBiXNativeVideoListener);

    void setVideoMute(boolean z);

    void shakeOff();

    void shakeOn();

    void startVideo();

    void winNotice(long j);
}
