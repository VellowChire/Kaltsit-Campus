package com.huawei.secure.android.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.huawei.secure.android.common.util.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12785c {

    /* JADX INFO: renamed from: x */
    private static Handler f53954x = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m57622a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f53954x.post(runnable);
    }
}
