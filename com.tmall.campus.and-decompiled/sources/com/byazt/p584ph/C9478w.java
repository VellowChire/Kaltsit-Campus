package com.byazt.p584ph;

import android.content.Context;
import android.view.View;
import com.byazt.fdf.InterfaceC7759a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9100ot;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10649fo;
import com.byazt.p762xc.InterfaceC10655lg;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.ph.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 80})
public class C9478w implements InterfaceC10649fo {

    /* JADX INFO: renamed from: a */
    public C9474i f42327a;

    /* JADX INFO: renamed from: dt */
    public ScheduledFuture<?> f42328dt;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f42329i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public C10653ju f42330t;

    /* JADX INFO: renamed from: vf */
    public Context f42331vf;

    public C9478w(Context context, C9474i c9474i, InterfaceC10661y interfaceC10661y, C10653ju c10653ju, InterfaceC7759a interfaceC7759a) {
        this.f42331vf = context;
        this.f42327a = c9474i;
        this.f42330t = c10653ju;
        this.f42327a.m45297vf(interfaceC10661y);
        this.f42327a.m45292vf(interfaceC7759a);
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public boolean mo45324vf(final InterfaceC10649fo.vf vfVar) {
        int iM52018y = this.f42330t.m52018y();
        if (iM52018y < 0) {
            m45322vf(vfVar, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        } else {
            this.f42328dt = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getScheduledThreadPool().schedule(new vf(1, vfVar), iM52018y, TimeUnit.MILLISECONDS);
            this.f42327a.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.ph.w.1
                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30414vf(View view, C10651h c10651h) {
                    if (vfVar.mo51954t()) {
                        return;
                    }
                    C9100ot c9100ot = new C9100ot();
                    c9100ot.m42681vf(0);
                    ((C9472a) C9478w.this.f42330t).m45186s().mo34493vf(c9100ot);
                    C9478w.this.f42330t.m52006mj().mo34484ju();
                    InterfaceC10655lg interfaceC10655lgMo51952a = vfVar.mo51952a();
                    if (interfaceC10655lgMo51952a == null) {
                        return;
                    }
                    interfaceC10655lgMo51952a.mo34447vf(C9478w.this.f42327a, c10651h);
                    vfVar.mo51958vf(true);
                }

                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30413vf(int i, String str) {
                    InterfaceC10655lg interfaceC10655lgMo51952a;
                    C9100ot c9100ot = new C9100ot();
                    c9100ot.m42681vf(i);
                    c9100ot.m42683vf(str);
                    ((C9472a) C9478w.this.f42330t).m45186s().mo34493vf(c9100ot);
                    if (vfVar.mo51953a(C9478w.this)) {
                        vfVar.mo51956vf(C9478w.this);
                    } else {
                        if (vfVar.mo51954t() || (interfaceC10655lgMo51952a = vfVar.mo51952a()) == null) {
                            return;
                        }
                        interfaceC10655lgMo51952a.mo34431a_(i);
                    }
                }
            });
        }
        return true;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public void mo45323vf() {
        C9474i c9474i = this.f42327a;
        if (c9474i != null) {
            c9474i.m45288l();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45319a() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f42328dt;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f42328dt.cancel(false);
            this.f42328dt = null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.ph.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 610, 480})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: t */
        public int f42335t;

        /* JADX INFO: renamed from: vf */
        public InterfaceC10649fo.vf f42336vf;

        public vf(int i, InterfaceC10649fo.vf vfVar) {
            this.f42335t = i;
            this.f42336vf = vfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f42335t == 1) {
                C9478w.this.f42327a.m45300vf(true);
                C9478w.this.m45322vf(this.f42336vf, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45322vf(InterfaceC10649fo.vf vfVar, int i) {
        InterfaceC10655lg interfaceC10655lgMo51952a;
        if (vfVar.mo51954t() || this.f42329i.get()) {
            return;
        }
        m45319a();
        C9100ot c9100ot = new C9100ot();
        c9100ot.m42681vf(i);
        ((C9472a) this.f42330t).m45186s().mo34493vf(c9100ot);
        if (vfVar.mo51953a(this)) {
            vfVar.mo51956vf(this);
        } else {
            if (vfVar.mo51954t() || (interfaceC10655lgMo51952a = vfVar.mo51952a()) == null) {
                return;
            }
            vfVar.mo51958vf(true);
            interfaceC10655lgMo51952a.mo34431a_(i);
        }
        this.f42329i.getAndSet(true);
    }
}
