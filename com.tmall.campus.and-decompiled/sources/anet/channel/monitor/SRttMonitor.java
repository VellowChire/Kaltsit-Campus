package anet.channel.monitor;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SRttMonitor {
    public static ConcurrentHashMap<String, Long> srttMap = new ConcurrentHashMap<>();

    public static void putDomainSRtt(String str, long j) {
        if (str != null) {
            srttMap.put(str, Long.valueOf(j));
        }
    }

    public static long getDomainSRtt(String str) {
        Long l;
        if (str == null || (l = srttMap.get(str)) == null) {
            return -1L;
        }
        return l.longValue();
    }
}
