package com.byazt.p611qp;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qp.mj */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9641mj {

    /* JADX INFO: renamed from: com.byazt.qp.mj$vf */
    public interface vf {
        void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i);

        void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3);

        void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i);

        void onCompletion(InterfaceC9641mj interfaceC9641mj);

        void onError(InterfaceC9641mj interfaceC9641mj, InterfaceC9642t interfaceC9642t);

        void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str);

        void onPause(InterfaceC9641mj interfaceC9641mj);

        void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, long j, long j2);

        void onPrepared(InterfaceC9641mj interfaceC9641mj);

        void onRelease(InterfaceC9641mj interfaceC9641mj);

        void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j);

        void onResume(InterfaceC9641mj interfaceC9641mj);

        void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z);

        void onStart(InterfaceC9641mj interfaceC9641mj);

        void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2);
    }

    void addIVideoPlayerCallback(vf vfVar);

    int getBufferCount();

    String getCodec();

    long getCurrentPosition();

    SurfaceHolder getSurfaceHolder();

    SurfaceTexture getSurfaceTexture();

    long getTotalBufferTime();

    int getUpdateProgressInterval();

    long getVideoDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean isCompleted();

    boolean isFirstFrameSuccess();

    boolean isLooping();

    boolean isPaused();

    boolean isPlaying();

    boolean isPrepared();

    boolean isReleased();

    boolean isStarted();

    void pause();

    void play();

    void release();

    void removeIVideoPlayerCallback(vf vfVar);

    void reset();

    void restart();

    void seekTo(long j);

    void setDataSource(InterfaceC9639ju interfaceC9639ju);

    void setDisplay(SurfaceHolder surfaceHolder);

    void setLoop(boolean z);

    void setPlaySpeedRatio(float f);

    void setQuietPlay(boolean z);

    void setSeekMode(int i);

    void setSurface(SurfaceTexture surfaceTexture);

    void setSurfaceValid(boolean z);

    void setUpdateProgressInterval(int i);

    void start(boolean z, long j, boolean z2);

    void stop();
}
