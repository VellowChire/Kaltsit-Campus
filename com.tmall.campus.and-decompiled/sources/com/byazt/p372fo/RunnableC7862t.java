package com.byazt.p372fo;

import com.byazt.jce.RunnableC8505t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.fo.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 88, 15})
public class RunnableC7862t extends RunnableC8505t implements Runnable {

    /* JADX INFO: renamed from: dt */
    public final Runnable f33663dt;

    public RunnableC7862t(Runnable runnable) {
        super(runnable);
        this.f33663dt = runnable;
        m38947a(false);
        m38954vf(false);
    }

    @Override // com.byazt.jce.RunnableC8505t, java.lang.Runnable
    public void run() {
        this.f33663dt.run();
    }
}
