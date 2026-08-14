package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C3552l implements InterfaceC3539ab {

    /* JADX INFO: renamed from: b */
    public static C3552l f4727b;

    /* JADX INFO: renamed from: i */
    public static final ThreadFactory f4728i = new ThreadFactoryC3554n();

    /* JADX INFO: renamed from: a */
    public Context f4729a;

    /* JADX INFO: renamed from: c */
    public ThreadPoolExecutor f4730c;

    /* JADX INFO: renamed from: d */
    public C3542b f4731d = C3542b.m2152a("android");

    /* JADX INFO: renamed from: e */
    public long f4732e;

    /* JADX INFO: renamed from: f */
    public long f4733f;

    /* JADX INFO: renamed from: g */
    public long f4734g;

    /* JADX INFO: renamed from: h */
    public int f4735h;

    public C3552l(Context context) {
        this.f4729a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f4728i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f4730c = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f4729a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* JADX INFO: renamed from: a */
    public static final C3552l m2176a(Context context) {
        C3552l c3552l = f4727b;
        return c3552l != null ? c3552l : m2177b(context);
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized C3552l m2177b(Context context) {
        C3552l c3552l = f4727b;
        if (c3552l != null) {
            return c3552l;
        }
        C3552l c3552l2 = new C3552l(context);
        f4727b = c3552l2;
        return c3552l2;
    }

    /* JADX INFO: renamed from: a */
    public final C3542b m2178a() {
        return this.f4731d;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3539ab
    /* JADX INFO: renamed from: a */
    public final Future<C3561u> mo2150a(AbstractC3560t abstractC3560t) {
        if (C3559s.m2213a(this.f4729a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f4730c.getActiveCount());
            objArr[1] = Long.valueOf(this.f4730c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f4730c.getTaskCount());
            long j = this.f4734g;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f4732e * 1000) / j) >> 10);
            int i = this.f4735h;
            objArr[4] = Long.valueOf(i != 0 ? this.f4733f / ((long) i) : 0L);
            objArr[5] = Long.valueOf(this.f4732e);
            objArr[6] = Long.valueOf(this.f4733f);
            objArr[7] = Long.valueOf(this.f4734g);
            objArr[8] = Integer.valueOf(this.f4735h);
            String.format(str, objArr);
        }
        CallableC3557q callableC3557q = new CallableC3557q(this, (C3555o) abstractC3560t);
        C3553m c3553m = new C3553m(this, callableC3557q, callableC3557q);
        this.f4730c.execute(c3553m);
        return c3553m;
    }

    /* JADX INFO: renamed from: a */
    public final void m2179a(long j) {
        this.f4732e += j;
    }

    /* JADX INFO: renamed from: b */
    public final void m2180b(long j) {
        this.f4733f += j;
        this.f4735h++;
    }

    /* JADX INFO: renamed from: c */
    public final void m2181c(long j) {
        this.f4734g += j;
    }
}
