package com.byazt.bsp;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.aju.C6995a;
import com.byazt.aju.C6996vf;
import com.byazt.bsp.InterfaceC7271t;
import com.byazt.eyk.C7723a;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.bsp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 17, 71})
public class C7270dt implements InterfaceC7271t.a, InterfaceC7271t.dt, InterfaceC7271t.i, InterfaceC7271t.mj, InterfaceC7271t.t, InterfaceC7271t.vf, InterfaceC7271t.w, InterfaceC9804fj.vf, InterfaceC9641mj {

    /* JADX INFO: renamed from: a */
    public SurfaceTexture f30471a;

    /* JADX INFO: renamed from: cp */
    public boolean f30474cp;

    /* JADX INFO: renamed from: fo */
    public boolean f30480fo;

    /* JADX INFO: renamed from: gn */
    public InterfaceC8191a f30482gn;

    /* JADX INFO: renamed from: h */
    public volatile Handler f30483h;

    /* JADX INFO: renamed from: i */
    public int f30484i;

    /* JADX INFO: renamed from: mp */
    public volatile boolean f30493mp;

    /* JADX INFO: renamed from: p */
    public ArrayList<Runnable> f30496p;

    /* JADX INFO: renamed from: t */
    public SurfaceHolder f30501t;

    /* JADX INFO: renamed from: ww */
    public boolean f30505ww;

    /* JADX INFO: renamed from: z */
    public boolean f30509z;

    /* JADX INFO: renamed from: vf */
    public static final AtomicInteger f30470vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: pw */
    public static final SparseIntArray f30469pw = new SparseIntArray();

    /* JADX INFO: renamed from: dt */
    public int f30476dt = 0;

    /* JADX INFO: renamed from: w */
    public boolean f30504w = false;

    /* JADX INFO: renamed from: mj */
    public volatile InterfaceC7271t f30492mj = null;

    /* JADX INFO: renamed from: y */
    public final boolean f30507y = false;

    /* JADX INFO: renamed from: g */
    public boolean f30481g = false;

    /* JADX INFO: renamed from: l */
    public volatile int f30488l = 201;

    /* JADX INFO: renamed from: ju */
    public long f30486ju = -1;

    /* JADX INFO: renamed from: lg */
    public volatile boolean f30489lg = false;

    /* JADX INFO: renamed from: qa */
    public boolean f30498qa = false;

    /* JADX INFO: renamed from: cz */
    public long f30475cz = 0;

    /* JADX INFO: renamed from: jq */
    public long f30485jq = Long.MIN_VALUE;

    /* JADX INFO: renamed from: tn */
    public long f30503tn = 0;

    /* JADX INFO: renamed from: c */
    public long f30473c = 0;

    /* JADX INFO: renamed from: ot */
    public long f30495ot = 0;

    /* JADX INFO: renamed from: e */
    public int f30477e = 0;

    /* JADX INFO: renamed from: td */
    public final List<WeakReference<InterfaceC9641mj.vf>> f30502td = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: yz */
    public InterfaceC9639ju f30508yz = null;

    /* JADX INFO: renamed from: mg */
    public boolean f30491mg = false;

    /* JADX INFO: renamed from: n */
    public volatile int f30494n = 200;

    /* JADX INFO: renamed from: r */
    public AtomicBoolean f30499r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s */
    public AtomicBoolean f30500s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: xj */
    public AtomicBoolean f30506xj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fj */
    public Surface f30479fj = null;

    /* JADX INFO: renamed from: po */
    public final Runnable f30497po = new Runnable() { // from class: com.byazt.bsp.dt.1
        @Override // java.lang.Runnable
        public void run() {
            if (C7270dt.this.f30492mj == null) {
                return;
            }
            long currentPosition = C7270dt.this.getCurrentPosition();
            if (currentPosition > 0 && C7270dt.this.isPlaying() && C7270dt.this.f30485jq != Long.MIN_VALUE) {
                try {
                    if (C7270dt.this.f30485jq == currentPosition) {
                        if (!C7270dt.this.f30498qa && C7270dt.this.f30503tn >= 400) {
                            C7270dt.this.m30137a(701, 800);
                            C7270dt.this.f30498qa = true;
                        }
                        C7270dt.this.f30503tn += (long) C7270dt.this.f30494n;
                    } else {
                        if (C7270dt.this.f30498qa) {
                            C7270dt.this.f30475cz += C7270dt.this.f30503tn;
                            C7270dt.this.m30137a(702, 800);
                            C7723a.m33733vf("CSJ_VIDEO_MEDIA", "handleMsg:  bufferingDuration =", Long.valueOf(C7270dt.this.f30475cz), "  bufferCount =", Integer.valueOf(C7270dt.this.f30476dt));
                        }
                        C7270dt.this.f30503tn = 0L;
                        C7270dt.this.f30498qa = false;
                    }
                } catch (Throwable th) {
                    C7723a.m33731vf("CSJ_VIDEO_MEDIA", "error:" + th.getMessage());
                }
            }
            if (C7270dt.this.getVideoDuration() > 0) {
                if (C7270dt.this.f30485jq != currentPosition) {
                    if (C6995a.m26876dt()) {
                        C7723a.m33733vf("CSJ_VIDEO_MEDIA", "run: lastCur = ", Long.valueOf(C7270dt.this.f30485jq), "  curPosition = ", Long.valueOf(currentPosition));
                    }
                    C7270dt c7270dt = C7270dt.this;
                    c7270dt.m30166vf(currentPosition, c7270dt.getVideoDuration());
                }
                C7270dt.this.f30485jq = currentPosition;
            }
            if (!C7270dt.this.isCompleted()) {
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.postDelayed(this, C7270dt.this.f30494n);
                }
            } else {
                C7270dt c7270dt2 = C7270dt.this;
                c7270dt2.m30166vf(c7270dt2.getVideoDuration(), C7270dt.this.getVideoDuration());
            }
        }
    };

    /* JADX INFO: renamed from: ab */
    public final vf f30472ab = new vf();

    /* JADX INFO: renamed from: f */
    public long f30478f = 0;

    /* JADX INFO: renamed from: m */
    public long f30490m = 0;

    /* JADX INFO: renamed from: k */
    public boolean f30487k = true;

    /* JADX INFO: renamed from: vf */
    private boolean m30172vf(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    private void m30170vf(String str) {
        InterfaceC8191a interfaceC8191a = this.f30482gn;
        if (interfaceC8191a != null) {
            interfaceC8191a.mo37189vf(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30166vf(long j, long j2) {
        InterfaceC9641mj.vf vfVar;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    public C7270dt(String str, InterfaceC8191a interfaceC8191a) {
        this.f30482gn = interfaceC8191a;
        m30171vf("mda_" + str + "_" + f30470vf.addAndGet(1), (Looper) null);
        m30170vf("0501");
    }

    /* JADX INFO: renamed from: vf */
    private void m30171vf(String str, Looper looper) {
        this.f30477e = 0;
        if (looper != null) {
            this.f30489lg = true;
            this.f30483h = new HandlerC8813gn(looper, this);
        } else if (this.f30483h == null) {
            this.f30483h = ((InterfaceC9804fj) C9619dt.getService("thread_service")).obtainHandler(this, "csj_" + str);
        }
        m30157t();
    }

    /* JADX INFO: renamed from: a */
    private void m30136a() {
        this.f30475cz = 0L;
        this.f30476dt = 0;
        this.f30503tn = 0L;
        this.f30498qa = false;
        this.f30485jq = Long.MIN_VALUE;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(final boolean z) {
        if (isReleased()) {
            return;
        }
        this.f30505ww = z;
        if (this.f30492mj != null) {
            this.f30492mj.mo30198vf(z);
        } else if (this.f30483h != null) {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.11
                @Override // java.lang.Runnable
                public void run() {
                    if (C7270dt.this.f30492mj != null) {
                        C7270dt.this.f30492mj.mo30198vf(z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m30157t() {
        if (this.f30483h != null) {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.12
                @Override // java.lang.Runnable
                public void run() {
                    if (C7270dt.this.f30492mj == null) {
                        try {
                            C7270dt.this.f30492mj = new C7269a();
                        } catch (Throwable th) {
                            C7723a.m33725t("CSJ_VIDEO_MEDIA", th.getMessage());
                        }
                        if (C7270dt.this.f30492mj == null) {
                            return;
                        }
                        InterfaceC7271t unused = C7270dt.this.f30492mj;
                        C7270dt.this.f30492mj.mo30193vf((InterfaceC7271t.i) C7270dt.this);
                        C7270dt.this.f30492mj.mo30191vf((InterfaceC7271t.a) C7270dt.this);
                        C7270dt.this.f30492mj.mo30195vf((InterfaceC7271t.t) C7270dt.this);
                        C7270dt.this.f30492mj.mo30196vf((InterfaceC7271t.vf) C7270dt.this);
                        C7270dt.this.f30492mj.mo30197vf((InterfaceC7271t.w) C7270dt.this);
                        C7270dt.this.f30492mj.mo30192vf((InterfaceC7271t.dt) C7270dt.this);
                        C7270dt.this.f30492mj.mo30194vf((InterfaceC7271t.mj) C7270dt.this);
                        try {
                            C7270dt.this.f30492mj.mo30123t(false);
                        } catch (Throwable unused2) {
                        }
                        C7270dt.this.f30481g = false;
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        if (isReleased() || this.f30492mj == null) {
            return;
        }
        if (this.f30488l != 206) {
            m30136a();
            this.f30493mp = false;
            this.f30472ab.m30190vf(true);
            m30165vf(0L);
            if (this.f30483h != null) {
                this.f30483h.removeCallbacks(this.f30497po);
                this.f30483h.postDelayed(this.f30497po, this.f30494n);
            }
        }
        this.f30499r.set(true);
        if ((this.f30500s.get() || this.f30506xj.get()) && this.f30483h != null) {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.13
                @Override // java.lang.Runnable
                public void run() {
                    C7270dt.this.m30180z();
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, long j, boolean z2) {
        if (isReleased()) {
            return;
        }
        m30157t();
        this.f30491mg = z2;
        this.f30493mp = false;
        setQuietPlay(z2);
        if (z) {
            this.f30486ju = j;
            m30143dt();
        } else {
            m30165vf(j);
        }
        if (this.f30483h != null) {
            this.f30483h.removeCallbacks(this.f30497po);
            this.f30483h.postDelayed(this.f30497po, this.f30494n);
        }
        this.f30499r.set(true);
        if ((this.f30500s.get() || this.f30506xj.get()) && this.f30483h != null) {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.14
                @Override // java.lang.Runnable
                public void run() {
                    C7270dt.this.m30180z();
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30165vf(long j) {
        this.f30472ab.m30189vf(j);
        if (this.f30505ww) {
            m30138a(this.f30472ab);
        } else if (m30174vf(this.f30508yz)) {
            m30138a(this.f30472ab);
        } else {
            m30169vf(this.f30472ab);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m30174vf(InterfaceC9639ju interfaceC9639ju) {
        return interfaceC9639ju != null && interfaceC9639ju.isAudio();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        if (isReleased() || this.f30483h == null) {
            return;
        }
        this.f30499r.set(true);
        this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.15
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC9641mj.vf vfVar;
                if (!C7270dt.this.isPaused() || C7270dt.this.f30492mj == null) {
                    return;
                }
                try {
                    C7270dt.this.f30492mj.mo30117i();
                    C7723a.m33731vf("CSJ_VIDEO_MEDIA", "resume play exec start ");
                    for (WeakReference weakReference : C7270dt.this.f30502td) {
                        if (weakReference != null && (vfVar = (InterfaceC9641mj.vf) weakReference.get()) != null) {
                            vfVar.onResume(C7270dt.this);
                        }
                    }
                    C7270dt.this.f30488l = 206;
                } catch (Throwable th) {
                    C7723a.m33733vf("CSJ_VIDEO_MEDIA", "play: catch exception ", th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.bsp.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 17, 111})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public long f30534a;

        /* JADX INFO: renamed from: t */
        public boolean f30535t;

        public vf() {
        }

        /* JADX INFO: renamed from: vf */
        public void m30190vf(boolean z) {
            this.f30535t = z;
        }

        /* JADX INFO: renamed from: vf */
        public void m30189vf(long j) {
            this.f30534a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7270dt.this.f30492mj != null) {
                try {
                    if (!this.f30535t) {
                        long jMo30115g = C7270dt.this.f30492mj.mo30115g();
                        C7270dt.this.f30486ju = Math.max(this.f30534a, jMo30115g);
                    }
                    long unused = C7270dt.this.f30486ju;
                } catch (Throwable unused2) {
                }
            }
            if (C7270dt.this.f30483h != null) {
                C7270dt.this.f30483h.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        C7723a.m33731vf("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (isReleased() || this.f30483h == null) {
            return;
        }
        this.f30483h.removeMessages(100);
        this.f30493mp = true;
        if (!this.f30487k) {
            if (this.f30474cp || m30174vf(this.f30508yz)) {
                if (this.f30483h != null) {
                    this.f30483h.sendEmptyMessage(101);
                    return;
                }
                return;
            }
            m30169vf(new Runnable() { // from class: com.byazt.bsp.dt.16
                @Override // java.lang.Runnable
                public void run() {
                    if (C7270dt.this.f30483h != null) {
                        C7270dt.this.f30483h.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        if (this.f30504w || m30174vf(this.f30508yz)) {
            if (this.f30483h != null) {
                this.f30483h.sendEmptyMessage(101);
                return;
            }
            return;
        }
        m30169vf(new Runnable() { // from class: com.byazt.bsp.dt.17
            @Override // java.lang.Runnable
            public void run() {
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.sendEmptyMessage(101);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    @SuppressLint({"unused"})
    public void reset() {
        if (isReleased()) {
            return;
        }
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.18
            @Override // java.lang.Runnable
            public void run() {
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.sendEmptyMessage(102);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        if (isReleased()) {
            return;
        }
        this.f30509z = true;
        m30152l();
        if (this.f30483h != null) {
            try {
                this.f30483h.removeCallbacksAndMessages(null);
                if (this.f30492mj != null) {
                    this.f30483h.sendEmptyMessage(103);
                }
                m30176w();
            } catch (Throwable unused) {
                m30176w();
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m30143dt() {
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.sendEmptyMessage(104);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        if (isReleased()) {
            return;
        }
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.3
            @Override // java.lang.Runnable
            public void run() {
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.sendEmptyMessage(105);
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(final long j) {
        if (isReleased()) {
            return;
        }
        if (this.f30488l == 207 || this.f30488l == 206 || this.f30488l == 209) {
            m30138a(new Runnable() { // from class: com.byazt.bsp.dt.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C7270dt.this.f30483h != null) {
                        C7270dt.this.f30483h.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        return this.f30504w;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(final SurfaceTexture surfaceTexture) {
        if (isReleased()) {
            return;
        }
        this.f30471a = surfaceTexture;
        setSurfaceValid(true);
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.5
            @Override // java.lang.Runnable
            public void run() {
                C7270dt.this.m30157t();
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(final SurfaceHolder surfaceHolder) {
        if (isReleased()) {
            return;
        }
        this.f30501t = surfaceHolder;
        setSurfaceValid(true);
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.6
            @Override // java.lang.Runnable
            public void run() {
                C7270dt.this.m30157t();
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public int m30184vf() {
        if (isReleased()) {
            return 203;
        }
        return this.f30488l;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(final InterfaceC9639ju interfaceC9639ju) {
        if (isReleased()) {
            return;
        }
        this.f30508yz = interfaceC9639ju;
        if (interfaceC9639ju != null) {
            this.f30487k = !interfaceC9639ju.isAudio();
        }
        m30138a(new Runnable() { // from class: com.byazt.bsp.dt.7
            @Override // java.lang.Runnable
            public void run() {
                C7270dt.this.m30157t();
                if (C7270dt.this.f30483h != null) {
                    C7270dt.this.f30483h.obtainMessage(107, interfaceC9639ju).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        return (this.f30488l == 206 || (this.f30483h != null && this.f30483h.hasMessages(100))) && !this.f30493mp;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        return isPrepared() || isPlaying() || isPaused();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        return ((this.f30488l != 207 && !this.f30493mp) || this.f30483h == null || this.f30483h.hasMessages(100)) ? false : true;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        return this.f30509z;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        return this.f30488l == 205;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        return this.f30488l == 209;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        InterfaceC9641mj.vf vfVar;
        InterfaceC9641mj.vf vfVar2;
        InterfaceC9641mj.vf vfVar3;
        InterfaceC9641mj.vf vfVar4;
        int i = this.f30488l;
        int i2 = message.what;
        if (this.f30492mj != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.f30488l == 205 || this.f30488l == 207 || this.f30488l == 209) {
                            m30170vf("0505");
                            this.f30492mj.mo30117i();
                            this.f30495ot = SystemClock.elapsedRealtime();
                            this.f30488l = 206;
                            if (this.f30486ju > 0) {
                                this.f30492mj.mo30124vf(this.f30486ju, this.f30484i);
                                this.f30486ju = -1L;
                            }
                            if (this.f30508yz != null) {
                                setQuietPlay(this.f30491mg);
                            }
                            for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
                                if (weakReference != null && (vfVar2 = weakReference.get()) != null) {
                                    vfVar2.onStart(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.f30498qa) {
                            this.f30475cz += this.f30503tn;
                        }
                        this.f30498qa = false;
                        this.f30503tn = 0L;
                        this.f30485jq = Long.MIN_VALUE;
                        if (this.f30488l == 206 || this.f30488l == 207 || this.f30488l == 209) {
                            this.f30492mj.mo30122mj();
                            m30170vf("0507");
                            this.f30488l = 207;
                            this.f30493mp = false;
                            for (WeakReference<InterfaceC9641mj.vf> weakReference2 : this.f30502td) {
                                if (weakReference2 != null && (vfVar3 = weakReference2.get()) != null) {
                                    vfVar3.onPause(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.f30492mj.mo30120l();
                        this.f30488l = 201;
                        return;
                    case 103:
                        try {
                            m30150i();
                            break;
                        } catch (Throwable th) {
                            C7723a.m33726t("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", th);
                        }
                        for (WeakReference<InterfaceC9641mj.vf> weakReference3 : this.f30502td) {
                            if (weakReference3 != null && (vfVar = weakReference3.get()) != null) {
                                vfVar.onRelease(this);
                            }
                        }
                        this.f30488l = 203;
                        return;
                    case 104:
                        if (this.f30488l == 202 || this.f30488l == 208) {
                            try {
                                this.f30492mj.mo30132y();
                                return;
                            } catch (Throwable th2) {
                                C7723a.m33726t("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", th2);
                                return;
                            }
                        }
                        break;
                    case 105:
                        if (this.f30488l == 205 || this.f30488l == 206 || this.f30488l == 208 || this.f30488l == 207 || this.f30488l == 209) {
                            this.f30492mj.mo30131w();
                            m30170vf("0508");
                            this.f30488l = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.f30488l == 206 || this.f30488l == 207 || this.f30488l == 209) {
                            this.f30492mj.mo30124vf(((Long) message.obj).longValue(), this.f30484i);
                            return;
                        }
                        break;
                    case 107:
                        m30136a();
                        if (this.f30488l == 201 || this.f30488l == 203) {
                            C8196w c8196w = (C8196w) message.obj;
                            if (TextUtils.isEmpty(c8196w.getCacheParentDir())) {
                                c8196w.setCacheParentDir(C6995a.m26879vf());
                            }
                            File file = new File(c8196w.getCacheParentDir(), c8196w.getFileNameKey());
                            if (file.exists()) {
                                file.getAbsolutePath();
                                if (C6995a.m26875a()) {
                                    m30139a(file.getAbsolutePath());
                                } else {
                                    this.f30492mj.mo30130vf(file.getAbsolutePath());
                                }
                            } else {
                                c8196w.getUrl();
                                this.f30492mj.mo30128vf(c8196w, this.f30482gn);
                            }
                            m30170vf("0503");
                            this.f30488l = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.f30492mj.mo30126vf((SurfaceHolder) message.obj);
                        m30170vf("0502");
                        this.f30492mj.mo30112a(true);
                        this.f30500s.set(true);
                        if (this.f30499r.get()) {
                            m30180z();
                            return;
                        }
                        return;
                    case 111:
                        this.f30479fj = new Surface((SurfaceTexture) message.obj);
                        this.f30492mj.mo30125vf(this.f30479fj);
                        m30170vf("0502");
                        this.f30492mj.mo30112a(true);
                        this.f30506xj.set(true);
                        if (this.f30499r.get()) {
                            m30180z();
                            return;
                        }
                        return;
                }
                this.f30488l = 200;
                if (this.f30481g) {
                    return;
                }
                C8194t c8194t = new C8194t(308, i2);
                c8194t.setMsg(i + SymbolExpUtil.SYMBOL_COMMA + i2);
                m30170vf("0510");
                InterfaceC8191a interfaceC8191a = this.f30482gn;
                if (interfaceC8191a != null) {
                    interfaceC8191a.mo37187vf(308, i2, "state error");
                }
                for (WeakReference<InterfaceC9641mj.vf> weakReference4 : this.f30502td) {
                    if (weakReference4 != null && (vfVar4 = weakReference4.get()) != null) {
                        vfVar4.onError(this, c8194t);
                    }
                }
                this.f30481g = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m30139a(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f30492mj.mo30129vf(fileInputStream.getFD());
        fileInputStream.close();
    }

    /* JADX INFO: renamed from: i */
    private void m30150i() {
        C7723a.m33731vf("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.f30492mj == null) {
            return;
        }
        try {
            this.f30492mj.mo30120l();
        } catch (Throwable unused) {
        }
        this.f30492mj.mo30191vf((InterfaceC7271t.a) null);
        this.f30492mj.mo30194vf((InterfaceC7271t.mj) null);
        this.f30492mj.mo30196vf((InterfaceC7271t.vf) null);
        this.f30492mj.mo30192vf((InterfaceC7271t.dt) null);
        this.f30492mj.mo30195vf((InterfaceC7271t.t) null);
        this.f30492mj.mo30193vf((InterfaceC7271t.i) null);
        this.f30492mj.mo30197vf((InterfaceC7271t.w) null);
        try {
            this.f30492mj.mo30133z();
            InterfaceC8191a interfaceC8191a = this.f30482gn;
            if (interfaceC8191a != null) {
                interfaceC8191a.mo37188vf(this.f30485jq, this.f30508yz);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: w */
    private void m30176w() {
        Handler handler = this.f30483h;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.byazt.bsp.dt.8
            @Override // java.lang.Runnable
            public void run() {
                if (C7270dt.this.f30483h == null || C7270dt.this.f30483h.getLooper() == null) {
                    return;
                }
                try {
                    if (C7270dt.this.f30489lg) {
                        C7270dt.this.f30483h.removeCallbacksAndMessages(null);
                    } else {
                        ((InterfaceC9804fj) C9619dt.getService("thread_service")).recycleHandler(C7270dt.this.f30483h);
                    }
                    C7270dt.this.f30483h = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.bsp.InterfaceC7271t.vf
    /* JADX INFO: renamed from: vf */
    public void mo30186vf(InterfaceC7271t interfaceC7271t, int i) {
        InterfaceC9641mj.vf vfVar;
        if (this.f30492mj != interfaceC7271t) {
            return;
        }
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onBufferingUpdate(this, i);
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m30155mj() {
        SparseIntArray sparseIntArray = f30469pw;
        sparseIntArray.put(this.f30477e, sparseIntArray.get(this.f30477e) + 1);
    }

    @Override // com.byazt.bsp.InterfaceC7271t.a
    /* JADX INFO: renamed from: vf */
    public void mo30185vf(InterfaceC7271t interfaceC7271t) {
        InterfaceC9641mj.vf vfVar;
        this.f30488l = 209;
        f30469pw.delete(this.f30477e);
        if (this.f30483h != null) {
            this.f30483h.removeCallbacks(this.f30497po);
        }
        m30170vf("0509");
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onCompletion(this);
            }
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t.t
    /* JADX INFO: renamed from: vf */
    public boolean mo30188vf(InterfaceC7271t interfaceC7271t, int i, int i2) {
        InterfaceC9641mj.vf vfVar;
        C7723a.m33725t("CSJ_VIDEO_MEDIA", "what=" + i + " extra=" + i2);
        m30155mj();
        this.f30488l = 200;
        if (this.f30483h != null) {
            this.f30483h.removeCallbacks(this.f30497po);
        }
        if (m30172vf(i, i2)) {
            m30176w();
        }
        if (!this.f30499r.get()) {
            return true;
        }
        this.f30499r.set(false);
        C8194t c8194t = new C8194t(i, i2);
        m30170vf("0510");
        InterfaceC8191a interfaceC8191a = this.f30482gn;
        if (interfaceC8191a != null) {
            interfaceC8191a.mo37187vf(i, i2, "");
        }
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onError(this, c8194t);
            }
        }
        return true;
    }

    @Override // com.byazt.bsp.InterfaceC7271t.dt
    /* JADX INFO: renamed from: a */
    public boolean mo30182a(InterfaceC7271t interfaceC7271t, int i, int i2) {
        InterfaceC9641mj.vf vfVar;
        C7723a.m33725t("CSJ_VIDEO_MEDIA", "what,extra:" + i + SymbolExpUtil.SYMBOL_COMMA + i2);
        if (this.f30492mj != interfaceC7271t) {
            return false;
        }
        if (i2 == -1004) {
            C8194t c8194t = new C8194t(i, i2);
            m30170vf("0510");
            InterfaceC8191a interfaceC8191a = this.f30482gn;
            if (interfaceC8191a != null) {
                interfaceC8191a.mo37187vf(i, i2, "");
            }
            for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
                if (weakReference != null && (vfVar = weakReference.get()) != null) {
                    vfVar.onError(this, c8194t);
                }
            }
        }
        m30137a(i, i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m30137a(int i, int i2) {
        InterfaceC9641mj.vf vfVar;
        InterfaceC9641mj.vf vfVar2;
        if (i == 701) {
            this.f30478f = SystemClock.elapsedRealtime();
            this.f30476dt++;
            for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
                if (weakReference != null && (vfVar2 = weakReference.get()) != null) {
                    vfVar2.onBufferStart(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            C7723a.m33733vf("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f30476dt));
            return;
        }
        if (i == 702) {
            if (this.f30478f > 0) {
                this.f30490m += SystemClock.elapsedRealtime() - this.f30478f;
                this.f30478f = 0L;
            }
            for (WeakReference<InterfaceC9641mj.vf> weakReference2 : this.f30502td) {
                if (weakReference2 != null && (vfVar = weakReference2.get()) != null) {
                    vfVar.onBufferEnd(this, Integer.MAX_VALUE);
                }
            }
            C7723a.m33733vf("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.f30476dt), " mBufferTotalTime = ", Long.valueOf(this.f30490m));
            return;
        }
        if (this.f30487k && i == 3) {
            C7723a.m33731vf("CSJ_VIDEO_MEDIA", "hasPendingPauseCommand:" + this.f30493mp);
            m30180z();
            m30178y();
            setQuietPlay(this.f30491mg);
            C7723a.m33731vf("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t.i
    /* JADX INFO: renamed from: a */
    public void mo30181a(InterfaceC7271t interfaceC7271t) {
        InterfaceC9641mj.vf vfVar;
        if (isReleased()) {
            return;
        }
        this.f30488l = 205;
        try {
            InterfaceC9639ju interfaceC9639ju = this.f30508yz;
            if (interfaceC9639ju != null) {
                float playSpeedRatio = interfaceC9639ju.getPlaySpeedRatio();
                if (playSpeedRatio > 0.0f) {
                    C6996vf c6996vf = new C6996vf();
                    c6996vf.m26884vf(playSpeedRatio);
                    this.f30492mj.mo30127vf(c6996vf);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.f30483h != null) {
            if (this.f30493mp) {
                m30147g();
            } else {
                C7723a.m33725t("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                this.f30483h.sendMessage(this.f30483h.obtainMessage(100, -1, -1));
            }
        }
        f30469pw.delete(this.f30477e);
        C7723a.m33725t("CSJ_VIDEO_MEDIA", "onPrepared:" + this.f30487k + TextNode.PADDING_TEXT + this.f30474cp);
        if (!this.f30487k && !this.f30474cp) {
            m30178y();
            this.f30474cp = true;
        }
        m30170vf("0504");
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onPrepared(this);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m30178y() {
        InterfaceC9641mj.vf vfVar;
        m30170vf("0506");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f30495ot;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onRenderStart(this, jElapsedRealtime);
            }
        }
        this.f30504w = true;
    }

    /* JADX INFO: renamed from: g */
    private void m30147g() {
        if (this.f30483h != null) {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C7270dt.this.f30492mj.mo30122mj();
                        C7270dt.this.f30488l = 207;
                        C7270dt.this.f30493mp = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t.w
    /* JADX INFO: renamed from: t */
    public void mo30183t(InterfaceC7271t interfaceC7271t) {
        InterfaceC9641mj.vf vfVar;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onSeekCompletion(this, true);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30169vf(Runnable runnable) {
        try {
            if (this.f30496p == null) {
                this.f30496p = new ArrayList<>();
            }
            this.f30496p.add(runnable);
        } catch (Throwable th) {
            C7723a.m33725t("CSJ_VIDEO_MEDIA", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m30146fo() {
        if (this.f30480fo) {
            return;
        }
        this.f30480fo = true;
        Iterator it = new ArrayList(this.f30496p).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f30496p.clear();
        this.f30480fo = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m30180z() {
        ArrayList<Runnable> arrayList = this.f30496p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m30146fo();
    }

    /* JADX INFO: renamed from: l */
    private void m30152l() {
        ArrayList<Runnable> arrayList = this.f30496p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f30496p.clear();
    }

    /* JADX INFO: renamed from: a */
    private void m30138a(Runnable runnable) {
        if (runnable == null || isReleased()) {
            return;
        }
        if (!this.f30509z) {
            runnable.run();
        } else {
            m30169vf(runnable);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(final boolean z) {
        if (isReleased()) {
            return;
        }
        if (this.f30483h == null) {
            C7723a.m33731vf("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
        } else {
            this.f30483h.post(new Runnable() { // from class: com.byazt.bsp.dt.10
                @Override // java.lang.Runnable
                public void run() {
                    if (C7270dt.this.isReleased() || C7270dt.this.f30492mj == null) {
                        return;
                    }
                    try {
                        C7270dt.this.f30491mg = z;
                        C7270dt.this.f30492mj.mo30113dt(z);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        if (this.f30498qa) {
            long j = this.f30503tn;
            if (j > 0) {
                return this.f30475cz + j;
            }
        }
        return this.f30475cz;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        if (this.f30492mj == null || isReleased()) {
            return 0;
        }
        return this.f30492mj.mo30119ju();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        if (this.f30492mj == null || isReleased()) {
            return 0;
        }
        return this.f30492mj.mo30116h();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        return this.f30476dt;
    }

    @Override // com.byazt.bsp.InterfaceC7271t.mj
    /* JADX INFO: renamed from: vf */
    public void mo30187vf(InterfaceC7271t interfaceC7271t, int i, int i2, int i3, int i4) {
        InterfaceC9641mj.vf vfVar;
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && (vfVar = weakReference.get()) != null) {
                vfVar.onVideoSizeChanged(this, i, i2);
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        long j = this.f30473c;
        if (j != 0) {
            return j;
        }
        if (this.f30488l == 206 || this.f30488l == 207) {
            try {
                this.f30473c = this.f30492mj.mo30114fo();
            } catch (Throwable unused) {
            }
        }
        return this.f30473c;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        if (isReleased()) {
            return 0L;
        }
        if (this.f30488l == 206 || this.f30488l == 207) {
            try {
                return this.f30492mj.mo30115g();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        if (isReleased()) {
            return;
        }
        this.f30492mj.mo30118i(z);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        return (isReleased() || this.f30492mj == null || !this.f30492mj.mo30121lg()) ? false : true;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        for (WeakReference<InterfaceC9641mj.vf> weakReference : this.f30502td) {
            if (weakReference != null && weakReference.get() == vfVar) {
                return;
            }
        }
        this.f30502td.add(new WeakReference<>(vfVar));
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        Iterator<WeakReference<InterfaceC9641mj.vf>> it = this.f30502td.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC9641mj.vf> next = it.next();
            if (next != null && next.get() == vfVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        if (isReleased()) {
            return;
        }
        this.f30494n = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        return this.f30494n;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        return this.f30501t;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        return this.f30471a;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
        this.f30484i = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
        try {
            C6996vf c6996vf = new C6996vf();
            c6996vf.m26884vf(f);
            this.f30492mj.mo30127vf(c6996vf);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        return "";
    }
}
