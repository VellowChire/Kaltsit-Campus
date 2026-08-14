package com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor;

import com.alipay.android.phone.mobilesdk.socketcraft.platform.PlatformUtil;

/* JADX INFO: loaded from: classes2.dex */
public class MonitorPrinterFactory {
    private static MonitorPrinter monitorPrinter;

    public static final MonitorPrinter getInstance() {
        MonitorPrinter monitorPrinter2 = monitorPrinter;
        if (monitorPrinter2 != null) {
            return monitorPrinter2;
        }
        synchronized (MonitorPrinterFactory.class) {
            try {
                MonitorPrinter monitorPrinter3 = monitorPrinter;
                if (monitorPrinter3 != null) {
                    return monitorPrinter3;
                }
                if (PlatformUtil.isAndroidMPaaSPlatform()) {
                    monitorPrinter = PlatformUtil.createMPaaSMonitorPrinter();
                } else {
                    monitorPrinter = new DefaultMonitorPrinter();
                }
                return monitorPrinter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setMonitorPrinter(MonitorPrinter monitorPrinter2) {
        monitorPrinter = monitorPrinter2;
    }
}
