package com.baidu.mobads.sdk.api;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import com.baidu.mobads.proxy.C5662R;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.beizi.fusion.widget.ScrollClickView;

/* JADX INFO: loaded from: classes2.dex */
public class CustomNotification {
    private static String mChannel = "down";

    @DrawableRes
    private static int mSmallIcon = 17301634;
    private NotificationCompat.Style mStyle = new NotificationCompat.DecoratedCustomViewStyle();

    public static void initNotification(@DrawableRes int i, String str) {
        mSmallIcon = i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mChannel = str;
    }

    public static void setNotificationIcon(@DrawableRes int i) {
        mSmallIcon = i;
    }

    public static void setNotificationChannel(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mChannel = str;
    }

    @TargetApi(16)
    public Notification getCustomNotification(Context context, String str, String str2, Bitmap bitmap, String str3, String str4, String str5, boolean z, int i, int i2, String str6, PendingIntent pendingIntent) {
        NotificationCompat.Builder builder;
        if (C5735bn.m18234a(context).m18245a() < 26) {
            builder = new NotificationCompat.Builder(context);
        } else {
            if (TextUtils.isEmpty(str)) {
                str = ScrollClickView.DIR_DOWN;
            }
            try {
                builder = new NotificationCompat.Builder(context, str);
            } catch (NoSuchMethodError unused) {
                builder = new NotificationCompat.Builder(context);
            }
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C5662R.layout.mobads_cutom_notification_layout);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(C5662R.id.left_icon, bitmap);
        } else {
            remoteViews.setImageViewResource(C5662R.id.left_icon, C5662R.drawable.ic_stat_bd_notif_download);
        }
        setRemoteViewText(remoteViews, C5662R.id.notification_title, str3);
        if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5)) {
            remoteViews.setViewVisibility(C5662R.id.content_layout, 8);
        } else {
            remoteViews.setViewVisibility(C5662R.id.content_layout, 0);
            setRemoteViewText(remoteViews, C5662R.id.content_text, str4);
            setRemoteViewText(remoteViews, C5662R.id.content_status, str5);
        }
        if (i < 0 || i > 100) {
            remoteViews.setViewVisibility(C5662R.id.progress_bar, 8);
        } else {
            remoteViews.setProgressBar(C5662R.id.progress_bar, 100, i, false);
            remoteViews.setViewVisibility(C5662R.id.progress_bar, 0);
        }
        remoteViews.setTextViewText(C5662R.id.btn_action, str6);
        remoteViews.setOnClickPendingIntent(C5662R.id.btn_action, pendingIntent);
        return builder.setSmallIcon(i2).setOngoing(false).setTicker(str2).setAutoCancel(z).setWhen(System.currentTimeMillis()).setCustomContentView(remoteViews).build();
    }

    @TargetApi(16)
    public Notification getNewNotification(Context context, String str, boolean z, Bitmap bitmap, String str2, String str3, int i, boolean z2, String str4, PendingIntent pendingIntent, String str5, PendingIntent pendingIntent2) {
        NotificationCompat.Builder builder;
        if (C5735bn.m18234a(context).m18245a() < 26) {
            builder = new NotificationCompat.Builder(context);
        } else {
            try {
                builder = new NotificationCompat.Builder(context, mChannel);
            } catch (NoSuchMethodError unused) {
                builder = new NotificationCompat.Builder(context);
            }
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C5662R.layout.baidu_mobads_notification_layout);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(C5662R.id.icon, bitmap);
        } else {
            remoteViews.setImageViewResource(C5662R.id.icon, C5662R.drawable.ic_stat_bd_notif_download);
        }
        setRemoteViewText(remoteViews, C5662R.id.title, str2);
        setRemoteViewText(remoteViews, C5662R.id.desc, str3);
        if (i < 0 || i > 100) {
            remoteViews.setViewVisibility(C5662R.id.progress, 8);
        } else {
            remoteViews.setProgressBar(C5662R.id.progress, 100, i, z2);
            remoteViews.setViewVisibility(C5662R.id.progress, 0);
        }
        remoteViews.setTextViewText(C5662R.id.button1, str4);
        remoteViews.setOnClickPendingIntent(C5662R.id.button1, pendingIntent);
        if (TextUtils.isEmpty(str5)) {
            remoteViews.setViewVisibility(C5662R.id.button2, 8);
        } else {
            remoteViews.setViewVisibility(C5662R.id.button2, 0);
            remoteViews.setTextViewText(C5662R.id.button2, str5);
            remoteViews.setOnClickPendingIntent(C5662R.id.button2, pendingIntent2);
        }
        return builder.setStyle(this.mStyle).setSmallIcon(mSmallIcon).setOngoing(false).setTicker(str).setAutoCancel(z).setWhen(System.currentTimeMillis()).setCustomContentView(remoteViews).build();
    }

    private void setRemoteViewText(RemoteViews remoteViews, int i, String str) {
        if (remoteViews != null) {
            if (!TextUtils.isEmpty(str)) {
                remoteViews.setTextViewText(i, str);
                remoteViews.setViewVisibility(i, 0);
            } else {
                remoteViews.setViewVisibility(i, 8);
            }
        }
    }
}
