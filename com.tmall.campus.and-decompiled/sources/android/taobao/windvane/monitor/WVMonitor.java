package android.taobao.windvane.monitor;

import android.taobao.windvane.config.WVCommonConfig;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitor {
    public static void init() {
        init(23);
        WVMonitorConfigManager.getInstance().init();
    }

    public static void init(int i) {
        WVMonitorImpl wVMonitorImpl = new WVMonitorImpl();
        if ((i & 1) > 0) {
            WVMonitorService.registerPerformanceMonitor(wVMonitorImpl);
            WVMonitorService.registerWVMonitor(wVMonitorImpl);
        }
        if ((i & 2) > 0) {
            WVMonitorService.registerErrorMonitor(wVMonitorImpl);
        }
        if ((i & 4) > 0) {
            WVMonitorService.registerJsBridgeMonitor(new WVJsMonitor());
        }
        if ((i & 8) > 0) {
            System.currentTimeMillis();
            WVMonitorService.getPackageMonitorInterface();
        }
        WVHSCMonitorImpl wVHSCMonitorImpl = new WVHSCMonitorImpl();
        if ((i & 16) > 0 && WVCommonConfig.commonConfig.hscEnable) {
            WVMonitorService.registerWVJsErrorMonitorInterface(wVHSCMonitorImpl);
            WVMonitorService.registerWVWhitePageMonitorInterface(wVHSCMonitorImpl);
            WVMonitorService.registerWVNetWorkMonitorInterface(wVHSCMonitorImpl);
            WVMonitorService.registerWVJsBridgeMonitorInterface(wVHSCMonitorImpl);
            WVMonitorService.registerWVZCacheMonitorInterface(wVHSCMonitorImpl);
            WVMonitorService.registerWVPerformanceMonitorInterface(wVHSCMonitorImpl);
        }
        AppMonitorUtil.init();
    }
}
