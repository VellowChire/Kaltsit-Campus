package com.huawei.secure.android.common.util;

import android.os.Looper;

/* JADX INFO: renamed from: com.huawei.secure.android.common.util.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12784b {
    public static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
