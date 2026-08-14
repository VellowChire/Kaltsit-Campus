package p007cj.mobile.p013jt.common.download;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2161l {

    /* JADX INFO: renamed from: c */
    public static final TimeUnit f3037c = TimeUnit.HOURS;

    /* JADX INFO: renamed from: d */
    public static final LinkedBlockingQueue f3038d = new LinkedBlockingQueue(8);

    /* JADX INFO: renamed from: a */
    public final int f3039a = 3;

    /* JADX INFO: renamed from: b */
    public ThreadPoolExecutor f3040b;

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor m1324a() {
        if (this.f3040b == null) {
            synchronized (C2161l.class) {
                try {
                    if (this.f3040b == null) {
                        this.f3040b = new ThreadPoolExecutor(this.f3039a, 5, 1L, f3037c, f3038d, new ThreadFactoryC2160k(), new ThreadPoolExecutor.AbortPolicy());
                    }
                } finally {
                }
            }
        }
        return this.f3040b;
    }
}
