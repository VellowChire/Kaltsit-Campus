package com.meishu.sdk.platform.p1179ms.splash;

import android.content.Context;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.k */
/* JADX INFO: compiled from: SystemPropertiesProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16520k {

    /* JADX INFO: renamed from: a */
    public static Boolean f61494a;

    /* JADX INFO: renamed from: a */
    public static Boolean m72303a(Context context) {
        Boolean bool;
        try {
            try {
                bool = f61494a;
            } catch (Throwable unused) {
                return Boolean.valueOf((context.getResources().getConfiguration().screenLayout & 15) >= 3);
            }
        } catch (Throwable unused2) {
        }
        if (bool != null) {
            return bool;
        }
        Class<?> cls = Class.forName("android.os.SystemProperties");
        f61494a = Boolean.valueOf(((String) cls.getMethod("get", String.class).invoke(cls, "ro.build.characteristics")).contains("tablet"));
        return f61494a;
        return f61494a;
    }
}
