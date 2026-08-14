package com.smartdigimkt.p1405s4;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.mxchip.nordicscanner.ScanResult;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.smartdigimkt.s4.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18869a0 {

    /* JADX INFO: renamed from: a */
    public static final C18869a0 f68895a = new C18869a0();

    /* JADX INFO: renamed from: a */
    public final byte[] m77613a(Object obj) {
        Set<String> set = (Set) obj;
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i = 0;
        int i2 = 0;
        for (String str : set) {
            if (str == null) {
                i += 5;
                iArr[i2] = -1;
            } else {
                int iM77676a = C18889q.m77676a(str);
                strArr[i2] = str;
                iArr[i2] = iM77676a;
                i = ((iM77676a >> 7) == 0 ? 1 : (iM77676a >> 14) == 0 ? 2 : (iM77676a >> 21) == 0 ? 3 : (iM77676a >> 28) == 0 ? 4 : 5) + iM77676a + i;
            }
            i2++;
        }
        C18889q c18889q = new C18889q(0, new byte[i]);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            int i5 = c18889q.f68942c;
            int i6 = i4;
            while ((i6 & C3734a.f5361g) != 0) {
                c18889q.f68941b[i5] = (byte) ((i6 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
                i6 >>>= 7;
                i5++;
            }
            c18889q.f68941b[i5] = (byte) i6;
            c18889q.f68942c = i5 + 1;
            if (i4 >= 0) {
                c18889q.m77685b(strArr[i3]);
            }
        }
        return c18889q.f68941b;
    }

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet m77612a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            C18889q c18889q = new C18889q(i, bArr);
            int i4 = i + i2;
            while (true) {
                i3 = c18889q.f68942c;
                if (i3 >= i4) {
                    break;
                }
                byte[] bArr2 = c18889q.f68941b;
                int i5 = i3 + 1;
                c18889q.f68942c = i5;
                int i6 = bArr2[i3];
                if ((i6 >> 7) != 0) {
                    int i7 = i6 & ScanResult.TX_POWER_NOT_PRESENT;
                    int i8 = i3 + 2;
                    c18889q.f68942c = i8;
                    i6 = i7 | (bArr2[i5] << 7);
                    if ((i6 >> 14) != 0) {
                        int i9 = i6 & 16383;
                        int i10 = i3 + 3;
                        c18889q.f68942c = i10;
                        int i11 = i9 | (bArr2[i8] << 14);
                        if ((i11 >> 21) == 0) {
                            i6 = i11;
                        } else {
                            int i12 = i3 + 4;
                            c18889q.f68942c = i12;
                            i6 = (bArr2[i10] << 21) | (i11 & 2097151);
                            if ((i6 >> 28) != 0) {
                                c18889q.f68942c = i3 + 5;
                                i6 = (268435455 & i6) | (bArr2[i12] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(c18889q.m77686c(i6));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
