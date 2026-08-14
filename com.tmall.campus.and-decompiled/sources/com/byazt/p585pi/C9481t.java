package com.byazt.p585pi;

import com.byazt.p271az.C7125y;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.pi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 15})
public class C9481t extends AbstractC9479a {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f42351a;

    /* JADX INFO: renamed from: dt */
    public final AtomicBoolean f42352dt;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f42353l;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f42354t;

    /* JADX INFO: renamed from: vf */
    public final AtomicBoolean f42355vf;

    public C9481t(InterfaceC9124i interfaceC9124i, C7125y.t tVar) {
        super(interfaceC9124i);
        this.f42355vf = new AtomicBoolean(false);
        this.f42351a = new AtomicBoolean(false);
        this.f42354t = new AtomicBoolean(false);
        this.f42352dt = new AtomicBoolean(false);
        this.f42353l = new AtomicBoolean(false);
        this.f42339i = tVar;
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45329vf(int i, String str) {
        this.f42338g = i;
        this.f42337fo = str;
        this.f42351a.set(true);
        this.f42353l.set(true);
        m45337vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m45337vf() {
        InterfaceC9126t interfaceC9126t;
        if (this.f42352dt.get() && this.f42343z != 2 && (interfaceC9126t = this.f42340mj) != null) {
            m45336vf(interfaceC9126t, 2);
            return;
        }
        if (this.f42353l.get()) {
            InterfaceC9126t interfaceC9126t2 = this.f42341w;
            if (interfaceC9126t2 != null) {
                m45336vf(interfaceC9126t2, 1);
            } else if (this.f42354t.get()) {
                m45336vf((InterfaceC9126t) null, 3);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45336vf(InterfaceC9126t interfaceC9126t, int i) {
        if (!this.f42355vf.compareAndSet(false, true)) {
            if (interfaceC9126t != null) {
                interfaceC9126t.mo36761t();
                return;
            }
            return;
        }
        this.f42343z = i;
        if (i != 3) {
            if (interfaceC9126t != null) {
                interfaceC9126t.mo36762vf();
            }
        } else {
            InterfaceC9124i interfaceC9124i = this.f42342y;
            if (interfaceC9124i != null) {
                interfaceC9124i.mo36808vf(this.f42338g, this.f42337fo);
            }
        }
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45331vf(boolean z) {
        if (z) {
            this.f42352dt.set(true);
            m45337vf();
        } else {
            this.f42354t.set(true);
            m45337vf();
        }
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: t */
    public void mo45328t() {
        this.f42353l.set(true);
        m45337vf();
    }
}
