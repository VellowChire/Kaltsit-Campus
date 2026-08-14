package com.mobile.auth;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class O0O0o00 {
    public static boolean O000000o(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
