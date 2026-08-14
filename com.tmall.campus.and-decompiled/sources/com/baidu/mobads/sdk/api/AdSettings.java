package com.baidu.mobads.sdk.api;

import androidx.annotation.DrawableRes;
import com.baidu.mobads.sdk.internal.C5763co;

/* JADX INFO: loaded from: classes2.dex */
public class AdSettings {
    public static String getSDKVersion() {
        return C5763co.m18398c() + "";
    }

    public static void setNotificationIcon(@DrawableRes int i) {
        CustomNotification.setNotificationIcon(i);
    }

    public static void setNotificationChannel(String str) {
        CustomNotification.setNotificationChannel(str);
    }
}
