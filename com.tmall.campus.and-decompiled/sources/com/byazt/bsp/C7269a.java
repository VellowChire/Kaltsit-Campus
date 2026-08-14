package com.byazt.bsp;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.aju.C6995a;
import com.byazt.aju.C6996vf;
import com.byazt.bct.C7158vf;
import com.byazt.eyk.C7723a;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p451iy.C8471t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.RequiresApi;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.byazt.bsp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 17, 63})
public class C7269a extends AbstractC7272vf {

    /* JADX INFO: renamed from: a */
    public final MediaPlayer f30462a;

    /* JADX INFO: renamed from: dt */
    public C7158vf f30463dt;

    /* JADX INFO: renamed from: i */
    public Surface f30464i;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f30465mj;

    /* JADX INFO: renamed from: t */
    public final vf f30466t;

    /* JADX INFO: renamed from: w */
    public final Object f30467w;

    public C7269a() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f30467w = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f30462a = mediaPlayer;
        }
        m30111vf(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable th) {
            C7723a.m33726t("CSJ_VIDEO", "setAudioStreamType error: ", th);
        }
        this.f30466t = new vf(this);
        m30108cz();
    }

    /* JADX INFO: renamed from: vf */
    private void m30111vf(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(C6995a.getContext(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable th) {
                try {
                    C7723a.m33726t("CSJ_VIDEO", "subtitleInstance error: ", th);
                } finally {
                    declaredField.setAccessible(false);
                }
            }
        } catch (Throwable th2) {
            C7723a.m33726t("CSJ_VIDEO", "setSubtitleController error: ", th2);
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public void mo30126vf(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.f30467w) {
            try {
            } finally {
            }
            if (!this.f30465mj && surfaceHolder != null && surfaceHolder.getSurface() != null && this.f30542vf) {
                this.f30462a.setDisplay(surfaceHolder);
            }
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    @TargetApi(14)
    /* JADX INFO: renamed from: vf */
    public void mo30125vf(Surface surface) {
        m30109jq();
        this.f30464i = surface;
        this.f30462a.setSurface(surface);
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: vf */
    public void mo30127vf(C6996vf c6996vf) throws Throwable {
        this.f30462a.setPlaybackParams(this.f30462a.getPlaybackParams().setSpeed(c6996vf.m26883vf()));
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public void mo30130vf(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        if (FileSchemeHandler.SCHEME.equalsIgnoreCase(uri.getScheme())) {
            this.f30462a.setDataSource(uri.getPath());
        } else {
            this.f30462a.setDataSource(str);
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public void mo30129vf(FileDescriptor fileDescriptor) throws Throwable {
        this.f30462a.setDataSource(fileDescriptor);
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: vf */
    public synchronized void mo30128vf(C8196w c8196w, InterfaceC8191a interfaceC8191a) {
        this.f30463dt = C7158vf.m29277vf(C6995a.getContext(), interfaceC8191a, c8196w);
        C8471t.m38777vf(c8196w);
        this.f30462a.setDataSource(this.f30463dt);
    }

    /* JADX INFO: renamed from: qa */
    private void m30110qa() {
        C7158vf c7158vf = this.f30463dt;
        if (c7158vf != null) {
            try {
                c7158vf.close();
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "releaseMediaDataSource error: ", th);
            }
            this.f30463dt = null;
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: i */
    public void mo30117i() throws Throwable {
        this.f30462a.start();
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: w */
    public void mo30131w() throws Throwable {
        this.f30462a.stop();
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: mj */
    public void mo30122mj() throws Throwable {
        this.f30462a.pause();
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: y */
    public void mo30132y() {
        MediaPlayer mediaPlayer = this.f30462a;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: a */
    public void mo30112a(boolean z) throws Throwable {
        this.f30462a.setScreenOnWhilePlaying(z);
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public void mo30124vf(long j, int i) throws Throwable {
        if (i == 0) {
            this.f30462a.seekTo((int) j, 0);
            return;
        }
        if (i == 1) {
            this.f30462a.seekTo((int) j, 1);
            return;
        }
        if (i == 2) {
            this.f30462a.seekTo((int) j, 2);
        } else if (i == 3) {
            this.f30462a.seekTo((int) j, 3);
        } else {
            this.f30462a.seekTo((int) j);
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: g */
    public long mo30115g() {
        try {
            return this.f30462a.getCurrentPosition();
        } catch (Throwable th) {
            C7723a.m33726t("CSJ_VIDEO", "getCurrentPosition error: ", th);
            return 0L;
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: fo */
    public long mo30114fo() {
        try {
            return this.f30462a.getDuration();
        } catch (Throwable th) {
            C7723a.m33726t("CSJ_VIDEO", "getDuration error: ", th);
            return 0L;
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: z */
    public void mo30133z() throws Throwable {
        synchronized (this.f30467w) {
            try {
                if (!this.f30465mj) {
                    this.f30462a.release();
                    this.f30465mj = true;
                    m30109jq();
                    m30110qa();
                    m30203vf();
                    m30108cz();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: l */
    public void mo30120l() throws Throwable {
        try {
            this.f30462a.reset();
        } catch (Throwable th) {
            C7723a.m33726t("CSJ_VIDEO", "reset error: ", th);
        }
        m30110qa();
        m30203vf();
        m30108cz();
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: t */
    public void mo30123t(boolean z) throws Throwable {
        this.f30462a.setLooping(z);
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: dt */
    public void mo30113dt(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.f30462a;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: ju */
    public int mo30119ju() {
        MediaPlayer mediaPlayer = this.f30462a;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: h */
    public int mo30116h() {
        MediaPlayer mediaPlayer = this.f30462a;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: i */
    public void mo30118i(boolean z) {
        try {
            MediaPlayer mediaPlayer = this.f30462a;
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(z);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: lg */
    public boolean mo30121lg() {
        MediaPlayer mediaPlayer = this.f30462a;
        if (mediaPlayer != null) {
            return mediaPlayer.isLooping();
        }
        return false;
    }

    /* JADX INFO: renamed from: cz */
    private void m30108cz() {
        this.f30462a.setOnPreparedListener(this.f30466t);
        this.f30462a.setOnBufferingUpdateListener(this.f30466t);
        this.f30462a.setOnCompletionListener(this.f30466t);
        this.f30462a.setOnSeekCompleteListener(this.f30466t);
        this.f30462a.setOnVideoSizeChangedListener(this.f30466t);
        this.f30462a.setOnErrorListener(this.f30466t);
        this.f30462a.setOnInfoListener(this.f30466t);
    }

    /* JADX INFO: renamed from: com.byazt.bsp.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 17, 108})
    public static class vf implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* JADX INFO: renamed from: vf */
        public final WeakReference<C7269a> f30468vf;

        public vf(C7269a c7269a) {
            this.f30468vf = new WeakReference<>(c7269a);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                C7723a.m33731vf("CSJ_VIDEO", "onInfo: ");
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    if (c7269a.m30200a(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onInfo error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                C7723a.m33733vf("CSJ_VIDEO", "onError: ", Integer.valueOf(i), Integer.valueOf(i2));
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    if (c7269a.m30206vf(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onError error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    c7269a.m30205vf(i, i2, 1, 1);
                }
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onVideoSizeChanged error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    c7269a.m30201dt();
                }
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onSeekComplete error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    c7269a.m30204vf(i);
                }
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onBufferingUpdate error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    c7269a.m30202t();
                }
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onCompletion error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                C7269a c7269a = this.f30468vf.get();
                if (c7269a != null) {
                    c7269a.m30199a();
                }
            } catch (Throwable th) {
                C7723a.m33726t("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onPrepared error: ", th);
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        m30109jq();
    }

    /* JADX INFO: renamed from: jq */
    private void m30109jq() {
        try {
            Surface surface = this.f30464i;
            if (surface != null) {
                surface.release();
                this.f30464i = null;
            }
        } catch (Throwable unused) {
        }
    }
}
