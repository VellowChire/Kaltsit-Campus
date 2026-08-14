package com.huawei.hmf.tasks.p846a;

import android.app.Activity;
import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.SuccessContinuation;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C12474i<TResult> extends Task<TResult> {

    /* JADX INFO: renamed from: b */
    private boolean f52879b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f52880c;

    /* JADX INFO: renamed from: d */
    private TResult f52881d;

    /* JADX INFO: renamed from: e */
    private Exception f52882e;

    /* JADX INFO: renamed from: a */
    private final Object f52878a = new Object();

    /* JADX INFO: renamed from: f */
    private List<ExecuteResult<TResult>> f52883f = new ArrayList();

    /* JADX INFO: renamed from: a */
    private Task<TResult> m56179a(ExecuteResult<TResult> executeResult) {
        boolean zIsComplete;
        synchronized (this.f52878a) {
            try {
                zIsComplete = isComplete();
                if (!zIsComplete) {
                    this.f52883f.add(executeResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zIsComplete) {
            executeResult.onComplete(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    private void m56180b() {
        synchronized (this.f52878a) {
            Iterator<ExecuteResult<TResult>> it = this.f52883f.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onComplete(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f52883f = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56181a(Exception exc) {
        synchronized (this.f52878a) {
            try {
                if (this.f52879b) {
                    return;
                }
                this.f52879b = true;
                this.f52882e = exc;
                this.f52878a.notifyAll();
                m56180b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56182a(TResult tresult) {
        synchronized (this.f52878a) {
            try {
                if (this.f52879b) {
                    return;
                }
                this.f52879b = true;
                this.f52881d = tresult;
                this.f52878a.notifyAll();
                m56180b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56183a() {
        synchronized (this.f52878a) {
            try {
                if (this.f52879b) {
                    return false;
                }
                this.f52879b = true;
                this.f52880c = true;
                this.f52878a.notifyAll();
                m56180b();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        C12467b c12467b = new C12467b(TaskExecutors.uiThread(), onCanceledListener);
        FragmentC12472g.m56176a(activity, c12467b);
        return m56179a((ExecuteResult) c12467b);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(OnCanceledListener onCanceledListener) {
        return addOnCanceledListener(TaskExecutors.uiThread(), onCanceledListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        return m56179a((ExecuteResult) new C12467b(executor, onCanceledListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Activity activity, OnCompleteListener<TResult> onCompleteListener) {
        C12469d c12469d = new C12469d(TaskExecutors.uiThread(), onCompleteListener);
        FragmentC12472g.m56176a(activity, c12469d);
        return m56179a((ExecuteResult) c12469d);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.uiThread(), onCompleteListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        return m56179a((ExecuteResult) new C12469d(executor, onCompleteListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        C12471f c12471f = new C12471f(TaskExecutors.uiThread(), onFailureListener);
        FragmentC12472g.m56176a(activity, c12471f);
        return m56179a((ExecuteResult) c12471f);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        return addOnFailureListener(TaskExecutors.uiThread(), onFailureListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        return m56179a((ExecuteResult) new C12471f(executor, onFailureListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Activity activity, OnSuccessListener<TResult> onSuccessListener) {
        C12473h c12473h = new C12473h(TaskExecutors.uiThread(), onSuccessListener);
        FragmentC12472g.m56176a(activity, c12473h);
        return m56179a((ExecuteResult) c12473h);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(OnSuccessListener<TResult> onSuccessListener) {
        return addOnSuccessListener(TaskExecutors.uiThread(), onSuccessListener);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        return m56179a((ExecuteResult) new C12473h(executor, onSuccessListener));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> continuation) {
        return continueWith(TaskExecutors.uiThread(), continuation);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor executor, final Continuation<TResult, TContinuationResult> continuation) {
        final C12474i c12474i = new C12474i();
        addOnCompleteListener(executor, new OnCompleteListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnCompleteListener
            public final void onComplete(Task<TResult> task) {
                if (task.isCanceled()) {
                    c12474i.m56183a();
                    return;
                }
                try {
                    c12474i.m56182a(continuation.then(task));
                } catch (Exception e) {
                    c12474i.m56181a(e);
                }
            }
        });
        return c12474i;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation) {
        return continueWithTask(TaskExecutors.uiThread(), continuation);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor executor, final Continuation<TResult, Task<TContinuationResult>> continuation) {
        final C12474i c12474i = new C12474i();
        addOnCompleteListener(executor, new OnCompleteListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnCompleteListener
            public final void onComplete(Task<TResult> task) {
                try {
                    Task task2 = (Task) continuation.then(task);
                    if (task2 == 0) {
                        c12474i.m56181a((Exception) new NullPointerException("Continuation returned null"));
                    } else {
                        task2.addOnCompleteListener(new OnCompleteListener<TContinuationResult>() { // from class: com.huawei.hmf.tasks.a.i.4.1
                            @Override // com.huawei.hmf.tasks.OnCompleteListener
                            public final void onComplete(Task<TContinuationResult> task3) {
                                if (task3.isSuccessful()) {
                                    c12474i.m56182a(task3.getResult());
                                } else if (task3.isCanceled()) {
                                    c12474i.m56183a();
                                } else {
                                    c12474i.m56181a(task3.getException());
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    c12474i.m56181a(e);
                }
            }
        });
        return c12474i;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f52878a) {
            exc = this.f52882e;
        }
        return exc;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f52878a) {
            try {
                if (this.f52882e != null) {
                    throw new RuntimeException(this.f52882e);
                }
                tresult = this.f52881d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <E extends Throwable> TResult getResultThrowException(Class<E> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f52878a) {
            if (cls != null) {
                try {
                    if (cls.isInstance(this.f52882e)) {
                        throw cls.cast(this.f52882e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f52882e != null) {
                throw new RuntimeException(this.f52882e);
            }
            tresult = this.f52881d;
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isCanceled() {
        return this.f52880c;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isComplete() {
        boolean z;
        synchronized (this.f52878a) {
            z = this.f52879b;
        }
        return z;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isSuccessful() {
        boolean z;
        synchronized (this.f52878a) {
            try {
                z = this.f52879b && !isCanceled() && this.f52882e == null;
            } finally {
            }
        }
        return z;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        return onSuccessTask(TaskExecutors.uiThread(), successContinuation);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor executor, final SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        final C12474i c12474i = new C12474i();
        addOnSuccessListener(executor, new OnSuccessListener<TResult>() { // from class: com.huawei.hmf.tasks.a.i.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(TResult tresult) {
                try {
                    Task taskThen = successContinuation.then(tresult);
                    if (taskThen == 0) {
                        c12474i.m56181a((Exception) new NullPointerException("SuccessContinuation returned null"));
                    } else {
                        taskThen.addOnCompleteListener(new OnCompleteListener<TContinuationResult>() { // from class: com.huawei.hmf.tasks.a.i.1.1
                            @Override // com.huawei.hmf.tasks.OnCompleteListener
                            public final void onComplete(Task<TContinuationResult> task) {
                                if (task.isSuccessful()) {
                                    c12474i.m56182a(task.getResult());
                                } else if (task.isCanceled()) {
                                    c12474i.m56183a();
                                } else {
                                    c12474i.m56181a(task.getException());
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    c12474i.m56181a(e);
                }
            }
        });
        addOnFailureListener(new OnFailureListener() { // from class: com.huawei.hmf.tasks.a.i.2
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                c12474i.m56181a(exc);
            }
        });
        addOnCanceledListener(new OnCanceledListener() { // from class: com.huawei.hmf.tasks.a.i.3
            @Override // com.huawei.hmf.tasks.OnCanceledListener
            public final void onCanceled() {
                c12474i.m56183a();
            }
        });
        return c12474i;
    }
}
