package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.w */
/* JADX INFO: loaded from: classes8.dex */
public final class C24522w extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24374ib f78159a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78160a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78161a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f78162b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24522w(int i, XMPushService xMPushService, C24374ib c24374ib, String str, String str2) {
        super(i);
        this.f78160a = xMPushService;
        this.f78159a = c24374ib;
        this.f78161a = str;
        this.f78162b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24374ib c24374ibM86309a = C24515q.m86309a((Context) this.f78160a, this.f78159a);
            c24374ibM86309a.f77425a.m85270a("error", this.f78161a);
            c24374ibM86309a.f77425a.m85270a("reason", this.f78162b);
            C24525z.m86344a(this.f78160a, c24374ibM86309a);
        } catch (C24314fw e) {
            AbstractC24090b.m83713a(e);
            this.f78160a.m85904a(10, e);
        }
    }
}
