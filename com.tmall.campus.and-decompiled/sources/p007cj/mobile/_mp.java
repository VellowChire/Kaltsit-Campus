package p007cj.mobile;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Locale;
import java.util.TimeZone;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public final class _mp {

    /* JADX INFO: renamed from: _a */
    public static boolean f2005_a;

    /* JADX INFO: renamed from: _b */
    public static Long f2006_b;

    /* JADX INFO: renamed from: _c */
    public static boolean f2007_c;

    /* JADX INFO: renamed from: _d */
    public static Long f2008_d;

    /* JADX INFO: renamed from: _e */
    public static boolean f2009_e;

    /* JADX INFO: renamed from: _f */
    public static String f2010_f;

    /* JADX INFO: renamed from: _g */
    public static boolean f2011_g;

    /* JADX INFO: renamed from: _h */
    public static String f2012_h;

    /* JADX INFO: renamed from: _i */
    public static boolean f2013_i;

    /* JADX INFO: renamed from: _j */
    public static Double f2014_j;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m969_a() {
        String iSO3Country;
        if (f2009_e) {
            return f2010_f;
        }
        try {
            iSO3Country = Locale.getDefault().getISO3Country();
        } catch (Throwable unused) {
        }
        if (iSO3Country != null) {
            if (iSO3Country.trim().isEmpty()) {
                iSO3Country = null;
            }
        }
        f2010_f = iSO3Country;
        f2009_e = true;
        return iSO3Country;
    }

    /* JADX INFO: renamed from: _b */
    public static Long m970_b() {
        Long lValueOf;
        long totalBytes;
        if (f2007_c) {
            return f2008_d;
        }
        try {
            totalBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getTotalBytes();
        } catch (Throwable unused) {
        }
        if (totalBytes > 0) {
            lValueOf = Long.valueOf(totalBytes / 1024);
            f2008_d = lValueOf;
            f2007_c = true;
            return lValueOf;
        }
        lValueOf = null;
        f2008_d = lValueOf;
        f2007_c = true;
        return lValueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        r1 = java.lang.Long.valueOf(java.lang.Long.parseLong(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        r0.close();
     */
    /* JADX INFO: renamed from: _c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long m971_c() {
        BufferedReader bufferedReader;
        if (f2005_a) {
            return f2006_b;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"));
        } catch (Throwable unused) {
            Long lValueOf = null;
            f2006_b = lValueOf;
            f2005_a = true;
            return lValueOf;
        }
        loop0: while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    break;
                }
                if (line.startsWith("MemTotal:")) {
                    String[] strArrSplit = line.split("\\s+");
                    int length = strArrSplit.length;
                    for (int i = 0; i < length; i++) {
                        String str = strArrSplit[i];
                        if (str != null && str.length() > 0 && Character.isDigit(str.charAt(0))) {
                            break loop0;
                        }
                    }
                }
            } finally {
            }
        }
        f2006_b = lValueOf;
        f2005_a = true;
        return lValueOf;
    }

    /* JADX INFO: renamed from: _d */
    public static String m972_d() {
        String str;
        if (f2011_g) {
            return f2012_h;
        }
        try {
            int offset = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 60000;
            int iAbs = Math.abs(offset);
            str = String.format(Locale.US, "GMT%c%02d%02d", Character.valueOf(offset >= 0 ? '+' : '-'), Integer.valueOf(iAbs / 60), Integer.valueOf(iAbs % 60));
        } catch (Throwable unused) {
            str = null;
        }
        f2012_h = str;
        f2011_g = true;
        return str;
    }

    /* JADX INFO: renamed from: _e */
    public static boolean m973_e() {
        String str = Build.MANUFACTURER;
        return str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || str.equalsIgnoreCase("honor");
    }
}
