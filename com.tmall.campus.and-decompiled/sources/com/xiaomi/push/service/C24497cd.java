package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMPushService.C24429f;

/* JADX INFO: renamed from: com.xiaomi.push.service.cd */
/* JADX INFO: loaded from: classes8.dex */
public class C24497cd extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78080a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24497cd(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f78080a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM85942f = this.f78080a.m85942f();
        AbstractC24090b.m83710a("ExtremePowerMode:" + zM85942f);
        if (!zM85942f) {
            this.f78080a.m85917a(true);
        } else {
            XMPushService xMPushService = this.f78080a;
            xMPushService.m85909a(xMPushService.new C24429f(23, null));
        }
    }
}
