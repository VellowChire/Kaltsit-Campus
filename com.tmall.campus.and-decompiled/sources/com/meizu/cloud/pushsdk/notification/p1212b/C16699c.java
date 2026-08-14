package com.meizu.cloud.pushsdk.notification.p1212b;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.AbstractC16691a;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.p1213c.C16703c;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16699c extends AbstractC16691a {
    public C16699c(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73121a(Notification notification, MessageV3 messageV3) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            RemoteViews remoteViews = new RemoteViews(this.f62084a.getPackageName(), C16703c.m73153a(this.f62084a));
            remoteViews.setTextViewText(C16703c.m73156d(this.f62084a), messageV3.getTitle());
            remoteViews.setTextViewText(C16703c.m73157e(this.f62084a), messageV3.getContent());
            remoteViews.setLong(C16703c.m73158f(this.f62084a), AtomString.ATOM_EXT_setTime, System.currentTimeMillis());
            m73138a(remoteViews, messageV3);
            remoteViews.setViewVisibility(C16703c.m73159g(this.f62084a), 8);
            remoteViews.setViewVisibility(C16703c.m73160h(this.f62084a), 8);
            notification.contentView = remoteViews;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m73138a(RemoteViews remoteViews, MessageV3 messageV3) {
        Bitmap bitmapM73116a;
        if (messageV3.getAppIconSetting() == null || m73123a() || messageV3.getAppIconSetting().isDefaultLargeIcon() || (bitmapM73116a = m73116a(messageV3.getAppIconSetting().getLargeIconUrl())) == null) {
            remoteViews.setImageViewBitmap(C16703c.m73163k(this.f62084a), m73115a(this.f62084a, messageV3.getUploadDataPackageName()));
        } else {
            remoteViews.setImageViewBitmap(C16703c.m73163k(this.f62084a), bitmapM73116a);
        }
    }
}
