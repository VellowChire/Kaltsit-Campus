package com.meishu.sdk.platform.p1179ms.recycler;

import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.e */
/* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16488e implements RecylcerAdInteractionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16492i f61232a;

    public C16488e(C16492i c16492i) {
        this.f61232a = c16492i;
    }

    @Override // com.meishu.sdk.core.loader.InteractionListener
    public void onAdClicked() {
        RecylcerAdInteractionListener recylcerAdInteractionListener;
        if (this.f61232a.f61249a.mo72070a().getCbc() != 0 || (recylcerAdInteractionListener = this.f61232a.f61252d) == null) {
            return;
        }
        recylcerAdInteractionListener.onAdClicked();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener
    public void onAdRenderFailed() {
    }
}
