package com.kwad.components.offline.api.core.network.adapter;

import com.kwad.components.offline.api.core.network.IOfflineCompoRequest;
import com.kwad.sdk.core.network.InterfaceC15098n;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NormalRequestAdapter<R extends IOfflineCompoRequest> implements InterfaceC15098n {
    public abstract R getOfflineCompoRequest();
}
