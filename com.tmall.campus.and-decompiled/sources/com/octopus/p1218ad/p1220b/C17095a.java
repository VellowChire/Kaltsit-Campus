package com.octopus.p1218ad.p1220b;

import com.octopus.p1218ad.utils.ThreadUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.octopus.ad.b.a */
/* JADX INFO: compiled from: CountDownTimerSupport.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17095a {

    /* JADX INFO: renamed from: a */
    private Timer f62781a;

    /* JADX INFO: renamed from: b */
    private long f62782b;

    /* JADX INFO: renamed from: c */
    private long f62783c;

    /* JADX INFO: renamed from: d */
    private long f62784d;

    /* JADX INFO: renamed from: e */
    private InterfaceC17096b f62785e;

    /* JADX INFO: renamed from: f */
    private EnumC17097c f62786f = EnumC17097c.FINISH;

    public C17095a(long j, long j2) {
        m74086a(j);
        m74090b(j2);
    }

    /* JADX INFO: renamed from: a */
    public void m74093a() {
        if (this.f62781a == null) {
            EnumC17097c enumC17097c = this.f62786f;
            EnumC17097c enumC17097c2 = EnumC17097c.START;
            if (enumC17097c != enumC17097c2) {
                Timer timer = new Timer();
                this.f62781a = timer;
                timer.schedule(m74100g(), 0L, this.f62783c);
                this.f62786f = enumC17097c2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74095b() {
        if (this.f62781a == null || this.f62786f != EnumC17097c.START) {
            return;
        }
        m74092h();
        this.f62786f = EnumC17097c.PAUSE;
    }

    /* JADX INFO: renamed from: c */
    public void m74096c() {
        if (this.f62786f == EnumC17097c.PAUSE) {
            m74093a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74097d() {
        m74088a(true);
    }

    /* JADX INFO: renamed from: e */
    public void m74098e() {
        if (this.f62781a != null) {
            m74092h();
        }
        this.f62784d = this.f62782b;
        this.f62786f = EnumC17097c.FINISH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74088a(final boolean z) {
        if (this.f62781a != null) {
            m74092h();
            this.f62786f = EnumC17097c.FINISH;
            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C17095a.this.f62785e != null) {
                        if (z) {
                            C17095a.this.f62785e.mo74103b();
                        } else {
                            C17095a.this.f62785e.mo74101a();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    private void m74092h() {
        Timer timer = this.f62781a;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.f62781a;
        if (timer2 != null) {
            timer2.purge();
        }
        this.f62781a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m74099f() {
        return this.f62786f == EnumC17097c.START;
    }

    /* JADX INFO: renamed from: a */
    private void m74086a(long j) {
        this.f62782b = j;
        this.f62784d = j;
    }

    /* JADX INFO: renamed from: b */
    private void m74090b(long j) {
        this.f62783c = j;
    }

    /* JADX INFO: renamed from: a */
    public void m74094a(InterfaceC17096b interfaceC17096b) {
        this.f62785e = interfaceC17096b;
    }

    /* JADX INFO: renamed from: g */
    public TimerTask m74100g() {
        return new TimerTask() { // from class: com.octopus.ad.b.a.2

            /* JADX INFO: renamed from: b */
            private long f62790b = -1;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (this.f62790b < 0) {
                    this.f62790b = scheduledExecutionTime() - (C17095a.this.f62782b - C17095a.this.f62784d);
                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.b.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C17095a.this.f62785e != null) {
                                C17095a.this.f62785e.mo74102a(C17095a.this.f62784d);
                            }
                        }
                    });
                    return;
                }
                C17095a c17095a = C17095a.this;
                c17095a.f62784d = c17095a.f62782b - (scheduledExecutionTime() - this.f62790b);
                ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.b.a.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C17095a.this.f62785e != null) {
                            C17095a.this.f62785e.mo74102a(C17095a.this.f62784d);
                        }
                    }
                });
                if (C17095a.this.f62784d <= 0) {
                    C17095a.this.m74088a(false);
                }
            }
        };
    }
}
