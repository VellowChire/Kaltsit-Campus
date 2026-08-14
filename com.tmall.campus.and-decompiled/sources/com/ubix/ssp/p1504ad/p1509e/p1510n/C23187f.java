package com.ubix.ssp.p1504ad.p1509e.p1510n;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.sopatch.common.Constants;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23188a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1514j.C23195a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23187f {

    /* JADX INFO: renamed from: a */
    private static NotificationManager f72229a;

    /* JADX INFO: renamed from: a */
    public static C23195a m79289a(Context context, C23188a c23188a) {
        C23195a c23195a = new C23195a();
        try {
            int iM79303d = c23188a.m79303d();
            String packageName = context.getPackageName();
            String strM79995b = C23312c.m79995b();
            if (f72229a == null) {
                f72229a = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            }
            NotificationChannel notificationChannel = new NotificationChannel(packageName, Constants.Stage.DOWNLOAD, 3);
            notificationChannel.setSound(null, null);
            f72229a.createNotificationChannel(notificationChannel);
            Notification.Builder builder = new Notification.Builder(context, packageName);
            Intent intent = new Intent();
            intent.putExtra("service_intent_notify_id", iM79303d);
            intent.setAction("ACTION_USER_OPERATION");
            intent.setComponent(new ComponentName(context.getPackageName(), "com.ubix.ssp.open.comm.DownloadService"));
            PendingIntent service = PendingIntent.getService(context, iM79303d, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH);
            String strM79316d = (c23188a.m79301b() == null || c23188a.m79301b().m79316d() == null) ? "" : c23188a.m79301b().m79316d();
            builder.setOnlyAlertOnce(true);
            builder.setOngoing(false);
            builder.setSound(null).setContentTitle(strM79995b).setSubText(strM79316d).setContentIntent(service).setLargeIcon(BitmapFactory.decodeResource(context.getResources(), C23312c.m80003d(context))).setSmallIcon(C23312c.m80003d(context)).setTicker(strM79995b).setProgress(0, 0, true);
            c23195a.f72256b = builder;
            c23195a.f72255a = iM79303d;
            f72229a.notify(iM79303d, builder.build());
        } catch (Throwable unused) {
        }
        return c23195a;
    }

    /* JADX INFO: renamed from: a */
    public static void m79290a(int i) {
        NotificationManager notificationManager = f72229a;
        if (notificationManager != null) {
            notificationManager.cancel(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79291a(Notification.Builder builder, int i) {
        builder.setContentTitle("下载失败");
        if (f72229a != null) {
            builder.setContentIntent(null);
            builder.setAutoCancel(true);
            f72229a.notify(i, builder.build());
            m79290a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79292a(Notification.Builder builder, int i, int i2) {
        builder.setProgress(100, i2, false);
        builder.setContentTitle("正在下载 " + i2 + "%");
        if (i2 == 100) {
            builder.setContentTitle("下载完成");
        }
        NotificationManager notificationManager = f72229a;
        if (notificationManager != null) {
            notificationManager.notify(i, builder.build());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79293a(Notification.Builder builder, String str, int i) {
        builder.setSubText(str);
        NotificationManager notificationManager = f72229a;
        if (notificationManager != null) {
            notificationManager.notify(i, builder.build());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79294a(C23188a c23188a) {
        if (c23188a == null || c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
            return;
        }
        int iM79303d = c23188a.m79303d();
        c23188a.m79302c().f72256b.setContentIntent(null);
        c23188a.m79302c().f72256b.setAutoCancel(true);
        f72229a.notify(iM79303d, c23188a.m79302c().f72256b.build());
        f72229a.cancel(iM79303d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79295a(Context context, String str) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            if (!notificationManager.areNotificationsEnabled()) {
                return false;
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
            if (notificationChannel == null) {
                return true;
            }
            return notificationChannel.getImportance() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m79296b(Notification.Builder builder, int i) {
        builder.setContentTitle("下载暂停");
        NotificationManager notificationManager = f72229a;
        if (notificationManager != null) {
            notificationManager.notify(i, builder.build());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m79297b(Context context, C23188a c23188a) {
        int iM79303d = c23188a.m79303d();
        try {
            C23189b c23189bM79301b = c23188a.m79301b();
            String strM79980a = C23312c.m79980a(context, c23188a.m79301b().m79318e());
            if (!TextUtils.isEmpty(strM79980a)) {
                C23183b.f72212b.put(C23312c.m79980a(context, c23189bM79301b.m79318e()), C23183b.m79261c().get(Integer.valueOf(iM79303d)));
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context.getPackageName(), "com.ubix.ssp.open.comm.AdActivity"));
            intent.addFlags(268435456);
            intent.putExtra("pkg", strM79980a);
            intent.putExtra(FileProvider.ATTR_PATH, c23189bM79301b.m79318e());
            c23188a.m79302c().f72256b.setContentIntent(PendingIntent.getActivity(context, iM79303d, intent, 0));
            c23188a.m79302c().f72256b.setAutoCancel(true);
            f72229a.notify(iM79303d, c23188a.m79302c().f72256b.build());
        } catch (Exception e) {
            e.printStackTrace();
            if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                return;
            }
            c23188a.m79302c().f72256b.setContentIntent(null);
            c23188a.m79302c().f72256b.setAutoCancel(true);
            f72229a.notify(iM79303d, c23188a.m79302c().f72256b.build());
            f72229a.cancel(iM79303d);
        }
    }
}
