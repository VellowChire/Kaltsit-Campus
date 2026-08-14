package com.alipay.sdk.p048m.p050a0;

import android.content.Context;
import com.kuaishou.weapon.p887p0.C12938bo;

/* JADX INFO: renamed from: com.alipay.sdk.m.a0.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3642a {

    /* JADX INFO: renamed from: a */
    public static C3642a f4915a = new C3642a();

    /* JADX INFO: renamed from: a */
    public static C3642a m2400a() {
        return f4915a;
    }

    /* JADX INFO: renamed from: a */
    public static String m2401a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return C12938bo.f54297e;
        }
    }
}
