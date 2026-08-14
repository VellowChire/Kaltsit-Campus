package p007cj.mobile.p013jt.common.utils;

import java.security.MessageDigest;
import p007cj.mobile.p013jt.common.cryptor.AbstractC2146b;
import p007cj.mobile.p013jt.common.cryptor.C2148d;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2329l {
    /* JADX INFO: renamed from: a */
    public static String m1527a(String str) {
        try {
            String strM1526a = m1526a();
            byte[] bArr = C2148d.f3011a;
            byte[] bArrM1313a = AbstractC2146b.m1313a(str);
            return bArrM1313a == null ? "" : new String(m1528a(bArrM1313a, strM1526a.getBytes("UTF-8")), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m1529b() {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest("jtcencrypt".getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "jtcencrypt";
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m1528a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr2.length == 0) {
            return bArr;
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static String m1526a() {
        try {
            String str = "";
            for (byte b : MessageDigest.getInstance("MD5").digest("jtencrypt".getBytes())) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                str = str + hexString;
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }
}
