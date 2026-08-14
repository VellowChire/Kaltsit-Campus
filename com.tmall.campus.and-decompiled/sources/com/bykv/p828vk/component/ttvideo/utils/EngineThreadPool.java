package com.bykv.p828vk.component.ttvideo.utils;

import com.byazt.p403ha.C8097dt;
import com.byazt.p691tz.ThreadFactoryC10187y;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class EngineThreadPool {

    /* JADX INFO: renamed from: a */
    private static ThreadPoolExecutor f51883a;

    /* JADX INFO: renamed from: a */
    public static ExecutorService m55285a() {
        if (f51883a == null) {
            synchronized (EngineThreadPool.class) {
                try {
                    if (f51883a == null) {
                        C8097dt c8097dt = new C8097dt(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC10187y("EngineThreadPool"));
                        f51883a = c8097dt;
                        c8097dt.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f51883a;
    }

    public static void setExcutorInstance(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (EngineThreadPool.class) {
            f51883a = threadPoolExecutor;
        }
    }
}
