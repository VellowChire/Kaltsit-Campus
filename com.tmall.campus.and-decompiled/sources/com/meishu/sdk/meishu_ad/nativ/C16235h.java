package com.meishu.sdk.meishu_ad.nativ;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.h */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16235h extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60715a;

    public C16235h(NormalMediaView normalMediaView) {
        this.f60715a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        InterfaceC16228a interfaceC16228a;
        NormalMediaView normalMediaView = this.f60715a;
        if (normalMediaView.f60618F || (interfaceC16228a = normalMediaView.f60617E) == null) {
            return;
        }
        interfaceC16228a.onADExposure();
    }
}
