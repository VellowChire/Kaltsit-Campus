package com.huawei.hmf.tasks.p846a;

import android.os.Looper;
import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C12475j {

    /* JADX INFO: renamed from: com.huawei.hmf.tasks.a.j$a */
    public static class a<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

        /* JADX INFO: renamed from: a */
        public final CountDownLatch f52904a = new CountDownLatch(1);

        @Override // com.huawei.hmf.tasks.OnCanceledListener
        public final void onCanceled() {
            this.f52904a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnFailureListener
        public final void onFailure(Exception exc) {
            this.f52904a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnSuccessListener
        public final void onSuccess(TResult tresult) {
            this.f52904a.countDown();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <TResult> Task<TResult> m56184a(TResult tresult) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(tresult);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: a */
    public static Task<List<Task<?>>> m56185a(final Collection<? extends Task<?>> collection) {
        return m56189c(collection).continueWith(new Continuation<Void, List<Task<?>>>() { // from class: com.huawei.hmf.tasks.a.j.2
            @Override // com.huawei.hmf.tasks.Continuation
            public final /* synthetic */ List<Task<?>> then(Task<Void> task) throws Exception {
                ArrayList arrayList = new ArrayList(collection.size());
                arrayList.addAll(collection);
                return arrayList;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static <TResult> TResult m56186a(Task<TResult> task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    /* JADX INFO: renamed from: a */
    public static void m56187a(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static <TResult> Task<List<TResult>> m56188b(final Collection<? extends Task<?>> collection) {
        return (Task<List<TResult>>) m56189c(collection).continueWith(new Continuation<Void, List<TResult>>() { // from class: com.huawei.hmf.tasks.a.j.3
            @Override // com.huawei.hmf.tasks.Continuation
            public final /* synthetic */ Object then(Task<Void> task) throws Exception {
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Task) it.next()).getResult());
                }
                return arrayList;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static Task<Void> m56189c(Collection<? extends Task<?>> collection) {
        if (collection.isEmpty()) {
            return m56184a((Object) null);
        }
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("task can not is null");
            }
        }
        C12474i c12474i = new C12474i();
        C12470e c12470e = new C12470e(collection.size(), c12474i);
        for (Task<?> task : collection) {
            task.addOnSuccessListener(TaskExecutors.immediate(), c12470e);
            task.addOnFailureListener(TaskExecutors.immediate(), c12470e);
            task.addOnCanceledListener(TaskExecutors.immediate(), c12470e);
        }
        return c12474i;
    }

    /* JADX INFO: renamed from: a */
    public final <TResult> Task<TResult> m56190a(Executor executor, final Callable<TResult> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            executor.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        taskCompletionSource.setResult(callable.call());
                    } catch (Exception e) {
                        taskCompletionSource.setException(e);
                    }
                }
            });
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
        return taskCompletionSource.getTask();
    }
}
