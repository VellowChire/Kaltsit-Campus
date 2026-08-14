package com.kuaishou.weapon.p887p0;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.i */
/* JADX INFO: loaded from: classes5.dex */
public class C12997i {
    /* JADX INFO: renamed from: a */
    public static byte[] m58618a(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return null;
        }
        return m58623c(bArr, str);
    }

    /* JADX INFO: renamed from: a */
    public static String m58615a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return new String(m58623c(m58622c(str), str2));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m58621b(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return null;
        }
        return m58623c(bArr, str);
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m58620b(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return m58623c(str.getBytes(), str2);
    }

    /* JADX INFO: renamed from: a */
    private static String m58616a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b : bArr) {
            stringBuffer.append((char) b);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m58617a(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr[i] = (byte) i;
        }
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        int length = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = bytes[length] & 255;
            byte b = bArr[i3];
            i2 = (i4 + (b & 255) + i2) & 255;
            bArr[i3] = bArr[i2];
            bArr[i2] = b;
            length = (length + 1) % bytes.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private static String m58619b(String str) {
        String str2 = "";
        for (int i = 0; i < str.length(); i++) {
            String hexString = Integer.toHexString(str.charAt(i) & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            str2 = str2 + hexString;
        }
        return str2;
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m58622c(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = str.getBytes();
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = m58614a(bytes[i2], bytes[i2 + 1]);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private static byte m58614a(byte b, byte b2) {
        return (byte) (((char) (((char) Byte.decode("0x" + new String(new byte[]{b})).byteValue()) << 4)) ^ ((char) Byte.decode("0x" + new String(new byte[]{b2})).byteValue()));
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m58623c(byte[] bArr, String str) {
        byte[] bArrM58617a = m58617a(str);
        byte[] bArr2 = new byte[bArr.length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            byte b = bArrM58617a[i];
            i2 = ((b & 255) + i2) & 255;
            bArrM58617a[i] = bArrM58617a[i2];
            bArrM58617a[i2] = b;
            bArr2[i3] = (byte) (bArrM58617a[((bArrM58617a[i] & 255) + (b & 255)) & 255] ^ bArr[i3]);
        }
        return bArr2;
    }
}
