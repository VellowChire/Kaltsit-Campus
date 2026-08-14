package com.byazt.p585pi;

import com.byazt.p271az.C7125y;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.pi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 16})
public abstract class AbstractC9482vf extends AbstractC9479a {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f42356a;

    /* JADX INFO: renamed from: dt */
    public final AtomicBoolean f42357dt;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f42358t;

    /* JADX INFO: renamed from: vf */
    public final AtomicBoolean f42359vf;

    /* JADX INFO: renamed from: vf */
    public abstract void mo42881vf();

    public AbstractC9482vf(InterfaceC9124i interfaceC9124i, C7125y.t tVar) {
        super(interfaceC9124i);
        this.f42359vf = new AtomicBoolean(false);
        this.f42356a = new AtomicBoolean(false);
        this.f42358t = new AtomicBoolean(false);
        this.f42357dt = new AtomicBoolean(false);
        this.f42339i = tVar;
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45329vf(int i, String str) {
        this.f42338g = i;
        this.f42337fo = str;
        this.f42357dt.set(true);
        m45339a();
    }

    /* JADX INFO: renamed from: a */
    public void m45339a() {
        InterfaceC9126t interfaceC9126t;
        if (this.f42358t.get() && (interfaceC9126t = this.f42340mj) != null) {
            m45338vf(interfaceC9126t, 2);
            return;
        }
        if (this.f42357dt.get()) {
            InterfaceC9126t interfaceC9126t2 = this.f42341w;
            if (interfaceC9126t2 != null) {
                m45338vf(interfaceC9126t2, 1);
            } else {
                m45338vf((InterfaceC9126t) null, 3);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45338vf(InterfaceC9126t interfaceC9126t, int i) {
        if (this.f42359vf.compareAndSet(false, true)) {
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
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: vf */
    public void mo45331vf(boolean z) {
        if (z) {
            this.f42358t.set(true);
            m45339a();
        } else {
            this.f42356a.set(true);
            mo42881vf();
        }
    }

    @Override // com.byazt.p585pi.AbstractC9479a
    /* JADX INFO: renamed from: t */
    public void mo45328t() {
        this.f42357dt.set(true);
        m45339a();
    }
}
