package anet.channel.quic;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.DetectHistoryRecord;
import anet.channel.detect.Ipv6Detector;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.entity.SessionType;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.Http3DetectStat;
import anet.channel.statist.ZstdErrorStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.HttpUrl;
import anet.channel.util.Inet64Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.IPluginFetchCallback;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: classes.dex */
public class Http3ConnectionDetector {
    public static DetectHistoryRecord detectHistoryRecord;
    public static SharedPreferences sharedPreferences;
    public static CopyOnWriteArraySet<String> hostList = new CopyOnWriteArraySet<>();
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static AtomicBoolean isCertInit = new AtomicBoolean(false);
    public static AtomicBoolean haveTnetException = new AtomicBoolean(false);
    public static long detectValidTime = 21600000;
    public static boolean isWaitForegroundDetect = false;
    public static IStrategyFilter http3Filter = new IStrategyFilter() { // from class: anet.channel.quic.Http3ConnectionDetector.1
        @Override // anet.channel.strategy.IStrategyFilter
        public boolean accept(IConnStrategy iConnStrategy) {
            String str = iConnStrategy.getProtocol().protocol;
            boolean z = Inet64Util.isIPv6OnlyNetwork() && Ipv6Detector.detectIpv6Status() == 1;
            if (!"http3".equals(str) && !"http3plain".equals(str) && !"http3_1rtt".equals(str)) {
                return false;
            }
            if (AwcnConfig.isH3DetectStrategyFilterEnable()) {
                if (Ipv6Detector.detectIpv6Status() == 0 && Utils.isIPV6Address(iConnStrategy.getIp())) {
                    ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] [DetectOpt] not use v6! ", "", iConnStrategy, "connStrategy");
                    return false;
                }
                if (z && Utils.isIPV4Address(iConnStrategy.getIp())) {
                    ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] [DetectOpt] not use v4! ", "", iConnStrategy, "connStrategy");
                    return false;
                }
            }
            return true;
        }
    };
    public static AtomicInteger seq = new AtomicInteger(1);
    public static IStrategyListener strategyListener = new IStrategyListener() { // from class: anet.channel.quic.Http3ConnectionDetector.2
        @Override // anet.channel.strategy.IStrategyListener
        public void onStrategyUpdated(final StrategyResultParser.HttpDnsResponse httpDnsResponse) {
            if (httpDnsResponse == null) {
                return;
            }
            ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.quic.Http3ConnectionDetector.2.1
                @Override // java.lang.Runnable
                public void run() {
                    updateDnsByHosts(httpDnsResponse.dns);
                }
            });
        }

        /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void updateDnsByHosts(StrategyResultParser.Dns[] dnsArr) {
            boolean z;
            if (dnsArr == null || dnsArr.length == 0) {
                return;
            }
            ArrayList arrayList = null;
            for (StrategyResultParser.Dns dns : dnsArr) {
                String str = dns.host;
                if (!AwcnConfig.isHostInHttp3BlackList(str) && dns.servers != null) {
                    int i = 0;
                    while (true) {
                        StrategyResultParser.Server[] serverArr = dns.servers;
                        if (i < serverArr.length) {
                            StrategyResultParser.Channel[] channelArr = serverArr[i].channels;
                            if (channelArr != null && channelArr.length != 0) {
                                for (StrategyResultParser.Channel channel : channelArr) {
                                    StrategyResultParser.ChannelAttribute[] channelAttributeArr = channel.attributes;
                                    if (channelAttributeArr != null && channelAttributeArr.length != 0) {
                                        for (StrategyResultParser.ChannelAttribute channelAttribute : channelAttributeArr) {
                                            String str2 = channelAttribute.protocol;
                                            if (("http3".equals(str2) || "http3plain".equals(str2)) && !Http3ConnectionDetector.hostList.contains(str)) {
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                if (!arrayList.contains(str)) {
                                                    arrayList.add(str);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i++;
                        }
                    }
                }
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] updateDnsByHosts ", null, "tmp1HostList", arrayList, "hostList", Http3ConnectionDetector.hostList);
            ArrayList arrayList2 = new ArrayList();
            ListIterator listIterator = arrayList.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    z = false;
                    break;
                }
                String str3 = (String) listIterator.next();
                if (AwcnConfig.isHostInDetectHostWhiteList(str3)) {
                    arrayList2.add(str3);
                    listIterator.remove();
                    if (arrayList2.size() >= 2) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    arrayList2.add(arrayList.get(i2));
                    if (arrayList2.size() >= 2) {
                        break;
                    }
                }
                if (!z) {
                    Iterator it = Http3ConnectionDetector.hostList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((String) it.next());
                        if (arrayList2.size() >= 2) {
                            break;
                        }
                    }
                }
            } else if (!z) {
            }
            Http3ConnectionDetector.hostList.clear();
            Http3ConnectionDetector.hostList.addAll(arrayList2);
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] dueToH3Detect ", null, "hostList", Http3ConnectionDetector.hostList);
            SharedPreferences.Editor editorEdit = Http3ConnectionDetector.sharedPreferences.edit();
            editorEdit.putStringSet("http3_detector_hosts", Http3ConnectionDetector.hostList);
            editorEdit.apply();
            Http3ConnectionDetector.startDetect(NetworkStatusHelper.getStatus());
        }
    };
    public static NetworkStatusHelper.INetworkStatusChangeListener networkStatusChangeListener = new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.quic.Http3ConnectionDetector.3
        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        }
    };
    public static AppLifecycle.AppLifecycleListener appLifecycleListener = new AppLifecycle.AppLifecycleListener() { // from class: anet.channel.quic.Http3ConnectionDetector.4
        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void background() {
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void forground() {
            if (Http3ConnectionDetector.isWaitForegroundDetect) {
                Http3ConnectionDetector.startDetect(NetworkStatusHelper.getStatus());
            }
        }
    };

    public static void registerQuicListener() {
        if (AwcnConfig.isXquicRemoteEnable()) {
            try {
                SpdyAgent.registerQuicListener(new IPluginFetchCallback() { // from class: anet.channel.quic.Http3ConnectionDetector.5
                    @Override // org.android.spdy.IPluginFetchCallback
                    public void onFetchFinished(boolean z, Map<String, Object> map) {
                        ALog.m356e("awcn.Http3ConnDetector", "[xquic remote] onFetchFinished，isQuicReady=" + z, null, new Object[0]);
                        if (z) {
                            Http3ConnectionDetector.startDetect(NetworkStatusHelper.getStatus());
                            SpdyAgent.unregisterQuicListener(this);
                        }
                    }
                });
            } catch (Exception e) {
                ALog.m356e("awcn.Http3ConnDetector", "[xquic remote] registerQuicListener fail, error=" + e.toString(), null, new Object[0]);
            }
        }
    }

    public static boolean isQuicReady() {
        try {
            return SpdyAgent.isQuicReady();
        } catch (Exception e) {
            ALog.m356e("awcn.Http3ConnDetector", "[xquic remote] isQuicReady fail, error=" + e.toString(), null, new Object[0]);
            return false;
        }
    }

    public static boolean startDetectHosts(final NetworkStatusHelper.NetworkStatus networkStatus, final String str) {
        ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.quic.Http3ConnectionDetector.6
            @Override // java.lang.Runnable
            public void run() {
                if (Http3ConnectionDetector.hostList == null || Http3ConnectionDetector.hostList.isEmpty()) {
                    ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] startDetectHosts", null, "hostList is null");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int size = Http3ConnectionDetector.hostList.size();
                Iterator it = Http3ConnectionDetector.hostList.iterator();
                while (it.hasNext()) {
                    Http3ConnectionDetector.startOneDetect(networkStatus, str, (String) it.next(), arrayList, size);
                }
            }
        });
        return true;
    }

    public static boolean startDetect(NetworkStatusHelper.NetworkStatus networkStatus) {
        ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt][DetectOpt] startDetect!! ", null, new Object[0]);
        if (AwcnConfig.isXquicRemoteEnable()) {
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt][xquic remote] startDetect，isQuicReady=" + isQuicReady(), null, new Object[0]);
            if (!isQuicReady()) {
                ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt][xquic remote] tnet xquic not ready.", null, new Object[0]);
                return false;
            }
        }
        if (haveTnetException.get()) {
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt]tnet exception.", null, new Object[0]);
            return false;
        }
        if (!NetworkStatusHelper.isConnected()) {
            return false;
        }
        if (isCertInit.compareAndSet(false, true)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt]tnet init http3.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                ALog.m355e("awcn.Http3ConnDetector", "[h3 detect opt]tnet init http3 error.", null, th, new Object[0]);
                haveTnetException.set(true);
                return false;
            }
        }
        if (detectHistoryRecord == null) {
            detectHistoryRecord = new DetectHistoryRecord("networksdk_http3_history_records");
        }
        String uniqueId = NetworkStatusHelper.getUniqueId(networkStatus);
        if ("error".equalsIgnoreCase(uniqueId)) {
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt]startIpv6Detect uniqueId = error", null, new Object[0]);
            return false;
        }
        if (!detectHistoryRecord.isNeedDetect(uniqueId)) {
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt][DetectOpt] not need detect!! ", null, "uniqueId", uniqueId);
            return false;
        }
        ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt][DetectOpt] need detect!! ", null, "uniqueId", uniqueId);
        return startDetectHosts(networkStatus, uniqueId);
    }

    public static void startOneDetect(final NetworkStatusHelper.NetworkStatus networkStatus, String str, final String str2, final List<DetectHistoryRecord.DetectRecord> list, final int i) {
        List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str2, http3Filter);
        if (connStrategyListByHost.isEmpty()) {
            ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] startOneDetect", null, "http3 strategy is null.");
            return;
        }
        final IConnStrategy iConnStrategy = connStrategyListByHost.get(0);
        final String str3 = "Http3Detect" + seq.getAndIncrement();
        ConnInfo connInfo = new ConnInfo("https://" + str2, str3, makeConnStrategy(iConnStrategy));
        ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] [DetectOpt] enable http3", str3, "uniqueId", str, "strategy", iConnStrategy);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(GlobalAppRuntimeInfo.getContext(), connInfo);
        tnetSpdySession.registerEventcb(257, new EventCb() { // from class: anet.channel.quic.Http3ConnectionDetector.7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v1 */
            /* JADX WARN: Type inference failed for: r12v11 */
            /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
            @Override // anet.channel.entity.EventCb
            public void onEvent(Session session, int i2, Event event) {
                ?? r12 = i2 == 1 ? 1 : 0;
                if (AwcnConfig.isXquicRemoteEnable() && !Http3ConnectionDetector.isQuicReady()) {
                    String str4 = iConnStrategy.getIp() + "/" + iConnStrategy.getPort();
                    ZstdErrorStatistic zstdErrorStatistic = new ZstdErrorStatistic(str2, str4, "http3_detect_error");
                    zstdErrorStatistic.isSuccess = r12;
                    ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] [xquic remote] xquic not ready, http3 already detect, host=" + str2 + " ,strategy=" + str4 + " ,isSuccess=" + ((boolean) r12), str3, new Object[0]);
                    AppMonitor.getInstance().commitStat(zstdErrorStatistic);
                }
                boolean unused = Http3ConnectionDetector.isWaitForegroundDetect = false;
                if (GlobalAppRuntimeInfo.isAppBackground() && r12 == 0) {
                    boolean unused2 = Http3ConnectionDetector.isWaitForegroundDetect = true;
                    return;
                }
                String uniqueId = NetworkStatusHelper.getUniqueId(networkStatus);
                if (r12 != 0) {
                    Http3ConnectionDetector.detectHistoryRecord.update(uniqueId, true);
                } else {
                    list.add(Http3ConnectionDetector.detectHistoryRecord.createDetectRecord(false));
                    if (list.size() >= i) {
                        Http3ConnectionDetector.detectHistoryRecord.update(uniqueId, false);
                    }
                }
                ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] [DetectOpt] enable http3", str3, "uniqueId", uniqueId, "enable", Boolean.valueOf((boolean) r12), "detectRecordList", list);
                session.close(false, "http3Detect close");
                Http3DetectStat http3DetectStat = new Http3DetectStat(str2, iConnStrategy);
                http3DetectStat.ret = r12;
                if (r12 == 0 && event != null) {
                    http3DetectStat.code = event.errorCode;
                }
                http3DetectStat.isBg = GlobalAppRuntimeInfo.isAppBackground() ? "bg" : "fg";
                AppMonitor.getInstance().commitStat(http3DetectStat);
                SessionCenter.getInstance().get(HttpUrl.parse("https://guide-acs.m.taobao.com"), SessionType.LONG_LINK, 0L);
            }
        });
        tnetSpdySession.mSessionStat.isCommitted = true;
        tnetSpdySession.connect();
    }

    public static void registerListener() {
        try {
            if (isInit.compareAndSet(false, true)) {
                ALog.m356e("awcn.Http3ConnDetector", "registerListener", null, "http3Enable", Boolean.valueOf(AwcnConfig.isHttp3Enable()));
                registerQuicListener();
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
                sharedPreferences = defaultSharedPreferences;
                Set<String> stringSet = defaultSharedPreferences.getStringSet("http3_detector_hosts", null);
                hostList = new CopyOnWriteArraySet<>();
                if (stringSet != null && stringSet.size() > 0) {
                    hostList.addAll(stringSet);
                }
                ALog.m356e("awcn.Http3ConnDetector", "[h3 detect opt] registerListener hostList :" + hostList.toString(), null, new Object[0]);
                startDetect(NetworkStatusHelper.getStatus());
                NetworkStatusHelper.addStatusChangeListener(networkStatusChangeListener);
                AppLifecycle.registerLifecycleListener(appLifecycleListener);
                StrategyCenter.getInstance().registerListener(strategyListener);
            }
        } catch (Exception e) {
            ALog.m355e("awcn.Http3ConnDetector", "[registerListener]error", null, e, new Object[0]);
        }
    }

    public static void setDetectValidTime(long j) {
        if (j < 0) {
            return;
        }
        detectValidTime = j;
    }

    public static int detectHttp3Status() {
        DetectHistoryRecord detectHistoryRecord2 = detectHistoryRecord;
        if (detectHistoryRecord2 != null) {
            return detectHistoryRecord2.detectStatus(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()));
        }
        return -1;
    }

    public static void updateHttp3Status(boolean z) {
        DetectHistoryRecord detectHistoryRecord2 = detectHistoryRecord;
        if (detectHistoryRecord2 != null) {
            detectHistoryRecord2.update(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()), z);
        }
    }

    public static IConnStrategy makeConnStrategy(final IConnStrategy iConnStrategy) {
        return new IConnStrategy() { // from class: anet.channel.quic.Http3ConnectionDetector.8
            @Override // anet.channel.strategy.IConnStrategy
            public Map<String, Object> getCommonInfo() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public List<ProxyStrategy> getProxyStrategies() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public boolean isSupportMultiPath() {
                return false;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public String getIp() {
                return iConnStrategy.getIp();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getIpType() {
                return iConnStrategy.getIpType();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getIpSource() {
                return iConnStrategy.getIpSource();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getPort() {
                return iConnStrategy.getPort();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public ConnProtocol getProtocol() {
                return ConnProtocol.valueOf("http3_1rtt", null, null);
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getConnectionTimeout() {
                return iConnStrategy.getConnectionTimeout();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getReadTimeout() {
                return iConnStrategy.getReadTimeout();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getRetryTimes() {
                return iConnStrategy.getRetryTimes();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getHeartbeat() {
                return iConnStrategy.getHeartbeat();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getStatus() {
                return iConnStrategy.getStatus();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public String getUnit() {
                return iConnStrategy.getUnit();
            }

            @Override // anet.channel.strategy.IConnStrategy
            public String getAccessPoint() {
                return iConnStrategy.getAccessPoint();
            }
        };
    }
}
