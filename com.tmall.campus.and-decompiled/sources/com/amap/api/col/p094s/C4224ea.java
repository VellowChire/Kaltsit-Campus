package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.amap.api.col.s.ea */
/* JADX INFO: compiled from: StatisticsEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4224ea {

    /* JADX INFO: renamed from: a */
    public Context f8900a;

    /* JADX INFO: renamed from: b */
    public String f8901b;

    /* JADX INFO: renamed from: c */
    public String f8902c;

    /* JADX INFO: renamed from: d */
    public String f8903d;

    /* JADX INFO: renamed from: e */
    public String f8904e;

    public C4224ea(Context context, String str, String str2, String str3) throws C4160bq {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new C4160bq("无效的参数 - IllegalArgumentException");
        }
        this.f8900a = context.getApplicationContext();
        this.f8902c = str;
        this.f8903d = str2;
        this.f8901b = str3;
    }

    /* JADX INFO: renamed from: a */
    public final void m6531a(String str) throws C4160bq {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new C4160bq("无效的参数 - IllegalArgumentException");
        }
        this.f8904e = str;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6530a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m6533b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrM6162a = C4174cd.m6162a(this.f8904e);
        if (bArrM6162a == null) {
            return new byte[]{0, 0};
        }
        return C4174cd.m6161a(bArrM6162a.length);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m6532a() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    C4174cd.m6158a(byteArrayOutputStream2, this.f8902c);
                    C4174cd.m6158a(byteArrayOutputStream2, this.f8903d);
                    C4174cd.m6158a(byteArrayOutputStream2, this.f8901b);
                    C4174cd.m6158a(byteArrayOutputStream2, String.valueOf(C4165bv.m6045m(this.f8900a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(m6530a(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(m6533b(this.f8904e));
                    byteArrayOutputStream2.write(C4174cd.m6162a(this.f8904e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        C4198da.m6321c(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return byteArray;
    }
}
