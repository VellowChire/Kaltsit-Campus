package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p846a.C12474i;

/* JADX INFO: loaded from: classes4.dex */
public class TaskCompletionSource<TResult> {
    private final C12474i<TResult> task = new C12474i<>();

    public TaskCompletionSource() {
    }

    public TaskCompletionSource(CancellationToken cancellationToken) {
        cancellationToken.register(new Runnable() { // from class: com.huawei.hmf.tasks.TaskCompletionSource.1
            @Override // java.lang.Runnable
            public void run() {
                TaskCompletionSource.this.task.m56183a();
            }
        });
    }

    public Task<TResult> getTask() {
        return this.task;
    }

    public void setException(Exception exc) {
        this.task.m56181a(exc);
    }

    public void setResult(TResult tresult) {
        this.task.m56182a(tresult);
    }
}
