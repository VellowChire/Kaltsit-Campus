package com.taobao.android.dxcommon.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public class DXThreadUtil {
    public static boolean isMainThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
