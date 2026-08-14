package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.bj */
/* JADX INFO: loaded from: classes8.dex */
public class C24476bj extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public C24292fa f78038a;

    /* JADX INFO: renamed from: a */
    public XMPushService f78039a;

    public C24476bj(XMPushService xMPushService, C24292fa c24292fa) {
        super(4);
        this.f78039a = xMPushService;
        this.f78038a = c24292fa;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24292fa c24292fa = this.f78038a;
            if (c24292fa != null) {
                this.f78039a.m85908a(c24292fa);
            }
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78039a.m85904a(10, e);
        }
    }
}
