package com.meizu.cloud.pushsdk.notification.p1212b;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.p1213c.C16703c;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16698b extends C16699c {
    public C16698b(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73122a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            RemoteViews remoteViews = new RemoteViews(this.f62084a.getPackageName(), C16703c.m73154b(this.f62084a));
            remoteViews.setTextViewText(C16703c.m73156d(this.f62084a), messageV3.getTitle());
            remoteViews.setLong(C16703c.m73158f(this.f62084a), AtomString.ATOM_EXT_setTime, System.currentTimeMillis());
            m73138a(remoteViews, messageV3);
            if (messageV3.getNotificationStyle() != null && !TextUtils.isEmpty(messageV3.getNotificationStyle().getExpandableText())) {
                remoteViews.setViewVisibility(C16703c.m73160h(this.f62084a), 0);
                remoteViews.setTextViewText(C16703c.m73160h(this.f62084a), messageV3.getNotificationStyle().getExpandableText());
            }
            notification.bigContentView = remoteViews;
        }
    }
}
