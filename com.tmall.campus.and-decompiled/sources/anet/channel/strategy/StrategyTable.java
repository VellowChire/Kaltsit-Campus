package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnType;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.statist.StrategyStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyCollection;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.Inet64Util;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
class StrategyTable implements Serializable, Parcelable {
    private static final long FRESH_TTL = 30000;
    private static final int MAX_HOST_COUNT_IN_ONCE_UPDATE = 40;
    private static final int MAX_HOST_SIZE = 256;
    public static final int PARCELABLE_VERSION_ONE = 1;
    private static final String TAG = "awcn.StrategyTable";
    private static final long serialVersionUID = 6044722613437834958L;
    protected volatile String clientIp;
    private volatile transient int configVersion;
    private HostLruCache hostStrategyMap;
    protected transient boolean isChanged;
    protected volatile long lastModified;
    protected String uniqueId;
    protected static Comparator<StrategyCollection> comparator = new Comparator<StrategyCollection>() { // from class: anet.channel.strategy.StrategyTable.1
        @Override // java.util.Comparator
        public int compare(StrategyCollection strategyCollection, StrategyCollection strategyCollection2) {
            if (strategyCollection.ttl != strategyCollection2.ttl) {
                return strategyCollection.ttl - strategyCollection2.ttl > 0 ? 1 : -1;
            }
            return strategyCollection.host.compareTo(strategyCollection2.host);
        }
    };
    public static final Parcelable.Creator<StrategyTable> CREATOR = new Parcelable.Creator<StrategyTable>() { // from class: anet.channel.strategy.StrategyTable.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyTable createFromParcel(Parcel parcel) {
            return new StrategyTable(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyTable[] newArray(int i) {
            return new StrategyTable[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StrategyTable(Parcel parcel) {
        this.lastModified = 0L;
        this.isChanged = false;
        int i = parcel.readInt();
        if (i == 1) {
            this.uniqueId = parcel.readString();
            this.clientIp = parcel.readString();
            this.lastModified = parcel.readLong();
            if (this.hostStrategyMap == null) {
                this.hostStrategyMap = GlobalAppRuntimeInfo.isChannelProcess() ? new HostLruCache(128) : new HostLruCache(256);
            }
            parcel.readMap(this.hostStrategyMap, StrategyCollection.class.getClassLoader());
            return;
        }
        throw new IllegalArgumentException("StrategyTable Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.clientIp);
        parcel.writeLong(this.lastModified);
        parcel.writeMap(this.hostStrategyMap);
    }

    public void parseStrategyData() {
        try {
            HostLruCache hostLruCache = this.hostStrategyMap;
            if (hostLruCache != null) {
                Iterator<Map.Entry<String, StrategyCollection>> it = hostLruCache.entrySet().iterator();
                while (it.hasNext()) {
                    StrategyCollection value = it.next().getValue();
                    if (value != null && value.parseStrategyData()) {
                        this.isChanged = true;
                    }
                }
            }
        } catch (Exception e) {
            ALog.m355e(TAG, "parseStrategyData error !", null, e, new Object[0]);
        }
    }

    public void commitStrategyMonitor(StrategyStatistic strategyStatistic) {
        if (strategyStatistic != null) {
            strategyStatistic.hostStrategyMapSize = this.hostStrategyMap.size();
            Iterator<Map.Entry<String, StrategyCollection>> it = this.hostStrategyMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().commitStrategyMonitor(strategyStatistic);
            }
            strategyStatistic.hour = Math.ceil((((System.currentTimeMillis() - GlobalAppRuntimeInfo.getInitTime()) / 1000) * 1.0d) / 3600.0d);
            ALog.m356e(TAG, "[StrategyStatistic] commitStrategyMonitor =" + strategyStatistic.toString(), null, new Object[0]);
            AppMonitor.getInstance().commitStat(strategyStatistic);
        }
    }

    public void clearStrategy() {
        try {
            synchronized (this.hostStrategyMap) {
                try {
                    Iterator<Map.Entry<String, StrategyCollection>> it = this.hostStrategyMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, StrategyCollection> next = it.next();
                        String key = next.getKey();
                        StrategyCollection value = next.getValue();
                        if (value != null && !DispatchConstants.isAmdcServerChannelDomain(key)) {
                            if (value.isExpiredStrategy()) {
                                if (!value.isFixed) {
                                    ALog.m356e(TAG, "[channel process] clearStrategy，hostStrategyMap remove host=" + key, null, new Object[0]);
                                    it.remove();
                                    this.isChanged = true;
                                }
                            } else if (value.clearStrategy()) {
                                this.isChanged = true;
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            ALog.m356e(TAG, "[channel process] clearStrategy，error=" + e.toString(), null, new Object[0]);
        }
    }

    public static class HostLruCache extends SerialLruCache<String, StrategyCollection> {
        private static final long serialVersionUID = -4001655685948369525L;

        public HostLruCache(int i) {
            super(i);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(Map.Entry<String, StrategyCollection> entry) {
            if (!entry.getValue().isFixed) {
                return true;
            }
            Iterator<Map.Entry<String, StrategyCollection>> it = entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().isFixed) {
                    it.remove();
                    return false;
                }
            }
            return false;
        }
    }

    public StrategyTable(String str) {
        this.lastModified = 0L;
        this.isChanged = false;
        this.uniqueId = str;
        checkInit();
    }

    private void initStrategy() {
        if (HttpDispatcher.getInstance().isInitHostsChanged(this.uniqueId)) {
            for (String str : HttpDispatcher.getInstance().getInitHosts()) {
                ALog.m356e(TAG, "[strategy opt] initStrategy, new sc", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", this.uniqueId);
                this.hostStrategyMap.put(str, new StrategyCollection(str));
            }
        }
    }

    public void checkInit() {
        if (this.hostStrategyMap == null) {
            if (GlobalAppRuntimeInfo.isChannelProcess()) {
                this.hostStrategyMap = new HostLruCache(128);
            } else {
                this.hostStrategyMap = new HostLruCache(256);
            }
            initStrategy();
        }
        Iterator<StrategyCollection> it = this.hostStrategyMap.values().iterator();
        while (it.hasNext()) {
            it.next().checkInit();
        }
        ALog.m357i(TAG, "strategy map", null, "size", Integer.valueOf(this.hostStrategyMap.size()));
        this.configVersion = GlobalAppRuntimeInfo.isTargetProcess() ? 0 : -1;
    }

    public List<IConnStrategy> queryByHost(String str) {
        return queryByHost(str, false);
    }

    public List<IConnStrategy> queryByHost(String str, boolean z) {
        StrategyCollection strategyCollection;
        StrategyCollection.StrategyTypeStat expireType;
        boolean z2;
        boolean z3;
        if (TextUtils.isEmpty(str) || !Utils.checkHostValidAndNotIp(str)) {
            ALog.m356e(TAG, "[strategy opt] queryByHost, host null or valid or not ip", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", this.uniqueId);
            return Collections.EMPTY_LIST;
        }
        checkInitHost();
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    strategyCollection = new StrategyCollection(str);
                    ALog.m356e(TAG, "[strategy opt] queryByHost, sc null", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", this.uniqueId);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } finally {
            }
        }
        if (strategyCollection.ttl == 0 || (strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0)) {
            sendAmdcRequest(z, str);
        }
        synchronized (this.hostStrategyMap) {
            try {
                expireType = strategyCollection.getExpireType(" queryByHost ", this.lastModified);
                if (AwcnConfig.isCancelHardExpiryEnable()) {
                    z2 = false;
                    z3 = false;
                } else {
                    z2 = AwcnConfig.isAmdcStrategyUpdateEnable() && expireType != null && expireType.strategyClear == StrategyCollection.StrategyClear.YES;
                    z3 = (AwcnConfig.isAmdcStrategyUpdateEnable() || expireType == null || expireType.strategyValid != StrategyCollection.StrategyValid.INVALID) ? false : true;
                }
                if (z2 || z3) {
                    strategyCollection = new StrategyCollection(str, strategyCollection.ttl);
                    this.hostStrategyMap.put(str, strategyCollection);
                    ALog.m356e(TAG, "[cancel hard expiry][strategy opt] queryByHost, clear strategy!", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "isScNull", false, "strategyType", expireType.strategyType, "strategyValid", expireType.strategyValid, "uniqueId", this.uniqueId, "isAmdcStrategyUpdateEnable", Boolean.valueOf(AwcnConfig.isAmdcStrategyUpdateEnable()), "isClearStrategy1", Boolean.valueOf(z2), "isClearStrategy2", Boolean.valueOf(z3), "isCancelHardExpiry", Boolean.valueOf(AwcnConfig.isCancelHardExpiryEnable()));
                }
            } finally {
            }
        }
        return strategyCollection.queryStrategyList(str, z, this.uniqueId, expireType);
    }

    public boolean getAbStrategyStatusByHost(String str, String str2) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0) {
            sendAmdcRequest(str);
        }
        if (strategyCollection != null) {
            return strategyCollection.getAbStrategyStatus(str2);
        }
        return false;
    }

    public String getCnameByHost(String str) {
        return getCnameByHost(str, false);
    }

    public String getCnameByHost(String str, boolean z) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null && strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0) {
            sendAmdcRequest(z, str);
        }
        if (strategyCollection != null) {
            return strategyCollection.cname;
        }
        return null;
    }

    public void update(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
        ALog.m356e(TAG, "update strategyTable with httpDns response", this.uniqueId, new Object[0]);
        try {
            if (!TextUtils.isEmpty(httpDnsResponse.clientIp) && !httpDnsResponse.clientIp.equalsIgnoreCase(this.clientIp)) {
                AnalysisFactory.getV3Instance().recordAppStatus("Client_IP", httpDnsResponse.clientIp);
            }
            this.clientIp = httpDnsResponse.clientIp;
            if (Inet64Util.isIPv4OnlyNetwork() && Utils.isIPV6Address(this.clientIp)) {
                Inet64Util.updateIpStackNetwork(3);
                ALog.m356e(TAG, "[IpStackOpt] ipv4->6：clientIp=" + this.clientIp, null, new Object[0]);
            }
            if (Inet64Util.isIPv6OnlyNetwork() && Utils.isIPV4Address(this.clientIp)) {
                Inet64Util.updateIpStackNetwork(3);
                ALog.m356e(TAG, "[IpStackOpt] ipv6->4：clientIp=" + this.clientIp, null, new Object[0]);
            }
            this.configVersion = httpDnsResponse.configVersion;
            updateDns(httpDnsResponse);
        } catch (Throwable th) {
            ALog.m355e(TAG, "fail to update strategyTable", this.uniqueId, th, new Object[0]);
        }
        this.isChanged = true;
        if (ALog.isPrintLog(1)) {
            StringBuilder sb = new StringBuilder("uniqueId : ");
            sb.append(this.uniqueId);
            sb.append("\n-------------------------domains:------------------------------------");
            ALog.m354d(TAG, sb.toString(), null, new Object[0]);
            synchronized (this.hostStrategyMap) {
                try {
                    for (Map.Entry<String, StrategyCollection> entry : this.hostStrategyMap.entrySet()) {
                        sb.setLength(0);
                        sb.append(entry.getKey());
                        sb.append(" = ");
                        sb.append(entry.getValue().toString());
                        ALog.m356e(TAG, sb.toString(), null, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    private void updateDns(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
        String str;
        String str2;
        StrategyResultParser.Dns[] dnsArr = httpDnsResponse.dns;
        String str3 = null;
        if (dnsArr == null) {
            ALog.m356e(TAG, "[strategy opt] updateDns, dns list is null!", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "uniqueId", this.uniqueId);
            return;
        }
        synchronized (this.hostStrategyMap) {
            int i = 0;
            while (i < dnsArr.length) {
                try {
                    StrategyResultParser.Dns dns = dnsArr[i];
                    if (dns == null || (str2 = dns.host) == null) {
                        str = null;
                        ALog.m356e(TAG, "[strategy opt] updateDns, dns or host is null!", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "uniqueId", this.uniqueId);
                    } else if (dns.clear) {
                        this.hostStrategyMap.remove(str2);
                        ALog.m356e(TAG, "[strategy opt] updateDns, dns.clear is true!", str3, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "uniqueId", this.uniqueId);
                        str = str3;
                    } else {
                        StrategyCollection strategyCollection = this.hostStrategyMap.get(str2);
                        StrategyCollection.StrategyTypeStat strategyTypeStat = strategyCollection == null ? new StrategyCollection.StrategyTypeStat(StrategyCollection.StrategyType.DEFAULT_STRATEGY) : strategyCollection.getExpireType(" queryByHost ", this.lastModified);
                        if (strategyCollection == null || (strategyTypeStat.strategyType != StrategyCollection.StrategyType.CANCEL_HARD_EXPIRY && strategyTypeStat.strategyValid == StrategyCollection.StrategyValid.INVALID)) {
                            long j = strategyCollection != null ? strategyCollection.ttl : 0L;
                            boolean z = strategyCollection == null;
                            StrategyCollection strategyCollection2 = new StrategyCollection(dns.host, j);
                            this.hostStrategyMap.put(dns.host, strategyCollection2);
                            ALog.m356e(TAG, "[cancel hard expiry] [strategy opt] updateDns, clear old strategy!", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "strategyType", strategyTypeStat.strategyType, "strategyValid", strategyTypeStat.strategyValid, "isScNull", Boolean.valueOf(z), "uniqueId", this.uniqueId);
                            strategyCollection = strategyCollection2;
                        }
                        strategyCollection.updateStrategy(dns, httpDnsResponse.accessPoint, httpDnsResponse.clientIp, strategyTypeStat);
                        this.lastModified = System.currentTimeMillis();
                        str = null;
                    }
                    i++;
                    str3 = str;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void sendAmdcRequest(String str) {
        sendAmdcRequest(false, str);
    }

    public void sendAmdcRequest(boolean z, String str) {
        TreeSet treeSet = new TreeSet();
        treeSet.add(str);
        sendAmdcRequest(z, treeSet);
    }

    public void sendAmdcRequest(String str, boolean z) {
        sendAmdcRequest(false, str, z);
    }

    public void sendAmdcRequest(boolean z, String str, boolean z2) {
        StrategyCollection strategyCollection;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.hostStrategyMap) {
            try {
                strategyCollection = this.hostStrategyMap.get(str);
                if (strategyCollection == null) {
                    ALog.m356e(TAG, "[strategy opt] sendAmdcRequest, sc null", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", this.uniqueId);
                    strategyCollection = new StrategyCollection(str);
                    this.hostStrategyMap.put(str, strategyCollection);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2 || strategyCollection.ttl == 0 || (strategyCollection.isExpired() && AmdcRuntimeInfo.getAmdcLimitLevel() == 0)) {
            sendAmdcRequest(z, str);
        }
    }

    public void sendAmdcRequest(Set<String> set) {
        sendAmdcRequest(false, set, HttpDispatcher.AmdcConditionType.DEFAULT_AMDC.ordinal(), false, false);
    }

    public void sendAmdcRequest(Set<String> set, int i, boolean z, boolean z2) {
        sendAmdcRequest(false, set, i, z, z2);
    }

    public void sendAmdcRequest(Set<String> set, boolean z, boolean z2) {
        sendAmdcRequest(false, set, HttpDispatcher.AmdcConditionType.DEFAULT_AMDC.ordinal(), z, z2);
    }

    private void sendAmdcRequest(boolean z, Set<String> set) {
        sendAmdcRequest(z, set, HttpDispatcher.AmdcConditionType.DEFAULT_AMDC.ordinal(), false, false);
    }

    private void sendAmdcRequest(boolean z, Set<String> set, int i, boolean z2, boolean z3) {
        int i2;
        int i3;
        int i4;
        int i5;
        StrategyCollection.StrategyTypeStat expireType;
        if (set == null || set.isEmpty()) {
            return;
        }
        if ((!z2 && GlobalAppRuntimeInfo.isAppBackground() && AppLifecycle.lastEnterBackgroundTime > 0) || !NetworkStatusHelper.isConnected()) {
            ALog.m356e(TAG, "[ap] app in background or no network, not allow send request", this.uniqueId, new Object[0]);
            return;
        }
        int amdcLimitLevel = AmdcRuntimeInfo.getAmdcLimitLevel();
        if (amdcLimitLevel == 3) {
            ALog.m356e(TAG, "[ap] level == 3, not allow send request", this.uniqueId, new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = AwcnConfig.isAmdcLimitEnable() && i == HttpDispatcher.AmdcConditionType.LAUNCH_AMDC.ordinal();
        synchronized (this.hostStrategyMap) {
            try {
                Iterator<String> it = set.iterator();
                int i6 = 0;
                int i7 = 0;
                while (it.hasNext()) {
                    StrategyCollection strategyCollection = this.hostStrategyMap.get(it.next());
                    if (z4) {
                        if (strategyCollection == null) {
                            expireType = new StrategyCollection.StrategyTypeStat(StrategyCollection.StrategyType.DEFAULT_STRATEGY);
                            i5 = amdcLimitLevel;
                        } else {
                            i5 = amdcLimitLevel;
                            expireType = strategyCollection.getExpireType(" queryByHost ", this.lastModified);
                        }
                        boolean z5 = AwcnConfig.isAmdcStrategyUpdateEnable() && expireType != null && expireType.strategyClear == StrategyCollection.StrategyClear.YES;
                        boolean z6 = (AwcnConfig.isAmdcStrategyUpdateEnable() || expireType == null || expireType.strategyValid != StrategyCollection.StrategyValid.INVALID) ? false : true;
                        if (strategyCollection == null || z5 || z6) {
                            i6++;
                        }
                        i7++;
                    } else {
                        i5 = amdcLimitLevel;
                    }
                    if (strategyCollection != null) {
                        if (!strategyCollection.isAllowUpdate(true)) {
                            it.remove();
                        } else {
                            strategyCollection.ttl = FRESH_TTL + jCurrentTimeMillis;
                        }
                    }
                    amdcLimitLevel = i5;
                }
                i2 = amdcLimitLevel;
                if (z4) {
                    i3 = (i6 == 0 || i7 == 0 || (((double) i6) * 1.0d) / ((double) i7) < AwcnConfig.getAmdcLimitRate()) ? 1 : 0;
                    ALog.m356e(TAG, "sendAmdcRequest cacheFlag=" + i3, this.uniqueId, "noCacheCount", Integer.valueOf(i6), "sumCount", Integer.valueOf(i7));
                } else {
                    i3 = -1;
                }
                i4 = i3;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == 0) {
            fillUpdateHosts(set);
        }
        HttpDispatcher.getInstance().sendAmdcRequest(z, set, this.configVersion, i, z2, z3, i4);
    }

    private void fillUpdateHosts(Set<String> set) {
        TreeSet<StrategyCollection> treeSet = new TreeSet(comparator);
        synchronized (this.hostStrategyMap) {
            treeSet.addAll(this.hostStrategyMap.values());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (StrategyCollection strategyCollection : treeSet) {
            if (!strategyCollection.isExpired() || set.size() >= 40) {
                return;
            }
            if (strategyCollection.isAllowUpdate(false)) {
                strategyCollection.ttl = FRESH_TTL + jCurrentTimeMillis;
                set.add(strategyCollection.host);
            }
        }
    }

    private void checkInitHost() {
        TreeSet treeSet;
        try {
            if (HttpDispatcher.getInstance().isInitHostsChanged(this.uniqueId)) {
                synchronized (this.hostStrategyMap) {
                    try {
                        treeSet = null;
                        for (String str : HttpDispatcher.getInstance().getInitHosts()) {
                            if (!this.hostStrategyMap.containsKey(str)) {
                                ALog.m356e(TAG, "[strategy opt] initStrategy, new sc", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", this.uniqueId);
                                this.hostStrategyMap.put(str, new StrategyCollection(str));
                                if (treeSet == null) {
                                    treeSet = new TreeSet();
                                }
                                treeSet.add(str);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (treeSet != null) {
                    sendAmdcRequest(treeSet);
                }
            }
        } catch (Exception e) {
            ALog.m355e(TAG, "checkInitHost failed", this.uniqueId, e, new Object[0]);
        }
    }

    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        StrategyCollection strategyCollection;
        if (ALog.isPrintLog(1)) {
            ALog.m354d(TAG, "[notifyConnEvent]", null, "Host", str, "IConnStrategy", iConnStrategy, "ConnEvent", connEvent);
        }
        synchronized (this.hostStrategyMap) {
            strategyCollection = this.hostStrategyMap.get(str);
        }
        if (strategyCollection != null) {
            ConnType connTypeValueOf = ConnType.valueOf(iConnStrategy.getProtocol());
            if (!GlobalAppRuntimeInfo.isAppBackground() || connTypeValueOf == null || !connTypeValueOf.isHTTP3() || connEvent.isSuccess) {
                strategyCollection.notifyConnEvent(iConnStrategy, connEvent);
            }
        }
    }
}
