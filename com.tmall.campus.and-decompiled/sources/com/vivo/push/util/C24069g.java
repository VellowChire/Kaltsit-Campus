package com.vivo.push.util;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: renamed from: com.vivo.push.util.g */
/* JADX INFO: compiled from: DebugUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24069g {
    /* JADX INFO: renamed from: a */
    public static void m83607a(String str) {
        if (C24077o.m83638a() && Looper.myLooper() == Looper.getMainLooper()) {
            Log.w("DebugUtil", "Operation: " + str + " in main thread!", new Throwable());
        }
    }
}
