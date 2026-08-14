package com.ubixnow.ooooo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.format.Formatter;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import java.io.BufferedReader;
import java.io.FileReader;

/* JADX INFO: compiled from: SDCardUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO00OOO {
    private static final int OooO00o = 0;
    private static final int OooO0O0 = 1;

    /* JADX INFO: compiled from: SDCardUtils.java */
    public static class OooO00o {
        public boolean OooO00o;
        public long OooO0O0;
        public long OooO0OO;
        public long OooO0Oo;
        public long OooO0o;
        public long OooO0o0;
        public long OooO0oO;
        public long OooO0oo;

        public String toString() {
            return "isExist=" + this.OooO00o + "\ntotalBlocks=" + this.OooO0O0 + "\nfreeBlocks=" + this.OooO0OO + "\navailableBlocks=" + this.OooO0Oo + "\nblockByteSize=" + this.OooO0o0 + "\ntotalBytes=" + this.OooO0o + "\nfreeBytes=" + this.OooO0oO + "\navailableBytes=" + this.OooO0oo;
        }
    }

    public static String OooO00o(Context context, int i) {
        StorageManager storageManager = (StorageManager) context.getSystemService(WXStorageModule.NAME);
        try {
            String[] strArr = (String[]) storageManager.getClass().getMethod("getVolumePaths", new Class[0]).invoke(storageManager, new Object[0]);
            if (i == 0) {
                return strArr[i];
            }
            if (i == 1 && strArr.length > 1) {
                return strArr[i];
            }
            return null;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return null;
    }

    public static String OooO0O0(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        return "可用/总共：" + Formatter.formatFileSize(context, memoryInfo.availMem) + "/" + Formatter.formatFileSize(context, j);
    }

    public static boolean OooO0OO() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static String OooO0Oo(Context context) {
        String str = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            str = bufferedReader.readLine().split("\\s+")[1];
            bufferedReader.close();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return Formatter.formatFileSize(context, str != null ? (int) Math.ceil(new Float(Float.valueOf(str).floatValue() / 1048576.0f).doubleValue()) : 0);
    }

    public static String OooO0OO(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return Formatter.formatFileSize(context, memoryInfo.totalMem);
    }

    public static long OooO0O0() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return 0L;
        }
    }

    public static String OooO00o(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return Formatter.formatFileSize(context, memoryInfo.availMem);
    }

    public static long OooO00o() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public static String OooO00o(long j) {
        double dCeil = (j / 1024.0d) / 1024.0d;
        double d = dCeil / 1024.0d;
        if (d > 1.0d) {
            dCeil = Math.ceil(d);
            if (dCeil > 1.0d && dCeil < 3.0d) {
                return "2.0GB";
            }
            if (dCeil > 2.0d && dCeil < 5.0d) {
                return "4.0GB";
            }
            if (dCeil >= 5.0d && dCeil < 10.0d) {
                return "8.0GB";
            }
            if (dCeil >= 10.0d && dCeil < 18.0d) {
                return "16.0GB";
            }
            if (dCeil >= 18.0d && dCeil < 34.0d) {
                return "32.0GB";
            }
            if (dCeil >= 34.0d && dCeil < 50.0d) {
                return "48.0GB";
            }
            if (dCeil >= 50.0d && dCeil < 66.0d) {
                return "64.0GB";
            }
            if (dCeil >= 66.0d && dCeil < 130.0d) {
                return "128.0GB";
            }
        } else {
            if (dCeil >= 515.0d && dCeil < 1024.0d) {
                return "1GB";
            }
            if (dCeil >= 260.0d && dCeil < 515.0d) {
                return "512MB";
            }
            if (dCeil >= 130.0d && dCeil < 260.0d) {
                return "256MB";
            }
            if (dCeil > 70.0d && dCeil < 130.0d) {
                return "128MB";
            }
            if (dCeil > 50.0d && dCeil < 70.0d) {
                return "64MB";
            }
        }
        return dCeil + "GB";
    }
}
