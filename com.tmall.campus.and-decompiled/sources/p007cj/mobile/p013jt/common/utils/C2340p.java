package p007cj.mobile.p013jt.common.utils;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2340p {

    /* JADX INFO: renamed from: b */
    public static final int f3319b;

    /* JADX INFO: renamed from: c */
    public static final int f3320c;

    /* JADX INFO: renamed from: d */
    public static final LinkedBlockingQueue f3321d;

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f3322a = new ThreadPoolExecutor(f3319b, f3320c, 30, TimeUnit.SECONDS, f3321d, new ThreadFactoryC2335n(0), new ThreadPoolExecutor.CallerRunsPolicy());

    static {
        int iMax = Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4));
        f3319b = iMax;
        f3320c = iMax * 2;
        f3321d = new LinkedBlockingQueue(128);
    }
}
