package com.beizi.fusion;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.beizi.fusion.x3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6750x3 {

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f27537a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private static volatile C6750x3 f27538b;

    /* JADX INFO: renamed from: c */
    private static volatile ThreadPoolExecutor f27539c;

    /* JADX INFO: renamed from: d */
    private static volatile ThreadPoolExecutor f27540d;

    /* JADX INFO: renamed from: e */
    private static volatile ThreadPoolExecutor f27541e;

    /* JADX INFO: renamed from: f */
    private static volatile ThreadPoolExecutor f27542f;

    /* JADX INFO: renamed from: g */
    private static volatile ScheduledThreadPoolExecutor f27543g;

    private C6750x3() {
        if (f27537a.get()) {
            return;
        }
        m25675f();
    }

    /* JADX INFO: renamed from: c */
    public static C6750x3 m25674c() {
        if (f27538b == null) {
            synchronized (C6750x3.class) {
                try {
                    if (f27538b == null) {
                        f27538b = new C6750x3();
                    }
                } finally {
                }
            }
        }
        return f27538b;
    }

    /* JADX INFO: renamed from: f */
    public static void m25675f() {
        AtomicBoolean atomicBoolean = f27537a;
        if (atomicBoolean.get()) {
            return;
        }
        f27539c = AbstractC6455o4.m23479b();
        f27541e = AbstractC6455o4.m23480c();
        f27542f = AbstractC6455o4.m23481d();
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m25676a() {
        if (f27540d == null) {
            f27540d = AbstractC6455o4.m23478a();
        }
        return f27540d;
    }

    /* JADX INFO: renamed from: b */
    public ExecutorService m25677b() {
        if (f27539c == null) {
            f27539c = AbstractC6455o4.m23479b();
        }
        return f27539c;
    }

    /* JADX INFO: renamed from: d */
    public ScheduledThreadPoolExecutor m25678d() {
        if (f27543g == null) {
            f27543g = AbstractC6455o4.m23482e();
        }
        return f27543g;
    }

    /* JADX INFO: renamed from: e */
    public ExecutorService m25679e() {
        if (f27541e == null) {
            f27541e = AbstractC6455o4.m23480c();
        }
        return f27541e;
    }

    /* JADX INFO: renamed from: g */
    public ExecutorService m25680g() {
        if (f27542f == null) {
            f27542f = AbstractC6455o4.m23481d();
        }
        return f27542f;
    }
}
