package com.meishu.sdk.platform.p1179ms;

import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.meishu_ad.banner.C16188a;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.b */
/* JADX INFO: compiled from: BaseMsAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16461b extends AbstractC15902a implements InterfaceC16465c {

    /* JADX INFO: renamed from: a */
    public AdSlot f61159a;

    public C16461b(C16188a c16188a) {
        super(null, "MS");
        this.f61159a = c16188a;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    public AdSlot mo72070a() {
        return this.f61159a;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public int getInteractionType() {
        return this.f61159a.getInteractionType();
    }
}
