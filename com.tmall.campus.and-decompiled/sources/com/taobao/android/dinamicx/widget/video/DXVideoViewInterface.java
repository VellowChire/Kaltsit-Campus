package com.taobao.android.dinamicx.widget.video;

import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public interface DXVideoViewInterface {

    public interface IVideoPlayEventListener {
        void onVideoStartPlayEvent(boolean z, boolean z2);
    }

    public interface IVideoStatusCallback {
        boolean isPlayablePermissionGranted();

        void onPause();

        void onPlayCompleted();

        void onPlayError();
    }

    void canPlay(boolean z);

    void destroyVideo();

    boolean isMuted();

    boolean isPlaying();

    void pauseVideo();

    void playVideo();

    void playVideo(boolean z);

    void prepareToFirstFrame();

    void responseOnClick();

    void seekTo(int i);

    void setAutoControl(boolean z);

    void setBackGroundColor(int i);

    void setBizId(String str);

    void setClickListenerControlPlay(boolean z);

    void setCoverImage(String str);

    void setCoverImageScaleType(int i);

    void setCustomerPlayIcon(DXWidgetNode dXWidgetNode);

    void setEnablePlayControl(boolean z);

    void setHideIconOnStop(boolean z);

    void setITSVideoStatusCallback(IVideoStatusCallback iVideoStatusCallback);

    void setLooping(boolean z);

    void setMuted(boolean z);

    void setPassOnTrack(String str);

    void setPlayButtonImage(String str);

    void setPlayIgnoreNetwork(boolean z);

    void setProgressInterval(int i);

    void setScaleType(int i);

    void setSubBusinessId(String str);

    void setVideoId(String str);

    void setVideoSize(int i, int i2);

    void setVideoUrl(String str);
}
