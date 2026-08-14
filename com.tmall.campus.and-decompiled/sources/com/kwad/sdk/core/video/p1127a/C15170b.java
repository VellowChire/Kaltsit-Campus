package com.kwad.sdk.core.video.p1127a;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.media.TimedText;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15170b extends AbstractC15168a {
    private final MediaPlayer aZj;
    private final a aZk;
    private MediaDataSource aZl;
    private boolean anE;
    private boolean anG;
    private final Object any;
    private String anz;

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getMediaPlayerType() {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m69275a(C15170b c15170b, boolean z) {
        c15170b.anG = true;
        return true;
    }

    public C15170b() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.any = obj;
        this.anG = false;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.aZj = mediaPlayer;
        }
        mediaPlayer.setAudioStreamType(3);
        this.aZk = new a(this);
        m69276xK();
        setLooping(false);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDisplay(SurfaceHolder surfaceHolder) {
        synchronized (this.any) {
            try {
                if (!this.anE) {
                    this.aZj.setDisplay(surfaceHolder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    @TargetApi(14)
    public final void setSurface(Surface surface) {
        this.aZj.setSurface(surface);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(Context context, Uri uri) throws IOException {
        this.aZj.setDataSource(context, uri);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    @TargetApi(14)
    public final void setDataSource(Context context, Uri uri, Map<String, String> map) throws IOException {
        this.aZj.setDataSource(context, uri, map);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(FileDescriptor fileDescriptor) throws IOException {
        this.aZj.setDataSource(fileDescriptor);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(String str) throws IOException {
        this.anz = str;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase(FileSchemeHandler.SCHEME)) {
            this.aZj.setDataSource(uri.getPath());
        } else {
            this.aZj.setDataSource(str);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: b */
    public final void mo64902b(@NonNull C14531b c14531b) throws IOException {
        if (c14531b.isNoCache) {
            HashMap map = new HashMap();
            map.put("Content-Type", "video/mp4");
            map.put("Accept-Ranges", "bytes");
            map.put("Status", "206");
            map.put("Cache-control", HttpHeaderConstant.NO_CACHE);
            setDataSource(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext(), Uri.parse(c14531b.videoUrl), map);
            return;
        }
        setDataSource(c14531b.videoUrl);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getDataSource() {
        return this.anz;
    }

    /* JADX INFO: renamed from: OG */
    private void m69273OG() {
        MediaDataSource mediaDataSource = this.aZl;
        if (mediaDataSource != null) {
            try {
                mediaDataSource.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.aZl = null;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean prepareAsync() {
        this.aZj.prepareAsync();
        m69261OF();
        return true;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: xJ */
    public final boolean mo64904xJ() {
        this.aZj.prepareAsync();
        m69261OF();
        return true;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void start() {
        this.aZj.start();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void stop() {
        this.aZj.stop();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void pause() {
        this.aZj.pause();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setScreenOnWhilePlaying(boolean z) {
        this.aZj.setScreenOnWhilePlaying(z);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoWidth() {
        return this.aZj.getVideoWidth();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoHeight() {
        return this.aZj.getVideoHeight();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getCurrentPlayingUrl() {
        return "";
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isPlaying() {
        try {
            return this.aZj.isPlaying();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void seekTo(long j) {
        this.aZj.seekTo((int) j, 3);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getCurrentPosition() {
        try {
            return this.aZj.getCurrentPosition();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getDuration() {
        try {
            return this.aZj.getDuration();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void release() {
        try {
            this.anE = true;
            this.aZj.release();
            m69273OG();
            resetListeners();
            m69277xL();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void reset() {
        try {
            this.aZj.reset();
            this.anG = false;
        } catch (IllegalStateException unused) {
        }
        m69273OG();
        resetListeners();
        m69276xK();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setLooping(boolean z) {
        this.aZj.setLooping(z);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isLooping() {
        return this.aZj.isLooping();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setVolume(float f, float f2) {
        this.aZj.setVolume(f, f2);
        AbstractC15168a.m69259o(f);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setSpeed(float f) {
        try {
            PlaybackParams playbackParams = this.aZj.getPlaybackParams();
            if (playbackParams == null) {
                playbackParams = new PlaybackParams();
            }
            playbackParams.setSpeed(f);
            this.aZj.setPlaybackParams(playbackParams);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getAudioSessionId() {
        return this.aZj.getAudioSessionId();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setAudioStreamType(int i) {
        this.aZj.setAudioStreamType(i);
    }

    /* JADX INFO: renamed from: xK */
    private void m69276xK() {
        this.aZj.setOnPreparedListener(this.aZk);
        this.aZj.setOnBufferingUpdateListener(this.aZk);
        this.aZj.setOnCompletionListener(this.aZk);
        this.aZj.setOnSeekCompleteListener(this.aZk);
        this.aZj.setOnVideoSizeChangedListener(this.aZk);
        this.aZj.setOnErrorListener(this.aZk);
        this.aZj.setOnInfoListener(this.aZk);
        this.aZj.setOnTimedTextListener(this.aZk);
    }

    /* JADX INFO: renamed from: xL */
    private void m69277xL() {
        this.aZj.setOnPreparedListener(null);
        this.aZj.setOnBufferingUpdateListener(null);
        this.aZj.setOnCompletionListener(null);
        this.aZj.setOnSeekCompleteListener(null);
        this.aZj.setOnVideoSizeChangedListener(null);
        this.aZj.setOnErrorListener(null);
        this.aZj.setOnInfoListener(null);
        this.aZj.setOnTimedTextListener(null);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.b$a */
    public static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnTimedTextListener, MediaPlayer.OnVideoSizeChangedListener {
        final WeakReference<C15170b> mWeakMediaPlayer;

        public a(C15170b c15170b) {
            this.mWeakMediaPlayer = new WeakReference<>(c15170b);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b == null) {
                return false;
            }
            if (i == 3) {
                if (c15170b.anG) {
                    return false;
                }
                C15170b.m69275a(c15170b, true);
                return c15170b.notifyOnInfo(i, i2);
            }
            return c15170b.notifyOnInfo(i, i2);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            return c15170b != null && c15170b.notifyOnError(i, i2);
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.m69260D(i, i2);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public final void onSeekComplete(MediaPlayer mediaPlayer) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.notifyOnSeekComplete();
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.notifyOnBufferingUpdate(i);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.notifyOnCompletion();
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.notifyOnPrepared();
            }
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public final void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
            C15170b c15170b = this.mWeakMediaPlayer.get();
            if (c15170b != null) {
                c15170b.m69269b(timedText);
            }
        }
    }
}
