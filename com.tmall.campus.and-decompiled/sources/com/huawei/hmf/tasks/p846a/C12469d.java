package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C12469d<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a */
    Executor f52855a;

    /* JADX INFO: renamed from: b */
    private OnCompleteListener<TResult> f52856b;

    /* JADX INFO: renamed from: c */
    private final Object f52857c = new Object();

    public C12469d(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f52856b = onCompleteListener;
        this.f52855a = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f52857c) {
            this.f52856b = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        this.f52855a.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.d.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C12469d.this.f52857c) {
                    try {
                        if (C12469d.this.f52856b != null) {
                            C12469d.this.f52856b.onComplete(task);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
