package com.amap.api.col.p0933l;

import com.google.android.material.timepicker.TimeModel;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: com.amap.api.col.3l.dp */
/* JADX INFO: compiled from: RandomUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3900dp {

    /* JADX INFO: renamed from: a */
    public static String f6301a = "0123456789";

    /* JADX INFO: renamed from: a */
    public static String m3878a() {
        Random random = new Random();
        int iNextInt = random.nextInt(10);
        Locale locale = Locale.US;
        String str = String.format(locale, "%05d", Integer.valueOf(iNextInt));
        int iNextInt2 = random.nextInt(10);
        int iNextInt3 = random.nextInt(100);
        return new a(f6301a, iNextInt3).m3881a(iNextInt2, str) + String.format(locale, "%01d", Integer.valueOf(iNextInt2)) + String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(iNextInt3));
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.dp$a */
    /* JADX INFO: compiled from: RandomUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f6302a;

        /* JADX INFO: renamed from: b */
        public int f6303b = 1103515245;

        /* JADX INFO: renamed from: c */
        public int f6304c = 12345;

        public a(String str, int i) {
            this.f6302a = m3882a(str, i, str.length());
        }

        /* JADX INFO: renamed from: a */
        public final char m3879a(int i) {
            this.f6302a.length();
            return this.f6302a.charAt(i);
        }

        /* JADX INFO: renamed from: a */
        public final int m3880a(char c) {
            this.f6302a.length();
            return this.f6302a.indexOf(c);
        }

        /* JADX INFO: renamed from: b */
        public final int m3883b(int i) {
            return (int) (((((long) i) * ((long) this.f6303b)) + ((long) this.f6304c)) & 2147483647L);
        }

        /* JADX INFO: renamed from: a */
        public final String m3882a(String str, int i, int i2) {
            StringBuffer stringBuffer = new StringBuffer(str);
            int length = str.length();
            for (int i3 = 0; i3 < i2; i3++) {
                int iM3883b = m3883b(i);
                int i4 = iM3883b % length;
                i = m3883b(iM3883b);
                int i5 = i % length;
                char cCharAt = stringBuffer.charAt(i4);
                stringBuffer.setCharAt(i4, stringBuffer.charAt(i5));
                stringBuffer.setCharAt(i5, cCharAt);
            }
            return stringBuffer.toString();
        }

        /* JADX INFO: renamed from: b */
        public final String m3884b(int i, String str) {
            StringBuilder sb = new StringBuilder();
            int length = this.f6302a.length();
            int length2 = str.length();
            for (int i2 = 0; i2 < length2; i2++) {
                int iM3880a = m3880a(str.charAt(i2));
                if (iM3880a < 0) {
                    break;
                }
                sb.append(m3879a(((iM3880a + i) + i2) % length));
            }
            if (sb.length() == length2) {
                return sb.toString();
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final String m3881a(int i, String str) {
            return m3884b(i, str);
        }
    }
}
