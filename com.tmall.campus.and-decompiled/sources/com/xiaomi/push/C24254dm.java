package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.xiaomi.push.service.C24457ar;

/* JADX INFO: renamed from: com.xiaomi.push.dm */
/* JADX INFO: loaded from: classes8.dex */
public class C24254dm {
    /* JADX INFO: renamed from: a */
    public static void m84434a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84435a(Context context, String str, long j) {
        if (C24457ar.m86099a(context).m86107a(EnumC24356hk.DCJobMutualSwitch.m85185a(), false)) {
            return (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && !C24171ah.m84024a(context, str, j);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m84436a(String str, byte[] bArr) {
        byte[] bArrM84183a = C24201bk.m84183a(str);
        try {
            m84434a(bArrM84183a);
            return C24345h.m85112a(bArrM84183a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m84437b(String str, byte[] bArr) {
        byte[] bArrM84183a = C24201bk.m84183a(str);
        try {
            m84434a(bArrM84183a);
            return C24345h.m85113b(bArrM84183a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
