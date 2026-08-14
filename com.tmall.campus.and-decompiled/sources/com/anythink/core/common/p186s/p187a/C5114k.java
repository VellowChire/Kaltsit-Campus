package com.anythink.core.common.p186s.p187a;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import com.mxchip.nordicscanner.ScanResult;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.k */
/* JADX INFO: loaded from: classes2.dex */
final class C5114k implements InterfaceC5103b<Set<String>> {

    /* JADX INFO: renamed from: a */
    static final C5114k f17159a = new C5114k();

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] mo13696a(Set<String> set) {
        Set<String> set2 = set;
        if (set2.isEmpty()) {
            return new byte[0];
        }
        int size = set2.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i = 0;
        int i2 = 0;
        for (String str : set2) {
            if (str == null) {
                i += 5;
                iArr[i2] = -1;
            } else {
                int iM13707b = C5109f.m13707b(str);
                strArr[i2] = str;
                iArr[i2] = iM13707b;
                i += ((iM13707b >> 7) == 0 ? 1 : (iM13707b >> 14) == 0 ? 2 : (iM13707b >> 21) == 0 ? 3 : (iM13707b >> 28) == 0 ? 4 : 5) + iM13707b;
            }
            i2++;
        }
        C5109f c5109f = new C5109f(i);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            int i5 = c5109f.f17100b;
            int i6 = i4;
            while ((i6 & C3734a.f5361g) != 0) {
                c5109f.f17099a[i5] = (byte) ((i6 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
                i6 >>>= 7;
                i5++;
            }
            c5109f.f17099a[i5] = (byte) i6;
            c5109f.f17100b = i5 + 1;
            if (i4 >= 0) {
                c5109f.m13727a(strArr[i3]);
            }
        }
        return c5109f.f17099a;
    }

    private C5114k() {
    }

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b
    /* JADX INFO: renamed from: a */
    public final String mo13695a() {
        return "StringSet";
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static byte[] a2(Set<String> set) {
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
                int iM13707b = C5109f.m13707b(str);
                strArr[i2] = str;
                iArr[i2] = iM13707b;
                i += ((iM13707b >> 7) == 0 ? 1 : (iM13707b >> 14) == 0 ? 2 : (iM13707b >> 21) == 0 ? 3 : (iM13707b >> 28) == 0 ? 4 : 5) + iM13707b;
            }
            i2++;
        }
        C5109f c5109f = new C5109f(i);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            int i5 = c5109f.f17100b;
            int i6 = i4;
            while ((i6 & C3734a.f5361g) != 0) {
                c5109f.f17099a[i5] = (byte) ((i6 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
                i6 >>>= 7;
                i5++;
            }
            c5109f.f17099a[i5] = (byte) i6;
            c5109f.f17100b = i5 + 1;
            if (i4 >= 0) {
                c5109f.m13727a(strArr[i3]);
            }
        }
        return c5109f.f17099a;
    }

    /* JADX INFO: renamed from: b */
    private static Set<String> m13804b(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            C5109f c5109f = new C5109f(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = c5109f.f17100b;
                if (i3 >= i4) {
                    break;
                }
                byte[] bArr2 = c5109f.f17099a;
                int i5 = i3 + 1;
                c5109f.f17100b = i5;
                int i6 = bArr2[i3];
                if ((i6 >> 7) != 0) {
                    int i7 = i6 & ScanResult.TX_POWER_NOT_PRESENT;
                    int i8 = i3 + 2;
                    c5109f.f17100b = i8;
                    i6 = i7 | (bArr2[i5] << 7);
                    if ((i6 >> 14) != 0) {
                        int i9 = i6 & 16383;
                        int i10 = i3 + 3;
                        c5109f.f17100b = i10;
                        int i11 = i9 | (bArr2[i8] << 14);
                        if ((i11 >> 21) == 0) {
                            i6 = i11;
                        } else {
                            int i12 = i3 + 4;
                            c5109f.f17100b = i12;
                            i6 = (bArr2[i10] << 21) | (i11 & 2097151);
                            if ((i6 >> 28) != 0) {
                                c5109f.f17100b = i3 + 5;
                                i6 = (268435455 & i6) | (bArr2[i12] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(c5109f.m13737d(i6));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set<String> mo13694a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            C5109f c5109f = new C5109f(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = c5109f.f17100b;
                if (i3 >= i4) {
                    break;
                }
                byte[] bArr2 = c5109f.f17099a;
                int i5 = i3 + 1;
                c5109f.f17100b = i5;
                int i6 = bArr2[i3];
                if ((i6 >> 7) != 0) {
                    int i7 = i6 & ScanResult.TX_POWER_NOT_PRESENT;
                    int i8 = i3 + 2;
                    c5109f.f17100b = i8;
                    i6 = i7 | (bArr2[i5] << 7);
                    if ((i6 >> 14) != 0) {
                        int i9 = i6 & 16383;
                        int i10 = i3 + 3;
                        c5109f.f17100b = i10;
                        int i11 = i9 | (bArr2[i8] << 14);
                        if ((i11 >> 21) == 0) {
                            i6 = i11;
                        } else {
                            int i12 = i3 + 4;
                            c5109f.f17100b = i12;
                            i6 = (bArr2[i10] << 21) | (i11 & 2097151);
                            if ((i6 >> 28) != 0) {
                                c5109f.f17100b = i3 + 5;
                                i6 = (268435455 & i6) | (bArr2[i12] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(c5109f.m13737d(i6));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
