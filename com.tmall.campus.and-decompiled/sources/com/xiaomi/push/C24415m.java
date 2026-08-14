package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.push.m */
/* JADX INFO: loaded from: classes8.dex */
public class C24415m {
    /* JADX INFO: renamed from: a */
    public static boolean m85861a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
