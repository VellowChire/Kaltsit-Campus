package com.byazt.p762xc;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p505ln.C8826qa;
import com.byazt.p615qt.AbstractC9667vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10649fo;
import com.byazt.p823zt.C11196i;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.xc.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.CycleType.TYPE_WAVE_PHASE, 50})
public class C10657qa implements InterfaceC10649fo {

    /* JADX INFO: renamed from: a */
    public AbstractC9667vf f48595a;

    /* JADX INFO: renamed from: dt */
    public C10653ju f48596dt;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture<?> f48597i;

    /* JADX INFO: renamed from: t */
    public InterfaceC10661y f48598t;

    /* JADX INFO: renamed from: vf */
    public Context f48599vf;

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f48600w = new AtomicBoolean(false);

    public C10657qa(Context context, C10653ju c10653ju, AbstractC9667vf abstractC9667vf, InterfaceC10661y interfaceC10661y) {
        this.f48599vf = context;
        this.f48596dt = c10653ju;
        this.f48598t = interfaceC10661y;
        this.f48595a = abstractC9667vf;
        abstractC9667vf.m46208vf(this.f48598t);
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public boolean mo45324vf(final InterfaceC10649fo.vf vfVar) {
        int iM52018y = this.f48596dt.m52018y();
        if (iM52018y < 0) {
            m52090vf(vfVar, 107, "time is ".concat(String.valueOf(iM52018y)));
        } else {
            this.f48597i = C11196i.m54934vf(new vf(1, vfVar), iM52018y, TimeUnit.MILLISECONDS);
            this.f48595a.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.xc.qa.1
                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30414vf(View view, C10651h c10651h) {
                    InterfaceC10655lg interfaceC10655lgMo51952a;
                    C10657qa.this.m52089t();
                    if (vfVar.mo51954t() || (interfaceC10655lgMo51952a = vfVar.mo51952a()) == null) {
                        return;
                    }
                    interfaceC10655lgMo51952a.mo34447vf(C10657qa.this.f48595a, c10651h);
                    vfVar.mo51958vf(true);
                }

                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30413vf(int i, String str) {
                    C10657qa.this.m52090vf(vfVar, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public void mo45323vf() {
        this.f48595a.mo34636dt();
        m52089t();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC9667vf m52093a() {
        return this.f48595a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m52089t() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f48597i;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f48597i.cancel(false);
            this.f48597i = null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.xc.qa$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, TypedValues.CycleType.TYPE_WAVE_PHASE, 660})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: t */
        public int f48604t;

        /* JADX INFO: renamed from: vf */
        public InterfaceC10649fo.vf f48605vf;

        public vf(int i, InterfaceC10649fo.vf vfVar) {
            this.f48604t = i;
            this.f48605vf = vfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f48604t == 1) {
                C10657qa.this.f48595a.m46210vf(true);
                C10657qa.this.m52090vf(this.f48605vf, 107, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m52090vf(InterfaceC10649fo.vf vfVar, int i, String str) {
        InterfaceC10655lg interfaceC10655lgMo51952a;
        if (vfVar.mo51954t() || this.f48600w.get()) {
            return;
        }
        m52089t();
        this.f48596dt.m52006mj().mo34492vf(i, str);
        if (vfVar.mo51953a(this)) {
            vfVar.mo51956vf(this);
        } else {
            if (vfVar.mo51954t() || (interfaceC10655lgMo51952a = vfVar.mo51952a()) == null) {
                return;
            }
            vfVar.mo51958vf(true);
            interfaceC10655lgMo51952a.mo34431a_(i);
        }
        this.f48600w.getAndSet(true);
    }
}
