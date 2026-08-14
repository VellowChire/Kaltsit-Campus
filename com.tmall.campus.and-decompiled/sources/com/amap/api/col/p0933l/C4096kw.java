package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.kw */
/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4096kw {

    /* JADX INFO: renamed from: com.amap.api.col.3l.kw$a */
    /* JADX INFO: compiled from: Base64.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f7664a;

        /* JADX INFO: renamed from: b */
        public int f7665b;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5432a(byte[] bArr) {
        return m5433a(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5433a(byte[] bArr, int i) {
        b bVar = new b(new byte[(i * 3) / 4]);
        if (!bVar.m5434a(bArr, i)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i2 = bVar.f7665b;
        byte[] bArr2 = bVar.f7664a;
        if (i2 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.kw$b */
    /* JADX INFO: compiled from: Base64.java */
    public static class b extends a {

        /* JADX INFO: renamed from: c */
        public static final int[] f7666c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: d */
        public static final int[] f7667d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: e */
        public int f7668e;

        /* JADX INFO: renamed from: f */
        public int f7669f;

        /* JADX INFO: renamed from: g */
        public final int[] f7670g;

        public b(byte[] bArr) {
            this.f7664a = bArr;
            this.f7670g = f7666c;
            this.f7668e = 0;
            this.f7669f = 0;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m5434a(byte[] bArr, int i) {
            int i2 = this.f7668e;
            if (i2 == 6) {
                return false;
            }
            int i3 = this.f7669f;
            byte[] bArr2 = this.f7664a;
            int[] iArr = this.f7670g;
            int i4 = 0;
            int i5 = 0;
            while (i4 < i) {
                if (i2 == 0) {
                    while (true) {
                        int i6 = i4 + 4;
                        if (i6 > i || (i3 = (iArr[bArr[i4] & 255] << 18) | (iArr[bArr[i4 + 1] & 255] << 12) | (iArr[bArr[i4 + 2] & 255] << 6) | iArr[bArr[i4 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i5 + 2] = (byte) i3;
                        bArr2[i5 + 1] = (byte) (i3 >> 8);
                        bArr2[i5] = (byte) (i3 >> 16);
                        i5 += 3;
                        i4 = i6;
                    }
                    if (i4 >= i) {
                        break;
                    }
                }
                int i7 = i4 + 1;
                int i8 = iArr[bArr[i4] & 255];
                if (i2 != 0) {
                    if (i2 == 1) {
                        if (i8 < 0) {
                            if (i8 != -1) {
                                this.f7668e = 6;
                                return false;
                            }
                        }
                        i3 = (i3 << 6) | i8;
                    } else if (i2 == 2) {
                        if (i8 < 0) {
                            if (i8 == -2) {
                                bArr2[i5] = (byte) (i3 >> 4);
                                i5++;
                                i2 = 4;
                            } else if (i8 != -1) {
                                this.f7668e = 6;
                                return false;
                            }
                        }
                        i3 = (i3 << 6) | i8;
                    } else if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && i8 != -1) {
                                this.f7668e = 6;
                                return false;
                            }
                        } else if (i8 != -2) {
                            if (i8 != -1) {
                                this.f7668e = 6;
                                return false;
                            }
                        }
                    } else if (i8 >= 0) {
                        i3 = (i3 << 6) | i8;
                        bArr2[i5 + 2] = (byte) i3;
                        bArr2[i5 + 1] = (byte) (i3 >> 8);
                        bArr2[i5] = (byte) (i3 >> 16);
                        i5 += 3;
                        i2 = 0;
                    } else if (i8 == -2) {
                        bArr2[i5 + 1] = (byte) (i3 >> 2);
                        bArr2[i5] = (byte) (i3 >> 10);
                        i5 += 2;
                        i2 = 5;
                    } else if (i8 != -1) {
                        this.f7668e = 6;
                        return false;
                    }
                    i2++;
                } else if (i8 >= 0) {
                    i2++;
                    i3 = i8;
                } else if (i8 != -1) {
                    this.f7668e = 6;
                    return false;
                }
                i4 = i7;
            }
            if (i2 == 1) {
                this.f7668e = 6;
                return false;
            }
            if (i2 == 2) {
                bArr2[i5] = (byte) (i3 >> 4);
                i5++;
            } else if (i2 == 3) {
                int i9 = i5 + 1;
                bArr2[i5] = (byte) (i3 >> 10);
                i5 += 2;
                bArr2[i9] = (byte) (i3 >> 2);
            } else if (i2 == 4) {
                this.f7668e = 6;
                return false;
            }
            this.f7668e = i2;
            this.f7665b = i5;
            return true;
        }
    }
}
