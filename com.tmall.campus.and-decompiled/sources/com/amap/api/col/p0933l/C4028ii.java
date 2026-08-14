package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.amap.api.col.3l.ii */
/* JADX INFO: compiled from: StatisticsEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4028ii {

    /* JADX INFO: renamed from: a */
    public Context f7411a;

    /* JADX INFO: renamed from: b */
    public String f7412b;

    /* JADX INFO: renamed from: c */
    public String f7413c;

    /* JADX INFO: renamed from: d */
    public String f7414d;

    /* JADX INFO: renamed from: e */
    public String f7415e;

    public C4028ii(Context context, String str, String str2, String str3) throws C3944ff {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new C3944ff("无效的参数 - IllegalArgumentException");
        }
        this.f7411a = context.getApplicationContext();
        this.f7413c = str;
        this.f7414d = str2;
        this.f7412b = str3;
    }

    /* JADX INFO: renamed from: a */
    public final void m5087a(String str) throws C3944ff {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new C3944ff("无效的参数 - IllegalArgumentException");
        }
        this.f7415e = str;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5086a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m5089b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrM4537a = C3957fs.m4537a(this.f7415e);
        if (bArrM4537a == null) {
            return new byte[]{0, 0};
        }
        return C3957fs.m4536a(bArrM4537a.length);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5088a() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    C3957fs.m4533a(byteArrayOutputStream2, this.f7413c);
                    C3957fs.m4533a(byteArrayOutputStream2, this.f7414d);
                    C3957fs.m4533a(byteArrayOutputStream2, this.f7412b);
                    C3957fs.m4533a(byteArrayOutputStream2, String.valueOf(C3948fj.m4422n(this.f7411a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(m5086a(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(m5089b(this.f7415e));
                    byteArrayOutputStream2.write(C3957fs.m4537a(this.f7415e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        C3987gv.m4789b(th, "se", "tds");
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
