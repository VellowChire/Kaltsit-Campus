package com.baidu.mobads.sdk.api;

import android.app.Application;
import com.baidu.mobads.sdk.internal.C5708ao;

/* JADX INFO: loaded from: classes2.dex */
public class NovelSDKConfig {
    public static boolean isInitNovelSDK() {
        return C5708ao.m18016f();
    }

    public static void attachBaseContext(Application application, String str, String str2) {
        C5708ao.m18005a(application, str, str2);
    }
}
