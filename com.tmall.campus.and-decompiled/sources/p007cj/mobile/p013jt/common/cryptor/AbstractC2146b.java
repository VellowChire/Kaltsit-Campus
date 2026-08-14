package p007cj.mobile.p013jt.common.cryptor;

/* JADX INFO: renamed from: cj.mobile.jt.common.cryptor.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2146b {
    /* JADX INFO: renamed from: a */
    public static byte[] m1313a(String str) {
        int i;
        byte b;
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        int i2 = 0;
        if (bytes == null || bytes.length == 0) {
            return new byte[0];
        }
        int length = bytes.length;
        int i3 = bytes[length + (-1)] == 61 ? bytes[length + (-2)] == 61 ? 2 : 1 : 0;
        if (i3 > 0) {
            length -= i3;
            i = (length * 3) / 4;
        } else {
            int i4 = (length * 3) / 4;
            if (length % 4 == 1) {
                return null;
            }
            i = i4;
        }
        byte[] bArr = new byte[i];
        int i5 = 0;
        while (i2 < length) {
            byte b2 = bytes[i2];
            int i6 = i2 + 2;
            byte b3 = bytes[i2 + 1];
            byte b4 = 65;
            if (i6 < length) {
                byte b5 = bytes[i6];
                i6 = i2 + 3;
                b = b5;
            } else {
                b = 65;
            }
            if (i6 < length) {
                b4 = bytes[i6];
                i6++;
            }
            byte[] bArr2 = C2148d.f3013c;
            byte b6 = bArr2[b2];
            byte b7 = bArr2[b3];
            byte b8 = bArr2[b];
            int i7 = (b6 << 2) | (b7 >>> 4);
            int i8 = ((b7 & 15) << 4) | (b8 >>> 2);
            int i9 = ((b8 & 3) << 6) | bArr2[b4];
            int i10 = i5 + 1;
            bArr[i5] = (byte) i7;
            if (i10 < i) {
                bArr[i10] = (byte) i8;
                i10 = i5 + 2;
            }
            if (i10 < i) {
                i5 = i10 + 1;
                bArr[i10] = (byte) i9;
            } else {
                i5 = i10;
            }
            i2 = i6;
        }
        return bArr;
    }
}
