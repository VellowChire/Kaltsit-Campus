package com.kwad.sdk.api.p1082a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.api.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14396a {
    private static final ExecutorService aIP = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    private static final Handler arT = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static Future<?> m66372a(AbstractRunnableC14397b abstractRunnableC14397b) {
        return aIP.submit(abstractRunnableC14397b);
    }
}
