package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMPushService.C24429f;

/* JADX INFO: renamed from: com.xiaomi.push.service.ce */
/* JADX INFO: loaded from: classes8.dex */
public class C24498ce extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78081a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24498ce(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f78081a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM85944g = this.f78081a.m85944g();
        AbstractC24090b.m83710a("SuperPowerMode:" + zM85944g);
        this.f78081a.m85939e();
        if (!zM85944g) {
            this.f78081a.m85917a(true);
        } else {
            XMPushService xMPushService = this.f78081a;
            xMPushService.m85909a(xMPushService.new C24429f(24, null));
        }
    }
}
