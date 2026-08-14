package anet.channel.strategy;

import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.HttpStrategyDetector;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.statist.StrategyFileStatistic;
import anet.channel.statist.StrategyStatObject;
import anet.channel.statist.StrategyStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.AmdcThreadPoolExecutor;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.StringUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.anythink.core.common.p115b.C4541e;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class StrategyInfoHolder implements NetworkStatusHelper.INetworkStatusChangeListener, NetworkStatusHelper.IVpnProxyStatusChangeListener, AppLifecycle.AppLifecycleListener {
    public volatile NetworkStatusHelper.NetworkStatus currentNetworkStatus;
    public String defaultUniqueId;
    public static String NEW_CONFIG_FILE = "NewStrategyConfig_version_" + Build.VERSION.SDK_INT;
    public static Map<String, String> strategyClientIpMap = null;
    public static volatile AtomicLong lastSendAmdcTime = new AtomicLong(-1);
    public Map<String, StrategyTable> strategyTableMap = new LruStrategyMap();
    public volatile StrategyConfig strategyConfig = null;
    public final LocalDnsStrategyTable localDnsStrategyTable = new LocalDnsStrategyTable();
    public final StrategyTable unknownStrategyTable = new StrategyTable("Unknown");
    public final Set<String> loadingFiles = new HashSet();
    public volatile String uniqueId = "";
    public volatile boolean isSendAMDCEnable = false;

    public static StrategyInfoHolder newInstance() {
        return new StrategyInfoHolder();
    }

    public StrategyInfoHolder() {
        try {
            init();
            restore();
        } finally {
            try {
            } finally {
            }
        }
    }

    public void clear() {
        NetworkStatusHelper.removeStatusChangeListener(this);
        NetworkStatusHelper.unregisterVpnProxyStatusListener(this);
    }

    public final void init() {
        NetworkStatusHelper.addStatusChangeListener(this);
        NetworkStatusHelper.registerVpnProxyStatusListener(this);
        AppLifecycle.registerLifecycleListener(this);
        this.currentNetworkStatus = NetworkStatusHelper.getStatus();
        if (AwcnConfig.isVpnOptOpened()) {
            StringBuilder sb = new StringBuilder(NetworkStatusHelper.getMcc() + "WIFI.");
            sb.append(GlobalAppRuntimeInfo.getUtdid());
            this.defaultUniqueId = sb.toString();
            return;
        }
        this.defaultUniqueId = "WIFI$" + GlobalAppRuntimeInfo.getUtdid();
    }

    public final void checkInit() {
        synchronized (this.strategyTableMap) {
            try {
                Iterator<Map.Entry<String, StrategyTable>> it = this.strategyTableMap.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().checkInit();
                }
            } finally {
            }
        }
        synchronized (this) {
            try {
                if (this.strategyConfig == null) {
                    StrategyConfig strategyConfig = new StrategyConfig();
                    strategyConfig.checkInit();
                    strategyConfig.setHolder(this);
                    this.strategyConfig = strategyConfig;
                }
            } finally {
            }
        }
    }

    public final void restore() {
        ALog.m357i("awcn.StrategyInfoHolder", "restore", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
        final StrategyFileStatistic strategyFileStatistic = new StrategyFileStatistic(1, zIsAmdcParcelableEnable);
        if (!AwcnConfig.isAsyncLoadStrategyEnable()) {
            this.strategyConfig = zIsAmdcParcelableEnable ? createStrategyConfig(NEW_CONFIG_FILE, null) : (StrategyConfig) StrategySerializeHelper.restore("StrategyConfig", null);
            if (this.strategyConfig != null) {
                this.strategyConfig.checkInit();
                this.strategyConfig.setHolder(this);
            }
            loadUniqueId();
            String str = this.uniqueId;
            if (!TextUtils.isEmpty(str)) {
                ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] restore loadFile 1, filename= " + str, null, new Object[0]);
                loadFile(str, true);
            }
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AmdcThreadPoolExecutor.submitTask(new Runnable() { // from class: anet.channel.strategy.StrategyInfoHolder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ALog.m357i("awcn.StrategyInfoHolder", "start loading strategy files", null, new Object[0]);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (AwcnConfig.isAsyncLoadStrategyEnable()) {
                        ALog.m357i("awcn.StrategyInfoHolder", "load strategy async", null, new Object[0]);
                        StrategyConfig strategyConfigCreateStrategyConfig = zIsAmdcParcelableEnable ? StrategyInfoHolder.this.createStrategyConfig(StrategyInfoHolder.NEW_CONFIG_FILE, null) : (StrategyConfig) StrategySerializeHelper.restore("StrategyConfig", null);
                        if (strategyConfigCreateStrategyConfig != null) {
                            strategyConfigCreateStrategyConfig.checkInit();
                            strategyConfigCreateStrategyConfig.setHolder(StrategyInfoHolder.this);
                            synchronized (StrategyInfoHolder.this) {
                                StrategyInfoHolder.this.strategyConfig = strategyConfigCreateStrategyConfig;
                            }
                        }
                        StrategyInfoHolder.this.loadUniqueId();
                        String str2 = StrategyInfoHolder.this.uniqueId;
                        if (!TextUtils.isEmpty(str2)) {
                            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] restore loadFile 2, filename= " + str2, null, new Object[0]);
                            StrategyInfoHolder.this.loadFile(str2, true);
                        }
                    }
                    File[] sortedFiles = StrategySerializeHelper.getSortedFiles();
                    if (sortedFiles == null) {
                        return;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < sortedFiles.length && i < 2; i2++) {
                        File file = sortedFiles[i2];
                        if (!file.isDirectory()) {
                            String name = file.getName();
                            String str3 = zIsAmdcParcelableEnable ? StrategyInfoHolder.NEW_CONFIG_FILE : "StrategyConfig";
                            if (!name.equals(StrategyInfoHolder.this.uniqueId) && !name.startsWith(str3)) {
                                ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] restore loadFile 3, filename= " + name, null, new Object[0]);
                                StrategyInfoHolder.this.loadFile(name, false);
                                i++;
                            }
                        }
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    StrategyFileStatistic strategyFileStatistic2 = strategyFileStatistic;
                    long j = jCurrentTimeMillis2;
                    if (j >= 0 && j < LongCompanionObject.MAX_VALUE) {
                        jCurrentTimeMillis4 += j;
                    }
                    strategyFileStatistic2.costTime = jCurrentTimeMillis4;
                    AppMonitor.getInstance().commitStat(strategyFileStatistic);
                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] end loading strategy files", null, "sfc", strategyFileStatistic.toString());
                } catch (Throwable th) {
                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] restore fail!", null, C4541e.f11120a, th);
                }
            }
        });
    }

    public void loadFile(String str, boolean z) {
        StrategyStatObject strategyStatObject;
        synchronized (this.loadingFiles) {
            if (!this.loadingFiles.contains(str)) {
                this.loadingFiles.add(str);
                boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
                if (z) {
                    strategyStatObject = new StrategyStatObject(0);
                    strategyStatObject.strategyType = zIsAmdcParcelableEnable ? 1 : 0;
                    strategyStatObject.readStrategyFileId = str;
                } else {
                    strategyStatObject = null;
                }
                StrategyTable strategyTableCreateStrategyTable = zIsAmdcParcelableEnable ? createStrategyTable(str, strategyStatObject) : (StrategyTable) StrategySerializeHelper.restore(str, strategyStatObject);
                if (strategyTableCreateStrategyTable != null) {
                    strategyTableCreateStrategyTable.checkInit();
                    strategyTableCreateStrategyTable.parseStrategyData();
                    synchronized (this.strategyTableMap) {
                        ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] FILEIO loadFile uniqueId:" + strategyTableCreateStrategyTable.uniqueId, null, new Object[0]);
                        this.strategyTableMap.put(strategyTableCreateStrategyTable.uniqueId, strategyTableCreateStrategyTable);
                    }
                }
                synchronized (this.loadingFiles) {
                    this.loadingFiles.remove(str);
                }
                if (z) {
                    strategyStatObject.isSucceed = strategyTableCreateStrategyTable != null ? 1 : 0;
                    AppMonitor.getInstance().commitStat(strategyStatObject);
                    return;
                }
                return;
            }
            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] FILEIO loadFile contains(filename)", null, new Object[0]);
        }
    }

    public StrategyConfig createStrategyConfig(String str, StrategyStatObject strategyStatObject) {
        Parcel parcelRestoreParcelable;
        StrategyConfig strategyConfigCreateFromParcel = null;
        try {
            parcelRestoreParcelable = StrategySerializeHelper.restoreParcelable(str, strategyStatObject);
            if (parcelRestoreParcelable != null) {
                try {
                    strategyConfigCreateFromParcel = StrategyConfig.CREATOR.createFromParcel(parcelRestoreParcelable);
                } catch (Throwable th) {
                    th = th;
                    if (strategyStatObject != null) {
                        try {
                            strategyStatObject.appendErrorTrace("createStrategyConfig", th);
                        } catch (Throwable th2) {
                            if (parcelRestoreParcelable != null) {
                                parcelRestoreParcelable.recycle();
                            }
                            throw th2;
                        }
                    }
                    ALog.m356e("awcn.StrategyInfoHolder", "[new][amdc_file] createStrategyConfig fail.", null, "error", th);
                    if (parcelRestoreParcelable != null) {
                    }
                    return strategyConfigCreateFromParcel;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            parcelRestoreParcelable = null;
        }
        if (parcelRestoreParcelable != null) {
            parcelRestoreParcelable.recycle();
        }
        return strategyConfigCreateFromParcel;
    }

    public StrategyTable createStrategyTable(String str, StrategyStatObject strategyStatObject) {
        Parcel parcelRestoreParcelable;
        StrategyTable strategyTableCreateFromParcel = null;
        try {
            parcelRestoreParcelable = StrategySerializeHelper.restoreParcelable(str, strategyStatObject);
            if (parcelRestoreParcelable != null) {
                try {
                    strategyTableCreateFromParcel = StrategyTable.CREATOR.createFromParcel(parcelRestoreParcelable);
                } catch (Throwable th) {
                    th = th;
                    if (strategyStatObject != null) {
                        try {
                            strategyStatObject.appendErrorTrace("createStrategyTable", th);
                        } catch (Throwable th2) {
                            if (parcelRestoreParcelable != null) {
                                parcelRestoreParcelable.recycle();
                            }
                            throw th2;
                        }
                    }
                    ALog.m356e("awcn.StrategyInfoHolder", "[new][amdc_file] createStrategyTable fail.", null, "error", th);
                    if (parcelRestoreParcelable != null) {
                    }
                    return strategyTableCreateFromParcel;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            parcelRestoreParcelable = null;
        }
        if (parcelRestoreParcelable != null) {
            parcelRestoreParcelable.recycle();
        }
        return strategyTableCreateFromParcel;
    }

    public void saveData() {
        Map<String, StrategyTable> map;
        long j;
        String str;
        String str2 = null;
        try {
            Map<String, StrategyTable> map2 = this.strategyTableMap;
            try {
                synchronized (map2) {
                    try {
                        boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
                        char c = 2;
                        StrategyFileStatistic strategyFileStatistic = new StrategyFileStatistic(2, zIsAmdcParcelableEnable);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        for (StrategyTable strategyTable : this.strategyTableMap.values()) {
                            if (strategyTable.isChanged) {
                                Map<String, String> map3 = strategyClientIpMap;
                                if (map3 != null && !map3.isEmpty() && strategyTable.clientIp != null && !strategyTable.clientIp.isEmpty() && (str = strategyClientIpMap.get(strategyTable.clientIp)) != null && !str.isEmpty() && str.equalsIgnoreCase(strategyTable.uniqueId)) {
                                    Object[] objArr = new Object[4];
                                    objArr[0] = FileSchemeHandler.SCHEME;
                                    objArr[1] = strategyTable.uniqueId;
                                    objArr[c] = TbAuthConstants.CLIENT_IP;
                                    objArr[3] = strategyTable.clientIp;
                                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] not need persist saveData.", str2, objArr);
                                } else {
                                    map = map2;
                                    strategyTable.lastModified = System.currentTimeMillis();
                                    StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                                    strategyStatObject.strategyType = zIsAmdcParcelableEnable ? 1 : 0;
                                    String str3 = strategyTable.uniqueId;
                                    strategyStatObject.writeStrategyFileId = str3;
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = FileSchemeHandler.SCHEME;
                                    objArr2[1] = str3;
                                    objArr2[c] = "lastModified";
                                    j = jCurrentTimeMillis;
                                    objArr2[3] = Long.valueOf(strategyTable.lastModified);
                                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file][strategy opt] persist saveData.", null, objArr2);
                                    if (zIsAmdcParcelableEnable) {
                                        StrategySerializeHelper.persistParcelable(strategyTable, strategyTable.uniqueId, strategyStatObject);
                                    } else {
                                        StrategySerializeHelper.persist(strategyTable, strategyTable.uniqueId, strategyStatObject);
                                    }
                                    strategyTable.isChanged = false;
                                }
                            } else {
                                map = map2;
                                j = jCurrentTimeMillis;
                            }
                            map2 = map;
                            jCurrentTimeMillis = j;
                            str2 = null;
                            c = 2;
                        }
                        Map<String, StrategyTable> map4 = map2;
                        long j2 = jCurrentTimeMillis;
                        if (zIsAmdcParcelableEnable) {
                            StrategySerializeHelper.persistParcelable(this.strategyConfig.createSelf(), NEW_CONFIG_FILE, null);
                        } else {
                            StrategySerializeHelper.persist(this.strategyConfig.createSelf(), "StrategyConfig", null);
                        }
                        strategyFileStatistic.costTime = System.currentTimeMillis() - j2;
                        AppMonitor.getInstance().commitStat(strategyFileStatistic);
                        ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] end loading strategy files", null, "sfc", strategyFileStatistic.toString());
                    } catch (Throwable th) {
                        th = th;
                        Map<String, StrategyTable> map5 = map2;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] saveData fail!", null, C4541e.f11120a, th3);
        }
    }

    public StrategyTable getCurrStrategyTable() {
        StrategyTable strategyTable = this.unknownStrategyTable;
        String str = this.uniqueId;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.strategyTableMap) {
                ALog.m354d("awcn.StrategyInfoHolder", "[uniqueId] cur uniqueId=" + this.uniqueId, null, new Object[0]);
                strategyTable = this.strategyTableMap.get(str);
                if (strategyTable == null) {
                    strategyTable = new StrategyTable(str);
                    this.strategyTableMap.put(str, strategyTable);
                }
            }
        }
        return strategyTable;
    }

    public StrategyTable getCellularStrategyTable() {
        StrategyTable strategyTable = this.unknownStrategyTable;
        NetworkStatusHelper.NetworkStatus networkStatus = NetworkStatusHelper.getNetworkStatus(NetworkStatusHelper.getCellularNetwork());
        String uniqueId = networkStatus == null ? this.uniqueId : getUniqueId(networkStatus);
        if (!TextUtils.isEmpty(uniqueId)) {
            synchronized (this.strategyTableMap) {
                ALog.m354d("awcn.StrategyInfoHolder", "[uniqueId] cellular uniqueId=" + this.uniqueId, null, new Object[0]);
                strategyTable = this.strategyTableMap.get(uniqueId);
                if (strategyTable == null) {
                    strategyTable = new StrategyTable(uniqueId);
                    this.strategyTableMap.put(uniqueId, strategyTable);
                }
            }
        }
        return strategyTable;
    }

    public String getUniqueId(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (!AwcnConfig.isVpnOptOpened()) {
            String uniqueIdByBssid = "";
            if (networkStatus.isWifi()) {
                String wifiBSSID = NetworkStatusHelper.getWifiBSSID();
                if (this.strategyConfig != null && !TextUtils.isEmpty(wifiBSSID) && !"02:00:00:00:00:00".equals(wifiBSSID)) {
                    uniqueIdByBssid = this.strategyConfig.getUniqueIdByBssid(StringUtils.md5ToHex(wifiBSSID));
                }
                if (!TextUtils.isEmpty(uniqueIdByBssid)) {
                    return uniqueIdByBssid;
                }
                this.isSendAMDCEnable = true;
                return getLastUniqueId("WIFI");
            }
            if (!networkStatus.isMobile()) {
                return "";
            }
            return networkStatus.getType() + "$" + NetworkStatusHelper.getApn();
        }
        this.isSendAMDCEnable = true;
        return getLastUniqueId(NetworkStatusHelper.getMcc() + networkStatus.getType());
    }

    public void update(boolean z, StrategyResultParser.HttpDnsResponse httpDnsResponse) {
        StrategyTable currStrategyTable;
        int i = httpDnsResponse.fcLevel;
        if (i != 0) {
            AmdcRuntimeInfo.updateAmdcLimit(i, httpDnsResponse.fcTime);
        }
        updateUniqueId(httpDnsResponse.accessPoint, httpDnsResponse.clientIp);
        if (z) {
            currStrategyTable = getCellularStrategyTable();
        } else {
            currStrategyTable = getCurrStrategyTable();
        }
        currStrategyTable.update(httpDnsResponse);
        this.strategyConfig.update(httpDnsResponse);
    }

    public void updateUniqueId(String str, String str2) {
        boolean z;
        if (!AwcnConfig.isVpnOptOpened()) {
            if (this.currentNetworkStatus.isWifi()) {
                String str3 = "WIFI$" + str;
                if (TextUtils.isEmpty(str)) {
                    str3 = this.defaultUniqueId;
                }
                if (str3.equals(this.uniqueId)) {
                    return;
                }
                ALog.m357i("awcn.StrategyInfoHolder", "update uniqueId old uniqueId :" + this.uniqueId, str3, new Object[0]);
                this.uniqueId = str3;
                String wifiBSSID = NetworkStatusHelper.getWifiBSSID();
                if (!TextUtils.isEmpty(wifiBSSID) && !"02:00:00:00:00:00".equals(wifiBSSID) && !this.uniqueId.equals(this.defaultUniqueId)) {
                    this.strategyConfig.updateBssidUniqueIdMap(StringUtils.md5ToHex(wifiBSSID), this.uniqueId);
                }
                synchronized (this.strategyTableMap) {
                    try {
                        if (!this.strategyTableMap.containsKey(this.uniqueId)) {
                            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] updateUniqueId loadFile 1, filename= " + this.uniqueId, null, new Object[0]);
                            loadFile(this.uniqueId, true);
                        }
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        String str4 = NetworkStatusHelper.getMcc() + this.currentNetworkStatus.getType() + ".";
        if (str != null && !str.isEmpty()) {
            int iLastIndexOf = str.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                str4 = str4 + str.substring(0, iLastIndexOf);
            }
        } else {
            if (str2 != null && !str2.isEmpty()) {
                if (strategyClientIpMap == null) {
                    strategyClientIpMap = new ConcurrentHashMap();
                }
                String strMd5ToHex = strategyClientIpMap.get(str2);
                if (strMd5ToHex != null && !strMd5ToHex.isEmpty()) {
                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] parseAccessPointClientIp, clientIpMd5Str exist!!! clientIp= " + str2, null, "m5(clientIp)", strMd5ToHex);
                } else {
                    strMd5ToHex = StringUtils.md5ToHex(str2);
                    strategyClientIpMap.put(str2, str4 + strMd5ToHex);
                    ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] parseAccessPointClientIp, clientIpMd5Str not exist!!! put clientIp= " + str2, null, "m5(clientIp)", strMd5ToHex);
                }
                str4 = str4 + strMd5ToHex;
                z = true;
                if (!z || str4 == null || str4.equals(this.uniqueId)) {
                    return;
                }
                this.uniqueId = str4;
                synchronized (this.strategyTableMap) {
                    try {
                        if (!this.strategyTableMap.containsKey(this.uniqueId)) {
                            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] updateUniqueId loadFile 2, filename= " + this.uniqueId, null, new Object[0]);
                            loadFile(this.uniqueId, true);
                        }
                    } finally {
                    }
                }
                return;
            }
            str4 = str4 + "default";
        }
        z = false;
        if (z) {
        }
    }

    public void startHttp3Detect(String str, String str2) {
        if (AwcnConfig.isVpnChangeDetectOpened() && NetworkStatusHelper.isAccessPointChange(str, str2, this.uniqueId)) {
            Http3ConnectionDetector.startDetect(this.currentNetworkStatus);
        }
    }

    @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
    public void onNetworkStatusChanged(final NetworkStatusHelper.NetworkStatus networkStatus) {
        this.currentNetworkStatus = networkStatus;
        loadUniqueId();
        final String str = this.uniqueId;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.strategyTableMap) {
            try {
                if (!this.strategyTableMap.containsKey(str)) {
                    AmdcThreadPoolExecutor.submitTask(new Runnable() { // from class: anet.channel.strategy.StrategyInfoHolder.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AwcnConfig.isVpnOptOpened()) {
                                StrategyInfoHolder.this.sendAmdcHotDomainRequest("(onNetworkStatusChanged)", 1, HttpDispatcher.AmdcConditionType.NETWORK_CHANGE_AMDC.ordinal(), false, true);
                            }
                            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] onNetworkStatusChanged loadFile, filename= " + StrategyInfoHolder.this.uniqueId, null, new Object[0]);
                            StrategyInfoHolder.this.loadFile(str, true);
                            if (!AwcnConfig.isVpnChangeDetectOpened()) {
                                Http3ConnectionDetector.startDetect(networkStatus);
                            }
                            HttpStrategyDetector.startHttpDetect();
                            StrategyInfoHolder.this.clearStrategy(str);
                            StrategyInfoHolder.this.commitStrategyMonitor();
                        }
                    });
                } else {
                    if (!AwcnConfig.isVpnChangeDetectOpened()) {
                        Http3ConnectionDetector.startDetect(networkStatus);
                    }
                    HttpStrategyDetector.startHttpDetect();
                    AmdcThreadPoolExecutor.submitTask(new Runnable() { // from class: anet.channel.strategy.StrategyInfoHolder.3
                        @Override // java.lang.Runnable
                        public void run() {
                            StrategyInfoHolder.this.clearStrategy(str);
                            StrategyInfoHolder.this.commitStrategyMonitor();
                        }
                    });
                }
            } finally {
            }
        }
    }

    @Override // anet.channel.status.NetworkStatusHelper.IVpnProxyStatusChangeListener
    public void onVpnProxyStatusChanged(boolean z, boolean z2) {
        if (AwcnConfig.isVpnOptOpened()) {
            this.currentNetworkStatus = NetworkStatusHelper.getStatus();
            loadUniqueId();
            String str = this.uniqueId;
            if (!TextUtils.isEmpty(str)) {
                synchronized (this.strategyTableMap) {
                    try {
                        if (!this.strategyTableMap.containsKey(str)) {
                            ALog.m356e("awcn.StrategyInfoHolder", "[amdc_file] onVpnProxyStatusChanged loadFile, filename= " + this.uniqueId, null, new Object[0]);
                            loadFile(str, true);
                        }
                    } finally {
                    }
                }
            }
            sendAmdcHotDomainRequest("(onVpnProxyStatusChanged)", 1, HttpDispatcher.AmdcConditionType.VPN_AMDC.ordinal(), true, true);
        }
    }

    @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
    public void forground() {
        if (!AwcnConfig.isAllowForceFgAmdcEnable() || AppLifecycle.lastEnterBackgroundTime == 0) {
            return;
        }
        if (lastSendAmdcTime.get() == -1 || System.currentTimeMillis() - lastSendAmdcTime.get() > AwcnConfig.getFgSendAmdcIntervalTime()) {
            sendAmdcHotDomainRequest("([bg_to_fg_cell] backgroundToForegroundChanged)", 1, HttpDispatcher.AmdcConditionType.BG_TO_FG_AMDC.ordinal(), false, true);
        }
    }

    @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
    public void background() {
        StrategySerializeHelper.clearOtherVersionStrategy();
    }

    public void sendAmdcHotDomainRequest(String str, int i, int i2, boolean z, boolean z2) {
        CopyOnWriteArraySet<String> lunchAfterAmdcList;
        lastSendAmdcTime.set(System.currentTimeMillis());
        if (i == 1) {
            Set<String> initHosts = HttpDispatcher.getInstance().getInitHosts();
            if (initHosts == null || initHosts.isEmpty()) {
                return;
            }
            AwcnConfig.initSetAccessPointStatus(true);
            getCurrStrategyTable().sendAmdcRequest(initHosts, i2, z, z2);
            ALog.m356e("awcn.StrategyInfoHolder", "[ap][VPN] sendAmdcRequest forceSend! " + str, null, "amdcList", initHosts);
            return;
        }
        if (i != 0 || (lunchAfterAmdcList = AwcnConfig.getLunchAfterAmdcList()) == null || lunchAfterAmdcList.isEmpty()) {
            return;
        }
        getCurrStrategyTable().sendAmdcRequest((Set<String>) lunchAfterAmdcList, false, true);
        ALog.m356e("awcn.StrategyInfoHolder", "[ap][VPN] sendAmdcRequest isLunchAfterAmdc=true " + str, null, "amdcList", lunchAfterAmdcList);
    }

    public synchronized void saveData(StrategyTable strategyTable) {
        try {
            if (strategyTable.isChanged) {
                StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
                strategyStatObject.strategyType = zIsAmdcParcelableEnable ? 1 : 0;
                String str = strategyTable.uniqueId;
                strategyStatObject.writeStrategyFileId = str;
                StrategySerializeHelper.persist(strategyTable, str, strategyStatObject);
                strategyTable.isChanged = false;
                strategyTable.lastModified = System.currentTimeMillis();
                if (zIsAmdcParcelableEnable) {
                    StrategySerializeHelper.persistParcelable(this.strategyConfig.createSelf(), NEW_CONFIG_FILE, null);
                } else {
                    StrategySerializeHelper.persist(this.strategyConfig.createSelf(), "StrategyConfig", null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clearStrategy(String str) {
        StrategyTable value;
        try {
            if ("com.taobao.taobao:channel".equals(GlobalAppRuntimeInfo.getCurrentProcess())) {
                for (Map.Entry<String, StrategyTable> entry : this.strategyTableMap.entrySet()) {
                    if (!entry.getKey().equals(str) && (value = entry.getValue()) != null) {
                        value.clearStrategy();
                        saveData(value);
                    }
                }
            }
        } catch (Exception e) {
            ALog.m356e("awcn.StrategyInfoHolder", "[channel process] clear not uniqueId=[" + str + "] strategy, error=" + e.toString(), null, new Object[0]);
        }
    }

    public void commitStrategyMonitor() {
        try {
            for (Map.Entry<String, StrategyTable> entry : this.strategyTableMap.entrySet()) {
                StrategyStatistic strategyStatistic = new StrategyStatistic();
                strategyStatistic.netType = NetworkStatusHelper.getNetworkSubType();
                strategyStatistic.process = GlobalAppRuntimeInfo.isChannelProcess() ? "channel" : "main";
                strategyStatistic.hostStrategyMapSize = this.strategyTableMap.entrySet().size();
                strategyStatistic.nameType = entry.getKey();
                entry.getValue().commitStrategyMonitor(strategyStatistic);
            }
        } catch (Exception e) {
            ALog.m356e("awcn.StrategyInfoHolder", "[StrategyStatistic] commitStrategyMonitor fail ! e = " + e.toString(), null, new Object[0]);
        }
    }

    public static class LruStrategyMap extends SerialLruCache<String, StrategyTable> {
        private static final long serialVersionUID = 1866478394612290927L;

        public LruStrategyMap() {
            super(3);
        }

        @Override // anet.channel.strategy.utils.SerialLruCache
        public boolean entryRemoved(final Map.Entry<String, StrategyTable> entry) {
            AmdcThreadPoolExecutor.submitTask(new Runnable() { // from class: anet.channel.strategy.StrategyInfoHolder.LruStrategyMap.1
                @Override // java.lang.Runnable
                public void run() {
                    StrategyTable strategyTable = (StrategyTable) entry.getValue();
                    if (strategyTable.isChanged) {
                        StrategyStatObject strategyStatObject = new StrategyStatObject(1);
                        strategyStatObject.strategyType = AwcnConfig.isAmdcParcelableEnable() ? 1 : 0;
                        strategyStatObject.writeStrategyFileId = strategyTable.uniqueId;
                        strategyTable.lastModified = System.currentTimeMillis();
                        StrategySerializeHelper.persist((Serializable) entry.getValue(), strategyTable.uniqueId, strategyStatObject);
                        strategyTable.isChanged = false;
                    }
                }
            });
            return true;
        }
    }

    public final void loadUniqueId() {
        this.uniqueId = getUniqueId(this.currentNetworkStatus);
        if (this.currentNetworkStatus.isWifi() && this.isSendAMDCEnable) {
            getCurrStrategyTable().sendAmdcRequest(DispatchConstants.getAmdcServerDomain(), true);
            this.isSendAMDCEnable = false;
        }
    }

    public final String getLastUniqueId(String str) {
        String name;
        File[] sortedFiles = StrategySerializeHelper.getSortedFiles();
        if (sortedFiles == null) {
            return this.defaultUniqueId;
        }
        int i = 0;
        while (true) {
            if (i >= sortedFiles.length) {
                name = "";
                break;
            }
            File file = sortedFiles[i];
            if (!file.isDirectory()) {
                name = file.getName();
                if (name.startsWith(str)) {
                    break;
                }
            }
            i++;
        }
        return TextUtils.isEmpty(name) ? this.defaultUniqueId : name;
    }
}
