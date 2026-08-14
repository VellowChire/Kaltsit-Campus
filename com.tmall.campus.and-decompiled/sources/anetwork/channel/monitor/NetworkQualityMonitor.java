package anetwork.channel.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.SRttMonitor;
import anet.channel.statist.RumNetworkQualityStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NetworkQualityMonitor {
    public static NetworkQualityMonitor instance = new NetworkQualityMonitor();
    public ConcurrentHashMap<String, ArrayList<DomainListenerWrapper>> domainListenerMap = new ConcurrentHashMap<>();
    public ArrayList<GlobalListenerWrapper> globalListeners = new ArrayList<>();
    public HandlerThread handlerThread;
    public Handler notifyHandler;

    public static NetworkQualityMonitor getInstance() {
        return instance;
    }

    public NetworkQualityMonitor() {
        HandlerThread handlerThread = new HandlerThread("NetworkQualityMonitorThread");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.notifyHandler = new Handler(this.handlerThread.getLooper());
    }

    public synchronized void updateGlobalQualityLevel(int i, double d) {
        Iterator<GlobalListenerWrapper> it = this.globalListeners.iterator();
        while (it.hasNext()) {
            it.next().updateQualityLevel(i, d, 0L);
        }
    }

    public synchronized void updateDomainQualityLevel(String str, int i, double d) {
        if (str == null) {
            return;
        }
        ArrayList<DomainListenerWrapper> arrayList = this.domainListenerMap.get(str);
        if (arrayList == null) {
            return;
        }
        long domainSRtt = SRttMonitor.getDomainSRtt(str);
        Iterator<DomainListenerWrapper> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().updateQualityLevel(i, d, domainSRtt);
        }
    }

    public static boolean isNotifyAccepted(int i, int i2, long j, long j2) {
        if (i == i2) {
            return false;
        }
        long j3 = j2 - j;
        return j3 < 0 || j3 >= AwcnConfig.getQualityNotifyMinInterval();
    }

    public static int getRUMNetworkQualityLevel() {
        try {
            double[] rumParams = AwcnConfig.getRumParams(NetworkStatusHelper.getStatus().isWifi());
            if (rumParams != null && rumParams.length == 18) {
                double bandwidth = NetworkQoSCenter.getInstance().getBandwidth(0, 0, null);
                if (bandwidth >= rumParams[0] && NetworkMetricsHelper.getFrttAvgIDC() <= rumParams[1] && NetworkMetricsHelper.getFrttMaxIDC() <= rumParams[2] && NetworkMetricsHelper.getSrttMaxIDC() <= rumParams[3] && NetworkMetricsHelper.getLossratioMaxIDC() <= rumParams[4]) {
                    if (bandwidth >= rumParams[5] && NetworkMetricsHelper.getFrttAvgCDN() <= rumParams[6] && NetworkMetricsHelper.getFrttMaxCDN() <= rumParams[7] && NetworkMetricsHelper.getSrttMaxCDN() <= rumParams[8] && NetworkMetricsHelper.getLossratioMaxCDN() <= rumParams[9]) {
                        if (bandwidth <= rumParams[10] && NetworkMetricsHelper.getFrttAvgIDC() >= rumParams[11] && NetworkMetricsHelper.getFrttMaxIDC() >= rumParams[12] && NetworkMetricsHelper.getSrttMaxIDC() >= rumParams[13]) {
                            commitPoorRumStatistic(false, 3, bandwidth, NetworkMetricsHelper.getFrttAvgIDC(), NetworkMetricsHelper.getFrttMaxIDC(), NetworkMetricsHelper.getSrttMaxIDC(), -1.0d);
                            return 1;
                        }
                        if (bandwidth <= rumParams[14] && NetworkMetricsHelper.getFrttAvgCDN() >= rumParams[15] && NetworkMetricsHelper.getFrttMaxCDN() >= rumParams[16] && NetworkMetricsHelper.getSrttMaxCDN() >= rumParams[17]) {
                            commitPoorRumStatistic(true, 4, bandwidth, NetworkMetricsHelper.getFrttAvgCDN(), NetworkMetricsHelper.getFrttMaxCDN(), NetworkMetricsHelper.getSrttMaxCDN(), -1.0d);
                            return 1;
                        }
                        commitNormalRumStatistic(0, bandwidth, NetworkMetricsHelper.getFrttAvgIDC(), NetworkMetricsHelper.getFrttMaxIDC(), NetworkMetricsHelper.getSrttMaxIDC(), NetworkMetricsHelper.getLossratioMaxIDC(), NetworkMetricsHelper.getFrttAvgCDN(), NetworkMetricsHelper.getFrttMaxCDN(), NetworkMetricsHelper.getSrttMaxCDN(), NetworkMetricsHelper.getLossratioMaxCDN());
                        return 2;
                    }
                    commitPoorRumStatistic(true, 2, bandwidth, NetworkMetricsHelper.getFrttAvgCDN(), NetworkMetricsHelper.getFrttMaxCDN(), NetworkMetricsHelper.getSrttMaxCDN(), NetworkMetricsHelper.getLossratioMaxCDN());
                    return 1;
                }
                commitPoorRumStatistic(false, 1, bandwidth, NetworkMetricsHelper.getFrttAvgIDC(), NetworkMetricsHelper.getFrttMaxIDC(), NetworkMetricsHelper.getSrttMaxIDC(), NetworkMetricsHelper.getLossratioMaxIDC());
                return 1;
            }
            return 0;
        } catch (Throwable th) {
            ALog.m356e("anetwork.NetworkQualityMonitor", "[RUM] getRUMNetworkQualityLevel fail!!", null, "error", th);
            return 0;
        }
    }

    public static void commitPoorRumStatistic(boolean z, int i, double d, double d2, double d3, double d4, double d5) {
        RumNetworkQualityStatistic rumNetworkQualityStatistic = z ? new RumNetworkQualityStatistic(d, i, d2, d3, d4, d5) : new RumNetworkQualityStatistic(i, d, d2, d3, d4, d5);
        ALog.m356e("anetwork.NetworkQualityMonitor", "[RUM] commitPoorRumStatistic ", null, "isCdn", Boolean.valueOf(z), "type", Integer.valueOf(i), "bandwidth", Double.valueOf(d), "frttAvg", Double.valueOf(d2), "frttMax", Double.valueOf(d3), "srttMax", Double.valueOf(d4), "lossratioMax", Double.valueOf(d5));
        AppMonitor.getInstance().commitStat(rumNetworkQualityStatistic);
    }

    public static void commitNormalRumStatistic(int i, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        RumNetworkQualityStatistic rumNetworkQualityStatistic = new RumNetworkQualityStatistic(i, d, d2, d3, d4, d5, d6, d7, d8, d9);
        ALog.m356e("anetwork.NetworkQualityMonitor", "[RUM] commitNormalRumStatistic ", null, "type", Integer.valueOf(i), "bandwidth", Double.valueOf(d), "frttAvgIDC", Double.valueOf(d2), "frttMaxIDC", Double.valueOf(d3), "srttMaxIDC", Double.valueOf(d4), "lossratioMaxIDC", Double.valueOf(d5), "frttAvgCDN", Double.valueOf(d6), "frttMaxCDN", Double.valueOf(d7), "srttMaxCDN", Double.valueOf(d8), "lossratioMaxCDN", Double.valueOf(d9));
        AppMonitor.getInstance().commitStat(rumNetworkQualityStatistic);
    }

    public static class GlobalListenerWrapper {
        public long preNotifyTimestamp;
        public int preQualityLevel;

        public void updateQualityLevel(int i, double d, long j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (NetworkQualityMonitor.isNotifyAccepted(this.preQualityLevel, i, this.preNotifyTimestamp, jCurrentTimeMillis)) {
                this.preNotifyTimestamp = jCurrentTimeMillis;
                this.preQualityLevel = i;
            }
        }
    }

    public static class DomainListenerWrapper {
        public long preNotifyTimestamp;
        public int preQualityLevel;

        public void updateQualityLevel(int i, double d, long j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (NetworkQualityMonitor.isNotifyAccepted(this.preQualityLevel, i, this.preNotifyTimestamp, jCurrentTimeMillis)) {
                this.preNotifyTimestamp = jCurrentTimeMillis;
                this.preQualityLevel = i;
            }
        }
    }
}
