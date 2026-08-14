package com.kwad.sdk.core.video.p1127a;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.TimedText;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import java.io.FileDescriptor;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15171c {

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$a */
    public interface a {
        /* JADX INFO: renamed from: br */
        void mo64068br(int i);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$b */
    public interface b {
        /* JADX INFO: renamed from: tK */
        void mo64067tK();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$c */
    public interface c {
        /* JADX INFO: renamed from: o */
        boolean mo64071o(int i, int i2);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$d */
    public interface d {
        /* JADX INFO: renamed from: m */
        boolean mo64048m(int i, int i2);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo59298a(InterfaceC15171c interfaceC15171c);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$f */
    public interface f {
        /* JADX INFO: renamed from: xt */
        void mo64869xt();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$g */
    public interface g {
        /* JADX INFO: renamed from: tL */
        void mo64069tL();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo64066a(TimedText timedText);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.c$i */
    public interface i {
        /* JADX INFO: renamed from: n */
        void mo64070n(int i, int i2);
    }

    /* JADX INFO: renamed from: a */
    void mo69262a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo69263a(b bVar);

    /* JADX INFO: renamed from: a */
    void mo69264a(c cVar);

    /* JADX INFO: renamed from: a */
    void mo69265a(f fVar);

    /* JADX INFO: renamed from: a */
    void mo69266a(g gVar);

    /* JADX INFO: renamed from: a */
    void mo69267a(h hVar);

    /* JADX INFO: renamed from: a */
    void mo69268a(i iVar);

    /* JADX INFO: renamed from: b */
    void mo64902b(@NonNull C14531b c14531b);

    /* JADX INFO: renamed from: b */
    void mo69270b(e eVar);

    /* JADX INFO: renamed from: c */
    void mo69271c(d dVar);

    int getAudioSessionId();

    String getCurrentPlayingUrl();

    long getCurrentPosition();

    String getDataSource();

    long getDuration();

    int getMediaPlayerType();

    int getVideoHeight();

    int getVideoWidth();

    boolean isLooping();

    boolean isPlaying();

    void pause();

    boolean prepareAsync();

    void release();

    void reset();

    void seekTo(long j);

    void setAudioStreamType(int i2);

    void setDataSource(Context context, Uri uri);

    @TargetApi(14)
    void setDataSource(Context context, Uri uri, Map<String, String> map);

    void setDataSource(FileDescriptor fileDescriptor);

    void setDataSource(String str);

    void setDisplay(SurfaceHolder surfaceHolder);

    void setLooping(boolean z);

    void setScreenOnWhilePlaying(boolean z);

    void setSpeed(float f2);

    void setSurface(Surface surface);

    void setVolume(float f2, float f3);

    void start();

    void stop();

    /* JADX INFO: renamed from: xJ */
    boolean mo64904xJ();
}
