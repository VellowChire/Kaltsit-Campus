package com.xiaomi.push;

import android.os.Looper;

/* JADX INFO: renamed from: com.xiaomi.push.ap */
/* JADX INFO: loaded from: classes8.dex */
public class C24179ap {
    /* JADX INFO: renamed from: a */
    public static void m84057a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new RuntimeException("can't do this on ui thread");
        }
    }
}
