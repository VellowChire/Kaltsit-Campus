package com.alibaba.fastjson2.util;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class FDBigInteger {
    public int[] data;
    public boolean immutable;
    public int nWords;
    public int offset;
    public static final int[] SMALL_5_POW = {1, 5, 25, 125, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125};
    public static final FDBigInteger[] POW_5_CACHE = new FDBigInteger[MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO];

    static {
        int i = 0;
        while (true) {
            int[] iArr = SMALL_5_POW;
            if (i >= iArr.length) {
                break;
            }
            FDBigInteger fDBigInteger = new FDBigInteger(new int[]{iArr[i]}, 0);
            fDBigInteger.immutable = true;
            POW_5_CACHE[i] = fDBigInteger;
            i++;
        }
        FDBigInteger fDBigIntegerMult = POW_5_CACHE[i - 1];
        while (i < 340) {
            FDBigInteger[] fDBigIntegerArr = POW_5_CACHE;
            fDBigIntegerMult = fDBigIntegerMult.mult(5);
            fDBigIntegerArr[i] = fDBigIntegerMult;
            fDBigIntegerMult.immutable = true;
            i++;
        }
    }

    public FDBigInteger(int[] iArr, int i) {
        this.data = iArr;
        this.offset = i;
        this.nWords = iArr.length;
        trimLeadingZeros();
    }

    public FDBigInteger(long j, char[] cArr, int i, int i2) {
        int[] iArr = new int[Math.max((i2 + 8) / 9, 2)];
        this.data = iArr;
        int i3 = 0;
        iArr[0] = (int) j;
        iArr[1] = (int) (j >>> 32);
        this.offset = 0;
        this.nWords = 2;
        int i4 = i2 - 5;
        while (i < i4) {
            int i5 = i + 5;
            int i6 = cArr[i] - '0';
            i++;
            while (i < i5) {
                i6 = ((i6 * 10) + cArr[i]) - 48;
                i++;
            }
            multAddMe(100000, i6);
        }
        int i7 = 1;
        while (i < i2) {
            i3 = ((i3 * 10) + cArr[i]) - 48;
            i7 *= 10;
            i++;
        }
        if (i7 != 1) {
            multAddMe(i7, i3);
        }
        trimLeadingZeros();
    }

    public final void multAddMe(int i, int i2) {
        int i3;
        long j = ((long) i) & 4294967295L;
        int[] iArr = this.data;
        long j2 = ((((long) iArr[0]) & 4294967295L) * j) + (((long) i2) & 4294967295L);
        iArr[0] = (int) j2;
        long j3 = j2 >>> 32;
        int i4 = 1;
        while (true) {
            i3 = this.nWords;
            if (i4 >= i3) {
                break;
            }
            int[] iArr2 = this.data;
            long j4 = j3 + ((((long) iArr2[i4]) & 4294967295L) * j);
            iArr2[i4] = (int) j4;
            j3 = j4 >>> 32;
            i4++;
        }
        if (j3 != 0) {
            int[] iArr3 = this.data;
            this.nWords = i3 + 1;
            iArr3[i3] = (int) j3;
        }
    }

    public final void trimLeadingZeros() {
        int i = this.nWords;
        if (i > 0) {
            int i2 = i - 1;
            if (this.data[i2] == 0) {
                while (i2 > 0 && this.data[i2 - 1] == 0) {
                    i2--;
                }
                this.nWords = i2;
                if (i2 == 0) {
                    this.offset = 0;
                }
            }
        }
    }

    public FDBigInteger multByPow52(int i, int i2) {
        FDBigInteger fDBigInteger;
        int i3 = this.nWords;
        if (i3 == 0) {
            return this;
        }
        if (i != 0) {
            int i4 = i2 != 0 ? 1 : 0;
            int[] iArr = SMALL_5_POW;
            if (i < iArr.length) {
                int[] iArr2 = new int[i3 + 1 + i4];
                mult(this.data, i3, iArr[i], iArr2);
                fDBigInteger = new FDBigInteger(iArr2, this.offset);
            } else {
                FDBigInteger fDBigIntegerBig5pow = big5pow(i);
                int i5 = this.nWords;
                int i6 = fDBigIntegerBig5pow.nWords;
                int[] iArr3 = new int[i5 + i6 + fDBigIntegerBig5pow.offset + i4];
                mult(this.data, i5, fDBigIntegerBig5pow.data, i6, iArr3);
                fDBigInteger = new FDBigInteger(iArr3, this.offset + fDBigIntegerBig5pow.offset);
            }
        } else {
            fDBigInteger = this;
        }
        return fDBigInteger.leftShift(i2);
    }

    public static FDBigInteger big5pow(int i) {
        if (i < 340) {
            return POW_5_CACHE[i];
        }
        return big5powRec(i);
    }

    public final FDBigInteger mult(int i) {
        int i2 = this.nWords;
        if (i2 == 0) {
            return this;
        }
        int[] iArr = new int[i2 + 1];
        mult(this.data, i2, i, iArr);
        return new FDBigInteger(iArr, this.offset);
    }

    public static void mult(int[] iArr, int i, int i2, int[] iArr2) {
        long j = ((long) i2) & 4294967295L;
        long j2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long j3 = ((((long) iArr[i3]) & 4294967295L) * j) + j2;
            iArr2[i3] = (int) j3;
            j2 = j3 >>> 32;
        }
        iArr2[i] = (int) j2;
    }

    public static void mult(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3) {
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) iArr[i3]) & 4294967295L;
            long j2 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i3 + i4;
                long j3 = j2 + (((long) iArr3[i5]) & 4294967295L) + ((((long) iArr2[i4]) & 4294967295L) * j);
                iArr3[i5] = (int) j3;
                j2 = j3 >>> 32;
            }
            iArr3[i3 + i2] = (int) j2;
        }
    }

    public static void leftShift(int[] iArr, int i, int[] iArr2, int i2, int i3, int i4) {
        while (i > 0) {
            int i5 = iArr[i - 1];
            iArr2[i] = (i4 << i2) | (i5 >>> i3);
            i--;
            i4 = i5;
        }
        iArr2[0] = i4 << i2;
    }

    public FDBigInteger leftShift(int i) {
        int[] iArr;
        int i2;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4 = this.data;
        int i3 = this.nWords;
        int i4 = this.offset;
        if (i != 0 && i3 != 0) {
            int i5 = i >> 5;
            int i6 = i & 31;
            if (this.immutable) {
                if (i6 == 0) {
                    return new FDBigInteger(Arrays.copyOf(iArr4, i3), i4 + i5);
                }
                int i7 = 32 - i6;
                int i8 = i3 - 1;
                int i9 = iArr4[i8];
                int i10 = i9 >>> i7;
                if (i10 != 0) {
                    iArr3 = new int[i3 + 1];
                    iArr3[i3] = i10;
                } else {
                    iArr3 = new int[i3];
                }
                leftShift(iArr4, i8, iArr3, i6, i7, i9);
                return new FDBigInteger(iArr3, i4 + i5);
            }
            if (i6 != 0) {
                int i11 = 32 - i6;
                int i12 = 0;
                int i13 = iArr4[0];
                if ((i13 << i6) == 0) {
                    while (i12 < i3 - 1) {
                        int i14 = i12 + 1;
                        int i15 = iArr4[i14];
                        iArr4[i12] = (i13 >>> i11) | (i15 << i6);
                        i12 = i14;
                        i13 = i15;
                    }
                    int i16 = i13 >>> i11;
                    iArr4[i12] = i16;
                    if (i16 == 0) {
                        i3--;
                    }
                    i4++;
                } else {
                    int i17 = i3 - 1;
                    int i18 = iArr4[i17];
                    int i19 = i18 >>> i11;
                    if (i19 != 0) {
                        if (i3 == iArr4.length) {
                            iArr2 = new int[i3 + 1];
                            this.data = iArr2;
                        } else {
                            iArr2 = iArr4;
                        }
                        i2 = i3 + 1;
                        iArr2[i3] = i19;
                        iArr = iArr2;
                    } else {
                        iArr = iArr4;
                        i2 = i3;
                    }
                    leftShift(iArr4, i17, iArr, i6, i11, i18);
                    i3 = i2;
                }
            }
            this.nWords = i3;
            this.offset = i4 + i5;
        }
        return this;
    }

    public static FDBigInteger big5powRec(int i) {
        if (i < 340) {
            return POW_5_CACHE[i];
        }
        int i2 = i >> 1;
        int i3 = i - i2;
        FDBigInteger fDBigIntegerBig5powRec = big5powRec(i2);
        int[] iArr = SMALL_5_POW;
        if (i3 < iArr.length) {
            return fDBigIntegerBig5powRec.mult(iArr[i3]);
        }
        FDBigInteger fDBigIntegerBig5powRec2 = big5powRec(i3);
        int i4 = fDBigIntegerBig5powRec.nWords;
        if (i4 == 0) {
            return fDBigIntegerBig5powRec;
        }
        if (fDBigIntegerBig5powRec.offset + i4 == 1) {
            return fDBigIntegerBig5powRec2.mult(fDBigIntegerBig5powRec.data[0]);
        }
        int i5 = fDBigIntegerBig5powRec2.nWords;
        if (i5 == 0) {
            return fDBigIntegerBig5powRec2;
        }
        if (fDBigIntegerBig5powRec2.offset + i5 == 1) {
            return fDBigIntegerBig5powRec.mult(fDBigIntegerBig5powRec2.data[0]);
        }
        int[] iArr2 = new int[i4 + i5];
        mult(fDBigIntegerBig5powRec.data, i4, fDBigIntegerBig5powRec2.data, i5, iArr2);
        return new FDBigInteger(iArr2, fDBigIntegerBig5powRec.offset + fDBigIntegerBig5powRec2.offset);
    }

    public static FDBigInteger valueOfMulPow52(long j, int i, int i2) {
        int[] iArr;
        int i3 = (int) j;
        int i4 = (int) (j >>> 32);
        int i5 = i2 >> 5;
        int i6 = i2 & 31;
        if (i == 0) {
            if (i2 == 0) {
                return new FDBigInteger(new int[]{i3, i4}, 0);
            }
            if (i6 == 0) {
                return new FDBigInteger(new int[]{i3, i4}, i5);
            }
            int i7 = i3 << i6;
            int i8 = i4 << i6;
            int i9 = 32 - i6;
            return new FDBigInteger(new int[]{i7, (i3 >>> i9) | i8, i4 >>> i9}, i5);
        }
        int[] iArr2 = SMALL_5_POW;
        if (i < iArr2.length) {
            long j2 = ((long) iArr2[i]) & 4294967295L;
            long j3 = (((long) i3) & 4294967295L) * j2;
            int i10 = (int) j3;
            long j4 = ((((long) i4) & 4294967295L) * j2) + (j3 >>> 32);
            int i11 = (int) j4;
            int i12 = (int) (j4 >>> 32);
            if (i6 == 0) {
                return new FDBigInteger(new int[]{i10, i11, i12}, i5);
            }
            int i13 = 32 - i6;
            return new FDBigInteger(new int[]{i10 << i6, (i10 >>> i13) | (i11 << i6), (i11 >>> i13) | (i12 << i6), i12 >>> i13}, i5);
        }
        FDBigInteger fDBigIntegerBig5pow = big5pow(i);
        int[] iArr3 = fDBigIntegerBig5pow.data;
        int i14 = fDBigIntegerBig5pow.nWords;
        long j5 = ((long) i3) & 4294967295L;
        if (i4 == 0) {
            iArr = new int[i14 + 1 + (i2 != 0 ? 1 : 0)];
        } else {
            iArr = new int[i14 + 2 + (i2 != 0 ? 1 : 0)];
        }
        long j6 = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            long j7 = ((((long) iArr3[i15]) & 4294967295L) * j5) + j6;
            iArr[i15] = (int) j7;
            j6 = j7 >>> 32;
        }
        iArr[i14] = (int) j6;
        if (i4 != 0) {
            long j8 = ((long) i4) & 4294967295L;
            int i16 = 0;
            long j9 = 0;
            while (i16 < i14) {
                int i17 = i16 + 1;
                long j10 = (((long) iArr[i17]) & 4294967295L) + ((((long) iArr3[i16]) & 4294967295L) * j8) + j9;
                iArr[i17] = (int) j10;
                j9 = j10 >>> 32;
                i16 = i17;
                iArr3 = iArr3;
            }
            iArr[i14 + 1] = (int) j9;
        }
        return new FDBigInteger(iArr, fDBigIntegerBig5pow.offset).leftShift(i2);
    }

    public int cmp(FDBigInteger fDBigInteger) {
        int i = this.nWords;
        int i2 = this.offset + i;
        int i3 = fDBigInteger.nWords;
        int i4 = fDBigInteger.offset + i3;
        if (i2 > i4) {
            return 1;
        }
        if (i2 < i4) {
            return -1;
        }
        while (i > 0 && i3 > 0) {
            i--;
            int i5 = this.data[i];
            i3--;
            int i6 = fDBigInteger.data[i3];
            if (i5 != i6) {
                return (((long) i5) & 4294967295L) < (((long) i6) & 4294967295L) ? -1 : 1;
            }
        }
        if (i > 0) {
            return checkZeroTail(this.data, i);
        }
        if (i3 > 0) {
            return -checkZeroTail(fDBigInteger.data, i3);
        }
        return 0;
    }

    public static int checkZeroTail(int[] iArr, int i) {
        while (i > 0) {
            i--;
            if (iArr[i] != 0) {
                return 1;
            }
        }
        return 0;
    }

    public FDBigInteger leftInplaceSub(FDBigInteger fDBigInteger) {
        FDBigInteger fDBigInteger2 = this.immutable ? new FDBigInteger((int[]) this.data.clone(), this.offset) : this;
        int i = fDBigInteger.offset - fDBigInteger2.offset;
        int[] iArr = fDBigInteger.data;
        int[] iArr2 = fDBigInteger2.data;
        int i2 = fDBigInteger.nWords;
        int i3 = fDBigInteger2.nWords;
        int i4 = 0;
        if (i < 0) {
            int i5 = i3 - i;
            if (i5 < iArr2.length) {
                int i6 = -i;
                System.arraycopy(iArr2, 0, iArr2, i6, i3);
                Arrays.fill(iArr2, 0, i6, 0);
            } else {
                int[] iArr3 = new int[i5];
                System.arraycopy(iArr2, 0, iArr3, -i, i3);
                fDBigInteger2.data = iArr3;
                iArr2 = iArr3;
            }
            fDBigInteger2.offset = fDBigInteger.offset;
            fDBigInteger2.nWords = i5;
            i = 0;
            i3 = i5;
        }
        long j = 0;
        while (i4 < i2 && i < i3) {
            long j2 = ((((long) iArr2[i]) & 4294967295L) - (((long) iArr[i4]) & 4294967295L)) + j;
            iArr2[i] = (int) j2;
            j = j2 >> 32;
            i4++;
            i++;
            fDBigInteger2 = fDBigInteger2;
        }
        FDBigInteger fDBigInteger3 = fDBigInteger2;
        while (j != 0 && i < i3) {
            long j3 = (((long) iArr2[i]) & 4294967295L) + j;
            iArr2[i] = (int) j3;
            j = j3 >> 32;
            i++;
        }
        fDBigInteger3.trimLeadingZeros();
        return fDBigInteger3;
    }

    public FDBigInteger rightInplaceSub(FDBigInteger fDBigInteger) {
        FDBigInteger fDBigInteger2 = fDBigInteger;
        if (fDBigInteger2.immutable) {
            fDBigInteger2 = new FDBigInteger((int[]) fDBigInteger2.data.clone(), fDBigInteger2.offset);
        }
        int i = this.offset - fDBigInteger2.offset;
        int[] iArrCopyOf = fDBigInteger2.data;
        int[] iArr = this.data;
        int i2 = fDBigInteger2.nWords;
        int i3 = this.nWords;
        int i4 = 0;
        if (i < 0) {
            if (i3 < iArrCopyOf.length) {
                int i5 = -i;
                System.arraycopy(iArrCopyOf, 0, iArrCopyOf, i5, i2);
                Arrays.fill(iArrCopyOf, 0, i5, 0);
            } else {
                int[] iArr2 = new int[i3];
                System.arraycopy(iArrCopyOf, 0, iArr2, -i, i2);
                fDBigInteger2.data = iArr2;
                iArrCopyOf = iArr2;
            }
            fDBigInteger2.offset = this.offset;
            i = 0;
        } else {
            int i6 = i3 + i;
            if (i6 >= iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i6);
                fDBigInteger2.data = iArrCopyOf;
            }
        }
        long j = 0;
        int i7 = 0;
        while (i7 < i) {
            long j2 = (-(4294967295L & ((long) iArrCopyOf[i7]))) + j;
            iArrCopyOf[i7] = (int) j2;
            j = j2 >> 32;
            i7++;
        }
        while (i4 < i3) {
            long j3 = ((((long) iArr[i4]) & 4294967295L) - (((long) iArrCopyOf[i7]) & 4294967295L)) + j;
            iArrCopyOf[i7] = (int) j3;
            j = j3 >> 32;
            i7++;
            i4++;
            fDBigInteger2 = fDBigInteger2;
        }
        fDBigInteger2.nWords = i7;
        fDBigInteger2.trimLeadingZeros();
        return fDBigInteger2;
    }

    public int cmpPow52(int i, int i2) {
        if (i == 0) {
            int i3 = i2 >> 5;
            int i4 = i2 & 31;
            int i5 = this.nWords;
            int i6 = this.offset + i5;
            int i7 = i3 + 1;
            if (i6 > i7) {
                return 1;
            }
            if (i6 < i7) {
                return -1;
            }
            int[] iArr = this.data;
            int i8 = iArr[i5 - 1];
            int i9 = 1 << i4;
            if (i8 != i9) {
                return (((long) i8) & 4294967295L) < (((long) i9) & 4294967295L) ? -1 : 1;
            }
            return checkZeroTail(iArr, i5 - 1);
        }
        return cmp(big5pow(i).leftShift(i2));
    }
}
