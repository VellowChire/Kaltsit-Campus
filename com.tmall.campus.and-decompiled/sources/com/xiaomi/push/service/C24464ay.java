package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.ay */
/* JADX INFO: loaded from: classes8.dex */
public class C24464ay extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24462aw.b.c f77979a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24464ay(C24462aw.b.c cVar, int i) {
        super(i);
        this.f77979a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        C24462aw.b.c cVar = this.f77979a;
        if (cVar.f77971a == cVar.f77972a.f77947a) {
            AbstractC24090b.m83716b("clean peer, chid = " + this.f77979a.f77972a.f77963g);
            this.f77979a.f77972a.f77947a = null;
        }
    }
}
