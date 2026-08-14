package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.gt */
/* JADX INFO: loaded from: classes8.dex */
public class C24338gt extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24337gs f76852a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24338gt(C24337gs c24337gs, int i) {
        super(i);
        this.f76852a = c24337gs;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "Handling bind stats";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        this.f76852a.m85077c();
    }
}
