package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.mipush.sdk.C24121ae;
import com.xiaomi.mipush.sdk.C24129an;
import com.xiaomi.mipush.sdk.C24138b;
import com.xiaomi.mipush.sdk.COSPushHelper;
import com.xiaomi.mipush.sdk.EnumC24135at;
import com.xiaomi.mipush.sdk.FTOSPushHelper;
import com.xiaomi.mipush.sdk.HWPushHelper;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24335gq;
import com.xiaomi.push.service.ServiceClient;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public boolean f78147b = true;

    /* JADX INFO: renamed from: a */
    public static BlockingQueue<Runnable> f78142a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: a */
    public static int f78141a = 1;

    /* JADX INFO: renamed from: b */
    public static int f78145b = 1;

    /* JADX INFO: renamed from: c */
    public static int f78146c = 2;

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor f78143a = new ThreadPoolExecutor(f78141a, f78145b, f78146c, TimeUnit.SECONDS, f78142a);

    /* JADX INFO: renamed from: a */
    public static boolean f78144a = false;

    public NetworkStatusReceiver() {
    }

    public NetworkStatusReceiver(Object obj) {
        f78144a = true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86331a() {
        return f78144a;
    }

    /* JADX INFO: renamed from: a */
    public final void m86332a(Context context) {
        if (!C24129an.m83860a(context).m83890a() && C24138b.m83918a(context).m83935c() && !C24138b.m83918a(context).m83940f()) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, "com.xiaomi.push.service.XMPushService"));
                intent.setAction("com.xiaomi.push.network_status_changed");
                ServiceClient.getInstance(context).startServiceSafely(intent);
            } catch (Exception e) {
                AbstractC24090b.m83713a(e);
            }
        }
        C24335gq.m85064a(context);
        if (C24198bh.m84153b(context) && C24129an.m83860a(context).m83895b()) {
            C24129an.m83860a(context).m83897c();
        }
        if (C24198bh.m84153b(context)) {
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.DISABLE_PUSH))) {
                MiPushClient.disablePush(context);
            }
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.ENABLE_PUSH))) {
                MiPushClient.enablePush(context);
            }
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.UPLOAD_HUAWEI_TOKEN))) {
                MiPushClient.syncAssemblePushToken(context);
            }
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.UPLOAD_FCM_TOKEN))) {
                MiPushClient.syncAssembleFCMPushToken(context);
            }
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.UPLOAD_COS_TOKEN))) {
                MiPushClient.syncAssembleCOSPushToken(context);
            }
            if ("syncing".equals(C24121ae.m83825a(context).m83827a(EnumC24135at.UPLOAD_FTOS_TOKEN))) {
                MiPushClient.syncAssembleFTOSPushToken(context);
            }
            if (HWPushHelper.needConnect() && HWPushHelper.shouldTryConnect(context)) {
                HWPushHelper.setConnectTime(context);
                HWPushHelper.registerHuaWeiAssemblePush(context);
            }
            COSPushHelper.doInNetworkChange(context);
            FTOSPushHelper.doInNetworkChange(context);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f78147b) {
            return;
        }
        f78143a.execute(new RunnableC24517a(this, context));
    }
}
