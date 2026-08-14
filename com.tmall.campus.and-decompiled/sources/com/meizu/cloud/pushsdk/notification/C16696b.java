package com.meizu.cloud.pushsdk.notification;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.styleenum.InnerStyleLayout;
import com.meizu.cloud.pushsdk.notification.p1212b.C16699c;
import com.meizu.cloud.pushsdk.notification.p1213c.C16703c;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16696b extends C16699c {
    public C16696b(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73122a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            Bitmap bitmapM73116a = m73116a(messageV3.getNotificationStyle().getBannerImageUrl());
            if (m73123a() || bitmapM73116a == null) {
                return;
            }
            RemoteViews remoteViews = new RemoteViews(this.f62084a.getPackageName(), C16703c.m73155c(this.f62084a));
            remoteViews.setImageViewBitmap(C16703c.m73161i(this.f62084a), bitmapM73116a);
            remoteViews.setViewVisibility(C16703c.m73162j(this.f62084a), 8);
            remoteViews.setViewVisibility(C16703c.m73161i(this.f62084a), 0);
            notification.contentView = remoteViews;
            if (messageV3.getNotificationStyle().getInnerStyle() == InnerStyleLayout.EXPANDABLE_PIC.getCode()) {
                Bitmap bitmapM73116a2 = m73116a(messageV3.getNotificationStyle().getExpandableImageUrl());
                if (m73123a() || bitmapM73116a2 == null) {
                    return;
                }
                RemoteViews remoteViews2 = new RemoteViews(this.f62084a.getPackageName(), C16703c.m73155c(this.f62084a));
                remoteViews2.setImageViewBitmap(C16703c.m73162j(this.f62084a), bitmapM73116a2);
                remoteViews2.setViewVisibility(C16703c.m73162j(this.f62084a), 0);
                remoteViews2.setViewVisibility(C16703c.m73161i(this.f62084a), 8);
                notification.bigContentView = remoteViews2;
                if (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdInstallPackage())) {
                    return;
                }
                remoteViews2.setViewVisibility(C16703c.m73165m(this.f62084a), 0);
                remoteViews2.setOnClickPendingIntent(C16703c.m73165m(this.f62084a), pendingIntent);
            }
        }
    }
}
