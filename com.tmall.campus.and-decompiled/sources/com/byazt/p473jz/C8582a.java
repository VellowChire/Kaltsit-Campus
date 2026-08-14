package com.byazt.p473jz;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.aju.C6995a;
import com.byazt.eyk.C7723a;
import com.byazt.p427hz.C8194t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.SeekCompletionListener;
import com.bykv.p828vk.component.ttvideo.TTVideoEngine;
import com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback;
import com.bykv.p828vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.p828vk.component.ttvideo.player.TTPlayerClient;
import com.bykv.p828vk.component.ttvideo.playerwrapper.MediaPlayerWrapper;
import com.bykv.p828vk.component.ttvideo.utils.Error;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 711, 63})
public class C8582a implements InterfaceC9804fj.vf, InterfaceC9641mj {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f38005vf = false;

    /* JADX INFO: renamed from: a */
    public TTVideoEngine f38006a;

    /* JADX INFO: renamed from: c */
    public int f38007c;

    /* JADX INFO: renamed from: cp */
    public SurfaceHolder f38008cp;

    /* JADX INFO: renamed from: e */
    public volatile Handler f38011e;

    /* JADX INFO: renamed from: fo */
    public long f38012fo;

    /* JADX INFO: renamed from: gn */
    public boolean f38014gn;

    /* JADX INFO: renamed from: ot */
    public SurfaceTexture f38023ot;

    /* JADX INFO: renamed from: tn */
    public int f38029tn;

    /* JADX INFO: renamed from: t */
    public boolean f38027t = false;

    /* JADX INFO: renamed from: dt */
    public boolean f38010dt = false;

    /* JADX INFO: renamed from: i */
    public boolean f38016i = false;

    /* JADX INFO: renamed from: w */
    public boolean f38030w = false;

    /* JADX INFO: renamed from: mj */
    public boolean f38022mj = false;

    /* JADX INFO: renamed from: y */
    public boolean f38032y = false;

    /* JADX INFO: renamed from: g */
    public boolean f38013g = false;

    /* JADX INFO: renamed from: z */
    public long f38034z = 0;

    /* JADX INFO: renamed from: l */
    public long f38019l = 0;

    /* JADX INFO: renamed from: ju */
    public long f38018ju = 0;

    /* JADX INFO: renamed from: h */
    public int f38015h = 0;

    /* JADX INFO: renamed from: lg */
    public int f38020lg = 0;

    /* JADX INFO: renamed from: qa */
    public boolean f38026qa = false;

    /* JADX INFO: renamed from: cz */
    public AtomicBoolean f38009cz = new AtomicBoolean(false);

    /* JADX INFO: renamed from: jq */
    public AtomicBoolean f38017jq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final List<WeakReference<InterfaceC9641mj.vf>> f38024p = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: pw */
    public volatile boolean f38025pw = false;

    /* JADX INFO: renamed from: ww */
    public volatile int f38031ww = 200;

    /* JADX INFO: renamed from: td */
    public long f38028td = 0;

    /* JADX INFO: renamed from: yz */
    public Runnable f38033yz = new Runnable() { // from class: com.byazt.jz.a.1
        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = C8582a.this.getCurrentPosition();
            if (C8582a.this.getVideoDuration() > 0) {
                if (C8582a.this.f38028td != currentPosition) {
                    if (C6995a.m26876dt()) {
                        C7723a.m33733vf("CSJ_VIDEO_TTVideo", "run: lastCur = ", Long.valueOf(C8582a.this.f38028td), "  curPosition=", Long.valueOf(currentPosition));
                    }
                    C8582a c8582a = C8582a.this;
                    c8582a.m39715vf(currentPosition, c8582a.getVideoDuration());
                }
                C8582a.this.f38028td = currentPosition;
            }
            if (!C8582a.this.f38030w) {
                if (C8582a.this.f38011e != null) {
                    C8582a.this.f38011e.postDelayed(this, C8582a.this.f38031ww);
                }
            } else {
                C8582a c8582a2 = C8582a.this;
                c8582a2.m39715vf(c8582a2.getVideoDuration(), C8582a.this.getVideoDuration());
            }
        }
    };

    /* JADX INFO: renamed from: mg */
    public final ArrayList<Runnable> f38021mg = new ArrayList<>();

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39715vf(long j, long j2) {
        InterfaceC9641mj.vf vfVar;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f38024p) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    public C8582a(Context context, String str) {
        m39717vf(context, "vd_".concat(String.valueOf(str)), (Looper) null);
    }

    /* JADX INFO: renamed from: vf */
    private void m39717vf(Context context, String str, Looper looper) {
        this.f38006a = C8583vf.m39726vf(context);
        if (looper != null) {
            this.f38011e = new HandlerC8813gn(looper, this);
            this.f38025pw = true;
        } else if (this.f38011e == null) {
            this.f38011e = ((InterfaceC9804fj) C9619dt.getService("thread_service")).obtainHandler(this, "csj_".concat(String.valueOf(str)));
        }
        m39722w();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(final SurfaceHolder surfaceHolder) {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "setDisplay:  SurfaceView");
        setSurfaceValid(true);
        this.f38008cp = surfaceHolder;
        m39688a(new Runnable() { // from class: com.byazt.jz.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (C8582a.this.f38011e != null) {
                    C8582a.this.f38011e.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(final SurfaceTexture surfaceTexture) {
        setSurfaceValid(true);
        this.f38023ot = surfaceTexture;
        m39688a(new Runnable() { // from class: com.byazt.jz.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (C8582a.this.f38011e != null) {
                    C8582a.this.f38011e.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        return this.f38030w;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        return this.f38022mj;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        return this.f38032y;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(InterfaceC9639ju interfaceC9639ju) {
        this.f38006a.setDirectUrlUseDataLoader(interfaceC9639ju.getUrl(), interfaceC9639ju.getFileNameKey(), (String) null, interfaceC9639ju.getCacheParentDir());
        this.f38027t = true;
        this.f38020lg = 0;
        C7723a.m33733vf("CSJ_VIDEO_TTVideo", "TTVideoPlayer setDirectUrlUseDataLoader:  url =", interfaceC9639ju.getUrl(), " isH265=", Boolean.valueOf(interfaceC9639ju.isH265()), " presize=", Integer.valueOf(interfaceC9639ju.getPreloadSize()), " path=", interfaceC9639ju.getCacheParentDir(), " fileName =", interfaceC9639ju.getFileNameKey());
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        TTVideoEngine tTVideoEngine = this.f38006a;
        boolean zIsMute = tTVideoEngine != null ? tTVideoEngine.isMute() : false;
        this.f38020lg = 0;
        this.f38019l = 0L;
        this.f38018ju = 0L;
        this.f38030w = false;
        start(true, 0L, zIsMute);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, long j, boolean z2) {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "start: firstSeek:" + j + " first:" + z + " quiet:" + z2);
        if (this.f38011e != null) {
            this.f38011e.postDelayed(this.f38033yz, this.f38031ww);
        }
        this.f38012fo = System.currentTimeMillis();
        this.f38006a.setStartTime((int) j);
        this.f38006a.setIsMute(z2);
        if (this.f38017jq.get() && this.f38027t) {
            m39687a();
        } else {
            C7723a.m33733vf("CSJ_VIDEO_TTVideo", "seekTo: ", "Can not exec play, please exec setDataSource && setSurface before seek");
            m39719vf(new Runnable() { // from class: com.byazt.jz.a.6
                @Override // java.lang.Runnable
                public void run() {
                    C8582a.this.m39687a();
                }
            });
        }
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "start:end");
        this.f38009cz.set(true);
        if (!this.f38017jq.get() || this.f38011e == null) {
            return;
        }
        this.f38011e.post(new Runnable() { // from class: com.byazt.jz.a.7
            @Override // java.lang.Runnable
            public void run() {
                C8582a.this.m39694dt();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m39687a() {
        InterfaceC9641mj.vf vfVar;
        this.f38032y = true;
        this.f38010dt = true;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f38024p) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onStart(this);
            }
        }
        if (this.f38011e != null) {
            this.f38011e.sendEmptyMessage(100);
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m39719vf(Runnable runnable) {
        this.f38021mg.add(runnable);
    }

    /* JADX INFO: renamed from: t */
    private void m39709t() {
        if (this.f38014gn) {
            return;
        }
        this.f38014gn = true;
        Iterator it = new ArrayList(this.f38021mg).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f38021mg.clear();
        this.f38014gn = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m39694dt() {
        ArrayList<Runnable> arrayList = this.f38021mg;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m39709t();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "play: ");
        Handler handler = this.f38011e;
        if (handler != null) {
            handler.postDelayed(this.f38033yz, this.f38031ww);
            handler.post(new Runnable() { // from class: com.byazt.jz.a.8
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9641mj.vf vfVar;
                    try {
                        if (C8582a.this.f38006a != null) {
                            C8582a.this.f38006a.play();
                            for (WeakReference weakReference : C8582a.this.f38024p) {
                                if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                                    vfVar.onResume(C8582a.this);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C7723a.m33732vf("CSJ_VIDEO_TTVideo", "play: catch exception:", th);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "stop: ");
        if (this.f38011e != null) {
            this.f38011e.sendEmptyMessage(105);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        InterfaceC9641mj.vf vfVar;
        InterfaceC9641mj.vf vfVar2;
        int i = message.what;
        try {
            if (i == 105) {
                TTVideoEngine tTVideoEngine = this.f38006a;
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                    return;
                }
                return;
            }
            if (i == 110) {
                TTVideoEngine tTVideoEngine2 = this.f38006a;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setSurfaceHolder((SurfaceHolder) message.obj);
                    this.f38017jq.set(true);
                    if (this.f38009cz.get()) {
                        m39694dt();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 111) {
                switch (i) {
                    case 100:
                        TTVideoEngine tTVideoEngine3 = this.f38006a;
                        if (tTVideoEngine3 != null) {
                            tTVideoEngine3.play();
                        }
                        break;
                    case 101:
                        if (this.f38006a != null && this.f38011e != null) {
                            this.f38006a.pause();
                            for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f38024p) {
                                if (weakReference != null && (vfVar = weakReference.get()) != null) {
                                    vfVar.onPause(this);
                                }
                            }
                            this.f38011e.removeCallbacks(this.f38033yz);
                        }
                        break;
                    case 102:
                        m39704mj();
                        break;
                    case 103:
                        TTVideoEngine tTVideoEngine4 = this.f38006a;
                        if (tTVideoEngine4 != null) {
                            tTVideoEngine4.release();
                        }
                        this.f38016i = true;
                        for (WeakReference<InterfaceC9641mj.vf> weakReference2 : this.f38024p) {
                            if (weakReference2 != null && (vfVar2 = weakReference2.get()) != null) {
                                vfVar2.onRelease(this);
                            }
                        }
                        break;
                }
                return;
            }
            if (this.f38006a != null) {
                SurfaceTexture surfaceTexture = (SurfaceTexture) message.obj;
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "setSurface: TextureView ");
                this.f38006a.setSurface(new Surface(surfaceTexture));
                this.f38017jq.set(true);
                if (this.f38009cz.get()) {
                    m39694dt();
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39688a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!this.f38016i) {
            runnable.run();
        } else {
            m39719vf(runnable);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void reset() {
        m39688a(new Runnable() { // from class: com.byazt.jz.a.9
            @Override // java.lang.Runnable
            public void run() {
                if (C8582a.this.f38011e != null) {
                    C8582a.this.f38011e.sendEmptyMessage(102);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "pause: ");
        Handler handler = this.f38011e;
        if (handler != null) {
            handler.removeMessages(100);
            handler.sendEmptyMessage(101);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(long j) {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "seekTo: ");
        if (this.f38010dt) {
            this.f38006a.seekTo((int) j, new SeekCompletionListener() { // from class: com.byazt.jz.a.10
                @Override // com.bykv.p828vk.component.ttvideo.SeekCompletionListener
                public void onCompletion(boolean z) {
                    InterfaceC9641mj.vf vfVar;
                    for (WeakReference weakReference : C8582a.this.f38024p) {
                        if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                            vfVar.onSeekCompletion(C8582a.this, z);
                        }
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        return this.f38026qa;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(boolean z) {
        this.f38013g = z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        return this.f38006a.getDuration();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        try {
            return this.f38006a.getCurrentPlaybackTime();
        } catch (Throwable th) {
            C7723a.m33719a(th.getMessage());
            return 0L;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        this.f38006a.setLooping(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        return this.f38006a.isLooping();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f38024p) {
            if (weakReference != null && weakReference.get() == vfVar) {
                return;
            }
        }
        this.f38024p.add(new WeakReference<>(vfVar));
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        Iterator<WeakReference<InterfaceC9641mj.vf>> it = this.f38024p.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC9641mj.vf> next = it.next();
            if (next != null && next.get() == vfVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        this.f38031ww = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        return this.f38031ww;
    }

    /* JADX INFO: renamed from: i */
    private void m39698i() {
        ArrayList<Runnable> arrayList = this.f38021mg;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f38021mg.clear();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        m39698i();
        Handler handler = this.f38011e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            handler.sendEmptyMessage(103);
            if (handler.getLooper() != null) {
                handler.post(new Runnable() { // from class: com.byazt.jz.a.11
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!C8582a.this.f38025pw) {
                                ((InterfaceC9804fj) C9619dt.getService("thread_service")).recycleHandler(C8582a.this.f38011e);
                            }
                            C8582a.this.f38011e = null;
                        } catch (Throwable th) {
                            C7723a.m33721a("CSJ_VIDEO_TTVideo", "release error:", th);
                        }
                    }
                });
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(boolean z) {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "setIsMute: ");
        this.f38006a.setIsMute(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "getVideoWidth: ");
        return this.f38029tn;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        C7723a.m33731vf("CSJ_VIDEO_TTVideo", "getVideoHeight: ");
        return this.f38007c;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        return this.f38006a.getPlaybackState() == 1;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        return this.f38006a.getPlaybackState() == 2;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        return this.f38016i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        if (this.f38020lg == 0) {
            return 0L;
        }
        if (this.f38019l == 0 && this.f38018ju != 0) {
            this.f38019l = System.currentTimeMillis() - this.f38018ju;
        }
        return this.f38019l;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        return this.f38020lg;
    }

    /* JADX INFO: renamed from: w */
    private void m39722w() {
        this.f38006a.setVideoEngineSimpleCallback(new VideoEngineSimpleCallback() { // from class: com.byazt.jz.a.2
            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onPlaybackStateChanged: playbackState =", Integer.valueOf(i));
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onLoadStateChanged: loadState =", Integer.valueOf(i));
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onVideoSizeChanged: width = ", Integer.valueOf(i), " height = ", Integer.valueOf(i2));
                C8582a.this.f38029tn = i;
                C8582a.this.f38007c = i2;
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onVideoSizeChanged(C8582a.this, i, i2);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onBufferingUpdate: percent =", Integer.valueOf(i));
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onBufferingUpdate(C8582a.this, i);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onPrepare(TTVideoEngine tTVideoEngine) {
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onPrepare: ");
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onPrepared(TTVideoEngine tTVideoEngine) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onPrepared: ");
                C8582a.this.f38022mj = true;
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onPrepared(C8582a.this);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onRenderStart: ");
                C8582a.this.f38034z = System.currentTimeMillis() - C8582a.this.f38012fo;
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        C8582a c8582a = C8582a.this;
                        vfVar.onRenderStart(c8582a, c8582a.f38034z);
                    }
                }
                C8582a.this.f38026qa = true;
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onCompletion(TTVideoEngine tTVideoEngine) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onCompletion: ");
                C8582a.this.f38030w = true;
                if (C8582a.this.f38011e != null) {
                    C8582a.this.f38011e.removeCallbacks(C8582a.this.f38033yz);
                }
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onCompletion(C8582a.this);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onError(Error error) {
                InterfaceC9641mj.vf vfVar;
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onError: ");
                C8194t c8194t = new C8194t(error.getCode(), error.getInternalCode());
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onError(C8582a.this, c8194t);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onBufferStart(int i, int i2, int i3) {
                InterfaceC9641mj.vf vfVar;
                C8582a.this.f38015h = i;
                C8582a.this.f38020lg++;
                C8582a.this.f38018ju = System.currentTimeMillis();
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onBufferStart: reason =", Integer.valueOf(i), "  afterFirstFrame =", Integer.valueOf(i2), "  action=", Integer.valueOf(i3));
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onBufferStart(C8582a.this, i, i2, i3);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onBufferEnd(int i) {
                InterfaceC9641mj.vf vfVar;
                if (C8582a.this.f38015h == i) {
                    C8582a.this.f38019l += System.currentTimeMillis() - C8582a.this.f38018ju;
                }
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onBufferEnd: code =", Integer.valueOf(i));
                for (WeakReference weakReference : C8582a.this.f38024p) {
                    if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                        vfVar.onBufferEnd(C8582a.this, i);
                    }
                }
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onRenderSeekComplete(int i) {
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onRenderSeekComplete: isSeekInCached = ", Integer.valueOf(i));
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onRetry(int i) {
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onRetry: playType = ", Integer.valueOf(i));
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onMDLHitCache(String str, long j) {
                C7723a.m33733vf("CSJ_VIDEO_TTVideo", "onMDLHitCache: MDLPlayTaskKey =", str, " hitCacheSize = ", Long.valueOf(j));
            }

            @Override // com.bykv.p828vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.p828vk.component.ttvideo.VideoEngineCallback
            public void onUseMDLCacheEnd() {
                C7723a.m33731vf("CSJ_VIDEO_TTVideo", "onUseMDLCacheEnd: ");
            }
        });
    }

    /* JADX INFO: renamed from: mj */
    private void m39704mj() {
        this.f38027t = false;
        this.f38010dt = false;
        this.f38030w = false;
        this.f38022mj = false;
        this.f38032y = false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m39720vf() {
        return f38005vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39716vf(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        boolean z2;
        try {
            TTPlayerClient.create(new MediaPlayerWrapper(), C6995a.getContext()).release();
            C8583vf.m39727vf(context, str, i, strArr, jArr, new VideoEventEngineUploader() { // from class: com.byazt.jz.a.3
                @Override // com.bykv.p828vk.component.ttvideo.log.VideoEventEngineUploader
                public void onEvent(String str2, JSONObject jSONObject) {
                    ((InterfaceC9813lg) C9619dt.getService("event")).onAppLogMiscEvent(str2, jSONObject);
                }
            });
            C8583vf.m39728vf(z);
            z2 = true;
        } catch (Throwable unused) {
            z2 = false;
        }
        f38005vf = z2;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        return this.f38008cp;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        return this.f38023ot;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        return "";
    }
}
