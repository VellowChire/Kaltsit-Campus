package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.AmdcResultStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyCollection;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class StrategyEntity implements Serializable, Parcelable {
    public static final Parcelable.Creator<StrategyEntity> CREATOR = new Parcelable.Creator<StrategyEntity>() { // from class: anet.channel.strategy.StrategyEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyEntity createFromParcel(Parcel parcel) {
            return new StrategyEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyEntity[] newArray(int i) {
            return new StrategyEntity[i];
        }
    };
    private static final String TAG = "awcn.StrategyEntity";
    private static final long serialVersionUID = 5740869364580937958L;
    private transient AmdcResultStat amdcResultStat;
    private boolean containsStaticIp;
    private transient Comparator<IPConnStrategy> defaultComparator;
    private Map<Integer, ConnHistoryItem> historyItemMap;
    private List<IPConnStrategy> ipStrategyList;
    protected transient boolean isChanged;

    public interface Predicate<T> {
        boolean apply(T t);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StrategyEntity() {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.isChanged = false;
    }

    public StrategyEntity(List<IPConnStrategy> list) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.isChanged = false;
        this.ipStrategyList = list;
    }

    public StrategyEntity(List<IPConnStrategy> list, Map<Integer, ConnHistoryItem> map, boolean z) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.isChanged = false;
        this.ipStrategyList = list;
        this.historyItemMap = map;
        this.containsStaticIp = z;
    }

    public StrategyEntity(Parcel parcel) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.amdcResultStat = new AmdcResultStat();
        this.isChanged = false;
        int i = parcel.readInt();
        if (i == 1) {
            parcel.readList(this.ipStrategyList, IPConnStrategy.class.getClassLoader());
            parcel.readMap(this.historyItemMap, ConnHistoryItem.class.getClassLoader());
            this.containsStaticIp = parcel.readInt() == 1;
        } else {
            throw new IllegalArgumentException("StrategyEntity Unsupported Parcelable version: " + i);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeList(this.ipStrategyList);
        parcel.writeMap(this.historyItemMap);
        parcel.writeInt(this.containsStaticIp ? 1 : 0);
    }

    public synchronized boolean clearStrategy(StrategyList strategyList) {
        ALog.m356e(TAG, "[channel process] clearStrategy", null, new Object[0]);
        this.isChanged = false;
        synchronized (this.ipStrategyList) {
            try {
                Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    IPConnStrategy next = it.next();
                    ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(next.getUniqueId()));
                    if (connHistoryItem != null) {
                        if (connHistoryItem.isUsed() && (!connHistoryItem.isUsed() || connHistoryItem.isExpireStrategy())) {
                            it.remove();
                            this.historyItemMap.remove(Integer.valueOf(next.getUniqueId()));
                            this.isChanged = true;
                            if (strategyList != null) {
                                strategyList.clearIpStrategyList(next);
                            }
                            ALog.m356e(TAG, "[channel process] clearIpStrategyList 2，remove ipStrategy=" + next.toString(), null, new Object[0]);
                        }
                        i++;
                        if (i > 2) {
                            it.remove();
                            this.historyItemMap.remove(Integer.valueOf(next.getUniqueId()));
                            this.isChanged = true;
                            if (strategyList != null) {
                                strategyList.clearIpStrategyList(next);
                            }
                            ALog.m356e(TAG, "[channel process] clearIpStrategyList 1，remove ipStrategy=" + next.toString(), null, new Object[0]);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.isChanged;
    }

    public void checkInit() {
        if (this.ipStrategyList == null) {
            this.ipStrategyList = new ArrayList();
        }
        if (this.historyItemMap == null) {
            this.historyItemMap = new SerialLruCache(40);
        }
        Iterator<Map.Entry<Integer, ConnHistoryItem>> it = this.historyItemMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().isExpire()) {
                it.remove();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        Collections.sort(this.ipStrategyList, getDefaultComparator());
    }

    public String toString() {
        return new ArrayList(this.ipStrategyList).toString();
    }

    public List<IConnStrategy> getStrategyList() {
        return getStrategyList("", false, "", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<IConnStrategy> getStrategyList(String str, boolean z, String str2, StrategyCollection.StrategyTypeStat strategyTypeStat) {
        Map<Integer, ConnHistoryItem> map;
        ConnHistoryItem connHistoryItem;
        boolean z2;
        if (this.ipStrategyList.isEmpty()) {
            ALog.m356e(TAG, "[strategy opt] getStrategyList, ipStrategyList null", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", str2);
            return Collections.EMPTY_LIST;
        }
        Collections.sort(this.ipStrategyList, getDefaultComparator());
        ALog.m356e(TAG, "[Ipv6_H3] [getStrategyList] sort end!! host=" + str, null, "ipStrategyList", this.ipStrategyList, "uniqueId", str2);
        LinkedList linkedList = null;
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            ConnHistoryItem connHistoryItem2 = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            if (AwcnConfig.isWifiUnavailableUseCellOptOpened()) {
                if (z && NetworkStatusHelper.getStatus().isWifi() && connHistoryItem2 != null && (map = connHistoryItem2.forceCellHistoryItemMap) != null && (connHistoryItem = map.get(Integer.valueOf(iPConnStrategy.getUniqueId()))) != null && connHistoryItem.shouldBan()) {
                    ALog.m356e(TAG, "strategy ban! forceCellHistoryItem ", null, "strategy", iPConnStrategy, "host", str);
                } else {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    LinkedList linkedList2 = linkedList;
                    z2 = strategyTypeStat == null && strategyTypeStat.strategyType == StrategyCollection.StrategyType.CANCEL_HARD_EXPIRY;
                    if ((!z2 || AwcnConfig.isAmdcStrategyUpdateEnable()) && strategyTypeStat != null && strategyTypeStat.strategyValid == StrategyCollection.StrategyValid.INVALID) {
                        if (iPConnStrategy.commonInfo == null) {
                            iPConnStrategy.commonInfo = new HashMap();
                        }
                        iPConnStrategy.commonInfo.put("isStrategyInvalid", "true");
                        ALog.m356e(TAG, "[cancel hard expiry] [strategy opt] [getStrategyList!] add strategyValid is INVALID! ", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "ipConnStrategy", iPConnStrategy, "isCancelHardExpiry", Boolean.valueOf(z2));
                    }
                    linkedList2.add(iPConnStrategy);
                    linkedList = linkedList2;
                }
            } else if (connHistoryItem2 != null && connHistoryItem2.shouldBan()) {
                ALog.m356e(TAG, "strategy ban!", null, "strategy", iPConnStrategy, "host", str);
            } else {
                if (linkedList == null) {
                }
                LinkedList linkedList22 = linkedList;
                if (strategyTypeStat == null) {
                    if (!z2) {
                        if (iPConnStrategy.commonInfo == null) {
                        }
                        iPConnStrategy.commonInfo.put("isStrategyInvalid", "true");
                        ALog.m356e(TAG, "[cancel hard expiry] [strategy opt] [getStrategyList!] add strategyValid is INVALID! ", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "ipConnStrategy", iPConnStrategy, "isCancelHardExpiry", Boolean.valueOf(z2));
                        linkedList22.add(iPConnStrategy);
                        linkedList = linkedList22;
                    } else {
                        if (iPConnStrategy.commonInfo == null) {
                        }
                        iPConnStrategy.commonInfo.put("isStrategyInvalid", "true");
                        ALog.m356e(TAG, "[cancel hard expiry] [strategy opt] [getStrategyList!] add strategyValid is INVALID! ", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "ipConnStrategy", iPConnStrategy, "isCancelHardExpiry", Boolean.valueOf(z2));
                        linkedList22.add(iPConnStrategy);
                        linkedList = linkedList22;
                    }
                }
            }
        }
        return linkedList == null ? Collections.EMPTY_LIST : linkedList;
    }

    public void update(StrategyResultParser.Dns dns, String str, String str2) {
        int i;
        String str3;
        Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
        while (it.hasNext()) {
            it.next().isToRemove = true;
        }
        ALog.m356e(TAG, "[strategy opt] update ipStrategyList, isToRemove!", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "ipStrategyList", this.ipStrategyList);
        this.amdcResultStat = new AmdcResultStat();
        int i2 = 0;
        while (true) {
            StrategyResultParser.Server[] serverArr = dns.servers;
            if (i2 >= serverArr.length) {
                break;
            }
            StrategyResultParser.Server server = serverArr[i2];
            boolean z = server.isStaticBgp;
            StrategyResultParser.Channel[] channelArr = server.channels;
            StrategyResultParser.ProxyServer[] proxyServerArr = server.proxies;
            if (channelArr != null && channelArr.length != 0) {
                int length = channelArr.length;
                int i3 = 0;
                while (i3 < length) {
                    StrategyResultParser.Channel channel = channelArr[i3];
                    StrategyResultParser.ChannelAttribute[] channelAttributeArr = channel.attributes;
                    String[] strArr = channel.ips;
                    if (channelAttributeArr != null && channelAttributeArr.length != 0 && strArr != null && strArr.length != 0) {
                        for (StrategyResultParser.ChannelAttribute channelAttribute : channelAttributeArr) {
                            channelAttribute.unit = dns.unit;
                            channelAttribute.accessPoint = str;
                            channelAttribute.clientIp = str2;
                            int length2 = strArr.length;
                            int i4 = 0;
                            while (i4 < length2) {
                                handleUpdate(strArr[i4], !z ? 1 : 0, channelAttribute, proxyServerArr);
                                i4++;
                                length2 = length2;
                                channelArr = channelArr;
                            }
                        }
                    }
                    i3++;
                    channelArr = channelArr;
                }
                if (z) {
                    this.containsStaticIp = true;
                }
            }
            i2++;
        }
        ListIterator<IPConnStrategy> listIterator = this.ipStrategyList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().isToRemove) {
                listIterator.remove();
            }
        }
        try {
            Collections.sort(this.ipStrategyList, getDefaultComparator());
            ALog.m356e(TAG, "[strategy opt] update ipStrategyList! ", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "ipStrategyList", this.ipStrategyList);
            i = 0;
            str3 = null;
        } catch (Exception e) {
            this.amdcResultStat.code = -100;
            i = 0;
            str3 = null;
            ALog.m355e(TAG, "strategy sort error!", null, e, new Object[0]);
        }
        AmdcResultStat amdcResultStat = this.amdcResultStat;
        amdcResultStat.host = dns.host;
        amdcResultStat.trace = TAG;
        ALog.m354d(TAG, amdcResultStat.toString(), str3, new Object[i]);
        AppMonitor.getInstance().commitStat(this.amdcResultStat);
    }

    private void handleUpdate(final String str, int i, final StrategyResultParser.ChannelAttribute channelAttribute, StrategyResultParser.ProxyServer[] proxyServerArr) {
        final ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(channelAttribute);
        final List<ProxyStrategy> listConvertProxyStrategy = convertProxyStrategy(proxyServerArr);
        int iFind = find(this.ipStrategyList, new Predicate<IPConnStrategy>() { // from class: anet.channel.strategy.StrategyEntity.2
            @Override // anet.channel.strategy.StrategyEntity.Predicate
            public boolean apply(IPConnStrategy iPConnStrategy) {
                boolean z = iPConnStrategy.getPort() == channelAttribute.port && iPConnStrategy.getIp().equals(str) && iPConnStrategy.protocol.equals(connProtocolValueOf);
                if (iPConnStrategy.proxyStrategies == null || iPConnStrategy.proxyStrategies.isEmpty()) {
                    if (!z) {
                        return false;
                    }
                    List list = listConvertProxyStrategy;
                    if (list != null && !list.isEmpty()) {
                        return false;
                    }
                } else if (!z || !iPConnStrategy.proxyStrategies.equals(listConvertProxyStrategy)) {
                    return false;
                }
                return iPConnStrategy.supportMultiPath == iPConnStrategy.supportMultiPath;
            }
        });
        if (iFind != -1) {
            IPConnStrategy iPConnStrategy = this.ipStrategyList.get(iFind);
            iPConnStrategy.cto = channelAttribute.cto;
            iPConnStrategy.rto = channelAttribute.rto;
            iPConnStrategy.heartbeat = channelAttribute.heartbeat;
            iPConnStrategy.ipType = i;
            iPConnStrategy.ipSource = 0;
            iPConnStrategy.isToRemove = false;
            iPConnStrategy.proxyStrategies = listConvertProxyStrategy;
            iPConnStrategy.supportMultiPath = channelAttribute.supportMultiPath;
            iPConnStrategy.unit = channelAttribute.unit;
            iPConnStrategy.accessPoint = channelAttribute.accessPoint;
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
            if (iPConnStrategy.commonInfo != null) {
                iPConnStrategy.commonInfo.remove("isStrategyInvalid");
                return;
            }
            return;
        }
        IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(str, channelAttribute);
        if (iPConnStrategyCreate != null) {
            iPConnStrategyCreate.ipType = i;
            iPConnStrategyCreate.ipSource = 0;
            iPConnStrategyCreate.proxyStrategies = listConvertProxyStrategy;
            iPConnStrategyCreate.supportMultiPath = channelAttribute.supportMultiPath;
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategyCreate.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategyCreate.getUniqueId()), new ConnHistoryItem());
            }
            iPConnStrategyCreate.unit = channelAttribute.unit;
            iPConnStrategyCreate.accessPoint = channelAttribute.accessPoint;
            this.ipStrategyList.add(iPConnStrategyCreate);
        }
        if (Utils.isIPV6Address(str)) {
            this.amdcResultStat.isContainIpv6 = true;
        }
        if ("http3".equals(connProtocolValueOf.protocol) || "http3plain".equals(connProtocolValueOf.protocol)) {
            this.amdcResultStat.isContainHttp3 = true;
        }
    }

    private List<ProxyStrategy> convertProxyStrategy(StrategyResultParser.ProxyServer[] proxyServerArr) {
        StrategyResultParser.ProxyServer[] proxyServerArr2 = proxyServerArr;
        if (proxyServerArr2 == null || proxyServerArr2.length <= 0) {
            return Collections.EMPTY_LIST;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = proxyServerArr2.length;
            int i = 0;
            while (i < length) {
                StrategyResultParser.Channel[] channelArr = proxyServerArr2[i].proxyChannel;
                if (channelArr != null && channelArr.length > 0) {
                    for (StrategyResultParser.Channel channel : channelArr) {
                        String[] strArr = channel.ips;
                        StrategyResultParser.ChannelAttribute[] channelAttributeArr = channel.attributes;
                        if (channelAttributeArr != null && channelAttributeArr.length != 0 && strArr != null && strArr.length != 0) {
                            for (StrategyResultParser.ChannelAttribute channelAttribute : channelAttributeArr) {
                                if (channelAttribute != null && !TextUtils.isEmpty(channelAttribute.protocol)) {
                                    for (String str : strArr) {
                                        if (!TextUtils.isEmpty(str)) {
                                            arrayList.add(ProxyStrategy.create(str, channelAttribute.port, channelAttribute.protocol));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i++;
                proxyServerArr2 = proxyServerArr;
            }
            return arrayList;
        } catch (Exception unused) {
            ALog.m356e(TAG, "[convertProxyStrategy]error", null, new Object[0]);
            return Collections.EMPTY_LIST;
        }
    }

    public boolean shouldRefresh() {
        boolean z;
        boolean z2 = true;
        loop0: while (true) {
            z = z2;
            for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
                if (!this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).latestFail()) {
                    if (iPConnStrategy.ipType == 0) {
                        break;
                    }
                    z = false;
                }
            }
            z2 = false;
        }
        return (this.containsStaticIp && z2) || z;
    }

    public void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        try {
            if (!(iConnStrategy instanceof IPConnStrategy) || this.ipStrategyList.indexOf(iConnStrategy) == -1) {
                return;
            }
            IPConnStrategy iPConnStrategy = (IPConnStrategy) iConnStrategy;
            if (connEvent.isTunnel && connEvent.useProxyStrategy != null) {
                ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
                if (connHistoryItem.proxyHistoryItemMap == null) {
                    connHistoryItem.proxyHistoryItemMap = new SerialLruCache(5);
                }
                connEvent.useProxyStrategy.status = connEvent.isSuccess ? 1 : 0;
                connEvent.useProxyStrategy.connHistoryItem.update(connEvent.isSuccess);
                ConnHistoryItem connHistoryItem2 = connHistoryItem.proxyHistoryItemMap.get(Integer.valueOf(connEvent.useProxyStrategy.hashCode()));
                synchronized (connHistoryItem.proxyHistoryItemMap) {
                    if (connHistoryItem2 == null) {
                        try {
                            connHistoryItem.proxyHistoryItemMap.put(Integer.valueOf(connEvent.useProxyStrategy.hashCode()), connEvent.useProxyStrategy.connHistoryItem);
                        } finally {
                        }
                    }
                }
                ALog.m356e(TAG, "[tunnel_opt]", null, "useProxyStrategy", connEvent.useProxyStrategy, "isSuccess", Boolean.valueOf(connEvent.isSuccess));
            } else if (AwcnConfig.isWifiUnavailableUseCellOptOpened() && connEvent.isForceCell) {
                updateForceCellHistoryItem(iPConnStrategy, connEvent);
            } else {
                iPConnStrategy.status = connEvent.isSuccess ? 1 : 0;
                this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).update(connEvent.isSuccess);
                ALog.m356e(TAG, "[tunnel_opt]", null, "ipConnStrategy", iPConnStrategy, "isSuccess", Boolean.valueOf(connEvent.isSuccess));
            }
            updateFgHistoryItem(iPConnStrategy, connEvent);
            Collections.sort(this.ipStrategyList, getDefaultComparator());
        } catch (Exception unused) {
        }
    }

    private void updateFgHistoryItem(IPConnStrategy iPConnStrategy, ConnEvent connEvent) {
        Map<Integer, ConnHistoryItem> map;
        if (!AwcnConfig.isReplaceStrategyOpened() || GlobalAppRuntimeInfo.isAppBackground()) {
            ALog.m356e(TAG, "[fg strategy opt] not allow updateFgHistoryItem!", null, "isReplaceStrategyOpened", Boolean.valueOf(AwcnConfig.isReplaceStrategyOpened()), "isAppBackground", Boolean.valueOf(GlobalAppRuntimeInfo.isAppBackground()));
            return;
        }
        if (iPConnStrategy == null || connEvent == null || (map = this.historyItemMap) == null) {
            ALog.m356e(TAG, "[fg strategy opt] updateFgHistoryItem fail!", null, new Object[0]);
            return;
        }
        ConnHistoryItem connHistoryItem = map.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
        if (connHistoryItem == null) {
            connHistoryItem = new ConnHistoryItem();
        }
        if (connHistoryItem.fgHistoryItemMap == null) {
            connHistoryItem.fgHistoryItemMap = new SerialLruCache(5);
        }
        synchronized (connHistoryItem.fgHistoryItemMap) {
            try {
                if (connHistoryItem.fgHistoryItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())) == null) {
                    ConnHistoryItem connHistoryItem2 = new ConnHistoryItem();
                    connHistoryItem2.update(connEvent.isSuccess);
                    connHistoryItem.fgHistoryItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), connHistoryItem2);
                } else {
                    connHistoryItem.fgHistoryItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).update(connEvent.isSuccess);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ALog.m356e(TAG, "[fg strategy opt] ", null, "isSuccess", Boolean.valueOf(connEvent.isSuccess));
    }

    private void updateForceCellHistoryItem(IPConnStrategy iPConnStrategy, ConnEvent connEvent) {
        if (iPConnStrategy == null || connEvent == null) {
            ALog.m356e(TAG, "[wifi fg detect opt] updateForceCellHistoryItem fail!", null, new Object[0]);
            return;
        }
        ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
        if (connHistoryItem.forceCellHistoryItemMap == null) {
            connHistoryItem.forceCellHistoryItemMap = new SerialLruCache(5);
        }
        if (connHistoryItem.forceCellHistoryItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())) == null) {
            synchronized (connHistoryItem.forceCellHistoryItemMap) {
                ConnHistoryItem connHistoryItem2 = new ConnHistoryItem();
                connHistoryItem2.update(connEvent.isSuccess);
                connHistoryItem.forceCellHistoryItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), connHistoryItem2);
            }
        } else {
            connHistoryItem.forceCellHistoryItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).update(connEvent.isSuccess);
        }
        ALog.m356e(TAG, "[wifi fg detect opt] ", null, "isForceCell", Boolean.valueOf(connEvent.isForceCell), "isSuccess", Boolean.valueOf(connEvent.isSuccess));
    }

    public Comparator getDefaultComparator() {
        if (this.defaultComparator == null) {
            this.defaultComparator = new Comparator<IPConnStrategy>() { // from class: anet.channel.strategy.StrategyEntity.3
                @Override // java.util.Comparator
                public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
                    ConnHistoryItem connHistoryItem = (ConnHistoryItem) StrategyEntity.this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
                    ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) StrategyEntity.this.historyItemMap.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
                    if (connHistoryItem == null) {
                        connHistoryItem = new ConnHistoryItem();
                        StrategyEntity.this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), connHistoryItem);
                    }
                    if (connHistoryItem2 == null) {
                        connHistoryItem2 = new ConnHistoryItem();
                        StrategyEntity.this.historyItemMap.put(Integer.valueOf(iPConnStrategy2.getUniqueId()), connHistoryItem2);
                    }
                    if (AwcnConfig.isReplaceStrategyOpened()) {
                        int iCountFail = connHistoryItem.countFail();
                        int iCountFail2 = connHistoryItem2.countFail();
                        if (!GlobalAppRuntimeInfo.isAppBackground()) {
                            Map serialLruCache = connHistoryItem.fgHistoryItemMap;
                            Map serialLruCache2 = connHistoryItem2.fgHistoryItemMap;
                            if (serialLruCache == null) {
                                serialLruCache = new SerialLruCache(5);
                            }
                            if (serialLruCache2 == null) {
                                serialLruCache2 = new SerialLruCache(5);
                            }
                            ConnHistoryItem connHistoryItem3 = (ConnHistoryItem) serialLruCache.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
                            ConnHistoryItem connHistoryItem4 = (ConnHistoryItem) serialLruCache2.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
                            if (connHistoryItem3 == null) {
                                connHistoryItem3 = new ConnHistoryItem();
                                serialLruCache.put(Integer.valueOf(iPConnStrategy.getUniqueId()), connHistoryItem3);
                            }
                            if (connHistoryItem4 == null) {
                                connHistoryItem4 = new ConnHistoryItem();
                                serialLruCache2.put(Integer.valueOf(iPConnStrategy2.getUniqueId()), connHistoryItem4);
                            }
                            int iCountFail3 = connHistoryItem3.countFail();
                            int iCountFail4 = connHistoryItem4.countFail();
                            ALog.m356e(StrategyEntity.TAG, "[bg strategy opt][getDefaultComparator]", null, "t1", iPConnStrategy.toString() + "_sum1= " + iCountFail + " _fg1= " + iCountFail3, "t2", iPConnStrategy2.toString() + "_sum2= " + iCountFail2 + "_fg2= " + iCountFail4);
                            iCountFail = iCountFail3;
                            iCountFail2 = iCountFail4;
                        }
                        if (iCountFail2 > iCountFail) {
                            ALog.m356e(StrategyEntity.TAG, "[Ipv6_H3] [getDefaultComparator]", null, "t1", iPConnStrategy.toString() + "_" + iCountFail, "t2", iPConnStrategy2.toString() + "_" + iCountFail2);
                            return -1;
                        }
                    } else {
                        int iCountFail5 = connHistoryItem.countFail();
                        int iCountFail6 = connHistoryItem2.countFail();
                        if (iCountFail6 > iCountFail5) {
                            ALog.m356e(StrategyEntity.TAG, "[Ipv6_H3] [getDefaultComparator]", null, "t1", iPConnStrategy.toString() + "_" + iCountFail5, "t2", iPConnStrategy2.toString() + "_" + iCountFail6);
                            return -1;
                        }
                    }
                    if (Inet64Util.getStackType() == 3 && Utils.isIPV4Address(iPConnStrategy2.getIp()) && Utils.isIPV6Address(iPConnStrategy.getIp())) {
                        return -1;
                    }
                    if (!Inet64Util.isHttp3(iPConnStrategy2) && Inet64Util.isHttp3(iPConnStrategy)) {
                        return -1;
                    }
                    if (iPConnStrategy2.ipType == 1 && iPConnStrategy.ipType == 0) {
                        return -1;
                    }
                    return (!Inet64Util.isHttp(iPConnStrategy2) || Inet64Util.isHttp(iPConnStrategy)) ? 0 : -1;
                }
            };
        }
        return this.defaultComparator;
    }

    private static <T> int find(Collection<T> collection, Predicate<T> predicate) {
        if (collection == null) {
            return -1;
        }
        Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext() && !predicate.apply(it.next())) {
            i++;
        }
        if (i == collection.size()) {
            return -1;
        }
        return i;
    }

    public List<IPConnStrategy> getIpStrategyList() {
        return this.ipStrategyList;
    }

    public Map<Integer, ConnHistoryItem> getHistoryItemMap() {
        return this.historyItemMap;
    }

    public boolean isContainsStaticIp() {
        return this.containsStaticIp;
    }
}
