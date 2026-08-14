package com.smartdigimkt.p1328g0;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.g0.g0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17914g0 {

    /* JADX INFO: renamed from: a */
    public final int f66307a;

    /* JADX INFO: renamed from: b */
    public final int f66308b;

    /* JADX INFO: renamed from: c */
    public final float f66309c;

    /* JADX INFO: renamed from: d */
    public final float f66310d;

    /* JADX INFO: renamed from: e */
    public final float f66311e;

    /* JADX INFO: renamed from: f */
    public final int f66312f;

    /* JADX INFO: renamed from: g */
    public final int f66313g;

    /* JADX INFO: renamed from: h */
    public final int f66314h;

    /* JADX INFO: renamed from: i */
    public final short[] f66315i;

    /* JADX INFO: renamed from: j */
    public short[] f66316j;

    /* JADX INFO: renamed from: k */
    public int f66317k;

    /* JADX INFO: renamed from: l */
    public short[] f66318l;

    /* JADX INFO: renamed from: m */
    public int f66319m;

    /* JADX INFO: renamed from: n */
    public short[] f66320n;

    /* JADX INFO: renamed from: o */
    public int f66321o;

    /* JADX INFO: renamed from: p */
    public int f66322p;

    /* JADX INFO: renamed from: q */
    public int f66323q;

    /* JADX INFO: renamed from: r */
    public int f66324r;

    /* JADX INFO: renamed from: s */
    public int f66325s;

    /* JADX INFO: renamed from: t */
    public int f66326t;

    /* JADX INFO: renamed from: u */
    public int f66327u;

    /* JADX INFO: renamed from: v */
    public int f66328v;

    public C17914g0(int i, int i2, float f, float f2, int i3) {
        this.f66307a = i;
        this.f66308b = i2;
        this.f66309c = f;
        this.f66310d = f2;
        this.f66311e = i / i3;
        this.f66312f = i / 400;
        int i4 = i / 65;
        this.f66313g = i4;
        int i5 = i4 * 2;
        this.f66314h = i5;
        this.f66315i = new short[i5];
        int i6 = i5 * i2;
        this.f66316j = new short[i6];
        this.f66318l = new short[i6];
        this.f66320n = new short[i6];
    }

    /* JADX INFO: renamed from: a */
    public final void m76909a(short[] sArr, int i, int i2) {
        int i3 = this.f66314h / i2;
        int i4 = this.f66308b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f66315i[i7] = (short) (i8 / i5);
        }
    }

    /* JADX INFO: renamed from: b */
    public final short[] m76910b(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f66308b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* JADX INFO: renamed from: a */
    public final int m76907a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f66308b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.f66327u = i6 / i7;
        this.f66328v = i8 / i5;
        return i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x018e A[EDGE_INSN: B:107:0x018e->B:65:0x018e BREAK  A[LOOP:4: B:13:0x004a->B:99:0x025e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025e A[LOOP:4: B:13:0x004a->B:99:0x025e, LOOP_END] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76908a() {
        int iM76907a;
        int i;
        int iMin;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.f66319m;
        float f = this.f66309c;
        float f2 = this.f66310d;
        float f3 = f / f2;
        float f4 = this.f66311e * f2;
        double d = f3;
        int i7 = 1;
        if (d <= 1.00001d && d >= 0.99999d) {
            short[] sArr = this.f66316j;
            int i8 = this.f66317k;
            short[] sArrM76910b = m76910b(this.f66318l, i6, i8);
            this.f66318l = sArrM76910b;
            int i9 = this.f66308b;
            System.arraycopy(sArr, 0, sArrM76910b, this.f66319m * i9, i9 * i8);
            this.f66319m += i8;
            this.f66317k = 0;
        } else {
            int i10 = this.f66317k;
            if (i10 >= this.f66314h) {
                int i11 = 0;
                while (true) {
                    int i12 = this.f66324r;
                    if (i12 > 0) {
                        iMin = Math.min(this.f66314h, i12);
                        short[] sArr2 = this.f66316j;
                        short[] sArrM76910b2 = m76910b(this.f66318l, this.f66319m, iMin);
                        this.f66318l = sArrM76910b2;
                        int i13 = this.f66308b;
                        System.arraycopy(sArr2, i11 * i13, sArrM76910b2, this.f66319m * i13, i13 * iMin);
                        this.f66319m += iMin;
                        this.f66324r -= iMin;
                    } else {
                        short[] sArr3 = this.f66316j;
                        int i14 = this.f66307a;
                        int i15 = i14 > 4000 ? i14 / 4000 : i7;
                        if (this.f66308b == i7 && i15 == i7) {
                            iM76907a = m76907a(sArr3, i11, this.f66312f, this.f66313g);
                        } else {
                            m76909a(sArr3, i11, i15);
                            int iM76907a2 = m76907a(this.f66315i, 0, this.f66312f / i15, this.f66313g / i15);
                            if (i15 != i7) {
                                int i16 = iM76907a2 * i15;
                                int i17 = i15 * 4;
                                int i18 = i16 - i17;
                                int i19 = i16 + i17;
                                int i20 = this.f66312f;
                                if (i18 < i20) {
                                    i18 = i20;
                                }
                                int i21 = this.f66313g;
                                if (i19 > i21) {
                                    i19 = i21;
                                }
                                if (this.f66308b == i7) {
                                    iM76907a = m76907a(sArr3, i11, i18, i19);
                                } else {
                                    m76909a(sArr3, i11, i7);
                                    iM76907a = m76907a(this.f66315i, 0, i18, i19);
                                }
                            } else {
                                iM76907a = iM76907a2;
                            }
                        }
                        int i22 = this.f66327u;
                        int i23 = (i22 == 0 || (i3 = this.f66325s) == 0 || this.f66328v > i22 * 3 || i22 * 2 <= this.f66326t * 3) ? iM76907a : i3;
                        this.f66326t = i22;
                        this.f66325s = iM76907a;
                        if (d > 1.0d) {
                            short[] sArr4 = this.f66316j;
                            if (f3 >= 2.0f) {
                                i2 = (int) (i23 / (f3 - 1.0f));
                            } else {
                                this.f66324r = (int) (((2.0f - f3) * i23) / (f3 - 1.0f));
                                i2 = i23;
                            }
                            short[] sArrM76910b3 = m76910b(this.f66318l, this.f66319m, i2);
                            this.f66318l = sArrM76910b3;
                            int i24 = i2;
                            m76906a(i2, this.f66308b, sArrM76910b3, this.f66319m, sArr4, i11, sArr4, i11 + i23);
                            this.f66319m += i24;
                            i11 = i23 + i24 + i11;
                            if (this.f66314h + i11 <= i10) {
                                break;
                            } else {
                                i7 = 1;
                            }
                        } else {
                            int i25 = i23;
                            short[] sArr5 = this.f66316j;
                            if (f3 < 0.5f) {
                                i = (int) ((i25 * f3) / (1.0f - f3));
                            } else {
                                this.f66324r = (int) ((((2.0f * f3) - 1.0f) * i25) / (1.0f - f3));
                                i = i25;
                            }
                            int i26 = i25 + i;
                            short[] sArrM76910b4 = m76910b(this.f66318l, this.f66319m, i26);
                            this.f66318l = sArrM76910b4;
                            int i27 = this.f66308b;
                            System.arraycopy(sArr5, i11 * i27, sArrM76910b4, this.f66319m * i27, i27 * i25);
                            iMin = i;
                            m76906a(iMin, this.f66308b, this.f66318l, this.f66319m + i25, sArr5, i11 + i25, sArr5, i11);
                            this.f66319m += i26;
                        }
                    }
                    i11 += iMin;
                    if (this.f66314h + i11 <= i10) {
                    }
                }
                int i28 = this.f66317k - i11;
                short[] sArr6 = this.f66316j;
                int i29 = this.f66308b;
                System.arraycopy(sArr6, i11 * i29, sArr6, 0, i29 * i28);
                this.f66317k = i28;
            }
        }
        if (f4 == 1.0f || this.f66319m == i6) {
            return;
        }
        int i30 = this.f66307a;
        int i31 = (int) (i30 / f4);
        while (true) {
            if (i31 <= 16384 && i30 <= 16384) {
                break;
            }
            i31 /= 2;
            i30 /= 2;
        }
        int i32 = this.f66319m - i6;
        short[] sArrM76910b5 = m76910b(this.f66320n, this.f66321o, i32);
        this.f66320n = sArrM76910b5;
        short[] sArr7 = this.f66318l;
        int i33 = this.f66308b;
        System.arraycopy(sArr7, i6 * i33, sArrM76910b5, this.f66321o * i33, i33 * i32);
        this.f66319m = i6;
        this.f66321o += i32;
        int i34 = 0;
        while (true) {
            int i35 = this.f66321o;
            int i36 = i35 - 1;
            if (i34 >= i36) {
                if (i36 == 0) {
                    return;
                }
                short[] sArr8 = this.f66320n;
                int i37 = this.f66308b;
                System.arraycopy(sArr8, i36 * i37, sArr8, 0, (i35 - i36) * i37);
                this.f66321o -= i36;
                return;
            }
            while (true) {
                i4 = this.f66322p + 1;
                int i38 = i4 * i31;
                i5 = this.f66323q;
                if (i38 <= i5 * i30) {
                    break;
                }
                this.f66318l = m76910b(this.f66318l, this.f66319m, 1);
                int i39 = 0;
                while (true) {
                    int i40 = this.f66308b;
                    if (i39 < i40) {
                        short[] sArr9 = this.f66318l;
                        int i41 = (this.f66319m * i40) + i39;
                        short[] sArr10 = this.f66320n;
                        int i42 = (i34 * i40) + i39;
                        short s = sArr10[i42];
                        short s2 = sArr10[i42 + i40];
                        int i43 = this.f66323q * i30;
                        int i44 = this.f66322p;
                        int i45 = i44 * i31;
                        int i46 = (i44 + 1) * i31;
                        int i47 = i46 - i43;
                        int i48 = i46 - i45;
                        sArr9[i41] = (short) ((((i48 - i47) * s2) + (s * i47)) / i48);
                        i39++;
                    }
                }
                this.f66323q++;
                this.f66319m++;
            }
            this.f66322p = i4;
            if (i4 == i30) {
                this.f66322p = 0;
                if (i5 == i31) {
                    this.f66323q = 0;
                } else {
                    throw new IllegalStateException();
                }
            }
            i34++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76906a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
