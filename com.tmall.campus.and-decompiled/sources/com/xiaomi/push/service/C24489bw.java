package com.xiaomi.push.service;

import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.InterfaceC24308fq;
import com.xiaomi.push.service.XMPushService.C24426c;
import com.xiaomi.push.service.XMPushService.C24434k;

/* JADX INFO: renamed from: com.xiaomi.push.service.bw */
/* JADX INFO: loaded from: classes8.dex */
public class C24489bw implements InterfaceC24308fq {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78069a;

    public C24489bw(XMPushService xMPushService) {
        this.f78069a = xMPushService;
    }

    @Override // com.xiaomi.push.InterfaceC24308fq
    /* JADX INFO: renamed from: a */
    public void mo84884a(C24292fa c24292fa) {
        XMPushService xMPushService = this.f78069a;
        xMPushService.m85909a(xMPushService.new C24426c(c24292fa));
    }

    @Override // com.xiaomi.push.InterfaceC24308fq
    /* JADX INFO: renamed from: a */
    public void mo84885a(AbstractC24321gc abstractC24321gc) {
        XMPushService xMPushService = this.f78069a;
        xMPushService.m85909a(xMPushService.new C24434k(abstractC24321gc));
    }
}
