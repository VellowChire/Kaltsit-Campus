package com.byazt.p329dn;

import android.os.Handler;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1063, 15})
public class C7542t implements InterfaceC7543vf {

    /* JADX INFO: renamed from: a */
    public RunnableC7539a f31953a;

    /* JADX INFO: renamed from: vf */
    public Handler f31954vf;

    @Override // com.byazt.p329dn.InterfaceC7543vf
    /* JADX INFO: renamed from: vf */
    public void mo32221vf(Handler handler, C9709a c9709a, RunnableC7539a runnableC7539a) {
        this.f31954vf = handler;
        this.f31953a = runnableC7539a;
        if (handler == null || runnableC7539a == null || c9709a == null) {
            return;
        }
        c9709a.m46660y().put("serverBidding_timeout", Boolean.FALSE);
        handler.postDelayed(runnableC7539a, c9709a.m46595fo());
    }

    @Override // com.byazt.p329dn.InterfaceC7543vf
    /* JADX INFO: renamed from: vf */
    public void mo32220vf() {
        RunnableC7539a runnableC7539a;
        if (this.f31954vf == null || (runnableC7539a = this.f31953a) == null || runnableC7539a.m32219vf()) {
            return;
        }
        this.f31954vf.removeCallbacks(this.f31953a);
        this.f31953a.run();
    }
}
