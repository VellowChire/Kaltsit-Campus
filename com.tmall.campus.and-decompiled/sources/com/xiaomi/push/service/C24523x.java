package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24368hw;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.x */
/* JADX INFO: loaded from: classes8.dex */
public final class C24523x extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24374ib f78163a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24377ie f78164a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78165a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24523x(int i, C24377ie c24377ie, C24374ib c24374ib, XMPushService xMPushService) {
        super(i);
        this.f78164a = c24377ie;
        this.f78163a = c24374ib;
        this.f78165a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        try {
            C24368hw c24368hw = new C24368hw();
            c24368hw.m85363c(EnumC24361hp.CancelPushMessageACK.f77187a);
            c24368hw.m85353a(this.f78164a.m85514a());
            c24368hw.m85352a(this.f78164a.m85508a());
            c24368hw.m85360b(this.f78164a.m85523b());
            c24368hw.m85367e(this.f78164a.m85527c());
            c24368hw.m85351a(0L);
            c24368hw.m85365d("success clear push message.");
            C24525z.m86344a(this.f78165a, C24525z.m86349b(this.f78163a.m85487b(), this.f78163a.m85479a(), c24368hw, EnumC24351hf.Notification));
        } catch (C24314fw e) {
            AbstractC24090b.m83718d("clear push message. " + e);
            this.f78165a.m85904a(10, e);
        }
    }
}
