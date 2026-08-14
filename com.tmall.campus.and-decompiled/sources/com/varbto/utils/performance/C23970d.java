package com.varbto.utils.performance;

import android.app.ActivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.utils.performance.DevicePerformanceGrader;

/* JADX INFO: renamed from: com.varbto.utils.performance.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C23970d {

    /* JADX INFO: renamed from: a */
    public final Handler f75599a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public boolean f75600b = false;

    /* JADX INFO: renamed from: c */
    public volatile long f75601c = 0;

    /* JADX INFO: renamed from: d */
    public volatile long f75602d = 0;

    /* JADX INFO: renamed from: e */
    public volatile float f75603e = 0.0f;

    /* JADX INFO: renamed from: f */
    public volatile float f75604f = 0.0f;

    /* JADX INFO: renamed from: g */
    public volatile int f75605g = 0;

    /* JADX INFO: renamed from: h */
    public volatile boolean f75606h = false;

    /* JADX INFO: renamed from: i */
    public int f75607i = 50;

    /* JADX INFO: renamed from: j */
    public long f75608j = 0;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ DevicePerformanceGrader f75609k;

    public C23970d(DevicePerformanceGrader devicePerformanceGrader) {
        this.f75609k = devicePerformanceGrader;
    }

    /* JADX INFO: renamed from: a */
    public static int m83359a(float f) {
        if (f >= 95.0f) {
            return 5;
        }
        if (f >= 90.0f) {
            return 15;
        }
        if (f >= 80.0f) {
            return 30;
        }
        if (f >= 60.0f) {
            return 50;
        }
        return f >= 30.0f ? 75 : 100;
    }

    /* JADX INFO: renamed from: b */
    public static int m83360b(float f) {
        if (f >= 0.95f) {
            return 5;
        }
        if (f >= 0.9f) {
            return 15;
        }
        if (f >= 0.85f) {
            return 30;
        }
        if (f >= 0.7f) {
            return 50;
        }
        return f >= 0.5f ? 75 : 100;
    }

    /* JADX INFO: renamed from: a */
    public final int m83361a() {
        int i;
        if (!this.f75600b && System.currentTimeMillis() - this.f75602d > 1000) {
            m83363c();
        }
        int iM83359a = m83359a(this.f75603e);
        int iM83360b = m83360b(this.f75604f);
        switch (this.f75605g) {
            case 1:
                i = 80;
                break;
            case 2:
                i = 50;
                break;
            case 3:
                i = 25;
                break;
            case 4:
                i = 10;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 0;
                break;
            default:
                i = 100;
                break;
        }
        int i2 = this.f75607i;
        if (iM83359a <= i2 || iM83360b <= i2 || i <= i2) {
            if (AbstractC23961e.f75519a) {
                Log.d("PerformanceMonitor", "getDynamicScore: low score guard triggered cpu=" + iM83359a + " mem=" + iM83360b + " thermal=" + i);
            }
            return this.f75607i;
        }
        int i3 = (int) ((i * 0.25f) + (iM83360b * 0.35f) + (iM83359a * 0.4f));
        if (AbstractC23961e.f75519a) {
            Log.d("PerformanceMonitor", "getDynamicScore: cpu=" + iM83359a + " mem=" + iM83360b + " thermal=" + i + " result=" + i3);
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m83362b() {
        long j;
        if (this.f75608j <= 0) {
            return false;
        }
        DevicePerformanceGrader devicePerformanceGrader = this.f75609k;
        DevicePerformanceGrader.PerformanceData performanceData = devicePerformanceGrader.f75588c;
        if (performanceData != null) {
            j = performanceData.totalMemory;
            if (j <= 0) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ActivityManager activityManager = (ActivityManager) devicePerformanceGrader.f75586a.getSystemService("activity");
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                }
                j = memoryInfo.totalMem;
            }
        }
        if (AbstractC23961e.f75519a) {
            Log.d("PerformanceMonitor", "isMemoryBelowThreshold: totalMem=" + ((j / 1024) / 1024) + "MB, threshold=" + ((this.f75608j / 1024) / 1024) + "MB");
        }
        return j <= this.f75608j;
    }

    /* JADX INFO: renamed from: c */
    public final void m83363c() {
        float fM83354c = DevicePerformanceGrader.m83354c();
        if (fM83354c < 0.0f || fM83354c > 100.0f) {
            if (AbstractC23961e.f75519a) {
                Log.w("CPU", "Abnormal CPU usage: " + fM83354c + ", using fallback value");
            }
            fM83354c = 0.0f;
        }
        DevicePerformanceGrader devicePerformanceGrader = this.f75609k;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) devicePerformanceGrader.f75586a.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        long j = memoryInfo.totalMem;
        float f = j > 0 ? (j - memoryInfo.availMem) / j : 0.0f;
        this.f75603e = fM83354c;
        this.f75604f = f;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f75605g = ((PowerManager) this.f75609k.f75586a.getSystemService("power")).getCurrentThermalStatus();
        }
        this.f75602d = System.currentTimeMillis();
    }
}
