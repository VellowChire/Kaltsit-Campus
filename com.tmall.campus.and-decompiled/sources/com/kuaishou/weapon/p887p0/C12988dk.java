package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Process;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dk */
/* JADX INFO: loaded from: classes5.dex */
public final class C12988dk {

    /* JADX INFO: renamed from: a */
    private static a f54616a;

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dk$a */
    public enum a {
        UNKNOWN,
        ARMEABI_V7A,
        ARM64_V8A
    }

    private C12988dk() {
    }

    /* JADX INFO: renamed from: a */
    public static String m58538a(Context context) {
        return m58539b(context) ? "arm64-v8a" : "armeabi-v7a";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58539b(Context context) {
        return m58540c(context) == a.ARM64_V8A;
    }

    /* JADX INFO: renamed from: c */
    private static a m58540c(Context context) {
        a aVar = f54616a;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = Process.is64Bit() ? a.ARM64_V8A : a.ARMEABI_V7A;
        f54616a = aVar2;
        return aVar2;
    }
}
