package com.kwad.sdk.core.network;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.o */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15099o<R extends InterfaceC15086f, T extends BaseResultData> implements InterfaceC15087g<R, T> {
    @Override // com.kwad.sdk.core.network.InterfaceC15087g
    public void onError(@NonNull R r, int i, String str) {
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15087g
    public void onStartRequest(@NonNull R r) {
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15087g
    public void onSuccess(@NonNull R r, @NonNull T t) {
    }
}
