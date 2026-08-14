package com.kwad.sdk.core.network;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15071a<R extends InterfaceC15086f> {
    private static final ExecutorService sExecutors = GlobalThreadPools.m69221Od();
    private Future<?> mTask;

    @NonNull
    public abstract R createRequest();

    @WorkerThread
    public abstract void fetchImpl();

    public abstract void onResponse(R r, C15081c c15081c);

    public ExecutorService getExecutor() {
        return sExecutors;
    }

    public void fetch() {
        this.mTask = getExecutor().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.network.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AbstractC15071a.this.fetchImpl();
            }
        });
    }

    @CallSuper
    public void cancel() {
        Future<?> future = this.mTask;
        if (future != null) {
            future.cancel(true);
        }
    }
}
