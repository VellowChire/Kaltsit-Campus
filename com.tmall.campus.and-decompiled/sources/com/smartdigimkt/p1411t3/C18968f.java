package com.smartdigimkt.p1411t3;

import android.os.Handler;
import android.os.Looper;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1435x3.RejectedExecutionHandlerC19198a;
import com.smartdigimkt.p1435x3.ThreadFactoryC19203f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.smartdigimkt.t3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18968f implements InterfaceC18963a {

    /* JADX INFO: renamed from: a */
    public final Handler f70058a;

    /* JADX INFO: renamed from: b */
    public final ScheduledThreadPoolExecutor f70059b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f70060c;

    public C18968f() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        C19199b c19199b = C19202e.m78157a().f70787a;
        if (c19199b != null) {
            if (c19199b.f70781h == null) {
                synchronized (C19199b.class) {
                    try {
                        if (c19199b.f70781h == null) {
                            c19199b.f70781h = new ScheduledThreadPoolExecutor(0, new ThreadFactoryC19203f(), new RejectedExecutionHandlerC19198a(c19199b));
                        }
                    } finally {
                    }
                }
            }
            scheduledThreadPoolExecutor = c19199b.f70781h;
        } else {
            scheduledThreadPoolExecutor = null;
        }
        this.f70059b = scheduledThreadPoolExecutor;
        this.f70060c = new ConcurrentHashMap();
        this.f70058a = new Handler(Looper.getMainLooper());
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceC18963a
    /* JADX INFO: renamed from: a */
    public final void mo77882a(InterfaceRunnableC18964b interfaceRunnableC18964b, long j) {
        if (interfaceRunnableC18964b == null) {
            return;
        }
        if (interfaceRunnableC18964b.mo76481a()) {
            this.f70058a.postDelayed(interfaceRunnableC18964b, j);
            return;
        }
        try {
            this.f70060c.put(interfaceRunnableC18964b, this.f70059b.schedule(new RunnableC18967e(this, interfaceRunnableC18964b), j, TimeUnit.MILLISECONDS));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceC18963a
    /* JADX INFO: renamed from: a */
    public final void mo77881a(InterfaceRunnableC18964b interfaceRunnableC18964b) {
        Future future;
        try {
            if (this.f70058a != null && interfaceRunnableC18964b != null && interfaceRunnableC18964b.mo76481a()) {
                this.f70058a.removeCallbacks(interfaceRunnableC18964b);
            }
            if (interfaceRunnableC18964b == null || interfaceRunnableC18964b.mo76481a() || (future = (Future) this.f70060c.remove(interfaceRunnableC18964b)) == null) {
                return;
            }
            future.cancel(true);
        } catch (Throwable unused) {
        }
    }
}
