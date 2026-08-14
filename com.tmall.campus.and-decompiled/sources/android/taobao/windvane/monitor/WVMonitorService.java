package android.taobao.windvane.monitor;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitorService {
    public static WVHSCMonitorInterface$WVWhitePageMonitorInterface WVWhitePageMonitorInterface;
    public static WVErrorMonitorInterface errorMonitor;
    public static WVJSBrdigeMonitorInterface jsBridgeMonitor;
    public static WVPerformanceMonitorInterface performanceMonitor;
    public static WVHSCMonitorInterface$WVJsBridgeMonitorInterface wvJsBridgeMonitorInterface;
    public static WVHSCMonitorInterface$WVJsErrorMonitorInterface wvJsErrorMonitorInterface;
    public static WVMonitorInterface wvMonitorInterface;
    public static WVHSCMonitorInterface$WVNetWorkMonitorInterface wvNetWorkMonitorInterface;
    public static WVHSCMonitorInterface$WVPerformanceMonitorInterface wvPerformanceMonitorInterface;
    public static WVHSCMonitorInterface$WVZCacheMonitorInterface wvzCacheMonitorInterface;

    public static WVPackageMonitorInterface getPackageMonitorInterface() {
        return null;
    }

    public static WVPerformanceMonitorInterface getPerformanceMonitor() {
        return performanceMonitor;
    }

    public static void registerPerformanceMonitor(WVPerformanceMonitorInterface wVPerformanceMonitorInterface) {
        performanceMonitor = wVPerformanceMonitorInterface;
    }

    public static WVErrorMonitorInterface getErrorMonitor() {
        return errorMonitor;
    }

    public static void registerErrorMonitor(WVErrorMonitorInterface wVErrorMonitorInterface) {
        errorMonitor = wVErrorMonitorInterface;
    }

    public static WVJSBrdigeMonitorInterface getJsBridgeMonitor() {
        return jsBridgeMonitor;
    }

    public static void registerJsBridgeMonitor(WVJSBrdigeMonitorInterface wVJSBrdigeMonitorInterface) {
        jsBridgeMonitor = wVJSBrdigeMonitorInterface;
    }

    public static void registerWVMonitor(WVMonitorInterface wVMonitorInterface) {
        wvMonitorInterface = wVMonitorInterface;
    }

    public static WVMonitorInterface getWvMonitorInterface() {
        return wvMonitorInterface;
    }

    public static void registerWVWhitePageMonitorInterface(WVHSCMonitorInterface$WVWhitePageMonitorInterface wVHSCMonitorInterface$WVWhitePageMonitorInterface) {
        WVWhitePageMonitorInterface = wVHSCMonitorInterface$WVWhitePageMonitorInterface;
    }

    public static WVHSCMonitorInterface$WVWhitePageMonitorInterface getWVWhitePageMonitorInterface() {
        return WVWhitePageMonitorInterface;
    }

    public static void registerWVJsErrorMonitorInterface(WVHSCMonitorInterface$WVJsErrorMonitorInterface wVHSCMonitorInterface$WVJsErrorMonitorInterface) {
        wvJsErrorMonitorInterface = wVHSCMonitorInterface$WVJsErrorMonitorInterface;
    }

    public static WVHSCMonitorInterface$WVJsErrorMonitorInterface getWvJsErrorMonitorInterface() {
        return wvJsErrorMonitorInterface;
    }

    public static void registerWVJsBridgeMonitorInterface(WVHSCMonitorInterface$WVJsBridgeMonitorInterface wVHSCMonitorInterface$WVJsBridgeMonitorInterface) {
        wvJsBridgeMonitorInterface = wVHSCMonitorInterface$WVJsBridgeMonitorInterface;
    }

    public static WVHSCMonitorInterface$WVJsBridgeMonitorInterface getWvJsBridgeMonitorInterface() {
        return wvJsBridgeMonitorInterface;
    }

    public static void registerWVNetWorkMonitorInterface(WVHSCMonitorInterface$WVNetWorkMonitorInterface wVHSCMonitorInterface$WVNetWorkMonitorInterface) {
        wvNetWorkMonitorInterface = wVHSCMonitorInterface$WVNetWorkMonitorInterface;
    }

    public static WVHSCMonitorInterface$WVNetWorkMonitorInterface getWVNetWorkMonitorInterface() {
        return wvNetWorkMonitorInterface;
    }

    public static void registerWVZCacheMonitorInterface(WVHSCMonitorInterface$WVZCacheMonitorInterface wVHSCMonitorInterface$WVZCacheMonitorInterface) {
        wvzCacheMonitorInterface = wVHSCMonitorInterface$WVZCacheMonitorInterface;
    }

    public static void registerWVPerformanceMonitorInterface(WVHSCMonitorInterface$WVPerformanceMonitorInterface wVHSCMonitorInterface$WVPerformanceMonitorInterface) {
        wvPerformanceMonitorInterface = wVHSCMonitorInterface$WVPerformanceMonitorInterface;
    }

    public static WVHSCMonitorInterface$WVPerformanceMonitorInterface getWvPerformanceMonitorInterface() {
        return wvPerformanceMonitorInterface;
    }
}
