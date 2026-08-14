package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.entity.SessionType;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.statist.LocalDnsLookupStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyTemplate;
import anet.channel.strategy.utils.AmdcThreadPoolExecutor;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import com.taobao.accs.net.SmartHeartbeatImpl;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LocalDnsStrategyTable {
    public final ConcurrentHashMap<String, List<IPConnStrategy>> localStrategyMap = new ConcurrentHashMap<>();
    public final HashMap<String, Object> lockObjMap = new HashMap<>();

    public List queryByHost(String str) {
        if (TextUtils.isEmpty(str) || !Utils.checkHostValidAndNotIp(str)) {
            return Collections.EMPTY_LIST;
        }
        if (ALog.isPrintLog(1)) {
            ALog.m354d("awcn.LocalDnsStrategyTable", "try resolve ip with local dns", null, "host", str);
        }
        List<IPConnStrategy> arrayList = Collections.EMPTY_LIST;
        if (!this.localStrategyMap.containsKey(str)) {
            startLocalDnsLookup(str, null, StrategyTemplate.LocalDnsSessionType.SHORT_LINK.ordinal(), 0, false);
        }
        List<IPConnStrategy> list = this.localStrategyMap.get(str);
        if (list != null && list != arrayList) {
            arrayList = new ArrayList<>(list);
        }
        ALog.m356e("awcn.LocalDnsStrategyTable", "get local strategy", null, "strategyList", list, "host", str);
        return arrayList;
    }

    public final void startLocalDnsLookup(String str, String str2, int i, int i2, boolean z) {
        synchronized (this.lockObjMap) {
            try {
                if (!this.lockObjMap.containsKey(str)) {
                    Object obj = new Object();
                    this.lockObjMap.put(str, obj);
                    startLocalDnsLookup(str, obj, str2, i, i2, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setProtocolForHost(String str, ConnProtocol connProtocol) {
        List<IPConnStrategy> list = this.localStrategyMap.get(str);
        if (list != null && !list.isEmpty()) {
            Iterator<IPConnStrategy> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getProtocol().equals(connProtocol)) {
                    ALog.m356e("awcn.LocalDnsStrategyTable", "setProtocolForHost localStrategyMap already exist", null, "strategyList", list);
                    return;
                }
            }
            list.add(IPConnStrategy.create(list.get(0).getIp(), !isSSL(connProtocol) ? 80 : 443, connProtocol, 0, 0, 1, SmartHeartbeatImpl.FOREGROUND_INTERVAL, null, null, null));
            ALog.m357i("awcn.LocalDnsStrategyTable", "[setProtocolForHost]", null, "strategyList", list);
            return;
        }
        ALog.m356e("awcn.LocalDnsStrategyTable", "[setProtocolForHost] localStrategyList is null,  startLocalDnsLookup  host= " + str, null, new Object[0]);
        startLocalDnsLookup(str, null, StrategyTemplate.LocalDnsSessionType.SHORT_LINK.ordinal(), 0, true);
    }

    public ConnProtocol setHTTP3ProtocolForHost(String str, String str2, int i) {
        List<IPConnStrategy> list = this.localStrategyMap.get(str);
        if (list == null || list.isEmpty()) {
            ALog.m356e("awcn.LocalDnsStrategyTable", "[setHTTP3ProtocolForHost] localStrategyList is null,  setHTTP3ProtocolForHost  host= " + str, null, new Object[0]);
            startLocalDnsLookup(str, str2, StrategyTemplate.LocalDnsSessionType.USE_HTT3.ordinal(), i, true);
        }
        return ConnProtocol.valueOf("http3", "", "");
    }

    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        List<IPConnStrategy> list;
        if (connEvent.isSuccess || TextUtils.isEmpty(str) || connEvent.isAccs || (list = this.localStrategyMap.get(str)) == null || list == Collections.EMPTY_LIST) {
            return;
        }
        Iterator<IPConnStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == iConnStrategy) {
                it.remove();
            }
        }
        if (list.isEmpty()) {
            this.localStrategyMap.remove(str);
        }
    }

    public void localDnsLookupByHost(String str, String str2, int i, int i2, boolean z) {
        boolean z2 = !Utils.checkHostValidAndNotIp(str);
        if (TextUtils.isEmpty(str) || z2) {
            ALog.m356e("awcn.LocalDnsStrategyTable", "[Ipv6_H3] localDnsLookupByHost executeNowStartLocalDns isEmpty or checkHostValidAndNotIp", null, "host", str, "checkHostValidAndNotIp", Boolean.valueOf(z2));
        } else {
            if (this.localStrategyMap.containsKey(str)) {
                return;
            }
            executeNowStartLocalDns(str, str2, i, i2, z);
        }
    }

    public final void executeNowStartLocalDns(String str, String str2, int i, int i2, boolean z) {
        synchronized (this.lockObjMap) {
            try {
                if (!this.lockObjMap.containsKey(str)) {
                    Object obj = new Object();
                    this.lockObjMap.put(str, obj);
                    ALog.m356e("awcn.LocalDnsStrategyTable", "[Ipv6_H3] executeNowStartLocalDns start ", null, "host", str);
                    startLocalDnsLookup(str, obj, str2, i, i2, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void startLocalDnsLookup(final String str, final Object obj, final String str2, final int i, final int i2, final boolean z) {
        AmdcThreadPoolExecutor.submitLocalDnsTask(new Runnable() { // from class: anet.channel.strategy.LocalDnsStrategyTable.1
            @Override // java.lang.Runnable
            public void run() {
                int i3;
                int i4;
                LocalDnsLookupStatistic localDnsLookupStatistic = new LocalDnsLookupStatistic(str);
                localDnsLookupStatistic.startTime = System.currentTimeMillis();
                try {
                    try {
                        int i5 = 4;
                        if (Inet64Util.getStackType() == 3 || (AwcnConfig.isStackUnknownBuildStrategyEnable() && Inet64Util.getStackType() == 0)) {
                            InetAddress[] allByName = InetAddress.getAllByName(str);
                            int length = allByName.length;
                            int i6 = 0;
                            boolean z2 = false;
                            boolean z3 = false;
                            while (i6 < length) {
                                String hostAddress = allByName[i6].getHostAddress();
                                if (hostAddress != null) {
                                    Object[] objArr = new Object[i5];
                                    objArr[0] = "host";
                                    objArr[1] = str;
                                    objArr[2] = "isPreSession";
                                    objArr[3] = Boolean.valueOf(z);
                                    ALog.m356e("awcn.LocalDnsStrategyTable", "[Ipv6_H3] executeNowStartLocalDns IP_DUAL_STACK  ip = " + hostAddress, null, objArr);
                                    i3 = i6;
                                    i4 = length;
                                    LocalDnsStrategyTable.this.buildConnProtocol(localDnsLookupStatistic, str, hostAddress, i, i2, str2);
                                    if (!z2 && Utils.isIPV6Address(hostAddress)) {
                                        z2 = true;
                                    } else if (!z3 && Utils.isIPV4Address(hostAddress)) {
                                        z3 = true;
                                    }
                                    if (z3 && z2) {
                                        break;
                                    }
                                } else {
                                    i3 = i6;
                                    i4 = length;
                                }
                                i6 = i3 + 1;
                                length = i4;
                                i5 = 4;
                            }
                        } else {
                            String hostAddress2 = InetAddress.getByName(str).getHostAddress();
                            ALog.m356e("awcn.LocalDnsStrategyTable", "[Ipv6_H3] executeNowStartLocalDns ip = " + hostAddress2, null, "host", str, "isPreSession", Boolean.valueOf(z));
                            LocalDnsStrategyTable.this.buildConnProtocol(localDnsLookupStatistic, str, hostAddress2, i, i2, str2);
                        }
                        localDnsLookupStatistic.buildStrategyCostTime = System.currentTimeMillis() - localDnsLookupStatistic.startTime;
                        if (AwcnConfig.isPreSessionOptEnable() && AwcnConfig.isPreSessionWhiteList(str) && z) {
                            SessionCenter.getInstance(new Config.Builder().setAppkey(GlobalAppRuntimeInfo.getAppkey()).setEnv(ENV.ONLINE).build()).handlePreSession("https", str, "local");
                        }
                        localDnsLookupStatistic.sumCostTime = System.currentTimeMillis() - localDnsLookupStatistic.startTime;
                        AppMonitor.getInstance().commitStat(localDnsLookupStatistic);
                        ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup ps =" + localDnsLookupStatistic.toString(), null, "host", str);
                        if (ALog.isPrintLog(1)) {
                            String str3 = str;
                            ALog.m354d("awcn.LocalDnsStrategyTable", "startLocalDnsLookup startLocalDnsLookup", null, "host", str3, "list", LocalDnsStrategyTable.this.localStrategyMap.get(str3));
                        }
                        synchronized (LocalDnsStrategyTable.this.lockObjMap) {
                            LocalDnsStrategyTable.this.lockObjMap.remove(str);
                        }
                        synchronized (obj) {
                            obj.notifyAll();
                        }
                    } catch (Exception e) {
                        ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup resolve ip by local dns failed, e=" + e.toString(), null, "host", str);
                        if (ALog.isPrintLog(1)) {
                            String str4 = str;
                            ALog.m354d("awcn.LocalDnsStrategyTable", "startLocalDnsLookup startLocalDnsLookup", null, "host", str4, "list", LocalDnsStrategyTable.this.localStrategyMap.get(str4));
                        }
                        synchronized (LocalDnsStrategyTable.this.lockObjMap) {
                            LocalDnsStrategyTable.this.lockObjMap.remove(str);
                            synchronized (obj) {
                                obj.notifyAll();
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (ALog.isPrintLog(1)) {
                        String str5 = str;
                        ALog.m354d("awcn.LocalDnsStrategyTable", "startLocalDnsLookup startLocalDnsLookup", null, "host", str5, "list", LocalDnsStrategyTable.this.localStrategyMap.get(str5));
                    }
                    synchronized (LocalDnsStrategyTable.this.lockObjMap) {
                        LocalDnsStrategyTable.this.lockObjMap.remove(str);
                        synchronized (obj) {
                            obj.notifyAll();
                            throw th;
                        }
                    }
                }
            }
        });
    }

    public final void buildConnProtocol(LocalDnsLookupStatistic localDnsLookupStatistic, String str, String str2, int i, int i2, String str3) {
        boolean zIsInternalAddr;
        ConnProtocol connProtocolValueOf;
        ConnProtocol connProtocolValueOf2;
        List<IPConnStrategy> list;
        if (str == null || str2 == null) {
            return;
        }
        LocalDnsLookupStatistic localDnsLookupStatistic2 = localDnsLookupStatistic == null ? new LocalDnsLookupStatistic(str) : localDnsLookupStatistic;
        if (AwcnConfig.isPreHostMccNotUseEnable()) {
            ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup" + str2 + " , not use mcc=", null, "host", str);
            zIsInternalAddr = true;
        } else {
            zIsInternalAddr = NetworkStatusHelper.isInternalAddr();
            localDnsLookupStatistic2.useMcc = NetworkStatusHelper.getRealMcc();
            ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup" + str2 + " ,use mcc=" + NetworkStatusHelper.getRealMcc(), null, "host", str);
        }
        if (i != StrategyTemplate.LocalDnsSessionType.USE_HTT3.ordinal() || AwcnConfig.isHttp3VipBlackList(str2) || !zIsInternalAddr || (AwcnConfig.isXquicRemoteEnable() && !(AwcnConfig.isXquicRemoteEnable() && Http3ConnectionDetector.isQuicReady()))) {
            connProtocolValueOf = null;
        } else {
            localDnsLookupStatistic2.isUseHTTP3 = 1;
            connProtocolValueOf = ConnProtocol.valueOf("http3", "", "");
            ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup http3 ip=" + str2, null, "host", str);
        }
        if (str3 != null) {
            localDnsLookupStatistic2.isUseHTTP2 = 1;
            connProtocolValueOf2 = ConnProtocol.valueOf("http2", "0rtt", str3);
            ALog.m356e("awcn.LocalDnsStrategyTable", "startLocalDnsLookup http2 ip=" + str2, null, "host", str);
        } else {
            connProtocolValueOf2 = null;
        }
        if (connProtocolValueOf == null) {
            connProtocolValueOf = connProtocolValueOf2;
        }
        List<IPConnStrategy> linkedList = this.localStrategyMap.get(str);
        if (linkedList == null || linkedList.isEmpty()) {
            linkedList = new LinkedList<>();
        }
        List<IPConnStrategy> list2 = linkedList;
        ConnProtocol connProtocol = connProtocolValueOf == null ? StrategyTemplate.getInstance().getConnProtocol(str) : connProtocolValueOf;
        if (connProtocol != null) {
            int i3 = 80;
            int i4 = isSSL(connProtocol) ? 443 : 80;
            if ("http3".equalsIgnoreCase(connProtocol.protocol)) {
                if (i2 == 0) {
                    i3 = 443;
                    i4 = i3;
                } else {
                    i3 = 443;
                    i4 = i3;
                }
            }
            list = list2;
            list.add(IPConnStrategy.create(str2, i4, connProtocol, 0, 0, 1, SmartHeartbeatImpl.FOREGROUND_INTERVAL, null, null, null));
        } else {
            list = list2;
        }
        list.add(IPConnStrategy.create(str2, 80, ConnProtocol.HTTP, 0, 0, 0, 0, null, null, null));
        list.add(IPConnStrategy.create(str2, 443, ConnProtocol.HTTPS, 0, 0, 0, 0, null, null, null));
        Collections.sort(list, new Comparator<IPConnStrategy>() { // from class: anet.channel.strategy.LocalDnsStrategyTable.2
            @Override // java.util.Comparator
            public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
                if (Utils.isIPV4Address(iPConnStrategy2.f150ip) && Utils.isIPV6Address(iPConnStrategy.f150ip)) {
                    return -1;
                }
                if (Inet64Util.isHttp3(iPConnStrategy2) || !Inet64Util.isHttp3(iPConnStrategy)) {
                    return (!Inet64Util.isHttp(iPConnStrategy2) || Inet64Util.isHttp(iPConnStrategy)) ? 0 : -1;
                }
                return -1;
            }
        });
        this.localStrategyMap.put(str, list);
        ALog.m356e("awcn.LocalDnsStrategyTable", "addToHTTP3LocalStrategyMap executeNowStartLocalDns", null, "host", str, "list", list);
    }

    public List queryIpv4ByHost(String str, boolean z, int i) {
        List listQueryByHost = queryByHost(str);
        ListIterator listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) listIterator.next();
            if (Utils.isIPV6Address(iPConnStrategy.getIp())) {
                listIterator.remove();
            } else {
                ConnType connTypeValueOf = ConnType.valueOf(iPConnStrategy.getProtocol());
                if (connTypeValueOf == null) {
                    listIterator.remove();
                } else if (connTypeValueOf.isSSL() != z || (i != SessionType.ALL && connTypeValueOf.getType() != i)) {
                    listIterator.remove();
                }
            }
        }
        return listQueryByHost;
    }

    public final boolean isSSL(ConnProtocol connProtocol) {
        return connProtocol.protocol.equalsIgnoreCase("https") || connProtocol.protocol.equalsIgnoreCase("h2s") || !TextUtils.isEmpty(connProtocol.publicKey);
    }
}
