package p007cj.mobile.p013jt.common.download;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.k */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2160k implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public int f3036a = 0;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder sb = new StringBuilder("JuTuiAd-Download-");
        int i = this.f3036a + 1;
        this.f3036a = i;
        sb.append(i);
        thread.setName(sb.toString());
        return thread;
    }
}
