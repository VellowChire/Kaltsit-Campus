package com.kwad.components.offline.api.core.network.adapter;

import com.kwad.components.offline.api.core.network.IOfflineCompoRequest;
import com.kwad.sdk.core.network.AbstractC15084d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RequestAdapter<R extends IOfflineCompoRequest> extends AbstractC15084d {
    public abstract R getOfflineCompoRequest();
}
