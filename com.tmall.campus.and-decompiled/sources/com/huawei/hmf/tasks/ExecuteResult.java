package com.huawei.hmf.tasks;

/* JADX INFO: loaded from: classes4.dex */
public interface ExecuteResult<TResult> {
    void cancel();

    void onComplete(Task<TResult> task);
}
