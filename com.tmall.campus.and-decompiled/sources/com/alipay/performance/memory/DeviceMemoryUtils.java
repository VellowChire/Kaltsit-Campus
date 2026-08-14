package com.alipay.performance.memory;

import android.app.ActivityManager;
import android.content.Context;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.bykv.p828vk.component.ttvideo.player.C11367C;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceMemoryUtils {
    public static final String KEY_MEMORY_STATISTICS = "scan_memory_statistics";
    public static final String TAG = "DeviceMemoryUtils";
    public static boolean needMemoryStatistics = false;

    public static class ScanMemoryInfo {
        public long availableMemory;
        public boolean lowMemory;
        public long thresholdMemory;
        public long totalMemory;

        public boolean needDownGrade() {
            if (this.lowMemory) {
                return true;
            }
            long j = this.availableMemory;
            if (j <= 0) {
                return false;
            }
            return j <= ((long) (((double) this.totalMemory) * 0.1d)) || j <= 400;
        }

        public String toString() {
            return "availableMemory=" + this.availableMemory + "^totalMemory=" + this.totalMemory + "^thresholdMemory=" + this.thresholdMemory;
        }
    }

    public static ScanMemoryInfo getSystemMemoryInfo(Context context) {
        MPaasLogger.m2337d(TAG, "getSystemMemoryInfo: " + context);
        if (context == null || !needMemoryStatistics) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            ScanMemoryInfo scanMemoryInfo = new ScanMemoryInfo();
            long j = memoryInfo.totalMem;
            scanMemoryInfo.totalMemory = formatMemorySize(j, j);
            scanMemoryInfo.availableMemory = formatMemorySize(memoryInfo.availMem, memoryInfo.totalMem);
            scanMemoryInfo.thresholdMemory = formatMemorySize(memoryInfo.threshold, memoryInfo.totalMem);
            scanMemoryInfo.lowMemory = memoryInfo.lowMemory;
            MPaasLogger.m2337d(TAG, "getSystemMemInfo: " + scanMemoryInfo.toString());
            return scanMemoryInfo;
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "getSystemMemoryInfo: " + e.getMessage());
            return null;
        }
    }

    private static long formatMemorySize(long j, long j2) {
        MPaasLogger.m2337d(TAG, "formatMemorySize: " + j + ", totalMemorySize: " + j2);
        long j3 = C11367C.MICROS_PER_SECOND;
        if (j2 < C11367C.MICROS_PER_SECOND) {
            j3 = 1000;
            if (j2 < 1000) {
                j3 = 1;
            }
        }
        return j / j3;
    }
}
