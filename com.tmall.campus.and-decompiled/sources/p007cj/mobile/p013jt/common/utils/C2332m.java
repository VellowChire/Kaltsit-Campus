package p007cj.mobile.p013jt.common.utils;

import android.os.Process;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2332m extends Thread {
    public C2332m(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
