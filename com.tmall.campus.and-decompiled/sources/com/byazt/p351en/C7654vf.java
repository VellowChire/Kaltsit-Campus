package com.byazt.p351en;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.en.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2283, 16})
public final class C7654vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C7654vf f32592vf;

    /* JADX INFO: renamed from: a */
    public volatile ThreadPoolExecutor f32593a = null;

    /* JADX INFO: renamed from: t */
    public final Handler f32594t;

    private C7654vf() {
        HandlerThread handlerThread = new HandlerThread("csj_api_main");
        handlerThread.start();
        this.f32594t = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: vf */
    public static C7654vf m33164vf() {
        if (f32592vf == null) {
            synchronized (C7654vf.class) {
                f32592vf = new C7654vf();
            }
        }
        return f32592vf;
    }

    /* JADX INFO: renamed from: a */
    public Handler m33165a() {
        return this.f32594t;
    }

    /* JADX INFO: renamed from: t */
    public Handler m33167t() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: vf */
    public void m33168vf(Runnable runnable) {
        if (runnable != null) {
            try {
                this.f32594t.post(runnable);
            } catch (Throwable th) {
                C7565w.m32366vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public ExecutorService m33166dt() {
        if (this.f32593a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, Integer.MAX_VALUE, 1000L, TimeUnit.MILLISECONDS, new SynchronousQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.f32593a = threadPoolExecutor;
        }
        return this.f32593a;
    }
}
