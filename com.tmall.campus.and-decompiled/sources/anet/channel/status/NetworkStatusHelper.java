package anet.channel.status;

import android.content.Context;
import android.net.Network;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ProxySetting;
import anet.channel.util.StringUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStatusHelper {
    public static boolean started = false;
    public static CopyOnWriteArraySet<INetworkStatusChangeListener> listeners = new CopyOnWriteArraySet<>();
    public static CopyOnWriteArraySet<IVpnProxyStatusChangeListener> statusChangeListeners = new CopyOnWriteArraySet<>();
    public static AtomicInteger curVpnChangeCount = new AtomicInteger();

    public interface INetworkStatusChangeListener {
        void onNetworkStatusChanged(NetworkStatus networkStatus);
    }

    public interface IVpnProxyStatusChangeListener {
        void onVpnProxyStatusChanged(boolean z, boolean z2);
    }

    public enum NetworkStatus {
        NONE,
        NO,
        G2,
        G3,
        G4,
        WIFI,
        G5;

        public AtomicBoolean isLastNone = new AtomicBoolean(false);

        NetworkStatus() {
        }

        public boolean isMobile() {
            return this == G2 || this == G3 || this == G4 || this == G5;
        }

        public boolean isWifi() {
            return this == WIFI;
        }

        public String getType() {
            if (this == G2) {
                return "2G";
            }
            if (this == G3) {
                return "3G";
            }
            if (this == G4) {
                return "4G";
            }
            if (this == G5) {
                return "5G";
            }
            return toString();
        }
    }

    public static void registerVpnProxyStatusListener(IVpnProxyStatusChangeListener iVpnProxyStatusChangeListener) {
        if (iVpnProxyStatusChangeListener != null) {
            statusChangeListeners.add(iVpnProxyStatusChangeListener);
        }
    }

    public static void unregisterVpnProxyStatusListener(IVpnProxyStatusChangeListener iVpnProxyStatusChangeListener) {
        if (iVpnProxyStatusChangeListener != null) {
            statusChangeListeners.remove(iVpnProxyStatusChangeListener);
        }
    }

    public static synchronized void startListener(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        if (started) {
            return;
        }
        NetworkStatusMonitor.context = context;
        NetworkStatusMonitor.registerNetworkReceiver();
        try {
            NetworkStatusMonitor.registerNetworkCallback();
        } catch (Throwable unused) {
            ALog.m356e("awcn.NetworkStatusHelper", "[registerNetworkCallback]error.", null, new Object[0]);
        }
        started = true;
    }

    public static void addStatusChangeListener(INetworkStatusChangeListener iNetworkStatusChangeListener) {
        listeners.add(iNetworkStatusChangeListener);
    }

    public static void removeStatusChangeListener(INetworkStatusChangeListener iNetworkStatusChangeListener) {
        listeners.remove(iNetworkStatusChangeListener);
    }

    public static void notifyStatusChanged(final NetworkStatus networkStatus) {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.NetworkStatusHelper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    for (INetworkStatusChangeListener iNetworkStatusChangeListener : NetworkStatusHelper.listeners) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iNetworkStatusChangeListener.onNetworkStatusChanged(networkStatus);
                        if (System.currentTimeMillis() - jCurrentTimeMillis > 500) {
                            ALog.m356e("awcn.NetworkStatusHelper", "call back cost too much time", null, "listener", iNetworkStatusChangeListener);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    public static NetworkStatus getStatus() {
        return NetworkStatusMonitor.status;
    }

    public static String getNetworkSubType() {
        return NetworkStatusMonitor.subType;
    }

    public static String getApn() {
        return NetworkStatusMonitor.apn;
    }

    public static String getMcc() {
        String mcc = NetworkStatusMonitor.getMcc();
        if ("".equalsIgnoreCase(mcc)) {
            return "def.";
        }
        return mcc + ".";
    }

    public static String getCarrier() {
        return NetworkStatusMonitor.carrier;
    }

    public static boolean isInternalAddr() {
        return NetworkStatusMonitor.isInternalAddr();
    }

    public static String getRealMcc() {
        return NetworkStatusMonitor.getRealMcc();
    }

    public static String getSimOp() {
        return NetworkStatusMonitor.simOp;
    }

    public static boolean isRoaming() {
        return NetworkStatusMonitor.isRoaming;
    }

    public static String getWifiBSSID() {
        return NetworkStatusMonitor.bssid;
    }

    public static String getWifiSSID() {
        return NetworkStatusMonitor.ssid;
    }

    public static NetworkStatus getNetworkStatus(Network network) {
        return NetworkStatusMonitor.getNetworkStatus(network);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isConnected() {
        boolean z = NetworkStatusMonitor.isNetworkAvailable;
        if (!z) {
            z = true;
            try {
                NetworkInfo networkInfo = NetworkStatusMonitor.getNetworkInfo();
                if (networkInfo != null) {
                    if (!networkInfo.isConnected()) {
                        z = false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (z && NetworkStatusMonitor.status == NetworkStatus.NO) {
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.NetworkStatusHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    if (NetworkStatusMonitor.status != NetworkStatus.NO) {
                        return;
                    }
                    NetworkStatusMonitor.checkNetworkStatus();
                }
            });
        }
        return z;
    }

    public static boolean isProxy() {
        NetworkStatus networkStatus = NetworkStatusMonitor.status;
        String str = NetworkStatusMonitor.apn;
        if (networkStatus == NetworkStatus.WIFI && getWifiProxy() != null) {
            return true;
        }
        if (!networkStatus.isMobile()) {
            return false;
        }
        if (str.contains("wap")) {
            return true;
        }
        ProxySetting.get();
        return false;
    }

    public static String getProxyType() {
        NetworkStatus networkStatus = NetworkStatusMonitor.status;
        if (networkStatus == NetworkStatus.WIFI && getWifiProxy() != null) {
            return AtomString.ATOM_proxy;
        }
        if (networkStatus.isMobile() && NetworkStatusMonitor.apn.contains("wap")) {
            return "wap";
        }
        if (networkStatus.isMobile()) {
            ProxySetting.get();
            return "";
        }
        return "";
    }

    public static Pair<String, Integer> getWifiProxy() {
        if (NetworkStatusMonitor.status != NetworkStatus.WIFI) {
            return null;
        }
        return NetworkStatusMonitor.proxy;
    }

    public static void printNetworkDetail() {
        try {
            NetworkStatus status = getStatus();
            StringBuilder sb = new StringBuilder(128);
            sb.append("\nNetwork detail*******************************\n");
            sb.append("Status: ");
            sb.append(status.getType());
            sb.append('\n');
            sb.append("Subtype: ");
            sb.append(getNetworkSubType());
            sb.append('\n');
            if (status != NetworkStatus.NO) {
                if (status.isMobile()) {
                    sb.append("Apn: ");
                    sb.append(getApn());
                    sb.append('\n');
                    sb.append("Carrier: ");
                    sb.append(getCarrier());
                    sb.append('\n');
                } else {
                    sb.append("BSSID: ");
                    sb.append(getWifiBSSID());
                    sb.append('\n');
                    sb.append("SSID: ");
                    sb.append(getWifiSSID());
                    sb.append('\n');
                }
            }
            if (isProxy()) {
                sb.append("Proxy: ");
                sb.append(getProxyType());
                sb.append('\n');
                Pair<String, Integer> wifiProxy = getWifiProxy();
                if (wifiProxy != null) {
                    sb.append("ProxyHost: ");
                    sb.append((String) wifiProxy.first);
                    sb.append('\n');
                    sb.append("ProxyPort: ");
                    sb.append(wifiProxy.second);
                    sb.append('\n');
                }
            }
            sb.append("*********************************************");
            ALog.m357i("awcn.NetworkStatusHelper", sb.toString(), null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static String getUniqueId(NetworkStatus networkStatus) {
        if (AwcnConfig.isVpnChangeDetectOpened()) {
            return StrategyCenter.getInstance().getUniqueId(networkStatus);
        }
        if (networkStatus.isWifi()) {
            String strMd5ToHex = StringUtils.md5ToHex(getWifiBSSID());
            return "WIFI$" + (TextUtils.isEmpty(strMd5ToHex) ? "" : strMd5ToHex);
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        return networkStatus.getType() + "$" + getApn();
    }

    public static int getRestrictBackgroundStatus() {
        return NetworkStatusMonitor.getRestrictBackgroundStatus();
    }

    public static Network getCellularNetwork() {
        return NetworkStatusMonitor.getCellularNetwork();
    }

    public static String getFormatNetwork() {
        return NetworkStatusMonitor.formatNetwork();
    }

    public static boolean isVpn() {
        return NetworkStatusMonitor.isVPN();
    }

    public static String getLowPowerMode() {
        return NetworkStatusMonitor.getLowPowerMode();
    }

    public static boolean isSavePower() {
        return NetworkStatusMonitor.isSavePower();
    }

    public static boolean isAccessPointChange(String str, String str2, String str3) {
        return NetworkStatusMonitor.isAccessPointChange(str, str2, str3);
    }

    public static int isWifiRestricted() {
        return NetworkStatusMonitor.isNetworkRestricted(1) ? 1 : 0;
    }

    public static int isCellularRestricted() {
        return NetworkStatusMonitor.isNetworkRestricted(0) ? 1 : 0;
    }

    public static int isAirplaneMode() {
        return NetworkStatusMonitor.isAirplaneMode() ? 1 : 0;
    }
}
