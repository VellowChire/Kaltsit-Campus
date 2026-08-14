package com.huawei.hms.push;

import android.app.Notification;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.huawei.hms.push.m */
/* JADX INFO: compiled from: NotificationUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12711m {
    /* JADX INFO: renamed from: a */
    public static EnumC12712n m57243a(C12709k c12709k) {
        EnumC12712n enumC12712n = EnumC12712n.STYLE_DEFAULT;
        return (c12709k.m57235w() < 0 || c12709k.m57235w() >= EnumC12712n.values().length) ? enumC12712n : EnumC12712n.values()[c12709k.m57235w()];
    }

    /* JADX INFO: renamed from: a */
    public static void m57244a(Notification.Builder builder, String str, C12709k c12709k) {
        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
        if (!TextUtils.isEmpty(c12709k.m57216h())) {
            bigTextStyle.setBigContentTitle(c12709k.m57216h());
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            bigTextStyle.bigText(str);
        }
        builder.setStyle(bigTextStyle);
    }
}
