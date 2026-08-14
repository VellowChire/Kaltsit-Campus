package com.alipay.android.phone.mrpc.core;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3553m extends FutureTask<C3561u> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CallableC3557q f4736a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3552l f4737b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3553m(C3552l c3552l, Callable callable, CallableC3557q callableC3557q) {
        super(callable);
        this.f4737b = c3552l;
        this.f4736a = callableC3557q;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C3555o c3555oM2211a = this.f4736a.m2211a();
        if (c3555oM2211a.m2214f() == null) {
            super.done();
            return;
        }
        try {
            get();
            if (!isCancelled() && !c3555oM2211a.m2216h()) {
                return;
            }
            c3555oM2211a.m2215g();
            if (isCancelled() && isDone()) {
                return;
            }
            cancel(false);
        } catch (InterruptedException e) {
            e.toString();
        } catch (CancellationException unused) {
            c3555oM2211a.m2215g();
        } catch (ExecutionException e2) {
            if (e2.getCause() == null || !(e2.getCause() instanceof HttpException)) {
                e2.toString();
                return;
            }
            HttpException httpException = (HttpException) e2.getCause();
            httpException.getCode();
            httpException.getMsg();
        } catch (Throwable th) {
            throw new RuntimeException("An error occured while executing http request", th);
        }
    }
}
