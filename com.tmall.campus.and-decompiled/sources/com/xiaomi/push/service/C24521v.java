package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.v */
/* JADX INFO: loaded from: classes8.dex */
public final class C24521v extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24374ib f78156a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78157a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78158a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24521v(int i, XMPushService xMPushService, C24374ib c24374ib, String str) {
        super(i);
        this.f78157a = xMPushService;
        this.f78156a = c24374ib;
        this.f78158a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24374ib c24374ibM86309a = C24515q.m86309a((Context) this.f78157a, this.f78156a);
            c24374ibM86309a.m85472a().m85270a("absent_target_package", this.f78158a);
            C24525z.m86344a(this.f78157a, c24374ibM86309a);
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78157a.m85904a(10, e);
        }
    }
}
