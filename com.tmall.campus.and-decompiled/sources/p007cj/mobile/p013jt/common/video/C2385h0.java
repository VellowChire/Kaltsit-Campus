package p007cj.mobile.p013jt.common.video;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.SurfaceHolder;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2385h0 extends AbstractTextureViewSurfaceTextureListenerC2362a implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: l */
    public MediaPlayer f3398l;

    /* JADX INFO: renamed from: m */
    public Surface f3399m;

    /* JADX INFO: renamed from: n */
    public String f3400n;

    public C2385h0(InterfaceC2399p interfaceC2399p) {
        super(interfaceC2399p);
        m1562a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1582a(String str) {
        C2168a.m1336a("PlayerController", "setDataSource: " + str);
        m1565b(new RunnableC2409z(this, str));
    }

    /* JADX INFO: renamed from: c */
    public final long m1583c() {
        if (this.f3398l == null) {
            return 0L;
        }
        try {
            return r0.getDuration();
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "getDuration error", e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1584d() {
        try {
            C2168a.m1336a("PlayerController", "initPlayer");
            m1585e();
            this.f3398l = new MediaPlayer();
            this.f3352g.set(true);
            C2168a.m1336a("PlayerController", "MediaPlayer created successfully");
        } catch (Exception e) {
            C2168a.m1337a("PlayerController", "initPlayer error", e);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1585e() {
        MediaPlayer mediaPlayer = this.f3398l;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setDisplay(null);
                this.f3398l.reset();
                this.f3398l.release();
            } catch (Exception e) {
                C2168a.m1337a("PlayerController", "releaseMediaPlayer error", e);
            }
            this.f3398l = null;
        }
        this.f3353h = false;
        this.f3354i = false;
        this.f3356k = false;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        m1563a(new RunnableC2400q(this, i));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        C2168a.m1339b("PlayerController", "onCompletion  ---");
        this.f3353h = false;
        this.f3354i = false;
        this.f3356k = true;
        m1563a(new RunnableC2383g0(this));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        m1563a(new RunnableC2406w(this, i, "播放器错误: what=" + i + ", extra=" + i2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        m1563a(new RunnableC2402s(this, i, i2));
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        m1563a(new RunnableC2381f0(this));
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        m1563a(new RunnableC2401r(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C2168a.m1336a("PlayerController", "onSurfaceTextureAvailable");
        this.f3399m = new Surface(surfaceTexture);
        m1565b(new RunnableC2404u(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C2168a.m1336a("PlayerController", "onSurfaceTextureDestroyed");
        MediaPlayer mediaPlayer = this.f3398l;
        boolean z = mediaPlayer != null && mediaPlayer.isPlaying();
        MediaPlayer mediaPlayer2 = this.f3398l;
        if (mediaPlayer2 != null) {
            try {
                mediaPlayer2.getCurrentPosition();
            } catch (Exception e) {
                C2168a.m1337a("PlayerController", "getCurrentPosition error", e);
            }
        }
        MediaPlayer mediaPlayer3 = this.f3398l;
        if (mediaPlayer3 != null && z) {
            try {
                mediaPlayer3.pause();
                this.f3353h = false;
                this.f3354i = true;
            } catch (Exception e2) {
                C2168a.m1337a("PlayerController", "pause on surface destroy error", e2);
            }
        }
        this.f3399m = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C2168a.m1336a("PlayerController", "onSurfaceTextureSizeChanged");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        m1563a(new RunnableC2403t(this, i, i2));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C2168a.m1336a("PlayerController", "surfaceChanged");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C2168a.m1336a("PlayerController", "surfaceCreated");
        this.f3346a = surfaceHolder;
        m1565b(new RunnableC2405v(this));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C2168a.m1336a("PlayerController", "surfaceDestroyed");
        MediaPlayer mediaPlayer = this.f3398l;
        boolean z = mediaPlayer != null && mediaPlayer.isPlaying();
        MediaPlayer mediaPlayer2 = this.f3398l;
        if (mediaPlayer2 != null && z) {
            try {
                mediaPlayer2.pause();
                this.f3353h = false;
                this.f3354i = true;
            } catch (Exception e) {
                C2168a.m1337a("PlayerController", "pause on surface destroy error", e);
            }
        }
        this.f3346a = null;
    }
}
