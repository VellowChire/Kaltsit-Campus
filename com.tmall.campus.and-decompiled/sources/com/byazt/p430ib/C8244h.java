package com.byazt.p430ib;

import com.byazt.p403ha.C8097dt;
import com.byazt.p430ib.C8255pw;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ib.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 417})
public final class C8244h {

    /* JADX INFO: renamed from: dt */
    public String f36043dt;

    /* JADX INFO: renamed from: i */
    public ExecutorService f36044i;

    /* JADX INFO: renamed from: t */
    public Runnable f36046t;

    /* JADX INFO: renamed from: vf */
    public int f36047vf = 64;

    /* JADX INFO: renamed from: a */
    public int f36042a = 5;

    /* JADX INFO: renamed from: w */
    public final Deque<C8255pw.vf> f36048w = new ArrayDeque();

    /* JADX INFO: renamed from: mj */
    public final Deque<C8255pw.vf> f36045mj = new ArrayDeque();

    /* JADX INFO: renamed from: y */
    public final Deque<C8255pw> f36049y = new ArrayDeque();

    public C8244h() {
    }

    public C8244h(String str) {
        this.f36043dt = str;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized ExecutorService m37439vf() {
        try {
            if (this.f36044i == null) {
                String str = this.f36043dt;
                this.f36044i = new C8097dt(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), C9649t.m46155vf((str == null || str.isEmpty()) ? "net" : this.f36043dt, false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f36044i;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m37440vf(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        this.f36047vf = i;
        m37433t();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m37436a(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        this.f36042a = i;
        m37433t();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m37441vf(C8255pw.vf vfVar) {
        try {
            if (this.f36045mj.size() < this.f36047vf && m37432t(vfVar) < this.f36042a) {
                this.f36045mj.add(vfVar);
                if (vfVar != null) {
                    vfVar.m37575a();
                }
                m37439vf().execute(vfVar);
                return;
            }
            this.f36048w.add(vfVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m37433t() {
        if (this.f36045mj.size() < this.f36047vf && !this.f36048w.isEmpty()) {
            Iterator<C8255pw.vf> it = this.f36048w.iterator();
            while (it.hasNext()) {
                C8255pw.vf next = it.next();
                if (m37432t(next) < this.f36042a) {
                    it.remove();
                    this.f36045mj.add(next);
                    if (next != null) {
                        next.m37575a();
                    }
                    m37439vf().execute(next);
                }
                if (this.f36045mj.size() >= this.f36047vf) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private int m37432t(C8255pw.vf vfVar) {
        Iterator<C8255pw.vf> it = this.f36045mj.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().m37577vf().equals(vfVar.m37577vf())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m37442vf(C8255pw c8255pw) {
        this.f36049y.add(c8255pw);
    }

    /* JADX INFO: renamed from: a */
    public void m37437a(C8255pw.vf vfVar) {
        m37434vf(this.f36045mj, vfVar, true);
    }

    /* JADX INFO: renamed from: a */
    public void m37438a(C8255pw c8255pw) {
        m37434vf(this.f36049y, c8255pw, false);
    }

    /* JADX INFO: renamed from: vf */
    private <T> void m37434vf(Deque<T> deque, T t, boolean z) {
        int iM37435a;
        Runnable runnable;
        synchronized (this) {
            try {
                if (!deque.remove(t)) {
                    throw new AssertionError("Call wasn't in-flight!");
                }
                if (z) {
                    m37433t();
                }
                iM37435a = m37435a();
                runnable = this.f36046t;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iM37435a != 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m37435a() {
        return this.f36045mj.size() + this.f36049y.size();
    }
}
