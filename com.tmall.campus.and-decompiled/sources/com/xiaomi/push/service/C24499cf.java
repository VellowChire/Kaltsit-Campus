package com.xiaomi.push.service;

import com.xiaomi.push.C24198bh;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.cf */
/* JADX INFO: loaded from: classes8.dex */
public class C24499cf extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78082a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24499cf(XMPushService xMPushService, int i) {
        super(i);
        this.f78082a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        C24525z.m86343a(this.f78082a);
        if (C24198bh.m84153b(this.f78082a)) {
            this.f78082a.m85917a(true);
        }
    }
}
