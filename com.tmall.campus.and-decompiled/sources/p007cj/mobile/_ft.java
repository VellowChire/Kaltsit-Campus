package p007cj.mobile;

/* JADX INFO: loaded from: classes.dex */
public final class _ft {
    /* JADX INFO: renamed from: _a */
    public static long m690_a(int i, byte[] bArr) {
        return (((long) bArr[i + 7]) << 56) + (((long) (bArr[i + 6] & 255)) << 48) + (((long) (bArr[i + 5] & 255)) << 40) + (((long) (bArr[i + 4] & 255)) << 32) + (((long) (bArr[i + 3] & 255)) << 24) + ((long) ((bArr[i + 2] & 255) << 16)) + ((long) ((bArr[i + 1] & 255) << 8)) + ((long) (bArr[i] & 255));
    }

    /* JADX INFO: renamed from: _a */
    public static long[] m691_a(byte[] bArr) {
        long j;
        long jRotateLeft;
        int length = bArr.length;
        int i = length & 15;
        int i2 = length - i;
        long jRotateLeft2 = 3782874213L;
        long j2 = 3782874213L;
        int i3 = 0;
        while (i3 < i2) {
            long jM690_a = m690_a(i3, bArr);
            long jM690_a2 = m690_a(i3 + 8, bArr);
            long jRotateLeft3 = ((Long.rotateLeft((Long.rotateLeft(jM690_a * (-8663945395140668459L), 31) * 5545529020109919103L) ^ j2, 27) + jRotateLeft2) * 5) + 1390208809;
            jRotateLeft2 = ((Long.rotateLeft(jRotateLeft2 ^ (Long.rotateLeft(5545529020109919103L * jM690_a2, 33) * (-8663945395140668459L)), 31) + jRotateLeft3) * 5) + 944331445;
            i3 += 16;
            j2 = jRotateLeft3;
            length = length;
        }
        int i4 = length;
        long j3 = 0;
        switch (i) {
            case 1:
                j = j2;
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 2:
                j = j2;
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 3:
                j = j2;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 4:
                j = j2;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 5:
                j = j2;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 6:
                j = j2;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 7:
                j = j2;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 8:
                j = j2;
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 9:
                j = j2;
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 10:
                j = j2;
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 11:
                j = j2;
                j3 ^= (long) (bArr[i3 + 10] << 16);
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 12:
                j = j2;
                j3 ^= ((long) bArr[i3 + 11]) << 24;
                j3 ^= (long) (bArr[i3 + 10] << 16);
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 13:
                j = j2;
                j3 ^= ((long) bArr[i3 + 12]) << 32;
                j3 ^= ((long) bArr[i3 + 11]) << 24;
                j3 ^= (long) (bArr[i3 + 10] << 16);
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 14:
                j = j2;
                j3 ^= ((long) bArr[i3 + 13]) << 40;
                j3 ^= ((long) bArr[i3 + 12]) << 32;
                j3 ^= ((long) bArr[i3 + 11]) << 24;
                j3 ^= (long) (bArr[i3 + 10] << 16);
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            case 15:
                j = j2;
                j3 = ((long) bArr[i3 + 14]) << 48;
                j3 ^= ((long) bArr[i3 + 13]) << 40;
                j3 ^= ((long) bArr[i3 + 12]) << 32;
                j3 ^= ((long) bArr[i3 + 11]) << 24;
                j3 ^= (long) (bArr[i3 + 10] << 16);
                j3 ^= (long) (bArr[i3 + 9] << 8);
                jRotateLeft2 ^= Long.rotateLeft((j3 ^ ((long) bArr[i3 + 8])) * 5545529020109919103L, 33) * (-8663945395140668459L);
                j3 = ((long) bArr[i3 + 7]) << 56;
                j3 ^= ((long) bArr[i3 + 6]) << 48;
                j3 ^= ((long) bArr[i3 + 5]) << 40;
                j3 ^= ((long) bArr[i3 + 4]) << 32;
                j3 ^= ((long) bArr[i3 + 3]) << 24;
                j3 ^= (long) (bArr[i3 + 2] << 16);
                j3 ^= (long) (bArr[i3 + 1] << 8);
                jRotateLeft = j ^ (Long.rotateLeft((j3 ^ ((long) bArr[i3])) * (-8663945395140668459L), 31) * 5545529020109919103L);
                break;
            default:
                jRotateLeft = j2;
                break;
        }
        long j4 = i4;
        long j5 = jRotateLeft ^ j4;
        long j6 = j4 ^ jRotateLeft2;
        long j7 = j5 + j6;
        long j8 = j6 + j7;
        long j9 = (j7 ^ (j7 >>> 33)) * (-49064778989728563L);
        long j10 = (j9 ^ (j9 >>> 33)) * (-4265267296055464877L);
        long j11 = (j8 ^ (j8 >>> 33)) * (-49064778989728563L);
        long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
        long j13 = j12 ^ (j12 >>> 33);
        long j14 = (j10 ^ (j10 >>> 33)) + j13;
        return new long[]{j14, j13 + j14};
    }
}
