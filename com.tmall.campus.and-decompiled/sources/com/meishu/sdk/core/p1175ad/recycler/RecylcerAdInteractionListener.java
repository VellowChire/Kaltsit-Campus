package com.meishu.sdk.core.p1175ad.recycler;

import com.meishu.sdk.core.loader.InteractionListener;

/* JADX INFO: loaded from: classes5.dex */
public interface RecylcerAdInteractionListener extends InteractionListener {
    @Override // com.meishu.sdk.core.loader.InteractionListener
    void onAdClosed();

    @Override // com.meishu.sdk.core.loader.InteractionListener
    void onAdExposure();

    void onAdRenderFailed();
}
