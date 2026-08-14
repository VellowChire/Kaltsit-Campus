package com.kwad.components.core.request;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.core.request.l */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13949l<T extends AdResultData> {
    @WorkerThread
    /* JADX INFO: renamed from: b */
    void mo59301b(@NonNull T t);

    @WorkerThread
    void onError(int i, String str);
}
