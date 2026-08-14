package com.alipay.sdk.p048m.p079p;

import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p075n.C3735b;
import com.alipay.sdk.p048m.p075n.C3737d;
import com.alipay.sdk.p048m.p075n.C3738e;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;

/* JADX INFO: renamed from: com.alipay.sdk.m.p.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3751c {

    /* JADX INFO: renamed from: a */
    public boolean f5401a;

    /* JADX INFO: renamed from: b */
    public String f5402b = C3786n.m3005a(24);

    public C3751c(boolean z) {
        this.f5401a = z;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m2804b(String str, byte[] bArr, String str2) {
        return C3738e.m2747b(str, bArr, str2);
    }

    /* JADX INFO: renamed from: a */
    public C3752d m2806a(C3750b c3750b, boolean z, String str) {
        if (c3750b == null) {
            return null;
        }
        byte[] bytes = c3750b.m2797b().getBytes();
        byte[] bytes2 = c3750b.m2796a().getBytes();
        if (z) {
            try {
                bytes2 = C3735b.m2739a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        return new C3752d(z, this.f5401a ? m2803a(bytes, m2801a(this.f5402b, C3721a.f5184f), m2804b(this.f5402b, bytes2, str)) : m2803a(bytes, bytes2));
    }

    /* JADX INFO: renamed from: a */
    public C3750b m2805a(C3752d c3752d, String str) {
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(c3752d.m2807a());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[m2799a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Exception e) {
                    e = e;
                    str2 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int iM2799a = m2799a(new String(bArr3));
                    if (iM2799a > 0) {
                        byte[] bArrM2740b = new byte[iM2799a];
                        byteArrayInputStream.read(bArrM2740b);
                        if (this.f5401a) {
                            bArrM2740b = m2802a(this.f5402b, bArrM2740b, str);
                        }
                        if (c3752d.m2808b()) {
                            bArrM2740b = C3735b.m2740b(bArrM2740b);
                        }
                        str3 = new String(bArrM2740b);
                    } else {
                        str3 = null;
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    C3777e.m2955a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str3 = null;
                }
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (str2 == null && str3 == null) {
            return null;
        }
        return new C3750b(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2801a(String str, String str2) {
        return C3737d.m2742a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2802a(String str, byte[] bArr, String str2) {
        return C3738e.m2745a(str, bArr, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m2803a(byte[]... bArr) throws Throwable {
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byteArray = null;
        byte[] byteArray = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e) {
            e = e;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        } catch (Throwable th) {
            th = th;
            dataOutputStream = null;
            if (byteArrayOutputStream2 != null) {
            }
            if (dataOutputStream != null) {
            }
        }
        try {
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                try {
                    for (byte[] bArr2 : bArr) {
                        dataOutputStream.write(m2800a(bArr2.length).getBytes());
                        dataOutputStream.write(bArr2);
                    }
                    dataOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    C3777e.m2955a(e);
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (dataOutputStream != null) {
                    }
                    return byteArray;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                        throw th;
                    } catch (Exception unused4) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            dataOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
            }
            if (dataOutputStream != null) {
            }
        }
        try {
            dataOutputStream.close();
        } catch (Exception unused5) {
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    public static String m2800a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public static int m2799a(String str) {
        return Integer.parseInt(str);
    }
}
