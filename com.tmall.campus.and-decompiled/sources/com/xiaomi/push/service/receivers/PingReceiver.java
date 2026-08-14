package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24283er;
import com.xiaomi.push.service.AbstractC24467ba;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes8.dex */
public class PingReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC24090b.m83717c(intent.getPackage() + " is the package name");
        if (!AbstractC24467ba.f78008o.equals(intent.getAction())) {
            AbstractC24090b.m83710a("cancel the old ping timer");
            C24283er.m84762a();
        } else if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
            AbstractC24090b.m83717c("Ping XMChannelService on timer");
            try {
                Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                intent2.putExtra(C4576a.a.f12001m, System.currentTimeMillis());
                intent2.setAction("com.xiaomi.push.timer");
                ServiceClient.getInstance(context).startServiceSafely(intent2);
            } catch (Exception e) {
                AbstractC24090b.m83713a(e);
            }
        }
    }
}
