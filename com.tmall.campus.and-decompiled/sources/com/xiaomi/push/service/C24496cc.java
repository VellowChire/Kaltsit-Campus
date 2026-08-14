package com.xiaomi.push.service;

import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService.C24429f;

/* JADX INFO: renamed from: com.xiaomi.push.service.cc */
/* JADX INFO: loaded from: classes8.dex */
public class C24496cc implements C24462aw.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78079a;

    public C24496cc(XMPushService xMPushService) {
        this.f78079a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C24462aw.a
    /* JADX INFO: renamed from: a */
    public void mo86139a() {
        this.f78079a.m85939e();
        if (C24462aw.m86124a().m86125a() <= 0) {
            XMPushService xMPushService = this.f78079a;
            xMPushService.m85909a(xMPushService.new C24429f(12, null));
        }
    }
}
