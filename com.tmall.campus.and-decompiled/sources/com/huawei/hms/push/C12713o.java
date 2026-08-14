package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.huawei.hms.push.o */
/* JADX INFO: compiled from: PushNotification.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12713o {

    /* JADX INFO: renamed from: a */
    public static int f53593a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m57250a(Context context, C12709k c12709k) {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        if (context == null || c12709k == null) {
            return;
        }
        try {
            HMSLog.m57334d("PushSelfShowLog", "showNotification, the msg id = " + c12709k.m57228p());
            if (f53593a == 0) {
                f53593a = (context.getPackageName() + System.currentTimeMillis()).hashCode();
            }
            if (TextUtils.isEmpty(c12709k.m57224l())) {
                String strM57229q = c12709k.m57229q();
                if (!TextUtils.isEmpty(strM57229q)) {
                    int iHashCode4 = strM57229q.hashCode();
                    c12709k.m57203a(iHashCode4);
                    HMSLog.m57334d("PushSelfShowLog", "notification msgTag = " + iHashCode4);
                }
                if (c12709k.m57231s() != -1) {
                    iHashCode = c12709k.m57231s();
                    iHashCode3 = (c12709k.m57222k() + System.currentTimeMillis()).hashCode();
                    i = iHashCode3 + 1;
                    iHashCode2 = (c12709k.m57231s() + c12709k.m57222k() + context.getPackageName()).hashCode();
                } else {
                    int i2 = f53593a;
                    int i3 = i2 + 1;
                    int i4 = i2 + 2;
                    int i5 = i2 + 3;
                    int i6 = i2 + 4;
                    f53593a = i6;
                    iHashCode2 = i6;
                    iHashCode = i3;
                    iHashCode3 = i4;
                    i = i5;
                }
            } else {
                iHashCode = (c12709k.m57224l() + c12709k.m57222k()).hashCode();
                int i7 = f53593a;
                int i8 = i7 + 1;
                int i9 = i7 + 2;
                f53593a = i9;
                iHashCode2 = (c12709k.m57224l() + c12709k.m57222k() + context.getPackageName()).hashCode();
                i = i9;
                iHashCode3 = i8;
            }
            HMSLog.m57334d("PushSelfShowLog", "notifyId:" + iHashCode + ",openNotifyId:" + iHashCode3 + ",delNotifyId:" + i + ",alarmNotifyId:" + iHashCode2);
            int[] iArr = new int[4];
            iArr[0] = iHashCode;
            iArr[1] = iHashCode3;
            iArr[2] = i;
            if (c12709k.m57212f() <= 0) {
                iHashCode2 = 0;
            }
            iArr[3] = iHashCode2;
            Notification notificationM57245a = C12715q.m57270a() ? m57245a(context, c12709k, iArr) : null;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            if (notificationManager != null && notificationM57245a != null) {
                notificationManager.createNotificationChannel(new NotificationChannel("HwPushChannelID", context.getString(ResourceLoaderUtil.getStringId("hms_push_channel")), 3));
                notificationManager.notify(iHashCode, notificationM57245a);
                m57259d(context, c12709k, iArr);
                C12703e.m57184a(context, c12709k.m57228p(), c12709k.m57204b(), "100");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static PendingIntent m57253b(Context context, C12709k c12709k, int[] iArr) {
        return PendingIntent.getBroadcast(context, iArr[2], m57246a(context, c12709k, iArr, "2", 268435456), AMapEngineUtils.HALF_MAX_P20_WIDTH);
    }

    /* JADX INFO: renamed from: c */
    public static PendingIntent m57257c(Context context, C12709k c12709k, int[] iArr) {
        return PendingIntent.getBroadcast(context, iArr[1], m57246a(context, c12709k, iArr, "1", 268435456), AMapEngineUtils.HALF_MAX_P20_WIDTH);
    }

    /* JADX INFO: renamed from: d */
    public static void m57259d(Context context, C12709k c12709k, int[] iArr) {
        HMSLog.m57339i("PushSelfShowLog", "setAutoClear time is: " + c12709k.m57212f());
        if (c12709k.m57212f() <= 0) {
            return;
        }
        m57249a(context, m57246a(context, c12709k, iArr, BiddingConst.ADN_ID.OTHER, 32), c12709k.m57212f(), iArr[3]);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static void m57254b(Context context, Notification.Builder builder, C12709k c12709k) {
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle = new Bundle();
            String strM57222k = c12709k.m57222k();
            if (TextUtils.isEmpty(strM57222k)) {
                return;
            }
            bundle.putString("hw_origin_sender_package_name", strM57222k);
            builder.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m57258c(C12709k c12709k, Notification.Builder builder) {
        builder.setTicker(c12709k.m57236x());
    }

    /* JADX INFO: renamed from: b */
    public static void m57256b(C12709k c12709k, Notification.Builder builder) {
        String strM57232t = c12709k.m57232t();
        if (TextUtils.isEmpty(strM57232t)) {
            return;
        }
        builder.setSubText(strM57232t);
    }

    /* JADX INFO: renamed from: b */
    public static void m57255b(Context context, C12709k c12709k, Notification.Builder builder) {
        String strM57233u;
        if (TextUtils.isEmpty(c12709k.m57233u())) {
            strM57233u = context.getResources().getString(context.getApplicationInfo().labelRes);
        } else {
            strM57233u = c12709k.m57233u();
        }
        String strM57220j = c12709k.m57220j();
        builder.setContentTitle(strM57233u);
        builder.setContentText(strM57220j);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m57246a(Context context, C12709k c12709k, int[] iArr, String str, int i) {
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        intent.putExtra("selfshow_info", c12709k.m57227o()).putExtra("selfshow_token", c12709k.m57237y()).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", iArr[0]).putExtra("selfshow_auto_clear_id", iArr[3]).setPackage(context.getPackageName()).setFlags(i);
        return intent;
    }

    /* JADX INFO: renamed from: a */
    public static Notification m57245a(Context context, C12709k c12709k, int[] iArr) {
        Notification.Builder builder = new Notification.Builder(context);
        if (C12711m.m57243a(c12709k) == EnumC12712n.STYLE_BIGTEXT) {
            C12711m.m57244a(builder, c12709k.m57214g(), c12709k);
        }
        C12710l.m57241a(context, builder, c12709k);
        m57256b(c12709k, builder);
        m57255b(context, c12709k, builder);
        m57251a(context, c12709k, builder);
        m57247a(builder);
        m57252a(c12709k, builder);
        m57258c(c12709k, builder);
        builder.setContentIntent(m57257c(context, c12709k, iArr));
        builder.setDeleteIntent(m57253b(context, c12709k, iArr));
        builder.setChannelId("HwPushChannelID");
        m57254b(context, builder, c12709k);
        m57248a(context, builder, c12709k);
        return builder.build();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public static void m57248a(Context context, Notification.Builder builder, C12709k c12709k) {
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 11 || !C12715q.m57271a(context)) {
            return;
        }
        Bundle bundle = new Bundle();
        String strM57222k = c12709k.m57222k();
        HMSLog.m57339i("PushSelfShowLog", "the package name of notification is:" + strM57222k);
        if (!TextUtils.isEmpty(strM57222k)) {
            String strM57266a = C12715q.m57266a(context, strM57222k);
            HMSLog.m57339i("PushSelfShowLog", "the app name is:" + strM57266a);
            if (strM57266a != null) {
                bundle.putCharSequence("android.extraAppName", strM57266a);
            }
        }
        builder.setExtras(bundle);
    }

    /* JADX INFO: renamed from: a */
    public static void m57249a(Context context, Intent intent, long j, int i) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("enter setDelayAlarm(intent:");
            sb.append(intent.toURI());
            sb.append(" interval:");
            sb.append(j);
            sb.append("ms, context:");
            sb.append(context);
            HMSLog.m57334d("PushSelfShowLog", sb.toString());
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, i, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH));
            }
        } catch (Exception e) {
            HMSLog.m57340w("PushSelfShowLog", "set DelayAlarm error." + e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57251a(Context context, C12709k c12709k, Notification.Builder builder) {
        Bitmap bitmapM57240a = C12710l.m57240a(context, c12709k);
        if (bitmapM57240a != null) {
            builder.setLargeIcon(bitmapM57240a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57247a(Notification.Builder builder) {
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static void m57252a(C12709k c12709k, Notification.Builder builder) {
        builder.setAutoCancel(c12709k.m57210e() == 1);
        builder.setOngoing(false);
    }
}
