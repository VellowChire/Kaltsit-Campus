package com.huawei.hms.push;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.huawei.hms.push.u */
/* JADX INFO: compiled from: ReceiverThreadPoolExecutor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12719u {

    /* JADX INFO: renamed from: a */
    public static final Object f53603a = new Object();

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor f53604b = new ThreadPoolExecutor(1, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m57289a() {
        ThreadPoolExecutor threadPoolExecutor;
        synchronized (f53603a) {
            threadPoolExecutor = f53604b;
        }
        return threadPoolExecutor;
    }
}
