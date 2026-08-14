package com.kwad.framework.filedownloader.p1064b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14270a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14263c implements InterfaceC14261a {
    private volatile Thread aAD;
    private Handler handler;
    private volatile List<Integer> aAB = new CopyOnWriteArrayList();
    private AtomicInteger aAC = new AtomicInteger();
    private final C14262b aAy = new C14262b();
    private final C14264d aAz = new C14264d();
    private final long aAA = C14293e.m65884Dz().aDt;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m65646a(C14263c c14263c, Thread thread) {
        c14263c.aAD = null;
        return null;
    }

    public C14263c() {
        HandlerThread handlerThread = new HandlerThread(C14294f.m65912cp("RemitHandoverToDB"), 10);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.kwad.framework.filedownloader.b.c.1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (C14263c.this.aAD != null) {
                        LockSupport.unpark(C14263c.this.aAD);
                        C14263c.m65646a(C14263c.this, (Thread) null);
                    }
                    return false;
                }
                try {
                    C14263c.this.aAC.set(i);
                    C14263c.this.m65650cH(i);
                    C14263c.this.aAB.add(Integer.valueOf(i));
                    return false;
                } finally {
                    C14263c.this.aAC.set(0);
                    if (C14263c.this.aAD != null) {
                        LockSupport.unpark(C14263c.this.aAD);
                        C14263c.m65646a(C14263c.this, (Thread) null);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cH */
    public void m65650cH(int i) {
        this.aAz.mo65631b(this.aAy.mo65634cC(i));
        List<C14270a> listMo65635cD = this.aAy.mo65635cD(i);
        this.aAz.mo65636cE(i);
        Iterator<C14270a> it = listMo65635cD.iterator();
        while (it.hasNext()) {
            this.aAz.mo65629a(it.next());
        }
    }

    /* JADX INFO: renamed from: cI */
    private boolean m65651cI(int i) {
        return !this.aAB.contains(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cB */
    public final void mo65633cB(int i) {
        this.handler.sendEmptyMessageDelayed(i, this.aAA);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cC */
    public final C14272c mo65634cC(int i) {
        return this.aAy.mo65634cC(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cD */
    public final List<C14270a> mo65635cD(int i) {
        return this.aAy.mo65635cD(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cE */
    public final void mo65636cE(int i) {
        this.aAy.mo65636cE(i);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65636cE(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65629a(C14270a c14270a) {
        this.aAy.mo65629a(c14270a);
        if (m65651cI(c14270a.getId())) {
            return;
        }
        this.aAz.mo65629a(c14270a);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65624a(int i, int i2, long j) {
        this.aAy.mo65624a(i, i2, j);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65624a(i, i2, j);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65630b(int i, long j) {
        this.aAy.mo65630b(i, j);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65630b(i, j);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: w */
    public final void mo65640w(int i, int i2) {
        this.aAy.mo65640w(i, i2);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65640w(i, i2);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65631b(C14272c c14272c) {
        this.aAy.mo65631b(c14272c);
        if (m65651cI(c14272c.getId())) {
            return;
        }
        this.aAz.mo65631b(c14272c);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cF */
    public final boolean mo65637cF(int i) {
        this.aAz.mo65637cF(i);
        return this.aAy.mo65637cF(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    public final void clear() {
        this.aAy.clear();
        this.aAz.clear();
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65626a(int i, String str, long j, long j2, int i2) {
        this.aAy.mo65626a(i, str, j, j2, i2);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65626a(i, str, j, j2, i2);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65625a(int i, long j, String str, String str2) {
        this.aAy.mo65625a(i, j, str, str2);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65625a(i, j, str, str2);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cG */
    public final void mo65638cG(int i) {
        this.aAy.mo65638cG(i);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65638cG(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65627a(int i, Throwable th) {
        this.aAy.mo65627a(i, th);
        if (m65651cI(i)) {
            return;
        }
        this.aAz.mo65627a(i, th);
    }

    /* JADX INFO: renamed from: cJ */
    private void m65652cJ(int i) {
        this.handler.removeMessages(i);
        if (this.aAC.get() == i) {
            this.aAD = Thread.currentThread();
            this.handler.sendEmptyMessage(0);
            LockSupport.park();
            return;
        }
        m65650cH(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65628a(int i, Throwable th, long j) {
        this.aAy.mo65628a(i, th, j);
        if (m65651cI(i)) {
            m65652cJ(i);
        }
        this.aAz.mo65628a(i, th, j);
        this.aAB.remove(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: c */
    public final void mo65632c(int i, long j) {
        this.aAy.mo65632c(i, j);
        if (m65651cI(i)) {
            this.handler.removeMessages(i);
            if (this.aAC.get() == i) {
                this.aAD = Thread.currentThread();
                this.handler.sendEmptyMessage(0);
                LockSupport.park();
                this.aAz.mo65632c(i, j);
            }
        } else {
            this.aAz.mo65632c(i, j);
        }
        this.aAB.remove(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: d */
    public final void mo65639d(int i, long j) {
        this.aAy.mo65639d(i, j);
        if (m65651cI(i)) {
            m65652cJ(i);
        }
        this.aAz.mo65639d(i, j);
        this.aAB.remove(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: BR */
    public final InterfaceC14261a.a mo65623BR() {
        C14264d c14264d = this.aAz;
        C14262b c14262b = this.aAy;
        return c14264d.m65664a(c14262b.aAv, c14262b.aAw);
    }
}
