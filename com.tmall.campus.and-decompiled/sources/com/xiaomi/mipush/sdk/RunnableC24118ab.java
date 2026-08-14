package com.xiaomi.mipush.sdk;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ab */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24118ab implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NotificationClickedActivity f75930a;

    public RunnableC24118ab(NotificationClickedActivity notificationClickedActivity) {
        this.f75930a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC24090b.m83710a("clicked activity finish by timeout.");
        this.f75930a.finish();
    }
}
