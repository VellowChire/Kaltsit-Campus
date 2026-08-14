package com.huawei.appgallery.serviceverifykit.p844b.p845d;

import android.util.Log;

/* JADX INFO: renamed from: com.huawei.appgallery.serviceverifykit.b.d.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12463b {

    /* JADX INFO: renamed from: b */
    public static final C12463b f52841b = new C12463b();

    /* JADX INFO: renamed from: a */
    private boolean f52842a;

    private C12463b() {
        try {
            Class.forName("com.huawei.appgallery.log.LogAdaptor");
            this.f52842a = true;
        } catch (ClassNotFoundException unused) {
            this.f52842a = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56162a(String str, String str2) {
        if (this.f52842a) {
            C12462a.f52840a.e(str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56163a(String str, String str2, Throwable th) {
        if (this.f52842a) {
            C12462a.f52840a.e(str, str2, th);
        } else {
            Log.e(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m56164b(String str, String str2) {
        if (this.f52842a) {
            C12462a.f52840a.w(str, str2);
        } else {
            Log.w(str, str2);
        }
    }
}
