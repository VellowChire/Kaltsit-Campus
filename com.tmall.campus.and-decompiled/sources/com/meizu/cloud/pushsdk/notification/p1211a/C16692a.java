package com.meizu.cloud.pushsdk.notification.p1211a;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16692a extends C16694c {
    public C16692a(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73119a(Notification.Builder builder, MessageV3 messageV3) {
        Bitmap bitmapM73116a;
        if (MinSdkChecker.isSupportNotificationBuild()) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            if (messageV3.getNotificationStyle() == null || m73123a() || TextUtils.isEmpty(messageV3.getNotificationStyle().getExpandableImageUrl()) || (bitmapM73116a = m73116a(messageV3.getNotificationStyle().getExpandableImageUrl())) == null) {
                return;
            }
            bigPictureStyle.setBigContentTitle(messageV3.getTitle());
            bigPictureStyle.bigPicture(bitmapM73116a);
            builder.setStyle(bigPictureStyle);
        }
    }
}
