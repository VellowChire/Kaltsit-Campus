package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.ft */
/* JADX INFO: loaded from: classes8.dex */
public class C24311ft extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f76712a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC24310fs f76713a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24311ft(AbstractC24310fs abstractC24310fs, int i, long j) {
        super(i);
        this.f76713a = abstractC24310fs;
        this.f76712a = j;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "check the ping-pong." + this.f76712a;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        Thread.yield();
        if (!this.f76713a.m84912c() || this.f76713a.m84902a(this.f76712a)) {
            return;
        }
        this.f76713a.f76705b.m85904a(22, (Exception) null);
    }
}
