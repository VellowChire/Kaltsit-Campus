package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C12473h<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a */
    private OnSuccessListener<TResult> f52873a;

    /* JADX INFO: renamed from: b */
    private Executor f52874b;

    /* JADX INFO: renamed from: c */
    private final Object f52875c = new Object();

    public C12473h(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        this.f52873a = onSuccessListener;
        this.f52874b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f52875c) {
            this.f52873a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (!task.isSuccessful() || task.isCanceled()) {
            return;
        }
        this.f52874b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.h.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C12473h.this.f52875c) {
                    try {
                        if (C12473h.this.f52873a != null) {
                            C12473h.this.f52873a.onSuccess(task.getResult());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
