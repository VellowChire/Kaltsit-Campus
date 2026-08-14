package com.meishu.sdk.core.download;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.g */
/* JADX INFO: compiled from: DownloadThreadPool.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15968g {

    /* JADX INFO: renamed from: b */
    public static final TimeUnit f59861b = TimeUnit.HOURS;

    /* JADX INFO: renamed from: c */
    public static final BlockingQueue<Runnable> f59862c = new LinkedBlockingQueue(8);

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f59863a;

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor m71701a() {
        if (this.f59863a == null) {
            synchronized (C15968g.class) {
                try {
                    if (this.f59863a == null) {
                        this.f59863a = new ThreadPoolExecutor(3, 5, 1L, f59861b, f59862c, Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
                    }
                } finally {
                }
            }
        }
        return this.f59863a;
    }
}
