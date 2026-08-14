package com.alipay.sdk.p048m.p085s;

import android.content.Context;
import com.alipay.sdk.p048m.p073m.C3732b;
import com.alipay.sdk.p048m.p089w.C3789b;
import java.io.File;

/* JADX INFO: renamed from: com.alipay.sdk.m.s.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3771b {

    /* JADX INFO: renamed from: b */
    public static C3771b f5540b;

    /* JADX INFO: renamed from: a */
    public Context f5541a;

    /* JADX INFO: renamed from: d */
    public static C3771b m2902d() {
        if (f5540b == null) {
            f5540b = new C3771b();
        }
        return f5540b;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2903e() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m2905a(Context context) {
        C3732b.m2717b();
        this.f5541a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    public Context m2906b() {
        return this.f5541a;
    }

    /* JADX INFO: renamed from: c */
    public String m2907c() {
        return C3789b.m3065c(null, this.f5541a);
    }

    /* JADX INFO: renamed from: a */
    public C3732b m2904a() {
        return C3732b.m2717b();
    }
}
