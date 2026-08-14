package com.dingtalk.gaea.android.bridge.base;

import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.util.Log;
import com.dingtalk.gaea.android.bridge.base.NetworkInformation;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class NetworkInformationMonitor extends ConnectivityManager.NetworkCallback {
    public final String TAG = "gaea.bridge.net.monitor";
    final ConnectivityManager connectivityManager;

    public static native void nativeOnNotifyNetworkConnected(NetworkInformation networkInformation, boolean z);

    public NetworkInformationMonitor(ConnectivityManager connectivityManager) {
        this.connectivityManager = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        onNetworkChanged(network, true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        onNetworkChanged(network, false);
    }

    public void onNetworkChanged(Network network, boolean z) {
        NetworkInformation networkInfo = getNetworkInfo(network);
        StringBuilder sb = new StringBuilder();
        sb.append("onNetworkChanged, ");
        sb.append(networkInfo == null ? "null" : networkInfo.name);
        sb.append(", connected=");
        sb.append(z);
        Log.i("gaea.bridge.net.monitor", sb.toString());
        if (networkInfo == null && !z) {
            NetworkInformation.ConnectionType connectionType = NetworkInformation.ConnectionType.CONNECTION_UNKNOWN;
            nativeOnNotifyNetworkConnected(new NetworkInformation(null, connectionType, connectionType, networkToNetId(network), null), z);
        } else if (networkInfo != null) {
            nativeOnNotifyNetworkConnected(networkInfo, z);
        }
    }

    public NetworkState getNetworkState() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            return new NetworkState(false, -1, -1, -1, -1);
        }
        return getNetworkState(connectivityManager.getActiveNetworkInfo());
    }

    private NetworkState getNetworkState(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return new NetworkState(false, -1, -1, -1, -1);
        }
        return new NetworkState(true, networkInfo.getType(), networkInfo.getSubtype(), -1, -1);
    }

    public NetworkInformation getNetworkInfo(Network network) {
        ConnectivityManager connectivityManager;
        if (network == null || (connectivityManager = this.connectivityManager) == null) {
            return null;
        }
        LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
        if (linkProperties == null) {
            Log.w("gaea.bridge.net.monitor", "Detected unknown network: " + network.toString());
            return null;
        }
        if (linkProperties.getInterfaceName() == null) {
            Log.w("gaea.bridge.net.monitor", "Null interface name for network " + network.toString());
            return null;
        }
        NetworkState networkState = getNetworkState(network);
        NetworkInformation.ConnectionType connectionType = getConnectionType(networkState);
        if (connectionType == NetworkInformation.ConnectionType.CONNECTION_NONE) {
            Log.d("gaea.bridge.net.monitor", "Network " + network.toString() + " is disconnected");
            return null;
        }
        if (connectionType == NetworkInformation.ConnectionType.CONNECTION_UNKNOWN || connectionType == NetworkInformation.ConnectionType.CONNECTION_UNKNOWN_CELLULAR) {
            Log.d("gaea.bridge.net.monitor", "Network " + network.toString() + " connection type is " + connectionType + " because it has type " + networkState.getNetworkType() + " and subtype " + networkState.getNetworkSubType());
        }
        return new NetworkInformation(linkProperties.getInterfaceName(), connectionType, getUnderlyingConnectionTypeForVpn(networkState), networkToNetId(network), getIPAddresses(linkProperties));
    }

    private static NetworkInformation.ConnectionType getUnderlyingConnectionTypeForVpn(NetworkState networkState) {
        if (networkState.getNetworkType() != 17) {
            return NetworkInformation.ConnectionType.CONNECTION_NONE;
        }
        return getConnectionType(networkState.isConnected(), networkState.getUnderlyingNetworkTypeForVpn(), networkState.getUnderlyingNetworkSubtypeForVpn());
    }

    public IPAddress[] getIPAddresses(LinkProperties linkProperties) {
        IPAddress[] iPAddressArr = new IPAddress[linkProperties.getLinkAddresses().size()];
        Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
        int i = 0;
        while (it.hasNext()) {
            iPAddressArr[i] = new IPAddress(it.next().getAddress().getAddress());
            i++;
        }
        return iPAddressArr;
    }

    public static NetworkInformation.ConnectionType getConnectionType(NetworkState networkState) {
        return getConnectionType(networkState.isConnected(), networkState.getNetworkType(), networkState.getNetworkSubType());
    }

    private static long networkToNetId(Network network) {
        return network.getNetworkHandle();
    }

    private static NetworkInformation.ConnectionType getConnectionType(boolean z, int i, int i2) {
        if (!z) {
            return NetworkInformation.ConnectionType.CONNECTION_NONE;
        }
        if (i == 0) {
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return NetworkInformation.ConnectionType.CONNECTION_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return NetworkInformation.ConnectionType.CONNECTION_3G;
                case 13:
                    return NetworkInformation.ConnectionType.CONNECTION_4G;
                default:
                    return NetworkInformation.ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
            }
        }
        if (i == 1) {
            return NetworkInformation.ConnectionType.CONNECTION_WIFI;
        }
        if (i == 6) {
            return NetworkInformation.ConnectionType.CONNECTION_4G;
        }
        if (i == 7) {
            return NetworkInformation.ConnectionType.CONNECTION_BLUETOOTH;
        }
        if (i == 9) {
            return NetworkInformation.ConnectionType.CONNECTION_ETHERNET;
        }
        if (i == 17) {
            return NetworkInformation.ConnectionType.CONNECTION_VPN;
        }
        return NetworkInformation.ConnectionType.CONNECTION_UNKNOWN;
    }

    private NetworkState getNetworkState(Network network) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (network == null || (connectivityManager = this.connectivityManager) == null) {
            return new NetworkState(false, -1, -1, -1, -1);
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
        if (networkInfo == null) {
            Log.w("gaea.bridge.net.monitor", "Couldn't retrieve information from network " + network.toString());
            return new NetworkState(false, -1, -1, -1, -1);
        }
        if (networkInfo.getType() != 17) {
            NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
                return getNetworkState(networkInfo);
            }
            return new NetworkState(networkInfo.isConnected(), 17, -1, networkInfo.getType(), networkInfo.getSubtype());
        }
        if (networkInfo.getType() == 17) {
            if (network.equals(this.connectivityManager.getActiveNetwork()) && (activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 17) {
                return new NetworkState(networkInfo.isConnected(), 17, -1, activeNetworkInfo.getType(), activeNetworkInfo.getSubtype());
            }
            return new NetworkState(networkInfo.isConnected(), 17, -1, -1, -1);
        }
        return getNetworkState(networkInfo);
    }
}
