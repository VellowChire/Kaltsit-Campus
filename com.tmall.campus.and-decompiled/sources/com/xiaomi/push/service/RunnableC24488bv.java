package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;

/* JADX INFO: renamed from: com.xiaomi.push.service.bv */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24488bv implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24377ie f78068a;

    public RunnableC24488bv(C24377ie c24377ie) {
        this.f78068a = c24377ie;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrM85766a = C24388ip.m85766a(C24525z.m86339a(this.f78068a.m85527c(), this.f78068a.m85523b(), this.f78068a, EnumC24351hf.Notification));
        if (C24487bu.f78064a instanceof XMPushService) {
            ((XMPushService) C24487bu.f78064a).m85916a(this.f78068a.m85527c(), bArrM85766a, true);
        } else {
            AbstractC24090b.m83710a("UNDatas UploadNotificationDatas failed because not xmsf");
        }
    }
}
