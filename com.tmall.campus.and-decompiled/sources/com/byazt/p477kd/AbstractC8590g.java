package com.byazt.p477kd;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import com.byazt.p459jg.InterfaceC8518mj;
import com.byazt.p459jg.InterfaceC8521w;
import com.byazt.p471jx.InterfaceC8579a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.byazt.kd.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public abstract class AbstractC8590g<R extends InterfaceC8521w, W extends InterfaceC8518mj> {

    /* JADX INFO: renamed from: h */
    public static final Rect f38067h = new Rect();

    /* JADX INFO: renamed from: mj */
    public static final String f38068mj = "g";

    /* JADX INFO: renamed from: c */
    public boolean f38070c;

    /* JADX INFO: renamed from: cz */
    public final Object f38071cz;

    /* JADX INFO: renamed from: dt */
    public Map<Bitmap, Canvas> f38072dt;

    /* JADX INFO: renamed from: fo */
    public int f38073fo;

    /* JADX INFO: renamed from: g */
    public final Handler f38074g;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f38075i;

    /* JADX INFO: renamed from: jq */
    public W f38076jq;

    /* JADX INFO: renamed from: ju */
    public final AtomicBoolean f38077ju;

    /* JADX INFO: renamed from: l */
    public final Set<vf> f38078l;

    /* JADX INFO: renamed from: lg */
    public final Runnable f38079lg;

    /* JADX INFO: renamed from: ot */
    public volatile a f38080ot;

    /* JADX INFO: renamed from: qa */
    public final Set<Bitmap> f38081qa;

    /* JADX INFO: renamed from: t */
    public int f38082t;

    /* JADX INFO: renamed from: tn */
    public R f38083tn;

    /* JADX INFO: renamed from: w */
    public volatile Rect f38085w;

    /* JADX INFO: renamed from: y */
    public final InterfaceC8579a f38086y;

    /* JADX INFO: renamed from: vf */
    public List<AbstractC8598y<R, W>> f38084vf = new ArrayList();

    /* JADX INFO: renamed from: a */
    public int f38069a = -1;

    /* JADX INFO: renamed from: z */
    public Integer f38087z = null;

    /* JADX INFO: renamed from: com.byazt.kd.g$a */
    public enum a {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    /* JADX INFO: renamed from: com.byazt.kd.g$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo39786a();

        /* JADX INFO: renamed from: a */
        void mo39787a(ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: vf */
        void mo39788vf();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo39739a();

    /* JADX INFO: renamed from: a */
    public abstract Rect mo39740a(R r) throws IOException;

    /* JADX INFO: renamed from: dt */
    public abstract W mo39741dt();

    /* JADX INFO: renamed from: t */
    public abstract R mo39742t(InterfaceC8521w interfaceC8521w);

    /* JADX INFO: renamed from: t */
    public abstract void mo39743t();

    /* JADX INFO: renamed from: vf */
    public abstract void mo39747vf(AbstractC8598y<R, W> abstractC8598y);

    /* JADX INFO: renamed from: vf */
    public Bitmap m39779vf(int i, int i2) {
        synchronized (this.f38071cz) {
            try {
                Iterator<Bitmap> it = this.f38081qa.iterator();
                Bitmap bitmapCreateBitmap = null;
                while (it.hasNext()) {
                    int i3 = i * i2 * 4;
                    Bitmap next = it.next();
                    if (next != null && next.getAllocationByteCount() >= i3) {
                        it.remove();
                        if (next.getWidth() != i || next.getHeight() != i2) {
                            if (i > 0 && i2 > 0) {
                                next.reconfigure(i, i2, Bitmap.Config.ARGB_4444);
                            }
                        }
                        next.eraseColor(0);
                        return next;
                    }
                    bitmapCreateBitmap = next;
                }
                if (i <= 0 || i2 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_4444);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                } catch (OutOfMemoryError e2) {
                    C8826qa.m41139vf(e2);
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39781vf(Bitmap bitmap) {
        synchronized (this.f38071cz) {
            if (bitmap != null) {
                try {
                    this.f38081qa.add(bitmap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public AbstractC8590g(InterfaceC8579a interfaceC8579a, vf vfVar) {
        HashSet hashSet = new HashSet();
        this.f38078l = hashSet;
        this.f38077ju = new AtomicBoolean(true);
        this.f38079lg = new Runnable() { // from class: com.byazt.kd.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC8590g.this.f38077ju.get()) {
                    return;
                }
                if (AbstractC8590g.this.m39751cz()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AbstractC8590g.this.f38074g.postDelayed(this, Math.max(0L, AbstractC8590g.this.m39756jq() - (System.currentTimeMillis() - jCurrentTimeMillis)));
                    Iterator it = AbstractC8590g.this.f38078l.iterator();
                    while (it.hasNext()) {
                        ((vf) it.next()).mo39787a(AbstractC8590g.this.f38075i);
                    }
                    return;
                }
                AbstractC8590g.this.m39774g();
            }
        };
        this.f38082t = 1;
        this.f38081qa = new HashSet();
        this.f38071cz = new Object();
        this.f38072dt = new WeakHashMap();
        this.f38076jq = (W) mo39741dt();
        this.f38083tn = null;
        this.f38070c = false;
        this.f38080ot = a.IDLE;
        this.f38086y = interfaceC8579a;
        if (vfVar != null) {
            hashSet.add(vfVar);
        }
        this.f38074g = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIOHandler();
    }

    /* JADX INFO: renamed from: vf */
    public void m39782vf(final vf vfVar) {
        this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC8590g.this.f38078l.add(vfVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m39771a(final vf vfVar) {
        this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.3
            @Override // java.lang.Runnable
            public void run() {
                AbstractC8590g.this.f38078l.remove(vfVar);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m39775i() {
        this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.4
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC8590g.this.f38078l.size() == 0) {
                    AbstractC8590g.this.m39774g();
                }
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public Rect m39783w() {
        if (this.f38085w == null) {
            if (this.f38080ot == a.FINISHING) {
                C8826qa.m41125dt(f38068mj, "In finishing,do not interrupt");
            }
            final Thread threadCurrentThread = Thread.currentThread();
            this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            if (AbstractC8590g.this.f38085w == null) {
                                if (AbstractC8590g.this.f38083tn != null) {
                                    AbstractC8590g.this.f38083tn.mo39028d_();
                                } else {
                                    AbstractC8590g abstractC8590g = AbstractC8590g.this;
                                    abstractC8590g.f38083tn = abstractC8590g.mo39742t(abstractC8590g.f38086y.mo39676a());
                                }
                                AbstractC8590g abstractC8590g2 = AbstractC8590g.this;
                                abstractC8590g2.m39766vf(abstractC8590g2.mo39740a(abstractC8590g2.f38083tn));
                            }
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                            AbstractC8590g.this.f38085w = AbstractC8590g.f38067h;
                        }
                        LockSupport.unpark(threadCurrentThread);
                    } catch (Throwable th) {
                        LockSupport.unpark(threadCurrentThread);
                        throw th;
                    }
                }
            });
            LockSupport.park(threadCurrentThread);
        }
        return this.f38085w == null ? f38067h : this.f38085w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39766vf(Rect rect) {
        this.f38085w = rect;
        int iWidth = rect.width() * rect.height();
        int i = this.f38082t;
        this.f38075i = ByteBuffer.allocate(((iWidth / (i * i)) + 1) * 4);
        if (this.f38076jq == null) {
            this.f38076jq = (W) mo39741dt();
        }
    }

    /* JADX INFO: renamed from: mj */
    public int m39777mj() {
        return this.f38084vf.size();
    }

    /* JADX INFO: renamed from: y */
    public void m39784y() {
        if (this.f38085w == f38067h) {
            return;
        }
        if (this.f38080ot != a.RUNNING) {
            a aVar = this.f38080ot;
            a aVar2 = a.INITIALIZING;
            if (aVar != aVar2) {
                if (this.f38080ot == a.FINISHING) {
                    C8826qa.m41125dt(f38068mj, m39758lg() + " Processing,wait for finish at " + this.f38080ot);
                }
                this.f38080ot = aVar2;
                if (Looper.myLooper() == this.f38074g.getLooper()) {
                    m39765vf();
                    return;
                } else {
                    this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.6
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC8590g.this.m39765vf();
                        }
                    });
                    return;
                }
            }
        }
        C8826qa.m41136vf(f38068mj, m39758lg() + " Already started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public void m39765vf() {
        this.f38077ju.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f38084vf.size() == 0) {
                try {
                    R r = this.f38083tn;
                    if (r == null) {
                        this.f38083tn = (R) mo39742t(this.f38086y.mo39676a());
                    } else {
                        r.mo39028d_();
                    }
                    m39766vf(mo39740a(this.f38083tn));
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
            String str = f38068mj;
            C8826qa.m41136vf(str, m39758lg() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f38080ot = a.RUNNING;
            if (m39760qa() == 0 || !this.f38070c) {
                this.f38069a = -1;
                this.f38079lg.run();
                Iterator<vf> it = this.f38078l.iterator();
                while (it.hasNext()) {
                    it.next().mo39788vf();
                }
                return;
            }
            C8826qa.m41136vf(str, m39758lg() + " No need to started");
        } catch (Throwable th2) {
            C8826qa.m41136vf(f38068mj, m39758lg() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f38080ot = a.RUNNING;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: h */
    public void m39754h() {
        this.f38074g.removeCallbacks(this.f38079lg);
        this.f38084vf.clear();
        synchronized (this.f38071cz) {
            try {
                for (Bitmap bitmap : this.f38081qa) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.f38081qa.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f38075i != null) {
            this.f38075i = null;
        }
        this.f38072dt.clear();
        try {
            if (this.f38083tn != null) {
                this.f38083tn = null;
            }
        } catch (IOException e) {
            C8826qa.m41139vf(e);
        }
        mo39743t();
        this.f38080ot = a.IDLE;
        Iterator<vf> it = this.f38078l.iterator();
        while (it.hasNext()) {
            it.next().mo39786a();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m39774g() {
        if (this.f38085w == f38067h) {
            return;
        }
        a aVar = this.f38080ot;
        a aVar2 = a.FINISHING;
        if (aVar == aVar2 || this.f38080ot == a.IDLE) {
            C8826qa.m41136vf(f38068mj, m39758lg() + "No need to stop");
            return;
        }
        if (this.f38080ot == a.INITIALIZING) {
            C8826qa.m41125dt(f38068mj, m39758lg() + "Processing,wait for finish at " + this.f38080ot);
        }
        this.f38080ot = aVar2;
        if (Looper.myLooper() == this.f38074g.getLooper()) {
            m39754h();
        } else {
            this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.7
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC8590g.this.m39754h();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lg */
    private String m39758lg() {
        return "";
    }

    /* JADX INFO: renamed from: fo */
    public boolean m39773fo() {
        return this.f38080ot == a.RUNNING || this.f38080ot == a.INITIALIZING;
    }

    /* JADX INFO: renamed from: z */
    public void m39785z() {
        this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.8
            @Override // java.lang.Runnable
            public void run() {
                AbstractC8590g.this.f38073fo = 0;
                AbstractC8590g abstractC8590g = AbstractC8590g.this;
                abstractC8590g.f38069a = -1;
                abstractC8590g.f38070c = false;
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public int m39776l() {
        return this.f38082t;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39772a(int i, int i2) {
        final int iM39778t = m39778t(i, i2);
        if (iM39778t == this.f38082t) {
            return false;
        }
        final boolean zM39773fo = m39773fo();
        this.f38074g.removeCallbacks(this.f38079lg);
        this.f38074g.post(new Runnable() { // from class: com.byazt.kd.g.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                AbstractC8590g.this.m39754h();
                try {
                    AbstractC8590g abstractC8590g = AbstractC8590g.this;
                    abstractC8590g.f38082t = iM39778t;
                    abstractC8590g.m39766vf(abstractC8590g.mo39740a(abstractC8590g.mo39742t(abstractC8590g.f38086y.mo39676a())));
                    if (zM39773fo) {
                        AbstractC8590g.this.m39765vf();
                    }
                } catch (IOException e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: t */
    public int m39778t(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int iMin = Math.min(m39783w().width() / i, m39783w().height() / i2);
            while (true) {
                int i4 = i3 * 2;
                if (i4 > iMin) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: qa */
    private int m39760qa() {
        Integer num = this.f38087z;
        return num != null ? num.intValue() : mo39739a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public boolean m39751cz() {
        if (!m39773fo() || this.f38084vf.size() == 0) {
            return false;
        }
        if (m39760qa() <= 0 || this.f38073fo < m39760qa() - 1) {
            return true;
        }
        if (this.f38073fo == m39760qa() - 1 && this.f38069a < m39777mj() - 1) {
            return true;
        }
        this.f38070c = true;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: jq */
    public long m39756jq() {
        int i = this.f38069a + 1;
        this.f38069a = i;
        if (i >= m39777mj()) {
            this.f38069a = 0;
            this.f38073fo++;
        }
        AbstractC8598y<R, W> abstractC8598yM39780vf = m39780vf(this.f38069a);
        if (abstractC8598yM39780vf == null) {
            return 0L;
        }
        mo39747vf(abstractC8598yM39780vf);
        return abstractC8598yM39780vf.f38144l;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC8598y<R, W> m39780vf(int i) {
        if (i < 0 || i >= this.f38084vf.size()) {
            return null;
        }
        return this.f38084vf.get(i);
    }
}
