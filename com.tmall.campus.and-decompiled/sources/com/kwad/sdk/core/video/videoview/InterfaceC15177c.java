package com.kwad.sdk.core.video.videoview;

import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.videoview.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15177c {
    /* JADX INFO: renamed from: OO */
    boolean mo69322OO();

    int getBufferPercentage();

    long getCurrentPosition();

    long getDuration();

    int getMediaPlayerType();

    boolean isIdle();

    boolean isPaused();

    void pause();

    void release();

    void restart();

    void setKsPlayLogParam(C14530a c14530a);

    void start();
}
