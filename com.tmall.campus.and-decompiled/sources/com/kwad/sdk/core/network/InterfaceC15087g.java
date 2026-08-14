package com.kwad.sdk.core.network;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.g */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15087g<R extends InterfaceC15086f, T extends BaseResultData> {
    @WorkerThread
    void onError(@NonNull R r, int i, String str);

    @WorkerThread
    void onStartRequest(@NonNull R r);

    @WorkerThread
    void onSuccess(@NonNull R r, @NonNull T t);
}
