package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.system.Os;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1548b0.C23309a;
import com.varbto.utils.api.UtilConst;
import java.io.File;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.j */
/* JADX INFO: loaded from: classes7.dex */
public class C23319j {

    /* JADX INFO: renamed from: a */
    private static long f72863a = 0;

    /* JADX INFO: renamed from: b */
    private static String f72864b = "";

    /* JADX INFO: renamed from: c */
    private static String f72865c = "";

    /* JADX INFO: renamed from: d */
    private static String f72866d = "";

    /* JADX INFO: renamed from: e */
    private static String f72867e = "";

    /* JADX INFO: renamed from: f */
    private static volatile File f72868f;

    /* JADX INFO: renamed from: g */
    private static volatile File f72869g;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.j$a */
    public static class a implements Comparator<File> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return C23319j.m80102b(file) < C23319j.m80102b(file2) ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m80094a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    /* JADX INFO: renamed from: a */
    public static long m80096a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m80097a(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + UtilConst.CRASH_CAT_B;
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString() + "KB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString() + "MB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return new BigDecimal(Double.toString(d4)).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d5).setScale(2, 4).toPlainString() + "TB";
    }

    /* JADX INFO: renamed from: a */
    public static String m80098a(Context context) {
        if (!TextUtils.isEmpty(f72867e)) {
            return f72867e;
        }
        String strM79954a = C23309a.m79954a(context);
        f72867e = strM79954a;
        return strM79954a;
    }

    /* JADX INFO: renamed from: a */
    public static void m80099a(String str, long j) {
        File[] fileArrM80104b;
        if (TextUtils.isEmpty(str) || (fileArrM80104b = m80104b(str)) == null || fileArrM80104b.length <= 0) {
            return;
        }
        long length = 0;
        for (int i = 0; i < fileArrM80104b.length; i++) {
            length += fileArrM80104b[i].length();
            if (length > j) {
                File[] fileArr = (File[]) Arrays.copyOfRange(fileArrM80104b, i, fileArrM80104b.length);
                if (fileArr != null) {
                    m80100a(fileArr);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m80100a(File[] fileArr) {
        for (File file : fileArr) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m80101b() {
        try {
            long j = f72863a;
            if (j > 0) {
                return j;
            }
            long jM80233c = C23330u.m80233c(C23312c.f72762a, "ubix_sp_guard", ATAdConst.KEY.M_S);
            if (jM80233c > 0) {
                f72863a = jM80233c;
                return jM80233c;
            }
            File fileM80106d = m80106d(C23312c.f72762a);
            if (fileM80106d == null) {
                return 0L;
            }
            StatFs statFs = new StatFs(fileM80106d.getPath());
            long blockSizeLong = statFs.getBlockSizeLong() * statFs.getBlockCountLong();
            C23330u.m80227a(C23312c.f72762a, "ubix_sp_guard", ATAdConst.KEY.M_S, blockSizeLong);
            f72863a = blockSizeLong;
            return blockSizeLong;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static long m80102b(File file) {
        try {
            return Os.stat(file.getPath()).st_atime;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m80103b(Context context) {
        if (f72868f != null) {
            return f72868f;
        }
        File cacheDir = context.getCacheDir();
        f72868f = cacheDir;
        return cacheDir;
    }

    /* JADX INFO: renamed from: b */
    public static File[] m80104b(String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return null;
        }
        Arrays.sort(fileArrListFiles, new a());
        return fileArrListFiles;
    }

    /* JADX INFO: renamed from: c */
    public static File m80105c(Context context) {
        if (!TextUtils.isEmpty(f72865c)) {
            return new File(f72865c);
        }
        f72867e = m80098a(context);
        f72865c = f72867e + "/download";
        File file = new File(f72865c);
        if (file.exists()) {
            return file;
        }
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: d */
    public static File m80106d(Context context) {
        if (f72869g != null) {
            return f72869g;
        }
        File externalCacheDir = context.getExternalCacheDir();
        f72869g = externalCacheDir;
        return externalCacheDir;
    }

    /* JADX INFO: renamed from: e */
    public static File m80107e(Context context) {
        if (!TextUtils.isEmpty(f72864b)) {
            return new File(f72864b);
        }
        f72867e = m80098a(context);
        f72864b = f72867e + "/imgCache";
        File file = new File(f72864b);
        if (file.exists()) {
            return file;
        }
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: f */
    public static File m80108f(Context context) {
        if (!TextUtils.isEmpty(f72866d)) {
            return new File(f72866d);
        }
        f72867e = m80098a(context);
        f72866d = f72867e + "/videoCache";
        File file = new File(f72866d);
        if (file.exists()) {
            return file;
        }
        file.mkdirs();
        return file;
    }
}
