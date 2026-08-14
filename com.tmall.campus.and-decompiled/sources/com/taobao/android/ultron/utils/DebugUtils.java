package com.taobao.android.ultron.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class DebugUtils {
    private static Boolean sDebuggable;

    public static synchronized boolean isDebuggable(Context context) {
        if (sDebuggable == null) {
            boolean z = false;
            try {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    z = true;
                }
            } catch (Exception unused) {
            }
            sDebuggable = Boolean.valueOf(z);
        }
        return sDebuggable.booleanValue();
    }
}
