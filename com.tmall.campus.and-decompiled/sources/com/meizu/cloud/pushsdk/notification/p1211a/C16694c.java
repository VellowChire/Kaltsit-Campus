package com.meizu.cloud.pushsdk.notification.p1211a;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.AbstractC16691a;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16694c extends AbstractC16691a {
    public C16694c(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: b */
    public void mo73126b(Notification.Builder builder, MessageV3 messageV3) {
        AppIconSetting appIconSetting;
        Bitmap bitmapM73115a;
        String str;
        if ((!MzSystemUtils.isInternational() || MzSystemUtils.isMeizuAndFlyme()) && (appIconSetting = messageV3.getAppIconSetting()) != null) {
            if (appIconSetting.isDefaultLargeIcon()) {
                PushNotificationBuilder pushNotificationBuilder = this.f62085b;
                if (pushNotificationBuilder == null || pushNotificationBuilder.getLargeIcon() == 0) {
                    PushNotificationBuilder pushNotificationBuilder2 = this.f62085b;
                    if (pushNotificationBuilder2 == null || pushNotificationBuilder2.getAppLargeIcon() == null) {
                        bitmapM73115a = m73115a(this.f62084a, messageV3.getUploadDataPackageName());
                        str = "set largeIcon by package default large icon";
                    } else {
                        bitmapM73115a = this.f62085b.getAppLargeIcon();
                        str = "set largeIcon by bitmap provided by user setting";
                    }
                } else {
                    bitmapM73115a = BitmapFactory.decodeResource(this.f62084a.getResources(), this.f62085b.getLargeIcon());
                    str = "set largeIcon by resource id";
                }
                DebugLogger.m72307i("AbstractPushNotification", str);
            } else {
                if (Thread.currentThread() == this.f62084a.getMainLooper().getThread()) {
                    return;
                }
                Bitmap bitmapM73116a = m73116a(appIconSetting.getLargeIconUrl());
                if (bitmapM73116a != null) {
                    DebugLogger.m72307i("AbstractPushNotification", "On other Thread down load largeIcon image success");
                    builder.setLargeIcon(bitmapM73116a);
                    return;
                }
                bitmapM73115a = m73115a(this.f62084a, messageV3.getUploadDataPackageName());
            }
            builder.setLargeIcon(bitmapM73115a);
        }
    }
}
