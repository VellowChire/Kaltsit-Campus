package com.alipay.sdk.p048m.p051b;

import android.content.Context;
import android.os.Looper;
import com.alipay.sdk.p048m.p053c.C3657a;

/* JADX INFO: renamed from: com.alipay.sdk.m.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3650c {

    /* JADX INFO: renamed from: a */
    public static InterfaceC3649b f4930a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f4931b = false;

    /* JADX INFO: renamed from: a */
    public static synchronized String m2462a(Context context) {
        if (context == null) {
            throw new RuntimeException("Context is null");
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        m2463b(context);
        InterfaceC3649b interfaceC3649b = f4930a;
        if (interfaceC3649b != null) {
            try {
                return interfaceC3649b.mo2461a(context);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m2463b(Context context) {
        if (f4930a != null || f4931b) {
            return;
        }
        synchronized (C3650c.class) {
            try {
                if (f4930a == null && !f4931b) {
                    f4930a = C3657a.m2473a(context);
                    f4931b = true;
                }
            } finally {
            }
        }
    }
}
