package android.taobao.windvane.monitor;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface WVPerformanceMonitorInterface {

    public static class NetStat {
    }

    void didExitAtTime(String str, long j);

    void didGetPageStatusCode(String str, int i, int i2, String str2, String str3, String str4, Map<String, String> map, NetStat netStat);

    void didGetResourceStatusCode(String str, int i, int i2, Map<String, String> map, NetStat netStat);

    void didPageFinishLoadAtTime(String str, long j);

    void didPagePerformanceInfo(String str, String str2);

    void didPageStartInFSP(String str, long j);

    void didPageStartLoadAtTime(String str, long j);

    void didResourceFinishLoadAtTime(String str, long j, String str2, long j2);

    void didResourceStartLoadAtTime(String str, long j);
}
