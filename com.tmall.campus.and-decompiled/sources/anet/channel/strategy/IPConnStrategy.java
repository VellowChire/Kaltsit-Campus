package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class IPConnStrategy implements IConnStrategy, Serializable, Parcelable {
    public static final Parcelable.Creator<IPConnStrategy> CREATOR = new Parcelable.Creator<IPConnStrategy>() { // from class: anet.channel.strategy.IPConnStrategy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IPConnStrategy createFromParcel(Parcel parcel) {
            return new IPConnStrategy(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IPConnStrategy[] newArray(int i) {
            return new IPConnStrategy[i];
        }
    };
    public static final int SOURCE_AMDC = 0;
    public static final int SOURCE_CUSTOMIZED = 2;
    public static final int SOURCE_LOCAL_DNS = 1;
    public static final int TYPE_IP_TO_HOST = -1;
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_STATIC_BANDWITDH = 0;
    private static final long serialVersionUID = -2492035520806142510L;
    public volatile String accessPoint;
    public volatile String clientIp;
    public volatile Map<String, Object> commonInfo;
    public volatile int cto;
    public volatile int heartbeat;

    /* JADX INFO: renamed from: ip */
    public final String f150ip;
    volatile int ipSource;
    volatile int ipType;
    transient boolean isToRemove;
    public final int port;
    public final ConnProtocol protocol;
    public volatile List<ProxyStrategy> proxyStrategies;
    public volatile int retry;
    public volatile int rto;
    public volatile int status;
    public volatile int supportMultiPath;
    public volatile String unit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IPConnStrategy(Parcel parcel) {
        this.status = -1;
        this.unit = null;
        this.accessPoint = null;
        this.clientIp = null;
        this.commonInfo = null;
        this.ipType = 1;
        this.ipSource = 1;
        int i = parcel.readInt();
        if (i == 1) {
            this.f150ip = parcel.readString();
            this.port = parcel.readInt();
            this.protocol = (ConnProtocol) parcel.readParcelable(ConnProtocol.class.getClassLoader());
            this.cto = parcel.readInt();
            this.rto = parcel.readInt();
            this.retry = parcel.readInt();
            this.heartbeat = parcel.readInt();
            this.status = parcel.readInt();
            this.proxyStrategies = parcel.createTypedArrayList(ProxyStrategy.CREATOR);
            this.supportMultiPath = parcel.readInt();
            this.unit = parcel.readString();
            this.accessPoint = parcel.readString();
            this.clientIp = parcel.readString();
            if (this.commonInfo == null) {
                this.commonInfo = new HashMap();
            }
            parcel.readMap(this.commonInfo, Object.class.getClassLoader());
            this.ipType = parcel.readInt();
            this.ipSource = parcel.readInt();
            return;
        }
        throw new IllegalArgumentException("IPConnStrategy Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeString(this.f150ip);
        parcel.writeInt(this.port);
        parcel.writeParcelable(this.protocol, i);
        parcel.writeInt(this.cto);
        parcel.writeInt(this.rto);
        parcel.writeInt(this.retry);
        parcel.writeInt(this.heartbeat);
        parcel.writeInt(this.status);
        parcel.writeTypedList(this.proxyStrategies);
        parcel.writeInt(this.supportMultiPath);
        parcel.writeString(this.unit);
        parcel.writeString(this.accessPoint);
        parcel.writeString(this.clientIp);
        parcel.writeMap(this.commonInfo);
        parcel.writeInt(this.ipType);
        parcel.writeInt(this.ipSource);
    }

    public static IPConnStrategy create(String str, StrategyResultParser.Aisles aisles) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(aisles);
        if (connProtocolValueOf == null) {
            return null;
        }
        return create(str, aisles.port, connProtocolValueOf, aisles.cto, aisles.rto, aisles.retry, aisles.heartbeat, null, null, null);
    }

    public static IPConnStrategy create(String str, StrategyResultParser.ChannelAttribute channelAttribute) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(channelAttribute);
        if (connProtocolValueOf == null) {
            return null;
        }
        return create(str, channelAttribute.port, connProtocolValueOf, channelAttribute.cto, channelAttribute.rto, channelAttribute.retry, channelAttribute.heartbeat, channelAttribute.unit, channelAttribute.accessPoint, channelAttribute.clientIp);
    }

    public static IPConnStrategy create(String str, int i, ConnProtocol connProtocol, int i2, int i3, int i4, int i5, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || connProtocol == null || i <= 0) {
            return null;
        }
        return new IPConnStrategy(str, i, connProtocol, i2, i3, i4, i5, str2, str3, str4);
    }

    public static IPConnStrategy create(IConnStrategy iConnStrategy, ConnProtocol connProtocol) {
        if (iConnStrategy == null || connProtocol == null) {
            return null;
        }
        IPConnStrategy iPConnStrategy = new IPConnStrategy(iConnStrategy.getIp(), iConnStrategy.getPort(), connProtocol, iConnStrategy.getConnectionTimeout(), iConnStrategy.getReadTimeout(), iConnStrategy.getRetryTimes(), iConnStrategy.getHeartbeat(), iConnStrategy.getUnit(), iConnStrategy.getAccessPoint(), "");
        iPConnStrategy.ipType = iConnStrategy.getIpType();
        iPConnStrategy.ipSource = iConnStrategy.getIpSource();
        iPConnStrategy.proxyStrategies = iConnStrategy.getProxyStrategies();
        iPConnStrategy.supportMultiPath = iConnStrategy.isSupportMultiPath() ? 1 : 0;
        iPConnStrategy.commonInfo = iConnStrategy.getCommonInfo();
        return iPConnStrategy;
    }

    private IPConnStrategy(String str, int i, ConnProtocol connProtocol, int i2, int i3, int i4, int i5, String str2, String str3, String str4) {
        this.status = -1;
        this.unit = null;
        this.accessPoint = null;
        this.clientIp = null;
        this.commonInfo = null;
        this.ipType = 1;
        this.ipSource = 1;
        this.f150ip = str;
        this.port = i;
        this.protocol = connProtocol;
        this.cto = i2;
        this.rto = i3;
        this.retry = i4;
        this.heartbeat = i5;
        this.proxyStrategies = Collections.EMPTY_LIST;
        this.supportMultiPath = 0;
        this.unit = str2;
        this.accessPoint = str3;
        this.clientIp = str4;
    }

    public ProxyStrategy selectProxyStrategy() {
        if (this.proxyStrategies == null) {
            ALog.m356e("anet.IPConnStrategy", "[tunnel_opt] proxyStrategies null! ", null, new Object[0]);
            return null;
        }
        ProxyStrategy proxyStrategy = null;
        for (ProxyStrategy proxyStrategy2 : this.proxyStrategies) {
            if ("tunnel".equalsIgnoreCase(proxyStrategy2.protocol) && (!Inet64Util.isIPv4OnlyNetwork() || !Utils.isIPV6Address(proxyStrategy2.f151ip))) {
                if (proxyStrategy == null || proxyStrategy2.connHistoryItem.countFail() < proxyStrategy.connHistoryItem.countFail()) {
                    proxyStrategy = proxyStrategy2;
                }
            }
        }
        ALog.m356e("anet.IPConnStrategy", "[tunnel_opt]", null, "selectProxyStrategy", proxyStrategy, "proxyStrategies", this.proxyStrategies);
        return proxyStrategy;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(DinamicTokenizer.TokenLBR);
        sb.append(this.f150ip);
        if (this.ipType == 0) {
            sb.append("(*)");
        }
        sb.append(' ');
        sb.append(this.port);
        sb.append(' ');
        sb.append(this.protocol);
        if (isSupportMultiPath()) {
            sb.append(' ');
            sb.append("mp");
        }
        if (this.proxyStrategies != null && !this.proxyStrategies.isEmpty()) {
            sb.append(' ');
            sb.append(AtomString.ATOM_proxy);
            sb.append(this.proxyStrategies);
        }
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getIp() {
        return this.f150ip;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpType() {
        return this.ipType;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpSource() {
        return this.ipSource;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getPort() {
        return this.port;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public ConnProtocol getProtocol() {
        return this.protocol;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getConnectionTimeout() {
        return this.cto;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getReadTimeout() {
        return this.rto;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getRetryTimes() {
        return this.retry;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getHeartbeat() {
        return this.heartbeat;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getStatus() {
        return this.status;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getUnit() {
        return this.unit;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getAccessPoint() {
        if ((this.accessPoint == null || this.accessPoint.isEmpty()) && this.clientIp != null && !this.clientIp.isEmpty()) {
            return this.clientIp;
        }
        return this.accessPoint;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public Map<String, Object> getCommonInfo() {
        if (this.commonInfo == null) {
            this.commonInfo = new HashMap();
        }
        this.commonInfo.put("selectProxyStrategy", selectProxyStrategy());
        return this.commonInfo;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public List<ProxyStrategy> getProxyStrategies() {
        return this.proxyStrategies;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public boolean isSupportMultiPath() {
        return this.supportMultiPath == 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IPConnStrategy)) {
            return false;
        }
        IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
        boolean z = this.port == iPConnStrategy.port && this.f150ip.equals(iPConnStrategy.f150ip) && this.protocol.equals(iPConnStrategy.protocol);
        if (this.proxyStrategies == null || this.proxyStrategies.isEmpty() ? !(!z || (iPConnStrategy.proxyStrategies != null && !iPConnStrategy.proxyStrategies.isEmpty())) : !(!z || !this.proxyStrategies.equals(iPConnStrategy.proxyStrategies))) {
            if (this.supportMultiPath == iPConnStrategy.supportMultiPath) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((527 + this.f150ip.hashCode()) * 31) + this.port) * 31) + this.protocol.hashCode();
        if (this.proxyStrategies != null && !this.proxyStrategies.isEmpty()) {
            iHashCode = (iHashCode * 31) + this.proxyStrategies.hashCode();
        }
        return (iHashCode * 31) + this.supportMultiPath;
    }

    public int getUniqueId() {
        return hashCode();
    }
}
