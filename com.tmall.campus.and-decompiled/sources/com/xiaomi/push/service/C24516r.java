package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.r */
/* JADX INFO: loaded from: classes8.dex */
public final class C24516r extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24374ib f78139a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78140a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24516r(int i, XMPushService xMPushService, C24374ib c24374ib) {
        super(i);
        this.f78140a = xMPushService;
        this.f78139a = c24374ib;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send app absent message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24525z.m86344a(this.f78140a, C24525z.m86338a(this.f78139a.m85487b(), this.f78139a.m85479a()));
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78140a.m85904a(10, e);
        }
    }
}
