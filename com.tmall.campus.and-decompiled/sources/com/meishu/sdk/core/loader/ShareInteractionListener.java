package com.meishu.sdk.core.loader;

import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;

/* JADX INFO: loaded from: classes5.dex */
public interface ShareInteractionListener extends InteractionListener, RecylcerAdInteractionListener {
    @Override // com.meishu.sdk.core.loader.InteractionListener
    void onAdClosed();

    void onShareButtonClicked(ShareInfo shareInfo);
}
