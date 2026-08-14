package com.smartdigimkt.p1420v0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.v0.t */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19100t {

    /* JADX INFO: renamed from: a */
    public static final int f70365a;

    /* JADX INFO: renamed from: b */
    public static final String f70366b;

    /* JADX INFO: renamed from: c */
    public static final String f70367c;

    /* JADX INFO: renamed from: d */
    public static final String f70368d;

    /* JADX INFO: renamed from: e */
    public static final String f70369e;

    static {
        int i = Build.VERSION.SDK_INT;
        f70365a = i;
        String str = Build.DEVICE;
        f70366b = str;
        String str2 = Build.MANUFACTURER;
        f70367c = str2;
        String str3 = Build.MODEL;
        f70368d = str3;
        f70369e = str + ", " + str3 + ", " + str2 + ", " + i;
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
    }

    /* JADX INFO: renamed from: a */
    public static void m78040a(Context context, Intent intent) {
        if (f70365a >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78042a(int i) {
        return i == 3 || i == 2 || i == Integer.MIN_VALUE || i == 1073741824 || i == 4;
    }

    /* JADX INFO: renamed from: b */
    public static String m78045b(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return str.toLowerCase(Locale.US);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78043a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m78044a(Object[] objArr, int i) {
        if (i <= objArr.length) {
            return Arrays.copyOf(objArr, i);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: a */
    public static String m78039a(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charset.forName("UTF-8"));
    }

    /* JADX INFO: renamed from: a */
    public static int m78037a(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int i2;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i2 = ~iBinarySearch;
        } else {
            while (true) {
                i = iBinarySearch + 1;
                if (i >= jArr.length || jArr[i] != j) {
                    break;
                }
                iBinarySearch = i;
            }
            i2 = z ? iBinarySearch : i;
        }
        return z2 ? Math.min(jArr.length - 1, i2) : i2;
    }

    /* JADX INFO: renamed from: a */
    public static long m78038a(long j, long j2, long j3) {
        if (j3 >= j2 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (j3 < j2 && j2 % j3 == 0) {
            return (j2 / j3) * j;
        }
        return (long) (j * (j2 / j3));
    }

    /* JADX INFO: renamed from: a */
    public static void m78041a(long[] jArr, long j) {
        int i = 0;
        if (j >= C11367C.MICROS_PER_SECOND && j % C11367C.MICROS_PER_SECOND == 0) {
            long j2 = j / C11367C.MICROS_PER_SECOND;
            while (i < jArr.length) {
                jArr[i] = jArr[i] / j2;
                i++;
            }
            return;
        }
        if (j < C11367C.MICROS_PER_SECOND && C11367C.MICROS_PER_SECOND % j == 0) {
            long j3 = C11367C.MICROS_PER_SECOND / j;
            while (i < jArr.length) {
                jArr[i] = jArr[i] * j3;
                i++;
            }
            return;
        }
        double d = C11367C.MICROS_PER_SECOND / j;
        while (i < jArr.length) {
            jArr[i] = (long) (jArr[i] * d);
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m78036a(String str) {
        int length = str.length();
        if (length > 4) {
            throw new IllegalArgumentException();
        }
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt << 8) | str.charAt(i);
        }
        return iCharAt;
    }

    /* JADX INFO: renamed from: a */
    public static int m78035a(int i, int i2) {
        if (i == Integer.MIN_VALUE) {
            return i2 * 3;
        }
        if (i != 1073741824) {
            if (i == 2) {
                return i2 * 2;
            }
            if (i == 3) {
                return i2;
            }
            if (i != 4) {
                throw new IllegalArgumentException();
            }
        }
        return i2 * 4;
    }
}
