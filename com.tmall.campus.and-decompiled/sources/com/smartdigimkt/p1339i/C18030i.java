package com.smartdigimkt.p1339i;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.smartdigimkt.dlopt.common.NotificationBroadcastReceiver;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.i.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18030i {

    /* JADX INFO: renamed from: e */
    public static volatile C18030i f66644e;

    /* JADX INFO: renamed from: a */
    public NotificationManager f66645a;

    /* JADX INFO: renamed from: b */
    public final HashMap f66646b;

    /* JADX INFO: renamed from: c */
    public final Context f66647c;

    /* JADX INFO: renamed from: d */
    public int f66648d;

    public C18030i(Context context) {
        this.f66647c = context;
        this.f66645a = context == null ? null : (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        this.f66646b = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C18031j m77031a(C18030i c18030i, C17892r c17892r) {
        c18030i.getClass();
        String str = c17892r.f66152o;
        C18031j c18031j = (C18031j) c18030i.f66646b.get(str);
        if (c18031j != null) {
            return c18031j;
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(c18030i.f66647c, str);
        NotificationChannel notificationChannel = new NotificationChannel(str, str, 3);
        notificationChannel.setSound(null, null);
        c18030i.f66645a.createNotificationChannel(notificationChannel);
        c18030i.f66648d++;
        builder.setOngoing(true).setSound(null).setPriority(0).setOnlyAlertOnce(true).setAutoCancel(false);
        try {
            builder.setSmallIcon(c18030i.f66647c.getPackageManager().getApplicationInfo(c18030i.f66647c.getPackageName(), 128).icon);
        } catch (Throwable th) {
            th.printStackTrace();
            builder.setSmallIcon(AbstractC19247k.m78322a(c18030i.f66647c, "core_icon_close", "drawable"));
        }
        builder.setContentTitle(c17892r.f66140c);
        Bitmap bitmap = c17892r.f66141d;
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
        }
        C18031j c18031j2 = new C18031j();
        c18031j2.f66649a = c18030i.f66648d;
        c18031j2.f66650b = builder;
        c18031j2.f66651c = -1;
        c18030i.f66646b.put(str, c18031j2);
        return c18031j2;
    }

    /* JADX INFO: renamed from: a */
    public static void m77032a(C18030i c18030i, C17892r c17892r, NotificationCompat.Builder builder, C18031j c18031j) {
        c18030i.getClass();
        EnumC17875c enumC17875c = c18031j.f66652d;
        if (enumC17875c == null || enumC17875c != c17892r.f66156s) {
            c18031j.f66652d = c17892r.f66156s;
            Intent intent = new Intent("sdm_action_notification_click");
            intent.putExtra("sdm_broadcast_receiver_extra_unique_id", c17892r.f66152o);
            intent.putExtra("sdm_broadcast_receiver_extra_url", c17892r.f66139b);
            intent.putExtra("sdm_broadcast_receiver_extra_request_status", c17892r.f66156s.toString());
            intent.putExtra("sdm_broadcast_receiver_extra_notification_id", c18031j.f66649a);
            intent.setClass(c18030i.f66647c, NotificationBroadcastReceiver.class);
            int i = Build.VERSION.SDK_INT;
            PendingIntent broadcast = PendingIntent.getBroadcast(c18030i.f66647c, c18031j.f66649a, intent, i >= 31 ? 201326592 : 134217728);
            Intent intent2 = new Intent("sdm_action_notification_cannel");
            intent2.putExtra("sdm_broadcast_receiver_extra_unique_id", c17892r.f66152o);
            intent2.putExtra("sdm_broadcast_receiver_extra_url", c17892r.f66139b);
            intent2.putExtra("sdm_broadcast_receiver_extra_request_status", c17892r.f66156s.toString());
            intent2.putExtra("sdm_broadcast_receiver_extra_notification_id", c18031j.f66649a);
            intent2.setClass(c18030i.f66647c, NotificationBroadcastReceiver.class);
            builder.setContentIntent(broadcast).setDeleteIntent(PendingIntent.getBroadcast(c18030i.f66647c, c18031j.f66649a, intent2, i < 31 ? 134217728 : 201326592));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18030i m77030a(Context context) {
        if (f66644e == null) {
            synchronized (C18030i.class) {
                try {
                    if (f66644e == null) {
                        f66644e = new C18030i(context);
                    }
                } finally {
                }
            }
        }
        return f66644e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77034a(C17892r c17892r, long j, long j2, boolean z) {
        if (c17892r != null) {
            if (!TextUtils.isEmpty(c17892r.f66139b)) {
                C19202e.m78157a().m78162a(new RunnableC18022a(j, j2, c17892r, this, z));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77033a(C17892r c17892r) {
        if (c17892r == null || TextUtils.isEmpty(c17892r.f66139b) || this.f66645a == null) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18027f(this, c17892r));
    }
}
