package com.alipay.sdk.p048m.p072l0;

import android.content.Context;
import android.text.TextUtils;
import java.util.Random;

/* JADX INFO: renamed from: com.alipay.sdk.m.l0.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3727d {
    /* JADX INFO: renamed from: a */
    public static String m2664a() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrM2663a = C3726c.m2663a(iCurrentTimeMillis);
        byte[] bArrM2663a2 = C3726c.m2663a(iNanoTime);
        byte[] bArrM2663a3 = C3726c.m2663a(iNextInt);
        byte[] bArrM2663a4 = C3726c.m2663a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrM2663a, 0, bArr, 0, 4);
        System.arraycopy(bArrM2663a2, 0, bArr, 4, 4);
        System.arraycopy(bArrM2663a3, 0, bArr, 8, 4);
        System.arraycopy(bArrM2663a4, 0, bArr, 12, 4);
        return C3725b.m2660c(bArr, 2);
    }

    /* JADX INFO: renamed from: b */
    public static String m2666b() {
        String strM2674a = C3730g.m2674a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(strM2674a)) {
            strM2674a = C3730g.m2674a("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(strM2674a) ? m2668c() : strM2674a;
    }

    /* JADX INFO: renamed from: b */
    public static String m2667b(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m2668c() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2665a(Context context) {
        String strM2666b = C3729f.m2673a((String) null) ? m2666b() : null;
        return C3729f.m2673a(strM2666b) ? m2664a() : strM2666b;
    }
}
