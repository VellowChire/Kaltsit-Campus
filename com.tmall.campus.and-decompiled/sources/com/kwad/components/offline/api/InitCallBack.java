package com.kwad.components.offline.api;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes5.dex */
public interface InitCallBack {
    @WorkerThread
    void onError(int i);

    @WorkerThread
    void onSuccess(boolean z);
}
