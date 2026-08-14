package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.interstitial.C16207c;
import com.meishu.sdk.meishu_ad.interstitial.InterfaceC16205a;
import com.meishu.sdk.platform.p1179ms.interstitial.C16478a;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.e0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16196e0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16205a f60518a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16207c f60519b;

    public C16196e0(C16276v c16276v, InterfaceC16205a interfaceC16205a, C16207c c16207c) {
        this.f60518a = interfaceC16205a;
        this.f60519b = c16207c;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        ((C16478a) this.f60518a).onADLoaded(this.f60519b);
    }
}
