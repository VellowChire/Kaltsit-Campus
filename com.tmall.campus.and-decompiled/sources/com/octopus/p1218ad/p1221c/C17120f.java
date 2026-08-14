package com.octopus.p1218ad.p1221c;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.octopus.ad.c.f */
/* JADX INFO: compiled from: OpenDeviceId.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17120f {

    /* JADX INFO: renamed from: a */
    private static InterfaceC17106c f62887a = null;

    /* JADX INFO: renamed from: b */
    private static String f62888b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f62889c = false;

    /* JADX INFO: renamed from: a */
    public static synchronized String m74193a(Context context) {
        if (context != null) {
            try {
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    if (f62887a == null) {
                        f62887a = C17099a.m74120a();
                    }
                    InterfaceC17106c interfaceC17106c = f62887a;
                    if (interfaceC17106c == null) {
                        return null;
                    }
                    try {
                        String strMo74128a = interfaceC17106c.mo74128a(context);
                        if (!TextUtils.isEmpty(strMo74128a)) {
                            f62888b = strMo74128a;
                        }
                        f62889c = true;
                        return f62888b;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m74194b(Context context) {
        if (f62889c) {
            return f62888b;
        }
        return m74193a(context);
    }
}
