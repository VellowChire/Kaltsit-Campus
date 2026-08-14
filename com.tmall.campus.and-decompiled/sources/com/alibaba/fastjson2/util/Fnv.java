package com.alibaba.fastjson2.util;

/* JADX INFO: loaded from: classes2.dex */
public final class Fnv {
    public static long hashCode64LCase(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (true) {
            char c = 'Z';
            if (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt > 255 || (i == 0 && cCharAt == 0)) {
                    break;
                }
                if (cCharAt == '-' || cCharAt == '_' || cCharAt == ' ') {
                    i2++;
                }
                i++;
            } else {
                int i3 = length - i2;
                char c2 = '\b';
                if (i3 <= 8) {
                    int i4 = length - 1;
                    int i5 = 0;
                    long j = 0;
                    while (i4 >= 0) {
                        char cCharAt2 = str.charAt(i4);
                        if (cCharAt2 != '-' && cCharAt2 != '_' && cCharAt2 != ' ') {
                            if (cCharAt2 >= 'A' && cCharAt2 <= c) {
                                cCharAt2 = (char) (cCharAt2 + ' ');
                            }
                            j = i5 == 0 ? (byte) cCharAt2 : (j << c2) + ((long) cCharAt2);
                            i5++;
                        }
                        i4--;
                        c2 = '\b';
                        c = 'Z';
                    }
                    if (j != 0) {
                        return j;
                    }
                }
            }
        }
        long j2 = -3750763034362895579L;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt3 = str.charAt(i6);
            if (cCharAt3 != '-' && cCharAt3 != '_' && cCharAt3 != ' ') {
                if (cCharAt3 >= 'A' && cCharAt3 <= 'Z') {
                    cCharAt3 = (char) (cCharAt3 + ' ');
                }
                j2 = (j2 ^ ((long) cCharAt3)) * 1099511628211L;
            }
        }
        return j2;
    }

    public static long hashCode64(String str) {
        int length = str.length();
        if (length <= 8) {
            int i = 0;
            while (true) {
                if (i >= length) {
                    int i2 = length - 1;
                    long jCharAt = 0;
                    while (i2 >= 0) {
                        jCharAt = i2 == str.length() + (-1) ? (byte) r8 : (jCharAt << 8) + ((long) str.charAt(i2));
                        i2--;
                    }
                    if (jCharAt != 0) {
                        return jCharAt;
                    }
                } else {
                    char cCharAt = str.charAt(i);
                    if (cCharAt > 255 || (i == 0 && cCharAt == 0)) {
                        break;
                    }
                    i++;
                }
            }
        }
        long jCharAt2 = -3750763034362895579L;
        for (int i3 = 0; i3 < length; i3++) {
            jCharAt2 = (jCharAt2 ^ ((long) str.charAt(i3))) * 1099511628211L;
        }
        return jCharAt2;
    }
}
