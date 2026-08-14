package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.PolicyVersionStat;
import anet.channel.statist.StrategyStatistic;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class StrategyCollection implements Serializable, Parcelable {
    public static final Parcelable.Creator<StrategyCollection> CREATOR = new Parcelable.Creator<StrategyCollection>() { // from class: anet.channel.strategy.StrategyCollection.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyCollection createFromParcel(Parcel parcel) {
            return new StrategyCollection(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyCollection[] newArray(int i) {
            return new StrategyCollection[i];
        }
    };
    public static final int DEFAULT_STRATEGY_MODE = 0;
    private static final long MAX_AVAILABLE_PERIOD = 172800000;
    private static final String TAG = "awcn.StrategyCollection";
    private static final int UPDATE_MODE_DEFAULT = 0;
    private static final int UPDATE_MODE_LAZY = 2;
    private static final int UPDATE_MODE_ONCE = 3;
    private static final int UPDATE_MODE_PRE = 1;
    private static final long serialVersionUID = 1454976454894208229L;
    Map<String, Boolean> abStrategy;
    volatile String cname;
    String host;
    private transient boolean isFirstUsed;
    boolean isFixed;
    private transient boolean isUpdated;
    private transient long lastAmdcRequestSend;
    volatile long lastLongModified;
    volatile long lastMtopModified;
    volatile long lastOtherModified;
    private StrategyEntity strategyEntity;
    private StrategyList strategyList;
    volatile long ttl;
    int updateMode;
    int version;

    public enum StrategyClear {
        UNKNOWN,
        NO,
        YES
    }

    public enum StrategyType {
        DEFAULT_STRATEGY,
        MTOP_STRATEGY,
        OTHER_STRATEGY,
        LONG_STRATEGY,
        CANCEL_HARD_EXPIRY
    }

    public enum StrategyValid {
        NO,
        VALID,
        INVALID
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isSupportUpdateMode(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    public static class StrategyTypeStat {
        public StrategyClear strategyClear;
        public long strategyClearThreshold;
        public long strategyThreshold;
        public StrategyType strategyType;
        public StrategyValid strategyValid;

        public StrategyTypeStat(StrategyType strategyType, long j, long j2) {
            this.strategyType = StrategyType.DEFAULT_STRATEGY;
            this.strategyValid = StrategyValid.NO;
            this.strategyClear = StrategyClear.UNKNOWN;
            this.strategyType = strategyType;
            this.strategyClearThreshold = j;
            this.strategyThreshold = j2;
        }

        public StrategyTypeStat(StrategyType strategyType) {
            this.strategyType = StrategyType.DEFAULT_STRATEGY;
            this.strategyValid = StrategyValid.NO;
            this.strategyClear = StrategyClear.UNKNOWN;
            this.strategyType = strategyType;
            this.strategyClearThreshold = 172800000L;
            this.strategyThreshold = 172800000L;
        }

        public StrategyTypeStat(StrategyType strategyType, StrategyValid strategyValid) {
            this.strategyType = StrategyType.DEFAULT_STRATEGY;
            this.strategyValid = StrategyValid.NO;
            this.strategyClear = StrategyClear.UNKNOWN;
            this.strategyClearThreshold = -1L;
            this.strategyThreshold = -1L;
            this.strategyType = strategyType;
            this.strategyClear = StrategyClear.NO;
            this.strategyValid = strategyValid;
        }
    }

    public StrategyCollection() {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
        this.lastLongModified = 0L;
        this.lastMtopModified = 0L;
        this.lastOtherModified = 0L;
    }

    public StrategyCollection(String str) {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
        this.lastLongModified = 0L;
        this.lastMtopModified = 0L;
        this.lastOtherModified = 0L;
        this.host = str;
        this.isFixed = DispatchConstants.isAmdcServerDomain(str);
    }

    public StrategyCollection(String str, long j) {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
        this.lastLongModified = 0L;
        this.lastMtopModified = 0L;
        this.lastOtherModified = 0L;
        this.host = str;
        this.isFixed = DispatchConstants.isAmdcServerDomain(str);
        this.ttl = j;
    }

    public StrategyCollection(Parcel parcel) {
        this.strategyList = null;
        this.strategyEntity = null;
        this.ttl = 0L;
        this.cname = null;
        this.isFixed = false;
        this.version = 0;
        this.updateMode = 0;
        this.lastAmdcRequestSend = 0L;
        this.isFirstUsed = true;
        this.isUpdated = false;
        this.lastLongModified = 0L;
        this.lastMtopModified = 0L;
        this.lastOtherModified = 0L;
        int i = parcel.readInt();
        if (i == 1) {
            this.host = parcel.readString();
            this.strategyList = (StrategyList) parcel.readParcelable(StrategyList.class.getClassLoader());
            this.strategyEntity = (StrategyEntity) parcel.readParcelable(StrategyEntity.class.getClassLoader());
            this.ttl = parcel.readLong();
            this.cname = parcel.readString();
            this.isFixed = parcel.readInt() == 1;
            this.version = parcel.readInt();
            this.updateMode = parcel.readInt();
            if (this.abStrategy == null) {
                this.abStrategy = new ConcurrentHashMap();
            }
            parcel.readMap(this.abStrategy, Boolean.class.getClassLoader());
            this.lastLongModified = parcel.readLong();
            this.lastMtopModified = parcel.readLong();
            this.lastOtherModified = parcel.readLong();
            return;
        }
        throw new IllegalArgumentException("StrategyCollection Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeString(this.host);
        parcel.writeParcelable(this.strategyList, i);
        parcel.writeParcelable(this.strategyEntity, i);
        parcel.writeLong(this.ttl);
        parcel.writeString(this.cname);
        parcel.writeInt(this.isFixed ? 1 : 0);
        parcel.writeInt(this.version);
        parcel.writeInt(this.updateMode);
        parcel.writeMap(this.abStrategy);
        parcel.writeLong(this.lastLongModified);
        parcel.writeLong(this.lastMtopModified);
        parcel.writeLong(this.lastOtherModified);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isAllowUpdate(boolean z) {
        if (!AmdcRuntimeInfo.isUpdateModeEnable()) {
            return true;
        }
        int i = this.updateMode;
        if (i == 0 || i == 1) {
            z = true;
        } else if (i != 2) {
            if (i == 3) {
                z = !this.isUpdated;
            }
        }
        ALog.m357i(TAG, "[isAllowUpdate]", null, "host", this.host, "updateMode", Integer.valueOf(i), "status", Boolean.valueOf(z));
        return z;
    }

    public synchronized void checkInit() {
        try {
            if (!AwcnConfig.isCancelHardExpiryEnable()) {
                if (System.currentTimeMillis() - this.ttl > (AwcnConfig.isAmdcStrategyOptEnable() ? AwcnConfig.getLongAmdcThreshold() : 172800000L)) {
                    this.strategyList = null;
                    this.strategyEntity = null;
                    return;
                }
            }
            StrategyEntity strategyEntity = this.strategyEntity;
            if (strategyEntity != null) {
                strategyEntity.checkInit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean clearStrategy() {
        StrategyEntity strategyEntity = this.strategyEntity;
        if (strategyEntity != null) {
            return strategyEntity.clearStrategy(this.strategyList);
        }
        StrategyList strategyList = this.strategyList;
        if (strategyList == null) {
            return false;
        }
        return strategyList.clearStrategy();
    }

    public synchronized List<IConnStrategy> queryStrategyList() {
        return queryStrategyList("", false, "", null);
    }

    public synchronized List<IConnStrategy> queryStrategyList(String str, boolean z, String str2, StrategyTypeStat strategyTypeStat) {
        if (this.strategyEntity == null) {
            ALog.m356e(TAG, "[strategy opt] queryStrategyList, strategyEntity null", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", str, "uniqueId", str2);
            return Collections.EMPTY_LIST;
        }
        if (this.isFirstUsed) {
            this.isFirstUsed = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(str, this.version);
            policyVersionStat.reportType = 0;
            AppMonitor.getInstance().commitStat(policyVersionStat);
        }
        return this.strategyEntity.getStrategyList(str, z, str2, strategyTypeStat);
    }

    public synchronized boolean getAbStrategyStatus(String str) {
        Map<String, Boolean> map = this.abStrategy;
        if (map == null) {
            return false;
        }
        Boolean bool = map.get(str);
        return bool != null ? bool.booleanValue() : false;
    }

    public synchronized void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        StrategyEntity strategyEntity = this.strategyEntity;
        if (strategyEntity != null) {
            strategyEntity.notifyConnEvent(iConnStrategy, connEvent);
            if (!connEvent.isSuccess && this.strategyEntity.shouldRefresh()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastAmdcRequestSend > 60000) {
                    StrategyCenter.getInstance().forceRefreshStrategy(this.host);
                    this.lastAmdcRequestSend = jCurrentTimeMillis;
                }
            }
        }
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.ttl;
    }

    public boolean isExpiredStrategy() {
        return System.currentTimeMillis() - this.ttl >= 86400000;
    }

    public void commitStrategyMonitor(StrategyStatistic strategyStatistic) {
        StrategyEntity strategyEntity = this.strategyEntity;
        if (strategyEntity != null && strategyEntity.getIpStrategyList() != null) {
            strategyStatistic.ipStrategyListSize += this.strategyEntity.getIpStrategyList().size();
        }
        StrategyEntity strategyEntity2 = this.strategyEntity;
        if (strategyEntity2 == null || strategyEntity2.getHistoryItemMap() == null) {
            return;
        }
        strategyStatistic.historyItemMapSize += this.strategyEntity.getHistoryItemMap().size();
        strategyStatistic.connHistoryItemSize += this.strategyEntity.getHistoryItemMap().entrySet().size();
    }

    public synchronized void updateStrategy(StrategyResultParser.Dns dns, String str, String str2, StrategyTypeStat strategyTypeStat) {
        try {
            if (GlobalAppRuntimeInfo.isChannelProcess() || GlobalAppRuntimeInfo.isLightMainProcess()) {
                this.ttl = System.currentTimeMillis() + (AwcnConfig.getChannelAmdcTtl() * ((long) dns.ttl) * 1000);
                ALog.m356e(TAG, "amdc reduce frequency enable!", null, "host", this.host, "dnsInfo.host", dns.host, "channelAmdcTtl", Long.valueOf(AwcnConfig.getChannelAmdcTtl()), RemoteMessageConst.TTL, Integer.valueOf(dns.ttl));
            } else {
                this.ttl = System.currentTimeMillis() + (((long) dns.ttl) * 1000);
            }
            if (!dns.host.equalsIgnoreCase(this.host)) {
                ALog.m356e(TAG, "update error!", null, "host", this.host, "dnsInfo.host", dns.host);
                return;
            }
            int i = this.version;
            int i2 = dns.version;
            if (i != i2) {
                this.version = i2;
                PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.host, i2);
                policyVersionStat.reportType = 1;
                AppMonitor.getInstance().commitStat(policyVersionStat);
            }
            this.cname = dns.cname;
            HashMap<String, Boolean> map = dns.abStrategy;
            if (map != null && map.size() > 0) {
                if (this.abStrategy == null) {
                    this.abStrategy = new ConcurrentHashMap();
                }
                this.abStrategy.putAll(dns.abStrategy);
            }
            if (isSupportUpdateMode(dns.updateMode)) {
                this.updateMode = dns.updateMode;
            }
            this.isUpdated = true;
            StrategyResultParser.Server[] serverArr = dns.servers;
            if (serverArr != null && serverArr.length != 0) {
                if (this.strategyEntity == null) {
                    ALog.m356e(TAG, "[strategy opt] updateStrategy, strategyEntity is null！", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "expireType", strategyTypeStat);
                    this.strategyEntity = new StrategyEntity();
                }
                if (strategyTypeStat != null) {
                    StrategyType strategyType = strategyTypeStat.strategyType;
                    if (strategyType == StrategyType.LONG_STRATEGY) {
                        this.lastLongModified = System.currentTimeMillis();
                        ALog.m356e(TAG, "[strategy opt] updateStrategy, update lastLongModified", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "expireType", strategyTypeStat);
                    } else if (strategyType == StrategyType.MTOP_STRATEGY) {
                        this.lastMtopModified = System.currentTimeMillis();
                        ALog.m356e(TAG, "[strategy opt] updateStrategy, update lastMtopModified", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "expireType", strategyTypeStat);
                    } else if (strategyType == StrategyType.OTHER_STRATEGY) {
                        this.lastOtherModified = System.currentTimeMillis();
                        ALog.m356e(TAG, "[strategy opt] updateStrategy, update lastOtherModified", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "expireType", strategyTypeStat);
                    }
                }
                this.strategyEntity.update(dns, str, str2);
                return;
            }
            ALog.m356e(TAG, "[strategy opt] updateStrategy, servers is null！", null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", dns.host, "expireType", strategyTypeStat);
            this.strategyEntity = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public StrategyEntity parseToStrategyEntity(StrategyList strategyList) {
        try {
            return new StrategyEntity(strategyList.getIpStrategyList(this.host), strategyList.getHistoryItemMap(this.host), strategyList.isContainsStaticIp());
        } catch (Exception e) {
            ALog.m355e(TAG, "parseToStrategyEntity error!", null, e, new Object[0]);
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("\nStrategyCollection = ");
        sb.append(this.ttl);
        if (this.strategyList != null) {
            sb.append("\nStrategyList = ");
            sb.append(this.strategyList.toString());
        } else if (this.strategyEntity != null) {
            sb.append("\nstrategyEntity = ");
            sb.append(this.strategyEntity.toString());
        } else if (this.cname != null) {
            sb.append('[');
            sb.append(this.host);
            sb.append("=>");
            sb.append(this.cname);
            sb.append(']');
        } else {
            sb.append("[]");
        }
        return sb.toString();
    }

    public boolean parseStrategyData() {
        StrategyList strategyList;
        if (this.strategyEntity != null || (strategyList = this.strategyList) == null) {
            return false;
        }
        this.strategyEntity = parseToStrategyEntity(strategyList);
        this.strategyList = null;
        ALog.m356e(TAG, "parseStrategyData to strategyEntity success.", null, new Object[0]);
        return true;
    }

    public StrategyTypeStat getExpireType(String str, long j) {
        if (AwcnConfig.isCancelHardExpiryEnable()) {
            return new StrategyTypeStat(StrategyType.CANCEL_HARD_EXPIRY, GlobalAppRuntimeInfo.getInitTime() > j ? StrategyValid.INVALID : StrategyValid.VALID);
        }
        if (AwcnConfig.isAmdcStrategyOptEnable()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (AwcnConfig.isHostInLongAmdcWhiteList(this.host)) {
                return dueToExpireType(str + " long ", this.lastLongModified, j, jCurrentTimeMillis, new StrategyTypeStat(StrategyType.LONG_STRATEGY, AwcnConfig.getLongAmdcThreshold(), AwcnConfig.getLongAmdcThreshold()));
            }
            if (AwcnConfig.isHostInMtopAmdcWhiteList(this.host)) {
                return dueToExpireType(str + " mtop ", this.lastMtopModified, j, jCurrentTimeMillis, new StrategyTypeStat(StrategyType.MTOP_STRATEGY, AwcnConfig.getAmdcClearThreshold(), AwcnConfig.getMtopAmdcThreshold()));
            }
            return dueToExpireType(str + " other ", this.lastOtherModified, j, jCurrentTimeMillis, new StrategyTypeStat(StrategyType.OTHER_STRATEGY, AwcnConfig.getAmdcClearThreshold(), AwcnConfig.getOtherAmdcThreshold()));
        }
        return new StrategyTypeStat(StrategyType.DEFAULT_STRATEGY);
    }

    private StrategyTypeStat dueToExpireType(String str, long j, long j2, long j3, StrategyTypeStat strategyTypeStat) {
        int i;
        if (strategyTypeStat == null) {
            ALog.m356e(TAG, "[strategy opt] dueToExpireType, st is null!!" + str, null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", this.host);
            return null;
        }
        long j4 = j == 0 ? j2 : j;
        if (AwcnConfig.isAmdcStrategyUpdateEnable()) {
            int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            if (i2 != 0) {
                long j5 = j3 - j4;
                i = i2;
                if (j5 > strategyTypeStat.strategyClearThreshold) {
                    ALog.m356e(TAG, "[strategy opt] [clear strategy!] " + str + " ,strategy curTime - lastModified = " + j5, null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", this.host);
                    strategyTypeStat.strategyValid = StrategyValid.INVALID;
                    strategyTypeStat.strategyClear = StrategyClear.YES;
                    return strategyTypeStat;
                }
            } else {
                i = i2;
            }
            if (i != 0) {
                long j6 = j3 - j4;
                if (j6 > strategyTypeStat.strategyThreshold) {
                    ALog.m356e(TAG, "[strategy opt] [clear strategy!] " + str + " ,strategy curTime - lastModified = " + j6, null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", this.host);
                    strategyTypeStat.strategyValid = StrategyValid.INVALID;
                    strategyTypeStat.strategyClear = StrategyClear.NO;
                    return strategyTypeStat;
                }
            }
            strategyTypeStat.strategyClear = StrategyClear.NO;
        } else if (j4 != 0) {
            long j7 = j3 - j4;
            if (j7 > strategyTypeStat.strategyThreshold) {
                ALog.m356e(TAG, "[strategy opt] " + str + " ,strategy curTime - lastModified = " + j7, null, "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "host", this.host);
                strategyTypeStat.strategyValid = StrategyValid.INVALID;
                return strategyTypeStat;
            }
        }
        strategyTypeStat.strategyValid = StrategyValid.VALID;
        return strategyTypeStat;
    }
}
