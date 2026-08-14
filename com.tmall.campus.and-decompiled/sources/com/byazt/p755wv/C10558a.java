package com.byazt.p755wv;

import android.os.Handler;
import android.os.Looper;
import com.byazt.p254ad.C6961a;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p296cc.C7329vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7876g;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8998vf;
import com.byazt.p655sk.AbstractRunnableC9942a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pto.C9524t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.wv.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC, 63})
public class C10558a implements InterfaceC7876g {

    /* JADX INFO: renamed from: i */
    public volatile C9524t f48142i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC7877i f48143mj;

    /* JADX INFO: renamed from: w */
    public volatile Handler f48144w;

    /* JADX INFO: renamed from: vf */
    public static final C7329vf f48140vf = new C7329vf();

    /* JADX INFO: renamed from: t */
    public static final long f48139t = System.currentTimeMillis();

    /* JADX INFO: renamed from: dt */
    public static long f48138dt = 0;

    /* JADX INFO: renamed from: a */
    public volatile int f48141a = 0;

    /* JADX INFO: renamed from: y */
    public final Comparator<InterfaceC7873a> f48145y = new Comparator<InterfaceC7873a>() { // from class: com.byazt.wv.a.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC7873a interfaceC7873a, InterfaceC7873a interfaceC7873a2) {
            return C10558a.this.m51599vf(interfaceC7873a, interfaceC7873a2);
        }
    };

    public C10558a(InterfaceC7877i interfaceC7877i) {
        this.f48143mj = interfaceC7877i;
    }

    /* JADX INFO: renamed from: vf */
    public void m51607vf(int i) {
        this.f48141a = i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m51604a() {
        return this.f48141a == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m51606t() {
        return this.f48141a == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public int m51599vf(InterfaceC7873a interfaceC7873a, InterfaceC7873a interfaceC7873a2) {
        long jMo39607vf;
        long jMo39603a;
        long jMo39603a2;
        long jMo39607vf2;
        if (interfaceC7873a == null) {
            return interfaceC7873a2 == null ? 0 : -1;
        }
        if (interfaceC7873a2 == null) {
            return 1;
        }
        if (interfaceC7873a.mo34748i() == interfaceC7873a2.mo34748i()) {
            if (interfaceC7873a.mo34752vf() != null) {
                jMo39607vf = interfaceC7873a.mo34752vf().mo39607vf();
                jMo39603a = interfaceC7873a.mo34752vf().mo39603a();
            } else {
                jMo39607vf = 0;
                jMo39603a = 0;
            }
            if (interfaceC7873a2.mo34752vf() != null) {
                jMo39607vf2 = interfaceC7873a2.mo34752vf().mo39607vf();
                jMo39603a2 = interfaceC7873a2.mo34752vf().mo39603a();
            } else {
                jMo39603a2 = 0;
                jMo39607vf2 = 0;
            }
            if (jMo39607vf == 0 || jMo39607vf2 == 0) {
                return 0;
            }
            long j = jMo39607vf - jMo39607vf2;
            if (Math.abs(j) > 2147483647L) {
                return 0;
            }
            if (j != 0) {
                return (int) j;
            }
            if (jMo39603a == 0 || jMo39603a2 == 0) {
                return 0;
            }
            return (int) (jMo39603a - jMo39603a2);
        }
        return interfaceC7873a.mo34748i() - interfaceC7873a2.mo34748i();
    }

    @Override // com.byazt.p376ft.InterfaceC7876g
    /* JADX INFO: renamed from: vf */
    public void mo34783vf(boolean z) {
        InterfaceC7877i interfaceC7877i = this.f48143mj;
        if (interfaceC7877i == null) {
            return;
        }
        m51609vf(interfaceC7877i.mo34788i());
        if (z) {
            mo34781vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    public C9524t m51605dt() {
        return this.f48142i;
    }

    /* JADX INFO: renamed from: vf */
    public void m51608vf(Handler handler) {
        this.f48144w = handler;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51609vf(String str) {
        try {
            if (this.f48142i != null || C8998vf.m42116vf(str) || this.f48143mj == null) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f48142i != null) {
                        return false;
                    }
                    this.f48142i = new C9524t(this.f48143mj, this);
                    this.f48142i.m45633w();
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            C6962t.m26526t(th.getMessage(), this.f48143mj);
            return false;
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7876g
    /* JADX INFO: renamed from: vf */
    public void mo34782vf(InterfaceC7873a interfaceC7873a) {
        InterfaceC7877i interfaceC7877i;
        if (interfaceC7873a == null || (interfaceC7877i = this.f48143mj) == null) {
            C6962t.m26524dt("error : log config is null", this.f48143mj);
            return;
        }
        String strMo34788i = interfaceC7877i.mo34788i();
        interfaceC7873a.mo34755vf(System.currentTimeMillis());
        m51609vf(strMo34788i);
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f48143mj.mo34785dt();
        C9524t c9524t = this.f48142i;
        if (c9524t != null) {
            m51602vf(interfaceC7874dtMo34785dt, interfaceC7873a);
            c9524t.m45649vf(interfaceC7873a, interfaceC7873a.mo34748i() == 4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51602vf(final InterfaceC7874dt interfaceC7874dt, InterfaceC7873a interfaceC7873a) {
        if (interfaceC7874dt != null) {
            try {
                if (interfaceC7874dt.mo34771t()) {
                    final long jMo39603a = (interfaceC7873a == null || interfaceC7873a.mo34752vf() == null) ? 0L : interfaceC7873a.mo34752vf().mo39603a();
                    if (jMo39603a == 1) {
                        f48138dt = System.currentTimeMillis();
                    }
                    C7329vf c7329vf = f48140vf;
                    AtomicLong atomicLongM30908cz = c7329vf.m30908cz();
                    C6961a.m26520vf(atomicLongM30908cz, 1, this.f48143mj);
                    if (C6963vf.m26576vf(interfaceC7873a)) {
                        c7329vf.m30918jq().incrementAndGet();
                    } else if (C6963vf.m26538a(interfaceC7873a)) {
                        c7329vf.m30906c().incrementAndGet();
                    }
                    if (atomicLongM30908cz.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor executorMo34778y = interfaceC7874dt.mo34778y();
                            if (executorMo34778y == null) {
                                executorMo34778y = interfaceC7874dt.mo34764g();
                            }
                            if (executorMo34778y != null) {
                                executorMo34778y.execute(new AbstractRunnableC9942a("report") { // from class: com.byazt.wv.a.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C10558a.this.m51601vf(interfaceC7874dt, jMo39603a);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        m51601vf(interfaceC7874dt, jMo39603a);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51601vf(InterfaceC7874dt interfaceC7874dt, long j) {
        C9524t c9524t = this.f48142i;
        if (interfaceC7874dt == null || c9524t == null) {
            return;
        }
        C7329vf c7329vf = f48140vf;
        c9524t.m45649vf(interfaceC7874dt.mo34772vf(c7329vf.m30937vf(j, this.f48143mj)), true);
        c7329vf.m30939w();
    }

    @Override // com.byazt.p376ft.InterfaceC7876g
    /* JADX INFO: renamed from: vf */
    public void mo34781vf() {
        InterfaceC7877i interfaceC7877i = this.f48143mj;
        if (interfaceC7877i == null || interfaceC7877i.mo34785dt() == null) {
            C6962t.m26522a("discard flush config is null", interfaceC7877i);
            return;
        }
        C6962t.m26522a("flushMemoryAndDB", interfaceC7877i);
        InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
        final C9524t c9524t = this.f48142i;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (c9524t != null) {
                c9524t.m45648vf(72, "start_child2");
                return;
            }
            return;
        }
        Executor executorMo34778y = interfaceC7874dtMo34785dt.mo34778y();
        if (executorMo34778y == null) {
            executorMo34778y = interfaceC7874dtMo34785dt.mo34764g();
        }
        if (executorMo34778y == null) {
            C6962t.m26522a("discard flush executor is null", interfaceC7877i);
        } else {
            executorMo34778y.execute(new AbstractRunnableC9942a("flush") { // from class: com.byazt.wv.a.3
                @Override // java.lang.Runnable
                public void run() {
                    C9524t c9524t2 = c9524t;
                    if (c9524t2 != null) {
                        c9524t2.m45648vf(72, "start_child1");
                    }
                }
            });
        }
    }
}
