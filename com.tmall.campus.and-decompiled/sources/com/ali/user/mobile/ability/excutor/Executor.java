package com.ali.user.mobile.ability.excutor;

import com.ali.user.mobile.callback.DataCallback;

/* JADX INFO: loaded from: classes.dex */
public interface Executor {
    ExecutorResult execute(ExecutorContext executorContext, DataCallback<ExecutorResult> dataCallback);

    String executorName();

    Class paramClass();

    boolean supportSync();
}
