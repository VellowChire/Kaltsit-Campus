package com.byazt.p329dn;

import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1063, 63})
public class RunnableC7539a implements Runnable {

    /* JADX INFO: renamed from: a */
    public Runnable f31950a;

    /* JADX INFO: renamed from: t */
    public boolean f31951t = false;

    /* JADX INFO: renamed from: vf */
    public C9709a f31952vf;

    public RunnableC7539a(C9709a c9709a, Runnable runnable) {
        this.f31952vf = c9709a;
        this.f31950a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        C9709a c9709a = this.f31952vf;
        if (c9709a != null && c9709a.m46597g() == 4) {
            this.f31952vf.m46660y().put("serverBidding_timeout", Boolean.TRUE);
        }
        this.f31951t = true;
        Runnable runnable = this.f31950a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32219vf() {
        return this.f31951t;
    }
}
