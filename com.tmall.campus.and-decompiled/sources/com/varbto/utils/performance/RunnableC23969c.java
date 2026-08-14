package com.varbto.utils.performance;

import android.app.ActivityManager;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.utils.performance.DevicePerformanceGrader;

/* JADX INFO: renamed from: com.varbto.utils.performance.c */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC23969c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DevicePerformanceGrader.PerformanceMonitorCallback f75596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f75597b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23970d f75598c;

    public RunnableC23969c(C23970d c23970d, DevicePerformanceGrader.PerformanceMonitorCallback performanceMonitorCallback, long j) {
        this.f75598c = c23970d;
        this.f75596a = performanceMonitorCallback;
        this.f75597b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        if (this.f75598c.f75600b) {
            float fM83354c = DevicePerformanceGrader.m83354c();
            if (fM83354c < 0.0f || fM83354c > 100.0f) {
                if (AbstractC23961e.f75519a) {
                    Log.w("CPU", "Abnormal CPU usage: " + fM83354c + ", using fallback value");
                }
                fM83354c = 0.0f;
            }
            DevicePerformanceGrader devicePerformanceGrader = this.f75598c.f75609k;
            float fM83353b = DevicePerformanceGrader.m83353b();
            DevicePerformanceGrader devicePerformanceGrader2 = this.f75598c.f75609k;
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ActivityManager activityManager = (ActivityManager) devicePerformanceGrader2.f75586a.getSystemService("activity");
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            long j = memoryInfo.totalMem;
            float f = j > 0 ? (j - memoryInfo.availMem) / j : 0.0f;
            this.f75598c.f75603e = fM83354c;
            this.f75598c.f75604f = f;
            this.f75598c.f75602d = System.currentTimeMillis();
            DevicePerformanceGrader.PerformanceMonitorCallback performanceMonitorCallback = this.f75596a;
            if (performanceMonitorCallback != null) {
                performanceMonitorCallback.onCpuUpdate(fM83354c, fM83353b);
                this.f75596a.onMemoryUpdate(f);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                this.f75598c.f75605g = ((PowerManager) this.f75598c.f75609k.f75586a.getSystemService("power")).getCurrentThermalStatus();
                DevicePerformanceGrader.PerformanceMonitorCallback performanceMonitorCallback2 = this.f75596a;
                if (performanceMonitorCallback2 != null) {
                    performanceMonitorCallback2.onThermalUpdate(this.f75598c.f75605g);
                }
            }
            int iM83361a = this.f75598c.m83361a();
            int iM83359a = C23970d.m83359a(this.f75598c.f75603e);
            int iM83360b = C23970d.m83360b(this.f75598c.f75604f);
            switch (this.f75598c.f75605g) {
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
            C23970d c23970d = this.f75598c;
            int i2 = c23970d.f75607i;
            boolean z = iM83359a <= i2 || iM83360b <= i2 || i <= i2 || c23970d.m83362b();
            if (z && !this.f75598c.f75606h) {
                this.f75598c.f75601c = System.currentTimeMillis() + 5000;
            }
            this.f75598c.f75606h = z;
            if (AbstractC23961e.f75519a) {
                Log.d("PerformanceMonitor", "sample: cpuUsage=" + this.f75598c.f75603e + " memRatio=" + this.f75598c.f75604f + " thermal=" + this.f75598c.f75605g + " dyn(cpu/mem/therm)=" + iM83359a + "/" + iM83360b + "/" + i + " dynamicScore=" + iM83361a + " high=" + z);
            }
            C23970d c23970d2 = this.f75598c;
            if (c23970d2.f75600b) {
                c23970d2.f75599a.postDelayed(this, this.f75597b);
            }
        }
    }
}
