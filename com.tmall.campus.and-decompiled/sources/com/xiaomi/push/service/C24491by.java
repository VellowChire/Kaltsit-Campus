package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.by */
/* JADX INFO: loaded from: classes8.dex */
public class C24491by extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78073a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24491by(XMPushService xMPushService, int i) {
        super(i);
        this.f78073a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        if (this.f78073a.f77827a != null) {
            this.f78073a.f77827a.mo84906b(15, (Exception) null);
            this.f78073a.f77827a = null;
        }
    }
}
