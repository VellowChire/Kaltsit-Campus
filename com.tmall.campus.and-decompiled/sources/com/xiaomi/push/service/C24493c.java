package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.c */
/* JADX INFO: loaded from: classes8.dex */
public class C24493c extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public XMPushService f78075a;

    /* JADX INFO: renamed from: a */
    public C24292fa[] f78076a;

    public C24493c(XMPushService xMPushService, C24292fa[] c24292faArr) {
        super(4);
        this.f78075a = xMPushService;
        this.f78076a = c24292faArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24292fa[] c24292faArr = this.f78076a;
            if (c24292faArr != null) {
                this.f78075a.m85919a(c24292faArr);
            }
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78075a.m85904a(10, e);
        }
    }
}
