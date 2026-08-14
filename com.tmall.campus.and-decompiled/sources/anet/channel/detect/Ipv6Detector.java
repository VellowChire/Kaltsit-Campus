package anet.channel.detect;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.Ipv6DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Ipv6Detector {
    public static DetectHistoryRecord detectHistoryRecord;
    public static ConcurrentHashMap<String, Integer> ipStackNetworkMap = new ConcurrentHashMap<>();
    public static AtomicInteger seq = new AtomicInteger(1);
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static Random random = new Random();
    public static IStrategyFilter ipv6Filter = new IStrategyFilter() { // from class: anet.channel.detect.Ipv6Detector.2
        @Override // anet.channel.strategy.IStrategyFilter
        public boolean accept(IConnStrategy iConnStrategy) {
            return Utils.isIPV6Address(iConnStrategy.getIp());
        }
    };
    public static NetworkStatusHelper.INetworkStatusChangeListener networkStatusChangeListener = new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.detect.Ipv6Detector.3
        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            Ipv6Detector.startIpv6Detect();
        }
    };

    public static void registerListener() {
        if (isInit.compareAndSet(false, true)) {
            detectHistoryRecord = new DetectHistoryRecord("networksdk_ipv6_history_records");
            startIpv6Detect();
            NetworkStatusHelper.addStatusChangeListener(networkStatusChangeListener);
        }
    }

    public static void startIpv6Detect() {
        if (!AwcnConfig.isIpv6DetectEnable()) {
            ALog.m356e("awcn.Ipv6Detector", "ipv6 detect is disable.", null, new Object[0]);
            return;
        }
        if (!NetworkStatusHelper.isConnected()) {
            ALog.m356e("awcn.Ipv6Detector", "network is not connected.", null, new Object[0]);
            return;
        }
        final String uniqueId = NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus());
        if ("error".equalsIgnoreCase(uniqueId)) {
            ALog.m356e("awcn.Ipv6Detector", "startIpv6Detect uniqueId = error", null, new Object[0]);
            return;
        }
        if (detectHistoryRecord == null) {
            detectHistoryRecord = new DetectHistoryRecord("networksdk_ipv6_history_records");
        }
        if (!detectHistoryRecord.isNeedDetect(uniqueId)) {
            ALog.m356e("awcn.Ipv6Detector", "detectHistoryRecord has ipv6-detect-record.", null, "uniqueId", uniqueId, "status", Integer.valueOf(detectIpv6Status()));
        } else {
            ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.detect.Ipv6Detector.1
                @Override // java.lang.Runnable
                public void run() {
                    String ip;
                    int port;
                    List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost("amdc.m.taobao.com", Ipv6Detector.ipv6Filter);
                    StringBuilder sb = new StringBuilder("http://");
                    if (connStrategyListByHost == null || connStrategyListByHost.size() <= 0) {
                        String[] amdcServerFixIpv6 = DispatchConstants.getAmdcServerFixIpv6();
                        ip = amdcServerFixIpv6.length > 0 ? amdcServerFixIpv6[Ipv6Detector.random.nextInt(amdcServerFixIpv6.length)] : null;
                        port = 443;
                    } else {
                        ip = connStrategyListByHost.get(0).getIp();
                        port = connStrategyListByHost.get(0).getPort();
                    }
                    if (TextUtils.isEmpty(ip)) {
                        return;
                    }
                    sb.append("[");
                    sb.append(ip);
                    sb.append("]");
                    Ipv6DetectStat ipv6DetectStat = new Ipv6DetectStat("amdc.m.taobao.com");
                    ipv6DetectStat.f138ip = ip;
                    ipv6DetectStat.detectUrl = sb.toString();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ALog.m356e("awcn.Ipv6Detector", "start ipv6 detect.", null, "url", sb);
                    try {
                        new Socket().connect(new InetSocketAddress(ip, port), 2000);
                        Ipv6Detector.finish(true, ipv6DetectStat, uniqueId, jCurrentTimeMillis);
                    } catch (Throwable th) {
                        ALog.m356e("awcn.Ipv6Detector", "start ipv6 detect isConnectionAvailable error=" + th.toString(), null, "uniqueId", uniqueId);
                        Ipv6Detector.finish(false, ipv6DetectStat, uniqueId, jCurrentTimeMillis);
                    }
                }
            });
        }
    }

    public static void finish(boolean z, Ipv6DetectStat ipv6DetectStat, String str, long j) {
        if (z && Inet64Util.isIPv4OnlyNetwork()) {
            Inet64Util.updateIpStackNetwork(3);
            ALog.m356e("awcn.Ipv6Detector", "[IpStackOpt] ipv4->6：ipv6 detect is success=" + z, null, "uniqueId", str);
        }
        ipv6DetectStat.cip = StrategyCenter.getInstance().getClientIp();
        ipv6DetectStat.ret = z ? 1 : 0;
        ipv6DetectStat.detectTime = System.currentTimeMillis() - j;
        ALog.m356e("awcn.Ipv6Detector", "start ipv6 detect finish.", null, "uniqueId", str, "isSucc", Boolean.valueOf(z));
        detectHistoryRecord.update(str, z);
        AppMonitor.getInstance().commitStat(ipv6DetectStat);
    }

    public static int detectIpv6Status() {
        if (!AwcnConfig.isIpv6DetectEnable()) {
            return 1;
        }
        String uniqueId = NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus());
        DetectHistoryRecord detectHistoryRecord2 = detectHistoryRecord;
        if (detectHistoryRecord2 != null) {
            return detectHistoryRecord2.detectStatus(uniqueId);
        }
        return -1;
    }
}
