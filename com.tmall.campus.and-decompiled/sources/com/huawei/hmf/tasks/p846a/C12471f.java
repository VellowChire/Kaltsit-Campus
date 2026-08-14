package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C12471f<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a */
    private OnFailureListener f52866a;

    /* JADX INFO: renamed from: b */
    private Executor f52867b;

    /* JADX INFO: renamed from: c */
    private final Object f52868c = new Object();

    public C12471f(Executor executor, OnFailureListener onFailureListener) {
        this.f52866a = onFailureListener;
        this.f52867b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f52868c) {
            this.f52866a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        this.f52867b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.f.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C12471f.this.f52868c) {
                    try {
                        if (C12471f.this.f52866a != null) {
                            C12471f.this.f52866a.onFailure(task.getException());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
