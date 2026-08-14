package com.byazt.hia;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.byazt.aju.C6995a;
import com.byazt.eyk.C7723a;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p427hz.C8194t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p545nl.C9151a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.ILiveListener;
import com.bykv.p828vk.component.ttvideo.ILivePlayer;
import com.bykv.p828vk.component.ttvideo.ILiveSettingBundle;
import com.bykv.p828vk.component.ttvideo.INetworkClient;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.VideoLiveManager;
import com.bykv.p828vk.component.ttvideo.log.LiveError;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hia.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, C5761cm.f21436c, 16})
public class C8133vf implements InterfaceC9804fj.vf, InterfaceC9641mj {

    /* JADX INFO: renamed from: cz */
    public long f35173cz;

    /* JADX INFO: renamed from: dt */
    public int f35174dt;

    /* JADX INFO: renamed from: fj */
    public boolean f35176fj;

    /* JADX INFO: renamed from: i */
    public int f35181i;

    /* JADX INFO: renamed from: mg */
    public volatile InterfaceC9639ju f35186mg;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f35187mj;

    /* JADX INFO: renamed from: p */
    public long f35190p;

    /* JADX INFO: renamed from: s */
    public JSONObject f35195s;

    /* JADX INFO: renamed from: t */
    public final Context f35196t;

    /* JADX INFO: renamed from: td */
    public SurfaceTexture f35197td;

    /* JADX INFO: renamed from: vf */
    public ILivePlayer f35199vf;

    /* JADX INFO: renamed from: w */
    public Handler f35200w;

    /* JADX INFO: renamed from: ww */
    public SurfaceHolder f35201ww;

    /* JADX INFO: renamed from: xj */
    public boolean f35202xj;

    /* JADX INFO: renamed from: a */
    public final List<WeakReference<InterfaceC9641mj.vf>> f35170a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: y */
    public AtomicBoolean f35203y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public AtomicBoolean f35178g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fo */
    public volatile boolean f35177fo = false;

    /* JADX INFO: renamed from: z */
    public volatile boolean f35205z = false;

    /* JADX INFO: renamed from: l */
    public volatile boolean f35184l = false;

    /* JADX INFO: renamed from: ju */
    public volatile boolean f35183ju = false;

    /* JADX INFO: renamed from: h */
    public volatile boolean f35180h = false;

    /* JADX INFO: renamed from: lg */
    public volatile boolean f35185lg = false;

    /* JADX INFO: renamed from: qa */
    public volatile boolean f35193qa = true;

    /* JADX INFO: renamed from: jq */
    public long f35182jq = 0;

    /* JADX INFO: renamed from: tn */
    public long f35198tn = 0;

    /* JADX INFO: renamed from: c */
    public final int f35171c = 0;

    /* JADX INFO: renamed from: ot */
    public int f35189ot = 0;

    /* JADX INFO: renamed from: cp */
    public long f35172cp = 0;

    /* JADX INFO: renamed from: e */
    public long f35175e = 0;

    /* JADX INFO: renamed from: pw */
    public volatile boolean f35192pw = false;

    /* JADX INFO: renamed from: yz */
    public volatile int f35204yz = 200;

    /* JADX INFO: renamed from: gn */
    public long f35179gn = 0;

    /* JADX INFO: renamed from: n */
    public final ArrayList<Runnable> f35188n = new ArrayList<>();

    /* JADX INFO: renamed from: r */
    public final Runnable f35194r = new Runnable() { // from class: com.byazt.hia.vf.1
        @Override // java.lang.Runnable
        public void run() {
            InterfaceC9641mj.vf vfVar;
            long currentPosition = C8133vf.this.getCurrentPosition();
            C8133vf.this.f35175e += (long) C8133vf.this.f35204yz;
            if (C8133vf.this.getVideoDuration() > 0 && C8133vf.this.f35179gn != currentPosition) {
                if (C6995a.m26876dt()) {
                    C7723a.m33731vf("TTLiveVideoPlayer", "run: lastCur = " + C8133vf.this.f35179gn + "  currentPosition=" + currentPosition);
                }
                C8133vf c8133vf = C8133vf.this;
                c8133vf.m36620vf(currentPosition, c8133vf.getVideoDuration());
            }
            C8133vf.this.f35179gn = currentPosition;
            if (C8133vf.this.getCurrentPosition() >= C8133vf.this.f35190p) {
                C8133vf.this.f35183ju = true;
                C8133vf.this.release();
                for (WeakReference weakReference : C8133vf.this.f35170a) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onCompletion(C8133vf.this);
                    }
                }
            }
            if (!C8133vf.this.f35183ju) {
                if (C8133vf.this.f35200w != null) {
                    C8133vf.this.f35200w.postDelayed(this, C8133vf.this.f35204yz);
                }
            } else {
                C8133vf c8133vf2 = C8133vf.this;
                c8133vf2.m36620vf(c8133vf2.getVideoDuration(), C8133vf.this.getVideoDuration());
            }
        }
    };

    /* JADX INFO: renamed from: po */
    public final ILiveListener f35191po = new ILiveListener() { // from class: com.byazt.hia.vf.7

        /* JADX INFO: renamed from: a */
        public boolean f35216a = false;

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onAbrSwitch(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onAudioRenderStall(int i) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onCacheFileCompletion() {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onReportALog(int i, String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onResolutionDegrade(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onSeiUpdate(String str) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onVideoRenderStall(int i) {
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onError(LiveError liveError) {
            InterfaceC9641mj.vf vfVar;
            if (liveError != null) {
                if (this.f35216a) {
                    return;
                }
                this.f35216a = true;
                C8194t c8194t = new C8194t(liveError.code, 0, liveError.getInfoJSON());
                for (WeakReference weakReference : C8133vf.this.f35170a) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onError(C8133vf.this, c8194t);
                    }
                }
            }
            C8133vf.this.f35193qa = true;
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onFirstFrame(boolean z) {
            InterfaceC9641mj.vf vfVar;
            InterfaceC9641mj.vf vfVar2;
            if (C8133vf.this.f35200w == null) {
                return;
            }
            C8133vf.this.f35192pw = true;
            C8133vf.this.f35200w.removeCallbacks(C8133vf.this.f35194r);
            if (C8133vf.this.f35190p > 0) {
                C8133vf.this.f35200w.postDelayed(C8133vf.this.f35194r, C8133vf.this.f35204yz);
            }
            C8133vf.this.f35193qa = false;
            if (z) {
                C8133vf.this.f35182jq = System.currentTimeMillis() - C8133vf.this.f35173cz;
                for (WeakReference weakReference : C8133vf.this.f35170a) {
                    if (weakReference != null && (vfVar2 = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        C8133vf c8133vf = C8133vf.this;
                        vfVar2.onRenderStart(c8133vf, c8133vf.f35182jq);
                    }
                }
                return;
            }
            C7723a.m33720a("TTLiveVideoPlayer", "onFirstFrame-> not first frame , isFirstFrame=".concat(String.valueOf(z)));
            for (WeakReference weakReference2 : C8133vf.this.f35170a) {
                if (weakReference2 != null && (vfVar = (InterfaceC9641mj.vf) weakReference2.get()) != null) {
                    vfVar.onBufferEnd(C8133vf.this, -1);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onStallStart() {
            InterfaceC9641mj.vf vfVar;
            if (C8133vf.this.f35200w == null) {
                return;
            }
            C8133vf.m36591cz(C8133vf.this);
            C8133vf.this.f35172cp = System.currentTimeMillis();
            C8133vf.this.f35200w.removeCallbacks(C8133vf.this.f35194r);
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onBufferStart(C8133vf.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onStallEnd() {
            InterfaceC9641mj.vf vfVar;
            if (C8133vf.this.f35200w == null) {
                return;
            }
            if (C8133vf.this.f35190p > 0) {
                C8133vf.this.f35200w.postDelayed(C8133vf.this.f35194r, C8133vf.this.f35204yz);
            }
            C8133vf.this.f35198tn += System.currentTimeMillis() - C8133vf.this.f35172cp;
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onBufferEnd(C8133vf.this, -1);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onCompletion() {
            InterfaceC9641mj.vf vfVar;
            if (C8133vf.this.f35200w == null) {
                return;
            }
            C8133vf.this.f35200w.removeCallbacks(C8133vf.this.f35194r);
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onBufferStart(C8133vf.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onPrepared() {
            InterfaceC9641mj.vf vfVar;
            C7723a.m33731vf("TTLiveVideoPlayer", "onPrepared.....");
            C8133vf.this.f35180h = true;
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onPrepared(C8133vf.this);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onVideoSizeChanged(int i, int i2) {
            InterfaceC9641mj.vf vfVar;
            C8133vf.this.f35174dt = i;
            C8133vf.this.f35181i = i2;
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onVideoSizeChanged(C8133vf.this, i, i2);
                }
            }
        }

        @Override // com.bykv.p828vk.component.ttvideo.ILiveListener
        public void onMonitorLog(JSONObject jSONObject, String str) {
            InterfaceC9641mj.vf vfVar;
            for (WeakReference weakReference : C8133vf.this.f35170a) {
                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                    vfVar.onMonitorLog(C8133vf.this, jSONObject, str);
                }
            }
        }
    };

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(long j) {
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
    }

    /* JADX INFO: renamed from: cz */
    public static /* synthetic */ int m36591cz(C8133vf c8133vf) {
        int i = c8133vf.f35189ot;
        c8133vf.f35189ot = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36620vf(long j, long j2) {
        InterfaceC9641mj.vf vfVar;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f35170a) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    public C8133vf(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        this.f35200w = null;
        this.f35187mj = false;
        this.f35190p = 0L;
        this.f35196t = context;
        this.f35195s = jSONObject;
        this.f35190p = j > 0 ? j * 1000 : -1L;
        if (looper != null) {
            this.f35200w = new HandlerC8813gn(looper, this);
            this.f35187mj = true;
        } else if (this.f35200w == null) {
            this.f35200w = ((InterfaceC9804fj) C9619dt.getService("thread_service")).obtainHandler(this, "tt-live-video-player");
        }
        m36624vf(z);
    }

    /* JADX INFO: renamed from: vf */
    private void m36624vf(final boolean z) {
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.hia.vf.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ILiveSettingBundle iLiveSettingBundle = new ILiveSettingBundle() { // from class: com.byazt.hia.vf.2.1
                            /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
                            /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
                            @Override // com.bykv.p828vk.component.ttvideo.ILiveSettingBundle
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public <T> T getSettingsValueForKey(String str, T t) {
                                Object objValueOf;
                                str.hashCode();
                                if (str.equals("live_enable_close_play_retry")) {
                                    if (t.getClass() == Integer.class) {
                                        objValueOf = Integer.valueOf("1");
                                    }
                                    return t.getClass() != Boolean.class ? (T) Boolean.TRUE : (T) objValueOf;
                                }
                                if (!str.equals("live_sdk_cancel_sdk_dns_fail_retry")) {
                                    return t;
                                }
                                objValueOf = t;
                                if (t.getClass() != Boolean.class) {
                                }
                            }
                        };
                        C8133vf c8133vf = C8133vf.this;
                        c8133vf.f35199vf = VideoLiveManager.newBuilder(c8133vf.f35196t).setProjectKey("pangle_ad_live").setNetworkClient(new vf()).setForceHttpDns(false).setForceTTNetHttpDns(false).setSettingsBundle(iLiveSettingBundle).setPlayerType(1).setListener(C8133vf.this.f35191po).build();
                        C8133vf.this.f35199vf.setIntOption(69, z ? 1 : 0);
                        C8133vf.this.f35199vf.setStringOption(72, C9151a.m42947vf(C8133vf.this.f35196t, null).getAbsolutePath() + "/pangle_live/");
                    } catch (Exception e) {
                        C7723a.m33725t("TTLiveVideoPlayer", e.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(InterfaceC9639ju interfaceC9639ju) {
        if (interfaceC9639ju == null) {
            return;
        }
        this.f35186mg = interfaceC9639ju;
        C7723a.m33731vf("TTLiveVideoPlayer", "setDataSource: model = " + interfaceC9639ju.getUrl());
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.sendEmptyMessage(107);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        this.f35189ot = 0;
        this.f35198tn = 0L;
        this.f35172cp = 0L;
        start(true, 0L, false);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, final long j, final boolean z2) {
        Handler handler;
        if (this.f35178g.get() && this.f35177fo && this.f35199vf != null) {
            this.f35175e = j;
            this.f35173cz = System.currentTimeMillis();
            setQuietPlay(z2);
            Handler handler2 = this.f35200w;
            if (handler2 != null) {
                handler2.sendEmptyMessage(100);
            }
            C8826qa.m41121a("TTLiveVideoPlayer", "TTLiveVideoPlayer...play......");
        } else {
            m36622vf(new Runnable() { // from class: com.byazt.hia.vf.3
                @Override // java.lang.Runnable
                public void run() {
                    C8133vf.this.f35175e = j;
                    C8133vf.this.f35173cz = System.currentTimeMillis();
                    C8133vf.this.setQuietPlay(z2);
                    if (C8133vf.this.f35200w != null) {
                        C8133vf.this.f35200w.sendEmptyMessage(100);
                    }
                }
            });
        }
        this.f35203y.set(true);
        if (!this.f35178g.get() || (handler = this.f35200w) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.byazt.hia.vf.4
            @Override // java.lang.Runnable
            public void run() {
                C8133vf.this.m36619vf();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m36619vf() {
        ArrayList<Runnable> arrayList = this.f35188n;
        if (arrayList != null && !arrayList.isEmpty()) {
            m36589a();
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m36622vf(Runnable runnable) {
        this.f35188n.add(runnable);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m36589a() {
        try {
            if (this.f35202xj) {
                return;
            }
            this.f35202xj = true;
            Iterator it = new ArrayList(this.f35188n).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.f35188n.clear();
            this.f35202xj = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.hia.vf.5
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9641mj.vf vfVar;
                    if (C8133vf.this.f35199vf == null || C8133vf.this.isPlaying()) {
                        return;
                    }
                    try {
                        C8133vf.this.f35199vf.play();
                        C8133vf c8133vf = C8133vf.this;
                        c8133vf.setQuietPlay(c8133vf.f35176fj);
                        for (WeakReference weakReference : C8133vf.this.f35170a) {
                            if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                                vfVar.onResume(C8133vf.this);
                            }
                        }
                    } catch (Throwable th) {
                        C7723a.m33732vf("TTLiveVideoPlayer", "play: catch exception", th);
                    }
                    C8133vf.this.f35193qa = false;
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(boolean z) {
        this.f35176fj = z;
        if (this.f35199vf != null) {
            C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...setQuietPlay......isMute=".concat(String.valueOf(z)));
            try {
                this.f35199vf.setMute(Boolean.valueOf(z));
            } catch (Throwable th) {
                C7723a.m33732vf("TTLiveVideoPlayer", "setMute: catch exception:", th);
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...pause......pause....currentPosition=" + getCurrentPosition());
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.removeCallbacks(this.f35194r);
            handler.sendEmptyMessage(101);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...stop......stop....currentPosition=" + getCurrentPosition());
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.removeCallbacks(this.f35194r);
            handler.sendEmptyMessage(105);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void reset() {
        m36594dt();
        Handler handler = this.f35200w;
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...reset......reset....");
        if (handler != null) {
            handler.removeCallbacks(this.f35194r);
            handler.sendEmptyMessage(102);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.removeCallbacks(this.f35194r);
            handler.sendEmptyMessage(103);
            m36609t();
        }
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...release......release....");
    }

    /* JADX INFO: renamed from: t */
    private void m36609t() {
        Handler handler = this.f35200w;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f35200w.post(new Runnable() { // from class: com.byazt.hia.vf.6
            @Override // java.lang.Runnable
            public void run() {
                if (C8133vf.this.f35200w == null || C8133vf.this.f35200w.getLooper() == null) {
                    return;
                }
                try {
                    C8133vf.this.f35197td = null;
                    C8133vf.this.f35201ww = null;
                    if (C8133vf.this.f35187mj) {
                        C8133vf.this.f35200w.removeCallbacksAndMessages(null);
                    } else {
                        ((InterfaceC9804fj) C9619dt.getService("thread_service")).recycleHandler(C8133vf.this.f35200w);
                    }
                    C8133vf.this.f35200w = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        return this.f35192pw;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(boolean z) {
        this.f35184l = z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.f35201ww = surfaceHolder;
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...SurfaceHolder......".concat(String.valueOf(surfaceHolder)));
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.obtainMessage(110, surfaceHolder).sendToTarget();
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(SurfaceTexture surfaceTexture) {
        this.f35197td = surfaceTexture;
        Handler handler = this.f35200w;
        if (handler != null) {
            handler.obtainMessage(111, surfaceTexture).sendToTarget();
        }
        C7723a.m33720a("TTLiveVideoPlayer", "setSurface...surface=");
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        C7723a.m33720a("TTLiveVideoPlayer", "TTLiveVideoPlayer...isCompleted......isComplete....=" + this.f35183ju);
        return this.f35183ju;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        return this.f35180h;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        return this.f35185lg;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        return this.f35174dt;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        return this.f35181i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        ILivePlayer iLivePlayer = this.f35199vf;
        if (iLivePlayer == null) {
            return false;
        }
        try {
            return iLivePlayer.isPlaying();
        } catch (Throwable th) {
            C7723a.m33732vf("TTLiveVideoPlayer", "isPlaying: catch exception:", th);
            return false;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        return this.f35193qa;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        return this.f35205z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        return this.f35198tn;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        return this.f35189ot;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        return this.f35190p;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        return this.f35175e;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        C7723a.m33731vf("TTLiveVideoPlayer", "setLoop: live is invalid ");
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        C7723a.m33731vf("TTLiveVideoPlayer", "isLooping: live is invalid ");
        return false;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f35170a) {
            if (weakReference != null && weakReference.get() == vfVar) {
                return;
            }
        }
        this.f35170a.add(new WeakReference<>(vfVar));
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        Iterator<WeakReference<InterfaceC9641mj.vf>> it = this.f35170a.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC9641mj.vf> next = it.next();
            if (next != null && next.get() == vfVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        this.f35204yz = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        return this.f35204yz;
    }

    /* JADX INFO: renamed from: dt */
    private void m36594dt() {
        this.f35177fo = false;
        this.f35183ju = false;
        this.f35180h = false;
        this.f35185lg = false;
        this.f35193qa = true;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        InterfaceC9641mj.vf vfVar;
        InterfaceC9641mj.vf vfVar2;
        try {
            switch (message.what) {
                case 100:
                    for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f35170a) {
                        if (weakReference != null && (vfVar = weakReference.get()) != null) {
                            vfVar.onStart(this);
                        }
                    }
                    play();
                    this.f35185lg = true;
                    return;
                case 101:
                    ILivePlayer iLivePlayer = this.f35199vf;
                    if (iLivePlayer != null) {
                        try {
                            iLivePlayer.stop();
                            for (WeakReference<InterfaceC9641mj.vf> weakReference2 : this.f35170a) {
                                if (weakReference2 != null && (vfVar2 = weakReference2.get()) != null) {
                                    vfVar2.onPause(this);
                                }
                                break;
                            }
                        } catch (Throwable th) {
                            C7723a.m33732vf("TTLiveVideoPlayer", "pause: catch exception:", th);
                        }
                        this.f35193qa = true;
                        return;
                    }
                    return;
                case 102:
                    ILivePlayer iLivePlayer2 = this.f35199vf;
                    if (iLivePlayer2 != null) {
                        try {
                            iLivePlayer2.reset();
                            break;
                        } catch (Throwable th2) {
                            C7723a.m33732vf("TTLiveVideoPlayer", "reset: catch exception:", th2);
                        }
                        this.f35193qa = true;
                        return;
                    }
                    return;
                case 103:
                    ILivePlayer iLivePlayer3 = this.f35199vf;
                    if (iLivePlayer3 != null) {
                        try {
                            iLivePlayer3.release();
                            break;
                        } catch (Throwable th3) {
                            C7723a.m33732vf("TTLiveVideoPlayer", "release: catch exception:", th3);
                        }
                        this.f35205z = true;
                        this.f35193qa = true;
                        return;
                    }
                    return;
                case 104:
                case 106:
                case 108:
                case 109:
                default:
                    return;
                case 105:
                    ILivePlayer iLivePlayer4 = this.f35199vf;
                    if (iLivePlayer4 != null) {
                        try {
                            iLivePlayer4.stop();
                            break;
                        } catch (Throwable th4) {
                            C7723a.m33732vf("TTLiveVideoPlayer", "stop: catch exception:", th4);
                        }
                        this.f35193qa = true;
                        return;
                    }
                    return;
                case 107:
                    if (this.f35199vf == null || this.f35186mg == null) {
                        return;
                    }
                    String url = this.f35186mg.getUrl();
                    m36623vf(url);
                    this.f35199vf.setStreamInfo(url);
                    this.f35177fo = true;
                    C7723a.m33731vf("TTLiveVideoPlayer", "set Datasource:" + this.f35177fo);
                    this.f35189ot = 0;
                    return;
                case 110:
                    ILivePlayer iLivePlayer5 = this.f35199vf;
                    if (iLivePlayer5 != null) {
                        SurfaceHolder surfaceHolder = (SurfaceHolder) message.obj;
                        iLivePlayer5.setSurfaceHolder(surfaceHolder);
                        this.f35199vf.setSurface(surfaceHolder.getSurface());
                        this.f35178g.set(true);
                        if (this.f35203y.get()) {
                            m36619vf();
                            return;
                        }
                        return;
                    }
                    return;
                case 111:
                    ILivePlayer iLivePlayer6 = this.f35199vf;
                    if (iLivePlayer6 != null) {
                        iLivePlayer6.setSurface(new Surface(this.f35197td));
                        this.f35178g.set(true);
                        if (this.f35203y.get()) {
                            m36619vf();
                            return;
                        }
                        return;
                    }
                    return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        e.getMessage();
    }

    /* JADX INFO: renamed from: vf */
    private void m36623vf(String str) {
        String str2 = LiveConfigKey.LOW;
        try {
            JSONObject jSONObject = this.f35195s;
            if (jSONObject == null) {
                return;
            }
            C7723a.m33731vf("TTLiveVideoPlayer", "live ".concat(String.valueOf(jSONObject)));
            int iOptInt = jSONObject.optInt("enable");
            String strOptString = jSONObject.optString("appids");
            if (iOptInt == 1 && !TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("common");
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("app_id");
                    C7723a.m33731vf("TTLiveVideoPlayer", "api ".concat(String.valueOf(strOptString2)));
                    if (strOptString.contains(strOptString2)) {
                        if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.UHD) != null) {
                            str2 = LiveConfigKey.UHD;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.HIGH) != null) {
                            str2 = LiveConfigKey.HIGH;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.STANDARD) != null) {
                            str2 = LiveConfigKey.STANDARD;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.LOW) == null) {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        C7723a.m33731vf("TTLiveVideoPlayer", "update reso:".concat(String.valueOf(str2)));
                        this.f35199vf.setStringOption(43, str2);
                    }
                }
            }
        } catch (Exception e) {
            C7723a.m33733vf("TTLiveVideoPlayer", "updateStream: catch exception:", e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.byazt.hia.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, C5761cm.f21436c, 303})
    public static class vf implements INetworkClient {

        /* JADX INFO: renamed from: vf */
        public final C7898l f35218vf;

        @Override // com.bykv.p828vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doPost(String str, String str2) {
            return null;
        }

        public vf() {
            C7898l.vf vfVarM34933a = C6995a.m26878t().m34933a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.f35218vf = vfVarM34933a.m34938vf(10L, timeUnit).m34936a(10L, timeUnit).m34937t(10L, timeUnit).m34944vf();
        }

        @Override // com.bykv.p828vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doRequest(String str, String str2) {
            String str3;
            String strMo34895a;
            String str4 = null;
            String string = null;
            JSONObject jSONObject = null;
            try {
                try {
                    AbstractC7901qa abstractC7901qaMo34890a = this.f35218vf.mo34934vf(new AbstractC7894h.vf().m34927vf(str).m34919a("host", str2).m34920a()).mo34890a();
                    if (abstractC7901qaMo34890a.mo34990dt()) {
                        strMo34895a = abstractC7901qaMo34890a.mo34997w().mo34895a();
                        try {
                            string = abstractC7901qaMo34890a.mo34992mj().toString();
                            jSONObject = new JSONObject(strMo34895a);
                        } catch (JSONException e) {
                            e = e;
                            String str5 = string;
                            str4 = strMo34895a;
                            str3 = str5;
                            return INetworkClient.Result.newBuilder().setBody(str4).setHeader(str3).setException(e).build();
                        }
                    } else {
                        strMo34895a = null;
                    }
                    return INetworkClient.Result.newBuilder().setResponse(jSONObject).setBody(strMo34895a).build();
                } catch (JSONException e2) {
                    e = e2;
                    str3 = null;
                }
            } catch (IOException e3) {
                return INetworkClient.Result.newBuilder().setException(e3).build();
            } catch (Exception e4) {
                return INetworkClient.Result.newBuilder().setException(e4).build();
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        return this.f35197td;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        return this.f35201ww;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        return "";
    }
}
