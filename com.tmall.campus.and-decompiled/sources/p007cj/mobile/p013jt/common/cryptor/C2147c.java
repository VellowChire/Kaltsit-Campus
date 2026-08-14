package p007cj.mobile.p013jt.common.cryptor;

import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: cj.mobile.jt.common.cryptor.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2147c {

    /* JADX INFO: renamed from: a */
    public final byte[] f3009a;

    /* JADX INFO: renamed from: b */
    public final boolean f3010b;

    public C2147c(boolean z, boolean z2) {
        this.f3009a = z ? C2148d.f3012b : C2148d.f3011a;
        this.f3010b = z2;
    }

    /* JADX INFO: renamed from: a */
    public final String m1314a(byte[] bArr) {
        byte[] bArr2;
        int i;
        int i2;
        int i3;
        if (bArr == null || bArr.length == 0) {
            bArr2 = new byte[0];
        } else {
            int length = bArr.length;
            int i4 = ((length + 2) / 3) * 4;
            if (!this.f3010b && (i3 = (3 - (length % 3)) % 3) > 0) {
                i4 -= i3;
            }
            bArr2 = new byte[i4];
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                int i7 = i5 + 1;
                byte b = bArr[i5];
                int i8 = b & 255;
                if (i7 < length) {
                    int i9 = bArr[i7] & 255;
                    i7 = i5 + 2;
                    i = i9;
                } else {
                    i = 0;
                }
                if (i7 < length) {
                    i2 = bArr[i7] & 255;
                    i7++;
                } else {
                    i2 = 0;
                }
                int i10 = ((b & 3) << 4) | (i >>> 4);
                int i11 = ((i & 15) << 2) | (i2 >>> 6);
                int i12 = i2 & 63;
                byte[] bArr3 = this.f3009a;
                bArr2[i6] = bArr3[i8 >>> 2];
                int i13 = i6 + 2;
                bArr2[i6 + 1] = bArr3[i10];
                if (i13 < i4) {
                    bArr2[i13] = bArr3[i11];
                    i13 = i6 + 3;
                }
                if (i13 < i4) {
                    bArr2[i13] = bArr3[i12];
                    i6 = i13 + 1;
                } else {
                    i6 = i13;
                }
                i5 = i7;
            }
            if (this.f3010b) {
                int i14 = (3 - (length % 3)) % 3;
                for (int i15 = 0; i15 < i14; i15++) {
                    bArr2[(i4 - 1) - i15] = Base64.padSymbol;
                }
            }
        }
        return new String(bArr2, 0, bArr2.length);
    }
}
