package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12773c {

    /* JADX INFO: renamed from: a */
    private static Context f53911a;

    /* JADX INFO: renamed from: a */
    public static Context m57516a() {
        return f53911a;
    }

    /* JADX INFO: renamed from: a */
    public static void m57517a(Context context) {
        if (context == null || f53911a != null) {
            return;
        }
        f53911a = context.getApplicationContext();
    }
}
