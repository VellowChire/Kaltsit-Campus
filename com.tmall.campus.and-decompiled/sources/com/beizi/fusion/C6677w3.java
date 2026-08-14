package com.beizi.fusion;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.beizi.fusion.w3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6677w3 {

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f26938a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private static volatile C6677w3 f26939b;

    /* JADX INFO: renamed from: c */
    private static volatile ThreadPoolExecutor f26940c;

    /* JADX INFO: renamed from: d */
    private static volatile ThreadPoolExecutor f26941d;

    /* JADX INFO: renamed from: e */
    private static volatile ThreadPoolExecutor f26942e;

    /* JADX INFO: renamed from: f */
    private static volatile ThreadPoolExecutor f26943f;

    private C6677w3() {
        if (f26938a.get()) {
            return;
        }
        m25193d();
    }

    /* JADX INFO: renamed from: b */
    public static C6677w3 m25192b() {
        if (f26939b == null) {
            synchronized (C6677w3.class) {
                try {
                    if (f26939b == null) {
                        f26939b = new C6677w3();
                    }
                } finally {
                }
            }
        }
        return f26939b;
    }

    /* JADX INFO: renamed from: d */
    public static void m25193d() {
        AtomicBoolean atomicBoolean = f26938a;
        if (atomicBoolean.get()) {
            return;
        }
        f26940c = AbstractC6427n4.m23278a();
        f26941d = AbstractC6427n4.m23279b();
        f26942e = AbstractC6427n4.m23281d();
        f26943f = AbstractC6427n4.m23280c();
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m25194a() {
        if (f26940c == null) {
            f26940c = AbstractC6427n4.m23278a();
        }
        return f26940c;
    }

    /* JADX INFO: renamed from: c */
    public ExecutorService m25195c() {
        if (f26941d == null) {
            f26941d = AbstractC6427n4.m23279b();
        }
        return f26941d;
    }

    /* JADX INFO: renamed from: e */
    public ExecutorService m25196e() {
        if (f26943f == null) {
            f26943f = AbstractC6427n4.m23280c();
        }
        return f26943f;
    }

    /* JADX INFO: renamed from: f */
    public ExecutorService m25197f() {
        if (f26942e == null) {
            f26942e = AbstractC6427n4.m23281d();
        }
        return f26942e;
    }
}
