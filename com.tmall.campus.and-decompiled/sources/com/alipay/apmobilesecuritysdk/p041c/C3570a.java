package com.alipay.apmobilesecuritysdk.p041c;

import android.content.Context;
import android.os.Build;
import com.alipay.sdk.p048m.p054c0.C3666a;
import com.alipay.sdk.p048m.p054c0.C3669d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3570a {
    /* JADX INFO: renamed from: a */
    public static synchronized void m2234a(Context context, String str, String str2, String str3) {
        C3666a c3666aM2237b = m2237b(context, str, str2, str3);
        C3669d.m2485a(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", c3666aM2237b.toString());
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2235a(String str) {
        C3669d.m2484a(str);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2236a(Throwable th) {
        C3669d.m2486a(th);
    }

    /* JADX INFO: renamed from: b */
    public static C3666a m2237b(Context context, String str, String str2, String str3) {
        String packageName;
        try {
            packageName = context.getPackageName();
        } catch (Throwable unused) {
            packageName = "";
        }
        return new C3666a(Build.MODEL, packageName, "APPSecuritySDK-ALIPAYSDK", "3.4.0.202311031119", str, str2, str3);
    }
}
