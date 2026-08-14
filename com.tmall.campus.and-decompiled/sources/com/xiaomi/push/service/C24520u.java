package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.u */
/* JADX INFO: loaded from: classes8.dex */
public final class C24520u extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24374ib f78154a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78155a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24520u(int i, XMPushService xMPushService, C24374ib c24374ib) {
        super(i);
        this.f78155a = xMPushService;
        this.f78154a = c24374ib;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send ack message for unrecognized new miui message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24374ib c24374ibM86309a = C24515q.m86309a((Context) this.f78155a, this.f78154a);
            c24374ibM86309a.m85472a().m85270a("miui_message_unrecognized", "1");
            C24525z.m86344a(this.f78155a, c24374ibM86309a);
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78155a.m85904a(10, e);
        }
    }
}
