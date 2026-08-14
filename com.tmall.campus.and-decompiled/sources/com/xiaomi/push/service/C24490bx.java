package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.bx */
/* JADX INFO: loaded from: classes8.dex */
public class C24490bx extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78070a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78071a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] f78072a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24490bx(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.f78070a = xMPushService;
        this.f78071a = str;
        this.f78072a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24525z.m86347a(this.f78070a, this.f78071a, this.f78072a);
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78070a.m85904a(10, e);
        }
    }
}
