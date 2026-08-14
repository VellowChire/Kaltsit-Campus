package com.dingtalk.gaea.android.bridge.base;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidUtils {
    private static String LWP_NET_DIR;
    private static Context context;

    public static void setContext(Context context2) {
        context = context2;
    }

    public static Context getContext() {
        return context;
    }
}
