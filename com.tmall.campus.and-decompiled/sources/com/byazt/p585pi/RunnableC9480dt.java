package com.byazt.p585pi;

import com.byazt.p271az.C7125y;
import com.byazt.p445ir.C8395a;
import com.byazt.p505ln.C8811fo;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.pi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 71})
public class RunnableC9480dt extends AbstractC9479a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f42344a;

    /* JADX INFO: renamed from: dt */
    public final AtomicBoolean f42345dt;

    /* JADX INFO: renamed from: h */
    public final String f42346h;

    /* JADX INFO: renamed from: ju */
    public final int f42347ju;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f42348l;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f42349t;

    /* JADX INFO: renamed from: vf */
    public final AtomicBoolean f42350vf;

    public RunnableC9480dt(InterfaceC9124i interfaceC9124i, C7125y.t tVar, int i, String str) {
        super(interfaceC9124i);
        this.f42350vf = new AtomicBoolean(false);
        this.f42344a = new AtomicBoolean(false);
        this.f42349t = new AtomicBoolean(false);
        this.f42345dt = new AtomicBoolean(false);
        this.f42348l = new AtomicBoolean(false);
        this.f42339i = tVar;
        this.f42347ju = i;
        this.f42346h = str;
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45329vf(int i, String str) {
        this.f42338g = i;
        this.f42337fo = str;
        this.f42349t.set(true);
        this.f42348l.set(true);
        m45334a();
    }

    /* JADX INFO: renamed from: vf */
    public void m45335vf() {
        C8811fo.m40998a().postDelayed(this, m45332i());
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f42350vf.set(true);
        m45334a();
    }

    /* JADX INFO: renamed from: a */
    public void m45334a() {
        InterfaceC9126t interfaceC9126t;
        if (this.f42348l.get()) {
            C8811fo.m40998a().removeCallbacks(this);
            InterfaceC9126t interfaceC9126t2 = this.f42341w;
            if (interfaceC9126t2 != null) {
                m45333vf(interfaceC9126t2, 1);
                return;
            }
            if (this.f42345dt.get()) {
                if (this.f42349t.get()) {
                    if (this.f42339i.m29092vf("forbid_realtime_use_cache", new C7125y.a.vf().m29041vf(this.f42338g).m29046vf())) {
                        m45333vf((InterfaceC9126t) null, 3);
                        return;
                    }
                }
                InterfaceC9126t interfaceC9126t3 = this.f42340mj;
                if (interfaceC9126t3 != null) {
                    m45333vf(interfaceC9126t3, 2);
                    return;
                } else {
                    m45333vf((InterfaceC9126t) null, 3);
                    return;
                }
            }
            return;
        }
        if (this.f42350vf.get() && this.f42345dt.get()) {
            if (C7125y.m29028vf(this.f42343z).m29092vf("forbid_realtime_use_cache", new C7125y.a.vf().m29041vf(-666).m29046vf()) || (interfaceC9126t = this.f42340mj) == null) {
                return;
            }
            m45333vf(interfaceC9126t, 2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45333vf(InterfaceC9126t interfaceC9126t, int i) {
        InterfaceC9126t interfaceC9126t2;
        InterfaceC9126t interfaceC9126t3;
        if (this.f42344a.compareAndSet(false, true)) {
            this.f42343z = i;
            if (i == 3) {
                InterfaceC9124i interfaceC9124i = this.f42342y;
                if (interfaceC9124i != null) {
                    interfaceC9124i.mo36808vf(this.f42338g, this.f42337fo);
                }
            } else if (interfaceC9126t != null) {
                interfaceC9126t.mo36762vf();
            }
            if (i == 1 && (interfaceC9126t3 = this.f42340mj) != null) {
                interfaceC9126t3.mo36761t();
            }
            if (i != 2 || (interfaceC9126t2 = this.f42341w) == null) {
                return;
            }
            interfaceC9126t2.mo36761t();
            return;
        }
        if (i == this.f42343z || interfaceC9126t == null) {
            return;
        }
        interfaceC9126t.mo36761t();
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45331vf(boolean z) {
        this.f42345dt.set(true);
        m45334a();
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: t */
    public void mo45328t() {
        this.f42348l.set(true);
        m45334a();
    }

    /* JADX INFO: renamed from: i */
    private long m45332i() {
        long jM38455vf = C8395a.m38450vf().m38455vf(this.f42347ju, this.f42346h);
        if (jM38455vf > 0) {
            return jM38455vf;
        }
        C7125y.t tVar = this.f42339i;
        if (tVar == null || tVar.m29093w() <= 0) {
            return 10000L;
        }
        return this.f42339i.m29093w();
    }
}
