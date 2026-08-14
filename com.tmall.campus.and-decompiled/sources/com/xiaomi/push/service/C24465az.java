package com.xiaomi.push.service;

import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.az */
/* JADX INFO: loaded from: classes8.dex */
public class C24465az extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24462aw.b.c f77980a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24465az(C24462aw.b.c cVar, int i) {
        super(i);
        this.f77980a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        C24462aw c24462awM86124a = C24462aw.m86124a();
        C24462aw.b bVar = this.f77980a.f77972a;
        if (c24462awM86124a.m86126a(bVar.f77963g, bVar.f77957b).f77947a == null) {
            XMPushService xMPushService = C24462aw.b.this.f77949a;
            C24462aw.b bVar2 = this.f77980a.f77972a;
            xMPushService.m85915a(bVar2.f77963g, bVar2.f77957b, 2, null, null);
        }
    }
}
