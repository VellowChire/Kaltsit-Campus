package com.xiaomi.push.service;

import com.xiaomi.push.service.C24462aw;

/* JADX INFO: renamed from: com.xiaomi.push.service.ac */
/* JADX INFO: loaded from: classes8.dex */
public final class C24444ac implements C24462aw.b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f77883a;

    public C24444ac(XMPushService xMPushService) {
        this.f77883a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C24462aw.b.a
    /* JADX INFO: renamed from: a */
    public void mo85075a(C24462aw.c cVar, C24462aw.c cVar2, int i) {
        if (cVar2 == C24462aw.c.binded) {
            C24514p.m86304a(this.f77883a);
            C24514p.m86306b(this.f77883a);
        } else if (cVar2 == C24462aw.c.unbind) {
            C24514p.m86302a(this.f77883a, 70000001, " the push is not connected.");
        }
    }
}
