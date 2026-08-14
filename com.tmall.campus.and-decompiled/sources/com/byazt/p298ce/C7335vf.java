package com.byazt.p298ce;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.byazt.p403ha.C8097dt;
import com.byazt.p554nw.C9254vf;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.ThreadFactoryC10187y;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ce.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1920, 16})
public class C7335vf {

    /* JADX INFO: renamed from: vf */
    public static final int f31025vf = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final C9254vf.vf<Executor> f31022a = new C9254vf.vf<Executor>() { // from class: com.byazt.ce.vf.1
        @Override // com.byazt.p554nw.C9254vf.vf
        @SuppressLint({"CI_NotAllowInvokeExecutorsMethods"})
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Executor mo30978a(Object... objArr) {
            return new C8097dt((int) (((double) C7335vf.f31025vf) * 0.5d), Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC10187y("xecutorUtil$1"));
        }
    };

    /* JADX INFO: renamed from: t */
    public static final C9254vf.vf<ExecutorService> f31024t = new C9254vf.vf<ExecutorService>() { // from class: com.byazt.ce.vf.2
        @Override // com.byazt.p554nw.C9254vf.vf
        @SuppressLint({"CI_NotAllowInvokeExecutorsMethods"})
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public ExecutorService mo30978a(Object... objArr) {
            return new C8097dt((int) (((double) C7335vf.f31025vf) * 0.5d), Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC10187y("xecutorUtil$2"));
        }
    };

    /* JADX INFO: renamed from: dt */
    public static final C9254vf.vf<Handler> f31023dt = new C9254vf.vf<Handler>() { // from class: com.byazt.ce.vf.3
        @Override // com.byazt.p554nw.C9254vf.vf
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Handler mo30978a(Object... objArr) {
            return new Handler(C9552ju.m45799mj());
        }
    };

    /* JADX INFO: renamed from: t */
    private static Executor m30974t() {
        return f31022a.m43678t(new Object[0]);
    }

    /* JADX INFO: renamed from: dt */
    private static ExecutorService m30973dt() {
        return f31024t.m43678t(new Object[0]);
    }

    /* JADX INFO: renamed from: vf */
    public static Handler m30975vf() {
        return f31023dt.m43678t(new Object[0]);
    }

    /* JADX INFO: renamed from: vf */
    public static void m30977vf(Runnable runnable) {
        m30974t().execute(runnable);
    }

    /* JADX INFO: renamed from: vf */
    public static <T> Future<T> m30976vf(Callable<T> callable) {
        return m30973dt().submit(callable);
    }
}
