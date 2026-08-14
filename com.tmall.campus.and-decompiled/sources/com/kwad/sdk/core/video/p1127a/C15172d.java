package com.kwad.sdk.core.video.p1127a;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaDataSource;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;
import com.kwai.video.ksvodplayerkit.IKSVodPlayer;
import com.kwai.video.ksvodplayerkit.KSVodConstants;
import com.kwai.video.ksvodplayerkit.KSVodPlayerWrapper;
import com.kwai.video.ksvodplayerkit.KSVodVideoContext;
import com.kwai.video.player.IKwaiMediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15172d extends AbstractC15168a {
    private static volatile boolean aZp = false;
    private static final Queue<C15172d> aZq = new ConcurrentLinkedQueue();
    private final String TAG;
    private MediaDataSource aZl;
    private final KSVodPlayerWrapper aZm;
    private final a aZn;
    private boolean aZo;
    private boolean aZr;
    private C14531b amC;
    private boolean anE;
    private boolean anF;
    private final Object any;
    private String anz;
    private int mSarDen;
    private int mSarNum;

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getMediaPlayerType() {
        return 2;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setAudioStreamType(int i) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(Context context, Uri uri) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(Context context, Uri uri, Map<String, String> map) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(FileDescriptor fileDescriptor) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setScreenOnWhilePlaying(boolean z) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m69283a(C15172d c15172d, boolean z) {
        c15172d.anF = false;
        return false;
    }

    public C15172d(int i) {
        Object obj = new Object();
        this.any = obj;
        this.anF = false;
        this.aZr = true;
        synchronized (obj) {
            this.aZm = new KSVodPlayerWrapper(C15668m.m71585Yb());
        }
        String str = "KSMediaPlayer[" + i + "]";
        this.TAG = str;
        this.aZn = new a(this, str);
        m69286xK();
        setLooping(false);
        C14994c.m68254i(str, "create KwaiMediaPlayer");
    }

    /* JADX INFO: renamed from: bK */
    public final void m69289bK(boolean z) {
        this.aZr = z;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDisplay(SurfaceHolder surfaceHolder) {
        synchronized (this.any) {
            try {
                if (!this.anE) {
                    this.aZm.setDisplay(surfaceHolder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(String str) {
        setDataSource(str, (Map<String, String>) null);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: b */
    public final void mo64902b(@NonNull C14531b c14531b) {
        this.amC = c14531b;
        m69288a(c14531b.aKK);
        InterfaceC15174f interfaceC15174f = (InterfaceC15174f) ServiceProvider.get(InterfaceC15174f.class);
        if (!TextUtils.isEmpty(c14531b.manifest) && interfaceC15174f != null && interfaceC15174f.mo69296Ag()) {
            setDataSource(c14531b.manifest, (Map<String, String>) null);
        } else {
            setDataSource(c14531b.videoUrl, (Map<String, String>) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m69288a(C14530a c14530a) {
        if (this.aZm == null || c14530a == null) {
            return;
        }
        KSVodVideoContext kSVodVideoContext = new KSVodVideoContext();
        kSVodVideoContext.mVideoId = String.valueOf(c14530a.photoId);
        kSVodVideoContext.mClickTime = c14530a.clickTime;
        kSVodVideoContext.mExtra = c14530a.m67006IF();
        this.aZm.updateVideoContext(kSVodVideoContext);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    @TargetApi(14)
    public final void setSurface(Surface surface) {
        this.aZm.setSurface(surface);
    }

    private void setDataSource(String str, Map<String, String> map) {
        this.anz = str;
        this.aZm.setDataSource(str, (Map) null);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getDataSource() {
        return this.anz;
    }

    /* JADX INFO: renamed from: OG */
    private void m69278OG() {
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
        if (this.aZr) {
            Queue<C15172d> queue = aZq;
            if (!queue.contains(this)) {
                queue.offer(this);
            }
            int size = queue.size();
            if (size == 1) {
                C14994c.m68254i(this.TAG, "prepareAsync first");
                m69279OH();
                return true;
            }
            C14994c.m68254i(this.TAG, "prepareAsync pending size: " + size);
            return false;
        }
        m69279OH();
        return true;
    }

    /* JADX INFO: renamed from: OH */
    private void m69279OH() {
        C14994c.m68254i(this.TAG, "realPrepare hasCallPrepare: " + this.anF);
        if (this.anF) {
            return;
        }
        try {
            this.anF = true;
            int iPrepareAsync = this.aZm.prepareAsync();
            m69261OF();
            C14994c.m68254i(this.TAG, "realPrepare result: " + iPrepareAsync);
        } catch (IllegalStateException e) {
            C14994c.m68250e(this.TAG, "realPrepare failed ", e);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: xJ */
    public final boolean mo64904xJ() {
        C14994c.m68254i(this.TAG, "forcePrepareAsync");
        m69279OH();
        return true;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void start() {
        C14994c.m68254i(this.TAG, "start");
        this.aZm.start();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void stop() {
        this.aZm.stop();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void pause() {
        this.aZm.pause();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoWidth() {
        return this.aZm.getKwaiMediaPlayer().getVideoWidth();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoHeight() {
        return this.aZm.getKwaiMediaPlayer().getVideoHeight();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getCurrentPlayingUrl() {
        KSVodPlayerWrapper kSVodPlayerWrapper = this.aZm;
        return kSVodPlayerWrapper == null ? "" : kSVodPlayerWrapper.getCurrentPlayUrl();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isPlaying() {
        try {
            return this.aZm.isPlaying();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void seekTo(long j) {
        this.aZm.seekTo((int) j);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getCurrentPosition() {
        try {
            return this.aZm.getCurrentPosition();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getDuration() {
        try {
            return this.aZm.getDuration();
        } catch (IllegalStateException unused) {
            return 0L;
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void release() {
        Queue<C15172d> queue = aZq;
        boolean zRemove = queue.remove(this);
        C14994c.m68254i(this.TAG, "release remote player ret: " + zRemove + ", player list size: " + queue.size());
        this.anE = true;
        this.aZm.releaseAsync(new IKSVodPlayer.OnVodPlayerReleaseListener() { // from class: com.kwad.sdk.core.video.a.d.1
            public final void onPlayerRelease() {
                C14994c.m68254i(C15172d.this.TAG, "onPlayerRelease");
            }
        });
        try {
            m69278OG();
            resetListeners();
            m69287xL();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void reset() {
        this.anF = false;
        try {
            IKwaiMediaPlayer kwaiMediaPlayer = this.aZm.getKwaiMediaPlayer();
            if (kwaiMediaPlayer != null) {
                kwaiMediaPlayer.reset();
            }
        } catch (IllegalStateException unused) {
        }
        m69278OG();
        resetListeners();
        m69286xK();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setLooping(boolean z) {
        this.aZo = z;
        this.aZm.setLooping(z);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isLooping() {
        return this.aZo;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setVolume(float f, float f2) {
        this.aZm.setVolume(f, f2);
        AbstractC15168a.m69259o(f);
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getAudioSessionId() {
        return this.aZm.getKwaiMediaPlayer().getAudioSessionId();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setSpeed(float f) {
        this.aZm.setSpeed(f);
    }

    /* JADX INFO: renamed from: xK */
    private void m69286xK() {
        this.aZm.setOnPreparedListener(this.aZn);
        this.aZm.setBufferingUpdateListener(this.aZn);
        this.aZm.setOnEventListener(this.aZn);
        this.aZm.setVideoSizeChangedListener(this.aZn);
        this.aZm.setOnErrorListener(this.aZn);
    }

    /* JADX INFO: renamed from: xL */
    private void m69287xL() {
        this.aZm.setOnPreparedListener((IKSVodPlayer.OnPreparedListener) null);
        this.aZm.setBufferingUpdateListener((IKSVodPlayer.OnBufferingUpdateListener) null);
        this.aZm.setOnEventListener((IKSVodPlayer.OnEventListener) null);
        this.aZm.setVideoSizeChangedListener((IKSVodPlayer.OnVideoSizeChangedListener) null);
        this.aZm.setOnErrorListener((IKSVodPlayer.OnErrorListener) null);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.a.d$a */
    public static class a implements IKSVodPlayer.OnBufferingUpdateListener, IKSVodPlayer.OnErrorListener, IKSVodPlayer.OnEventListener, IKSVodPlayer.OnPreparedListener, IKSVodPlayer.OnVideoSizeChangedListener, IKSVodPlayer.OnVodPlayerReleaseListener {
        final String TAG;
        final WeakReference<C15172d> mWeakMediaPlayer;

        public a(C15172d c15172d, String str) {
            this.mWeakMediaPlayer = new WeakReference<>(c15172d);
            this.TAG = str;
        }

        /* JADX INFO: renamed from: OJ */
        private C15172d m69290OJ() {
            return this.mWeakMediaPlayer.get();
        }

        public final void onEvent(@KSVodConstants.KSVodPlayerEventType int i, int i2) {
            C14994c.m68254i(this.TAG, "onEvent, what: " + i);
            try {
                C15172d c15172dM69290OJ = m69290OJ();
                if (c15172dM69290OJ != null) {
                    if (i == 10100) {
                        c15172dM69290OJ.notifyOnSeekComplete();
                    } else {
                        if (i == 10101) {
                            c15172dM69290OJ.notifyOnCompletion();
                            return;
                        }
                        if (i == 10209) {
                            c15172dM69290OJ.m69280OI();
                        }
                        c15172dM69290OJ.notifyOnInfo(i, i2);
                    }
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }

        public final void onBufferingUpdate(int i) {
            C15172d c15172dM69290OJ = m69290OJ();
            if (c15172dM69290OJ != null) {
                c15172dM69290OJ.notifyOnBufferingUpdate(i);
            }
        }

        public final void onError(int i, int i2) {
            C15172d c15172dM69290OJ = m69290OJ();
            if (c15172dM69290OJ != null) {
                C15172d.m69283a(c15172dM69290OJ, false);
                c15172dM69290OJ.notifyOnError(i, i2);
            }
        }

        public final void onPrepared() {
            C14994c.m68254i(this.TAG, MessageID.onPrepared);
            C15172d c15172dM69290OJ = m69290OJ();
            if (c15172dM69290OJ != null) {
                c15172dM69290OJ.notifyOnPrepared();
            }
        }

        public final void onVideoSizeChanged(int i, int i2, int i3, int i4) {
            C14994c.m68254i(this.TAG, "onVideoSizeChanged width: " + i + ", height: " + i2 + ", sarNum:" + i3 + ", sarDen:" + i4);
            C15172d c15172dM69290OJ = m69290OJ();
            if (c15172dM69290OJ != null) {
                c15172dM69290OJ.m69260D(i, i2);
                c15172dM69290OJ.mSarNum = i3;
                c15172dM69290OJ.mSarDen = i4;
            }
        }

        public final void onPlayerRelease() {
            C14994c.m68254i(this.TAG, "onPlayerRelease");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: OI */
    public void m69280OI() {
        Iterator<C15172d> it = aZq.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = 0;
                break;
            } else if (it.next() == this) {
                break;
            } else {
                i++;
            }
        }
        C14994c.m68254i(this.TAG, "preloadNextPlayer next player index: " + i);
        int i2 = i + 1;
        if (i2 < aZq.size()) {
            C14994c.m68254i(this.TAG, "----------------preloadNextPlayer prepare next player----------------");
            for (int i3 = 0; i3 < i2; i3++) {
                aZq.poll();
            }
            Queue<C15172d> queue = aZq;
            C15172d c15172dPoll = queue.poll();
            queue.clear();
            if (c15172dPoll != null) {
                c15172dPoll.prepareAsync();
            } else {
                C14994c.m68254i(this.TAG, "----------------preloadNextPlayer prepareAsync next player is null----------------");
            }
        }
    }
}
