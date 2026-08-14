package com.meishu.sdk.core.p1175ad.recycler;

import com.meishu.sdk.core.loader.IAdLoadListener;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.recycler.a */
/* JADX INFO: compiled from: RecyclerAdListener.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15928a extends IAdLoadListener<List<RecyclerAdData>> {
    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    default void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    default void onAdRenderFail(String str, int i) {
    }
}
