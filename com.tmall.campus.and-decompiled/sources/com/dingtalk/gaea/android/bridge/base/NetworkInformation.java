package com.dingtalk.gaea.android.bridge.base;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkInformation {
    public final long handle;
    public final IPAddress[] ipAddresses;
    public final String name;
    public final ConnectionType type;
    public final ConnectionType underlyingTypeForVpn;

    public enum ConnectionType {
        CONNECTION_UNKNOWN,
        CONNECTION_ETHERNET,
        CONNECTION_WIFI,
        CONNECTION_4G,
        CONNECTION_3G,
        CONNECTION_2G,
        CONNECTION_UNKNOWN_CELLULAR,
        CONNECTION_BLUETOOTH,
        CONNECTION_VPN,
        CONNECTION_NONE
    }

    public NetworkInformation(String str, ConnectionType connectionType, ConnectionType connectionType2, long j, IPAddress[] iPAddressArr) {
        this.name = str;
        this.type = connectionType;
        this.underlyingTypeForVpn = connectionType2;
        this.handle = j;
        this.ipAddresses = iPAddressArr;
    }

    private IPAddress[] getIpAddresses() {
        return this.ipAddresses;
    }

    private ConnectionType getConnectionType() {
        return this.type;
    }

    private ConnectionType getUnderlyingConnectionTypeForVpn() {
        return this.underlyingTypeForVpn;
    }

    private long getHandle() {
        return this.handle;
    }

    private String getName() {
        return this.name;
    }
}
