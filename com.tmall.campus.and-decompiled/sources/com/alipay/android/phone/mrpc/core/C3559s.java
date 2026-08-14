package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C3559s {

    /* JADX INFO: renamed from: a */
    public static Boolean f4768a;

    /* JADX INFO: renamed from: a */
    public static final boolean m2213a(Context context) {
        Boolean bool = f4768a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            boolean z = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0;
            f4768a = Boolean.valueOf(z);
            return z;
        } catch (Exception unused) {
            return false;
        }
    }
}
