package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C12467b<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a */
    private OnCanceledListener f52848a;

    /* JADX INFO: renamed from: b */
    private Executor f52849b;

    /* JADX INFO: renamed from: c */
    private final Object f52850c = new Object();

    public C12467b(Executor executor, OnCanceledListener onCanceledListener) {
        this.f52848a = onCanceledListener;
        this.f52849b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f52850c) {
            this.f52848a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> task) {
        if (task.isCanceled()) {
            this.f52849b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C12467b.this.f52850c) {
                        try {
                            if (C12467b.this.f52848a != null) {
                                C12467b.this.f52848a.onCanceled();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }
}
