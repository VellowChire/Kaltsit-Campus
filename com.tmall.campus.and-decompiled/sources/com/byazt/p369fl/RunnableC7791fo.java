package com.byazt.p369fl;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.fl.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 705, 88})
public class RunnableC7791fo implements Runnable {

    /* JADX INFO: renamed from: vf */
    public WeakReference<Runnable> f33272vf;

    public RunnableC7791fo(Runnable runnable) {
        this.f33272vf = new WeakReference<>(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f33272vf.get();
        if (runnable != null) {
            runnable.run();
        }
    }
}
