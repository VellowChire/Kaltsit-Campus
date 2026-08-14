package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p846a.C12474i;
import com.huawei.hmf.tasks.p846a.C12475j;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class Tasks {
    private static C12475j IMPL = new C12475j();

    public static Task<List<Task<?>>> allOf(Collection<? extends Task<?>> collection) {
        return C12475j.m56185a(collection);
    }

    public static Task<List<Task<?>>> allOf(Task<?>... taskArr) {
        return C12475j.m56185a((Collection<? extends Task<?>>) Arrays.asList(taskArr));
    }

    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        C12475j.m56187a("await must not be called on the UI thread");
        if (task.isComplete()) {
            return (TResult) C12475j.m56186a((Task) task);
        }
        C12475j.a aVar = new C12475j.a();
        task.addOnSuccessListener(aVar).addOnFailureListener(aVar);
        aVar.f52904a.await();
        return (TResult) C12475j.m56186a((Task) task);
    }

    public static <TResult> TResult await(Task<TResult> task, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C12475j.m56187a("await must not be called on the UI thread");
        if (!task.isComplete()) {
            C12475j.a aVar = new C12475j.a();
            task.addOnSuccessListener(aVar).addOnFailureListener(aVar);
            if (!aVar.f52904a.await(j, timeUnit)) {
                throw new TimeoutException("Timed out waiting for Task");
            }
        }
        return (TResult) C12475j.m56186a((Task) task);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return IMPL.m56190a(TaskExecutors.immediate(), callable);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return IMPL.m56190a(TaskExecutors.background(), callable);
    }

    public static <TResult> Task<TResult> callInBackground(Executor executor, Callable<TResult> callable) {
        return IMPL.m56190a(executor, callable);
    }

    public static <TResult> Task<TResult> fromCanceled() {
        C12474i c12474i = new C12474i();
        c12474i.m56183a();
        return c12474i;
    }

    public static <TResult> Task<TResult> fromException(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }

    public static <TResult> Task<TResult> fromResult(TResult tresult) {
        return C12475j.m56184a(tresult);
    }

    public static Task<Void> join(Collection<? extends Task<?>> collection) {
        return C12475j.m56189c(collection);
    }

    public static Task<Void> join(Task<?>... taskArr) {
        return C12475j.m56189c(Arrays.asList(taskArr));
    }

    public static <TResult> Task<List<TResult>> successOf(Collection<? extends Task<TResult>> collection) {
        return C12475j.m56188b(collection);
    }

    public static <TResult> Task<List<TResult>> successOf(Task<?>... taskArr) {
        return C12475j.m56188b(Arrays.asList(taskArr));
    }
}
