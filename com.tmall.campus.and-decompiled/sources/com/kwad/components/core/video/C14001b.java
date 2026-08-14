package com.kwad.components.core.video;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.video.p1038a.AbstractC13996a;
import com.kwad.components.core.video.p1038a.C13999d;
import com.kwad.components.core.video.p1038a.InterfaceC13998c;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.p1127a.C15172d;
import com.kwad.sdk.core.video.p1127a.C15173e;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.p1127a.p1128a.C15169a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15621i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.components.core.video.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14001b {
    private static boolean amw = false;
    private static final AtomicInteger amx = new AtomicInteger(0);
    private final String TAG;

    /* JADX INFO: renamed from: Uy */
    private final int f59409Uy;

    /* JADX INFO: renamed from: Vl */
    private volatile int f59410Vl;
    private long amA;
    private Runnable amB;
    private C14531b amC;
    private int amD;
    private List<InterfaceC15171c.d> amE;
    private final AtomicBoolean amF;
    private boolean amG;
    private boolean amH;
    private boolean amI;
    private volatile List<InterfaceC14011l> amJ;
    private volatile List<InterfaceC13998c> amK;
    private volatile List<InterfaceC15171c.e> amL;
    private final InterfaceC15171c.f amM;
    private InterfaceC15171c.e amN;
    private InterfaceC15171c.i amO;
    private InterfaceC15171c.b amP;
    private InterfaceC15171c.c amQ;
    private InterfaceC15171c.d amR;
    private InterfaceC15171c.a amS;
    private int ame;
    private int amf;
    private InterfaceC15171c amy;
    private int amz;

    /* JADX INFO: renamed from: jk */
    private Handler f59411jk;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private float mSpeed;
    private long mStartTime;

    /* JADX INFO: renamed from: com.kwad.components.core.video.b$a */
    public interface a {
        @WorkerThread
        void onReleaseSuccess();
    }

    public C14001b(@Nullable DetailVideoView detailVideoView) {
        this(detailVideoView, 0);
    }

    private C14001b(@Nullable DetailVideoView detailVideoView, int i) {
        this.f59410Vl = 0;
        this.f59411jk = new Handler(Looper.getMainLooper());
        this.mStartTime = 0L;
        this.amD = 0;
        this.amE = new CopyOnWriteArrayList();
        this.amF = new AtomicBoolean(false);
        this.amG = false;
        this.amH = false;
        this.amI = false;
        this.mSpeed = 1.0f;
        this.amJ = new CopyOnWriteArrayList();
        this.amK = new CopyOnWriteArrayList();
        this.amL = new CopyOnWriteArrayList();
        this.amM = new InterfaceC15171c.f() { // from class: com.kwad.components.core.video.b.1
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.f
            /* JADX INFO: renamed from: xt */
            public final void mo64869xt() {
                C14001b.this.f59410Vl = 1;
                C14001b c14001b = C14001b.this;
                c14001b.onPlayStateChanged(c14001b.f59410Vl);
            }
        };
        this.amN = new InterfaceC15171c.e() { // from class: com.kwad.components.core.video.b.4
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    C14994c.m68254i(C14001b.this.TAG, "onPrepared:" + C14001b.getStateString(C14001b.this.f59410Vl) + "->STATE_PREPARED");
                    C14001b.this.f59410Vl = 2;
                    C14001b c14001b = C14001b.this;
                    c14001b.onPlayStateChanged(c14001b.f59410Vl);
                    Iterator it = C14001b.this.amL.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC15171c.e) it.next()).mo59298a(C14001b.this.amy);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.amO = new InterfaceC15171c.i() { // from class: com.kwad.components.core.video.b.5
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.i
            /* JADX INFO: renamed from: n */
            public final void mo64070n(int i2, int i3) {
                if (C14001b.this.mDetailVideoView != null) {
                    C14001b.this.mDetailVideoView.adaptVideoSize(i2, i3);
                }
                C14994c.m68254i(C14001b.this.TAG, "onVideoSizeChanged ——> width：" + i2 + "， height：" + i3);
            }
        };
        this.amP = new InterfaceC15171c.b() { // from class: com.kwad.components.core.video.b.6
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.b
            /* JADX INFO: renamed from: tK */
            public final void mo64067tK() {
                C14001b.this.f59410Vl = 9;
                C14001b c14001b = C14001b.this;
                c14001b.onPlayStateChanged(c14001b.f59410Vl);
                C15169a.m69272fs("videoFinishPlay");
            }
        };
        this.amQ = new InterfaceC15171c.c() { // from class: com.kwad.components.core.video.b.7
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.c
            /* JADX INFO: renamed from: o */
            public final boolean mo64071o(int i2, int i3) {
                if (i2 == -38) {
                    return true;
                }
                C14001b.this.f59410Vl = -1;
                C14001b.this.ame = i2;
                C14001b.this.amf = i3;
                C14001b c14001b = C14001b.this;
                c14001b.onPlayStateChanged(c14001b.f59410Vl);
                C14994c.m68254i(C14001b.this.TAG, "onError ——> STATE_ERROR ———— what：" + i2 + ", extra: " + i3);
                return true;
            }
        };
        this.amR = new InterfaceC15171c.d() { // from class: com.kwad.components.core.video.b.8
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.d
            /* JADX INFO: renamed from: m */
            public final boolean mo64048m(int i2, int i3) {
                if (i2 == 3) {
                    C14001b.this.f59410Vl = 4;
                    C14001b c14001b = C14001b.this;
                    c14001b.onPlayStateChanged(c14001b.f59410Vl);
                    C14994c.m68254i(C14001b.this.TAG, "onInfo:" + C14001b.getStateString(C14001b.this.f59410Vl) + "->STATE_PLAYING, time: " + (System.currentTimeMillis() - C14001b.this.mStartTime));
                } else if (i2 == 701) {
                    if (C14001b.this.f59410Vl == 5 || C14001b.this.f59410Vl == 7) {
                        C14001b.this.f59410Vl = 7;
                        C14994c.m68254i(C14001b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                    } else {
                        C14001b.this.f59410Vl = 6;
                        C14994c.m68254i(C14001b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                    }
                    C14001b c14001b2 = C14001b.this;
                    c14001b2.onPlayStateChanged(c14001b2.f59410Vl);
                } else if (i2 == 702) {
                    if (C14001b.this.f59410Vl == 6) {
                        C14001b.this.f59410Vl = 4;
                        C14001b c14001b3 = C14001b.this;
                        c14001b3.onPlayStateChanged(c14001b3.f59410Vl);
                        C14994c.m68254i(C14001b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (C14001b.this.f59410Vl == 7) {
                        C14001b.this.f59410Vl = 5;
                        C14001b c14001b4 = C14001b.this;
                        c14001b4.onPlayStateChanged(c14001b4.f59410Vl);
                        C14994c.m68254i(C14001b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                    }
                } else if (i2 != 10001) {
                    if (i2 == 801) {
                        C14994c.m68254i(C14001b.this.TAG, "视频不能seekTo，为直播视频");
                    } else {
                        C14994c.m68254i(C14001b.this.TAG, "onInfo ——> what：" + i2);
                    }
                }
                C14001b c14001b5 = C14001b.this;
                c14001b5.m64862a(c14001b5.amy, i2, i3);
                return true;
            }
        };
        this.amS = new InterfaceC15171c.a() { // from class: com.kwad.components.core.video.b.9
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.a
            /* JADX INFO: renamed from: br */
            public final void mo64068br(int i2) {
                C14001b.this.amz = i2;
            }
        };
        this.mDetailVideoView = detailVideoView;
        if (detailVideoView != null) {
            this.mContext = detailVideoView.getContext().getApplicationContext();
        }
        this.f59409Uy = 0;
        String str = "DetailMediaPlayerImpl[0]";
        this.TAG = str;
        C14994c.m68254i(str, "create DetailMediaPlayerImpl");
    }

    public C14001b(@Nullable DetailVideoView detailVideoView, @NonNull AdTemplate adTemplate) {
        this(detailVideoView);
        this.mAdTemplate = adTemplate;
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        this.mDetailVideoView.setRadius(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: xm */
    public final InterfaceC15171c m64867xm() {
        return this.amy;
    }

    public final void setSurface(Surface surface) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.setSurface(surface);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m64858a(@NonNull C14531b c14531b, @NonNull DetailVideoView detailVideoView) {
        m64859a(c14531b, true, true, detailVideoView);
    }

    /* JADX INFO: renamed from: a */
    public final void m64859a(@NonNull C14531b c14531b, boolean z, boolean z2, @NonNull DetailVideoView detailVideoView) {
        Throwable th;
        C14006g c14006g;
        C14994c.m68254i(this.TAG, "initMediaPlayer enablePreLoad:" + z);
        if (c14531b == null || detailVideoView == null) {
            return;
        }
        C14969e.m68096Fs();
        InterfaceC15171c interfaceC15171cM69294a = null;
        if (m64854xs()) {
            try {
                c14006g = new C14006g(c14531b, this.mAdTemplate);
            } catch (Throwable th2) {
                th = th2;
                c14006g = null;
            }
            if (C14006g.isWaynePlayerReady()) {
                try {
                    C14994c.m68254i(this.TAG, "constructPlayer KwaiWaynePlayer");
                } catch (Throwable th3) {
                    th = th3;
                    ServiceProvider.reportSdkCaughtException(th);
                }
                interfaceC15171cM69294a = c14006g;
            }
        }
        if (interfaceC15171cM69294a == null) {
            interfaceC15171cM69294a = C15173e.m69294a(this.mContext, z, C14969e.m68096Fs(), C14969e.m68097Ft(), this.f59409Uy);
        }
        if (interfaceC15171cM69294a != null) {
            try {
                DetailVideoView detailVideoView2 = this.mDetailVideoView;
                if (detailVideoView2 != null) {
                    detailVideoView2.m64786ca(interfaceC15171cM69294a.getMediaPlayerType());
                }
                C14994c.m68254i(this.TAG, "initMediaPlayer " + interfaceC15171cM69294a.getClass().getName());
            } catch (Throwable th4) {
                C14994c.printStackTraceOnly(th4);
            }
        }
        interfaceC15171cM69294a.setLooping(false);
        m64825a(c14531b, z2, detailVideoView, interfaceC15171cM69294a);
    }

    /* JADX INFO: renamed from: a */
    private void m64825a(@NonNull C14531b c14531b, boolean z, @NonNull DetailVideoView detailVideoView, @NonNull InterfaceC15171c interfaceC15171c) {
        C14994c.m68254i(this.TAG, "initMediaPlayer " + this.amy);
        if (c14531b == null || detailVideoView == null || interfaceC15171c == null) {
            return;
        }
        if (this.mContext == null) {
            this.mContext = detailVideoView.getContext().getApplicationContext();
        }
        this.amG = z;
        this.amC = c14531b;
        AbstractC13996a abstractC13996aM64812a = C13999d.m64812a(c14531b.adTemplate, this.mAdTemplate, c14531b.videoUrl, interfaceC15171c.getMediaPlayerType(), this.amI);
        m64865c(abstractC13996aM64812a);
        m64822a(abstractC13996aM64812a);
        DetailVideoView detailVideoView2 = this.mDetailVideoView;
        if (detailVideoView2 != detailVideoView) {
            C14994c.m68254i(this.TAG, "initMediaPlayer videoView changed");
            if (detailVideoView2 != null) {
                detailVideoView2.setMediaPlayer(null);
                detailVideoView.setKeepScreenOn(detailVideoView2.getKeepScreenOn());
                detailVideoView2.setKeepScreenOn(false);
            }
            this.mDetailVideoView = detailVideoView;
        }
        detailVideoView.setMediaPlayer(this);
        if (this.amy != interfaceC15171c) {
            C14994c.m68254i(this.TAG, "initMediaPlayer mediaPlayer changed");
            InterfaceC15171c interfaceC15171c2 = this.amy;
            if (interfaceC15171c2 != null) {
                interfaceC15171c.setLooping(interfaceC15171c2.isLooping());
                m64851xo();
                this.amy.release();
            }
            this.amy = interfaceC15171c;
            reset();
            m64850xn();
            interfaceC15171c.setAudioStreamType(3);
        } else {
            C14994c.m68254i(this.TAG, "initMediaPlayer mediaPlayer not changed");
            reset();
            m64851xo();
            m64850xn();
        }
        this.amy.setSurface(detailVideoView.anc);
    }

    public final int getMediaPlayerType() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getMediaPlayerType();
        }
        return 0;
    }

    /* JADX INFO: renamed from: xn */
    private void m64850xn() {
        this.amy.mo69265a(this.amM);
        this.amy.mo69270b(this.amN);
        this.amy.mo69268a(this.amO);
        this.amy.mo69263a(this.amP);
        this.amy.mo69264a(this.amQ);
        this.amy.mo69271c(this.amR);
        this.amy.mo69262a(this.amS);
    }

    /* JADX INFO: renamed from: xo */
    private void m64851xo() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c == null) {
            return;
        }
        interfaceC15171c.mo69264a((InterfaceC15171c.c) null);
        this.amy.mo69263a((InterfaceC15171c.b) null);
        this.amy.mo69270b((InterfaceC15171c.e) null);
        this.amy.mo69268a((InterfaceC15171c.i) null);
        this.amy.mo69271c(null);
        this.amy.mo69266a((InterfaceC15171c.g) null);
        this.amy.mo69262a((InterfaceC15171c.a) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m64861a(InterfaceC15171c.e eVar) {
        this.amL.add(eVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m64860a(InterfaceC15171c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.amE.add(dVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m64864b(InterfaceC15171c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.amE.remove(dVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m64862a(InterfaceC15171c interfaceC15171c, int i, int i2) {
        Iterator<InterfaceC15171c.d> it = this.amE.iterator();
        while (it.hasNext()) {
            InterfaceC15171c.d next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.mo64048m(i, i2);
            }
        }
    }

    @Deprecated
    public final boolean isPreparing() {
        return this.f59410Vl == 1;
    }

    @Deprecated
    public final boolean isPrepared() {
        return this.f59410Vl == 2 || this.f59410Vl == 3 || this.f59410Vl == 5 || this.f59410Vl == 8 || this.f59410Vl == 9;
    }

    /* JADX INFO: renamed from: b */
    public final void m64863b(@NonNull C14531b c14531b) {
        try {
            if (!TextUtils.isEmpty(c14531b.videoUrl)) {
                C14994c.m68247d(this.TAG, "videoUrl=" + c14531b.videoUrl);
                this.amy.mo64902b(c14531b);
                return;
            }
            C14994c.m68249e(this.TAG, "videoUrl is null");
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    public final void prepareAsync() {
        m64831bf(false);
    }

    /* JADX INFO: renamed from: bf */
    private void m64831bf(final boolean z) {
        if (this.amy == null) {
            return;
        }
        C14994c.m68254i(this.TAG, "start prepareAsync");
        if (this.amG) {
            if (this.amF.compareAndSet(false, true)) {
                C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.b.10
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14994c.m68254i(C14001b.this.TAG, "prepareAsync now:" + C14001b.getStateString(C14001b.this.f59410Vl));
                        if (C14001b.this.amy == null) {
                            return;
                        }
                        try {
                            synchronized (C14001b.this.amy) {
                                C14001b.this.m64832bg(z);
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        try {
                            synchronized (C14001b.this.amF) {
                                C14001b.this.amF.notifyAll();
                            }
                        } catch (Exception e) {
                            C14994c.printStackTrace(e);
                        }
                    }
                });
                return;
            }
            return;
        }
        try {
            m64832bg(z);
        } catch (Throwable th) {
            if (getMediaPlayerType() != 2) {
                int i = this.amD;
                this.amD = i + 1;
                if (i <= 4) {
                    m64868xp();
                }
            }
            C14994c.m68254i(this.TAG, "prepareAsync Exception:" + getStateString(this.f59410Vl));
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bg */
    public void m64832bg(boolean z) {
        boolean zPrepareAsync;
        m64863b(this.amC);
        if (z) {
            zPrepareAsync = this.amy.mo64904xJ();
        } else {
            zPrepareAsync = this.amy.prepareAsync();
        }
        C14994c.m68254i(this.TAG, "prepareAsync forcePrepare: " + z + ", result: " + zPrepareAsync);
    }

    public final void start() {
        try {
            if (this.amy == null) {
                return;
            }
            C14994c.m68254i(this.TAG, "start state: " + getStateString(this.f59410Vl));
            m64830bZ(0);
            if (this.f59410Vl == 0) {
                C14994c.m68254i(this.TAG, "start still not prepared well forcePrepare");
                m64831bf(true);
                return;
            }
            if (this.f59410Vl != 2 && this.f59410Vl != 9) {
                if (this.f59410Vl == 3) {
                    this.amy.start();
                    return;
                } else {
                    if (this.f59410Vl == 5) {
                        resume();
                        return;
                    }
                    return;
                }
            }
            this.mStartTime = System.currentTimeMillis();
            if (this.amA != 0) {
                this.amy.seekTo((int) r5);
            }
            this.amy.start();
            C15169a.m69272fs("videoStartPlay");
            C14994c.m68254i(this.TAG, "start:" + getStateString(this.f59410Vl) + "->STATE_STARTED");
            C14531b c14531b = this.amC;
            if (c14531b != null && c14531b.videoPlayerStatus != null) {
                if (this.f59410Vl == 2) {
                    if (this.amC.videoPlayerStatus.mVideoPlayerType == 0) {
                        setPlayType(1);
                    } else {
                        setPlayType(3);
                    }
                } else if (this.f59410Vl == 9) {
                    setPlayType(3);
                }
            }
            this.f59410Vl = 3;
            onPlayStateChanged(this.f59410Vl);
            m64852xq();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void start(long j) {
        this.amA = j;
        start();
    }

    private void setPlayType(int i) {
        VideoPlayerStatus videoPlayerStatus;
        C14531b c14531b = this.amC;
        if (c14531b == null || (videoPlayerStatus = c14531b.videoPlayerStatus) == null) {
            return;
        }
        videoPlayerStatus.mVideoPlayerType = i;
    }

    public final void restart() {
        if (this.amy != null && this.f59410Vl == 9) {
            start();
        }
        setPlayType(3);
    }

    public final void complete() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.pause();
            this.amy.seekTo(0L);
        }
        if (this.f59410Vl != 9) {
            this.f59410Vl = 9;
            onPlayStateChanged(this.f59410Vl);
            C15169a.m69272fs("videoFinishPlay");
        }
    }

    /* JADX INFO: renamed from: xp */
    public final void m64868xp() {
        if (this.amy == null) {
            C14994c.m68256w("resetAndPlay", "mMediaPlayer is null");
            return;
        }
        if (this.f59410Vl == 2 || this.f59410Vl == 3 || this.f59410Vl == 4 || this.f59410Vl == 5) {
            C14994c.m68256w("resetAndPlay", "can not resetAndPlay in state:");
            return;
        }
        reset();
        m64851xo();
        m64850xn();
        prepareAsync();
    }

    public final void resume() {
        try {
            if (this.amy == null) {
                C14994c.m68249e(this.TAG, "resume but mMediaPlayer is null");
                return;
            }
            C14994c.m68254i(this.TAG, "resume state: " + getStateString(this.f59410Vl));
            if (this.f59410Vl != 2 && this.f59410Vl != 3 && this.f59410Vl != 0) {
                if (this.f59410Vl == 5) {
                    this.amy.start();
                    C14994c.m68254i(this.TAG, "resume:" + getStateString(this.f59410Vl) + "->STATE_PLAYING");
                    this.f59410Vl = 4;
                    onPlayStateChanged(this.f59410Vl);
                    setPlayType(2);
                    C15169a.m69272fs("videoResumePlay");
                    return;
                }
                if (this.f59410Vl == 7) {
                    this.amy.start();
                    C14994c.m68254i(this.TAG, "resume:" + getStateString(this.f59410Vl) + "->STATE_BUFFERING_PLAYING");
                    this.f59410Vl = 6;
                    onPlayStateChanged(this.f59410Vl);
                    return;
                }
                if (this.f59410Vl == 9) {
                    start();
                    return;
                }
                if (this.f59410Vl != 1) {
                    C14994c.m68256w(this.TAG, "resume: " + getStateString(this.f59410Vl) + " 此时不能调用resume()方法.");
                    return;
                }
                return;
            }
            C14994c.m68254i(this.TAG, "resume:" + getStateString(this.f59410Vl) + "->start()");
            start();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void stopAndPrepareAsync() {
        C14994c.m68254i(this.TAG, "stopAndPrepareAsync state: " + getStateString(this.f59410Vl));
        if (this.f59410Vl == 1 || this.f59410Vl == 2) {
            return;
        }
        if (this.f59410Vl == 3 || this.f59410Vl == 4 || this.f59410Vl == 5 || this.f59410Vl == 6 || this.f59410Vl == 7 || this.f59410Vl == 8 || this.f59410Vl == 9) {
            try {
                this.amy.stop();
                this.f59410Vl = 8;
                onPlayStateChanged(this.f59410Vl);
                prepareAsync();
                return;
            } catch (Exception unused) {
            }
        }
        release();
    }

    private void reset() {
        C14994c.m68254i(this.TAG, "reset:" + getStateString(this.f59410Vl) + "->STATE_IDLE");
        m64830bZ(1);
        this.amy.reset();
        this.f59410Vl = 0;
    }

    public final boolean isPlaying() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.isPlaying();
        }
        return false;
    }

    public final boolean pause() {
        boolean z;
        C14994c.m68254i(this.TAG, "pause mCurrentState: " + getStateString(this.f59410Vl));
        if (this.f59410Vl == 4) {
            this.amy.pause();
            C14994c.m68254i(this.TAG, "pause STATE_PLAYING->STATE_PAUSED");
            this.f59410Vl = 5;
            onPlayStateChanged(this.f59410Vl);
            C15169a.m69272fs("videoPausePlay");
            z = true;
        } else {
            z = false;
        }
        if (this.f59410Vl == 6) {
            this.amy.pause();
            C14994c.m68254i(this.TAG, "pause STATE_BUFFERING_PLAYING->STATE_PAUSED");
            this.f59410Vl = 7;
            onPlayStateChanged(this.f59410Vl);
            z = true;
        }
        if (this.f59410Vl == 3) {
            this.amy.pause();
            C14994c.m68254i(this.TAG, "pause STATE_STARTED->STATE_PAUSED");
            this.f59410Vl = 5;
            onPlayStateChanged(this.f59410Vl);
            C15169a.m69272fs("videoPausePlay");
            z = true;
        }
        if (this.f59410Vl != 9 || !this.amy.isLooping()) {
            return z;
        }
        this.amy.pause();
        C14994c.m68254i(this.TAG, "pause " + getStateString(this.f59410Vl) + "->STATE_PAUSED");
        this.f59410Vl = 5;
        onPlayStateChanged(this.f59410Vl);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m64856a(final a aVar, boolean z) {
        if (this.amy == null) {
            return;
        }
        C14994c.m68254i(this.TAG, "release:" + getStateString(this.f59410Vl) + "->STATE_IDLE");
        setKeepScreenOn(false);
        this.f59411jk.removeCallbacksAndMessages(null);
        m64853xr();
        m64851xo();
        this.mDetailVideoView = null;
        final InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            if (z) {
                C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.b.11
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14001b.this.m64826a(interfaceC15171c, aVar);
                    }
                });
            } else {
                m64826a(interfaceC15171c, aVar);
            }
            this.amy = null;
        }
        this.f59410Vl = 0;
        this.amD = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m64826a(InterfaceC15171c interfaceC15171c, a aVar) {
        if (interfaceC15171c == null) {
            return;
        }
        C14994c.m68254i(this.TAG, "releaseMediaPlayer:" + getStateString(this.f59410Vl) + "->STATE_IDLE");
        try {
            m64830bZ(2);
            interfaceC15171c.release();
            if (aVar != null) {
                aVar.onReleaseSuccess();
            }
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m64855a(a aVar) {
        m64856a(aVar, true);
    }

    public final void release() {
        m64855a((a) null);
    }

    public final void releaseAsync() {
        m64856a((a) null, true);
    }

    public final void seekTo(long j) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.seekTo(j);
        }
    }

    public final void setVolume(float f, float f2) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c == null) {
            return;
        }
        try {
            interfaceC15171c.setVolume(f, f2);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    public final void setAudioEnabled(boolean z) {
        if (z) {
            setVolume(1.0f, 1.0f);
        } else {
            setVolume(0.0f, 0.0f);
        }
    }

    public final void setSpeed(float f) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c == null) {
            return;
        }
        if (f > 0.0f) {
            this.mSpeed = f;
        }
        interfaceC15171c.setSpeed(f);
    }

    public final int getVideoWidth() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getVideoWidth();
        }
        return 0;
    }

    public final int getVideoHeight() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getVideoHeight();
        }
        return 0;
    }

    public final long getDuration() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getDuration();
        }
        return 0L;
    }

    public final long getPlayDuration() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getCurrentPosition();
        }
        return 0L;
    }

    public final long getCurrentPosition() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getCurrentPosition();
        }
        return 0L;
    }

    public final int getBufferPercentage() {
        return this.amz;
    }

    /* JADX INFO: renamed from: c */
    public final void m64865c(InterfaceC14011l interfaceC14011l) {
        this.amJ.add(interfaceC14011l);
    }

    /* JADX INFO: renamed from: a */
    private void m64822a(InterfaceC13998c interfaceC13998c) {
        this.amK.add(interfaceC13998c);
    }

    /* JADX INFO: renamed from: d */
    public final void m64866d(InterfaceC14011l interfaceC14011l) {
        this.amJ.remove(interfaceC14011l);
    }

    public final void clear() {
        this.amJ.clear();
        this.amK.clear();
    }

    public final void onPlayStateChanged(final int i) {
        if (this.amJ == null) {
            return;
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                for (InterfaceC14011l interfaceC14011l : C14001b.this.amJ) {
                    switch (i) {
                        case -1:
                            C14001b.this.setKeepScreenOn(false);
                            C14001b.this.m64853xr();
                            interfaceC14011l.onMediaPlayError(C14001b.this.ame, C14001b.this.amf);
                            break;
                        case 1:
                            interfaceC14011l.onMediaPreparing();
                            break;
                        case 2:
                            interfaceC14011l.onMediaPrepared();
                            break;
                        case 3:
                            C14001b.this.setKeepScreenOn(true);
                            interfaceC14011l.onMediaPlayStart();
                            break;
                        case 4:
                            C14001b.this.setKeepScreenOn(true);
                            interfaceC14011l.onMediaPlaying();
                            break;
                        case 5:
                            C14001b.this.setKeepScreenOn(false);
                            interfaceC14011l.onMediaPlayPaused();
                            break;
                        case 6:
                            interfaceC14011l.onVideoPlayBufferingPlaying();
                            break;
                        case 7:
                            interfaceC14011l.onVideoPlayBufferingPaused();
                            break;
                        case 9:
                            if (C14001b.this.amy != null && !C14001b.this.amy.isLooping()) {
                                C14001b.this.setKeepScreenOn(false);
                                C14001b.this.m64853xr();
                            }
                            interfaceC14011l.onMediaPlayCompleted();
                            break;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: bZ */
    private void m64830bZ(int i) {
        for (InterfaceC13998c interfaceC13998c : this.amK) {
            if (i == 0) {
                interfaceC13998c.onStart();
            } else if (i == 1) {
                interfaceC13998c.onReset();
            } else if (i == 2) {
                try {
                    interfaceC13998c.onRelease();
                } catch (Exception e) {
                    C14994c.printStackTrace(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeepScreenOn(boolean z) {
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setKeepScreenOn(z);
        }
    }

    /* JADX INFO: renamed from: xq */
    private void m64852xq() {
        m64853xr();
        if (this.amB == null) {
            this.amB = new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.b.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14001b.this.m64849xk();
                    if (C14001b.this.amB != null) {
                        C14001b.this.f59411jk.postDelayed(C14001b.this.amB, (long) (500.0f / C14001b.this.mSpeed));
                    }
                }
            };
        }
        this.f59411jk.post(this.amB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xr */
    public void m64853xr() {
        Runnable runnable = this.amB;
        if (runnable != null) {
            this.f59411jk.removeCallbacks(runnable);
            this.amB = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xk */
    public void m64849xk() {
        long currentPosition = getCurrentPosition();
        long duration = getDuration();
        if (this.amJ != null) {
            Iterator<InterfaceC14011l> it = this.amJ.iterator();
            while (it.hasNext()) {
                it.next().onMediaPlayProgress(duration, currentPosition);
            }
        }
    }

    public static String getStateString(int i) {
        switch (i) {
            case -1:
                return "STATE_ERROR";
            case 0:
                return "STATE_IDLE";
            case 1:
                return "STATE_PREPARING";
            case 2:
                return "STATE_PREPARED";
            case 3:
                return "STATE_STARTED";
            case 4:
                return "STATE_PLAYING";
            case 5:
                return "STATE_PAUSED";
            case 6:
                return "STATE_BUFFERING_PLAYING";
            case 7:
                return "STATE_BUFFERING_PAUSED";
            case 8:
                return "PLAYER_STATE_STOPPED";
            case 9:
                return "STATE_COMPLETED";
            default:
                return "STATE_UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m64857a(C14530a c14530a) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c instanceof C15172d) {
            ((C15172d) interfaceC15171c).m69288a(c14530a);
        }
    }

    public final String getCurrentPlayingUrl() {
        InterfaceC15171c interfaceC15171c = this.amy;
        return interfaceC15171c == null ? "" : interfaceC15171c.getCurrentPlayingUrl();
    }

    public final void setIsAlphaVideoPlayer(boolean z) {
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setIsAlphaVideoView(z);
        }
        this.amH = z;
    }

    public final boolean getAlphaVideoValid() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c instanceof C14006g;
        }
        return false;
    }

    public final void setClickCoordForOpaque(float f, float f2) {
        try {
            InterfaceC15171c interfaceC15171c = this.amy;
            if (interfaceC15171c == null || !(interfaceC15171c instanceof C14006g)) {
                return;
            }
            ((C14006g) interfaceC15171c).setClickCoordForOpaque(f, f2);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: xs */
    private boolean m64854xs() {
        if (this.amH && ((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue()) {
            return true;
        }
        return ((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() && ((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue();
    }

    public final void setTKPlayer() {
        this.amI = true;
    }
}
