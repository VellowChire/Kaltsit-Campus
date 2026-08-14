package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ac */
/* JADX INFO: loaded from: classes8.dex */
public class C24119ac extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NotificationClickedActivity f75931a;

    public C24119ac(NotificationClickedActivity notificationClickedActivity) {
        this.f75931a = notificationClickedActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC24090b.m83716b("clicked activity finish by normal.");
        this.f75931a.finish();
    }
}
