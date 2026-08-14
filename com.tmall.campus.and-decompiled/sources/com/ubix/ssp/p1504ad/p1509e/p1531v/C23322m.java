package com.ubix.ssp.p1504ad.p1509e.p1531v;

import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.m */
/* JADX INFO: loaded from: classes7.dex */
public class C23322m {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.m$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final int[] f72895a;

        /* JADX INFO: renamed from: b */
        private static final int[] f72896b;

        /* JADX INFO: renamed from: c */
        static final b f72897c;

        /* JADX INFO: renamed from: d */
        static final b f72898d;

        /* JADX INFO: renamed from: e */
        static final b f72899e;

        /* JADX INFO: renamed from: f */
        private final boolean f72900f;

        /* JADX INFO: renamed from: g */
        private final boolean f72901g;

        static {
            int[] iArr = new int[256];
            f72895a = iArr;
            Arrays.fill(iArr, -1);
            for (int i = 0; i < c.f72902a.length; i++) {
                f72895a[c.f72902a[i]] = i;
            }
            f72895a[61] = -2;
            int[] iArr2 = new int[256];
            f72896b = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i2 = 0; i2 < c.f72903b.length; i2++) {
                f72896b[c.f72903b[i2]] = i2;
            }
            f72896b[61] = -2;
            f72897c = new b(false, false);
            f72898d = new b(true, false);
            f72899e = new b(false, true);
        }

        private b(boolean z, boolean z2) {
            this.f72900f = z;
            this.f72901g = z2;
        }

        /* JADX INFO: renamed from: a */
        private int m80129a(byte[] bArr, int i, int i2) {
            int i3;
            int[] iArr = this.f72900f ? f72896b : f72895a;
            int i4 = i2 - i;
            int i5 = 0;
            if (i4 == 0) {
                return 0;
            }
            if (i4 < 2) {
                if (this.f72901g && iArr[0] == -1) {
                    return 0;
                }
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (this.f72901g) {
                int i6 = 0;
                while (true) {
                    if (i >= i2) {
                        break;
                    }
                    int i7 = i + 1;
                    int i8 = bArr[i] & 255;
                    if (i8 == 61) {
                        i4 -= (i2 - i7) + 1;
                        break;
                    }
                    if (iArr[i8] == -1) {
                        i6++;
                    }
                    i = i7;
                }
                i4 -= i6;
            } else if (bArr[i2 - 1] == 61) {
                i5 = bArr[i2 - 2] == 61 ? 2 : 1;
            }
            if (i5 == 0 && (i3 = i4 & 3) != 0) {
                i5 = 4 - i3;
            }
            return (((i4 + 3) / 4) * 3) - i5;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        
            if (r4 != 18) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        
            if (r4 != 6) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
        
            r15[r5] = (byte) (r3 >> 16);
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
        
            if (r4 != 0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
        
            r1 = r5 + 1;
            r15[r5] = (byte) (r3 >> 16);
            r5 = r5 + 2;
            r15[r1] = (byte) (r3 >> 8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
        
            if (r4 == 12) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
        
            if (r13 >= r14) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
        
            if (r11.f72901g == false) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
        
            r15 = r13 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
        
            if (r0[r12[r13]] >= 0) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a8, code lost:
        
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
        
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00c1, code lost:
        
            throw new java.lang.IllegalArgumentException("Input byte array has incorrect ending byte at " + r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ca, code lost:
        
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int m80130a(byte[] bArr, int i, int i2, byte[] bArr2) {
            int[] iArr = this.f72900f ? f72896b : f72895a;
            int i3 = 18;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i >= i2) {
                    break;
                }
                int i6 = i + 1;
                int i7 = iArr[bArr[i] & 255];
                if (i7 >= 0) {
                    i4 |= i7 << i3;
                    i3 -= 6;
                    if (i3 < 0) {
                        bArr2[i5] = (byte) (i4 >> 16);
                        int i8 = i5 + 2;
                        bArr2[i5 + 1] = (byte) (i4 >> 8);
                        i5 += 3;
                        bArr2[i8] = (byte) i4;
                        i3 = 18;
                        i4 = 0;
                    }
                } else if (i7 == -2) {
                    if (i3 == 6) {
                        if (i6 != i2) {
                            i += 2;
                            if (bArr[i6] == 61) {
                            }
                        }
                        throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit");
                    }
                    i = i6;
                } else if (!this.f72901g) {
                    throw new IllegalArgumentException("Illegal base64 character " + Integer.toString(bArr[i], 16));
                }
                i = i6;
            }
        }

        /* JADX INFO: renamed from: a */
        public byte[] m80131a(String str) {
            return m80132a(str.getBytes(StandardCharsets.ISO_8859_1));
        }

        /* JADX INFO: renamed from: a */
        public byte[] m80132a(byte[] bArr) {
            int iM80129a = m80129a(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[iM80129a];
            int iM80130a = m80130a(bArr, 0, bArr.length, bArr2);
            return iM80130a != iM80129a ? Arrays.copyOf(bArr2, iM80130a) : bArr2;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.m$c */
    public static class c {

        /* JADX INFO: renamed from: c */
        private static final byte[] f72904c;

        /* JADX INFO: renamed from: f */
        static final c f72907f;

        /* JADX INFO: renamed from: g */
        private final byte[] f72908g;

        /* JADX INFO: renamed from: h */
        private final int f72909h;

        /* JADX INFO: renamed from: i */
        private final boolean f72910i;

        /* JADX INFO: renamed from: j */
        private final boolean f72911j;

        /* JADX INFO: renamed from: a */
        private static final char[] f72902a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

        /* JADX INFO: renamed from: b */
        private static final char[] f72903b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

        /* JADX INFO: renamed from: d */
        static final c f72905d = new c(false, null, -1, true);

        /* JADX INFO: renamed from: e */
        static final c f72906e = new c(true, null, -1, true);

        static {
            byte[] bArr = {13, 10};
            f72904c = bArr;
            f72907f = new c(false, bArr, 76, true);
        }

        private c(boolean z, byte[] bArr, int i, boolean z2) {
            this.f72910i = z;
            this.f72908g = bArr;
            this.f72909h = i;
            this.f72911j = z2;
        }

        /* JADX INFO: renamed from: a */
        private final int m80133a(int i) {
            int i2;
            if (this.f72911j) {
                i2 = ((i + 2) / 3) * 4;
            } else {
                int i3 = i % 3;
                i2 = ((i / 3) * 4) + (i3 == 0 ? 0 : i3 + 1);
            }
            int i4 = this.f72909h;
            return i4 > 0 ? i2 + (((i2 - 1) / i4) * this.f72908g.length) : i2;
        }

        /* JADX INFO: renamed from: a */
        private int m80134a(byte[] bArr, int i, int i2, byte[] bArr2) {
            int i3;
            char[] cArr = this.f72910i ? f72903b : f72902a;
            int i4 = ((i2 - i) / 3) * 3;
            int i5 = i + i4;
            int i6 = this.f72909h;
            if (i6 > 0 && i4 > (i3 = (i6 / 4) * 3)) {
                i4 = i3;
            }
            int i7 = i;
            int i8 = 0;
            while (i7 < i5) {
                int iMin = Math.min(i7 + i4, i5);
                int i9 = i7;
                int i10 = i8;
                while (i9 < iMin) {
                    int i11 = i9 + 2;
                    int i12 = ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9] & 255) << 16);
                    i9 += 3;
                    int i13 = i12 | (bArr[i11] & 255);
                    bArr2[i10] = (byte) cArr[(i13 >>> 18) & 63];
                    bArr2[i10 + 1] = (byte) cArr[(i13 >>> 12) & 63];
                    int i14 = i10 + 3;
                    bArr2[i10 + 2] = (byte) cArr[(i13 >>> 6) & 63];
                    i10 += 4;
                    bArr2[i14] = (byte) cArr[i13 & 63];
                }
                int i15 = ((iMin - i7) / 3) * 4;
                i8 += i15;
                if (i15 == this.f72909h && iMin < i2) {
                    byte[] bArr3 = this.f72908g;
                    int length = bArr3.length;
                    int i16 = 0;
                    while (i16 < length) {
                        bArr2[i8] = bArr3[i16];
                        i16++;
                        i8++;
                    }
                }
                i7 = iMin;
            }
            if (i7 >= i2) {
                return i8;
            }
            int i17 = i7 + 1;
            int i18 = bArr[i7] & 255;
            int i19 = i8 + 1;
            bArr2[i8] = (byte) cArr[i18 >> 2];
            if (i17 == i2) {
                int i20 = i8 + 2;
                bArr2[i19] = (byte) cArr[(i18 << 4) & 63];
                if (!this.f72911j) {
                    return i20;
                }
                int i21 = i8 + 3;
                bArr2[i20] = Base64.padSymbol;
                int i22 = i8 + 4;
                bArr2[i21] = Base64.padSymbol;
                return i22;
            }
            int i23 = bArr[i17] & 255;
            bArr2[i19] = (byte) cArr[((i18 << 4) & 63) | (i23 >> 4)];
            int i24 = i8 + 3;
            bArr2[i8 + 2] = (byte) cArr[(i23 << 2) & 63];
            if (!this.f72911j) {
                return i24;
            }
            int i25 = i8 + 4;
            bArr2[i24] = Base64.padSymbol;
            return i25;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m80137a(byte[] bArr) {
            int iM80133a = m80133a(bArr.length);
            byte[] bArr2 = new byte[iM80133a];
            int iM80134a = m80134a(bArr, 0, bArr.length, bArr2);
            return iM80134a != iM80133a ? Arrays.copyOf(bArr2, iM80134a) : bArr2;
        }

        /* JADX INFO: renamed from: b */
        public String m80138b(byte[] bArr) {
            byte[] bArrM80137a = m80137a(bArr);
            return new String(bArrM80137a, 0, 0, bArrM80137a.length);
        }
    }

    private C23322m() {
    }

    /* JADX INFO: renamed from: a */
    public static b m80127a() {
        return b.f72897c;
    }

    /* JADX INFO: renamed from: b */
    public static c m80128b() {
        return c.f72905d;
    }
}
