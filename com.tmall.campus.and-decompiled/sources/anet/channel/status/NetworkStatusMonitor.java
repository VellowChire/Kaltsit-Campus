package anet.channel.status;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.assist.ICapability;
import anet.channel.assist.IDualWifiCapability;
import anet.channel.assist.NetworkAssist;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import anet.channel.util.StringUtils;
import anet.channel.util.Utils;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.resourceguardian.api.ResourceGuardianApi;
import com.taobao.android.resourceguardian.data.model.PerformanceWarningInfo;
import com.taobao.application.common.ApmManager;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStatusMonitor {
    public static Method getSubInfoMethod;
    public static Network sCellularNetwork;
    public static String[] dftDnsNames = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
    public static volatile Context context = null;
    public static volatile boolean isNetworkAvailable = false;
    public static volatile NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.NetworkStatus.NONE;
    public static volatile String subType = "unknown";
    public static volatile String apn = "";
    public static volatile String ssid = "";
    public static volatile String bssid = "";
    public static volatile String carrier = "unknown";
    public static volatile String mcc = "";
    public static volatile String simOp = "";
    public static volatile Pair<String, Integer> proxy = null;
    public static volatile boolean isRoaming = false;
    public static volatile List<InetAddress> dnsServers = Collections.EMPTY_LIST;
    public static volatile boolean isRegistered = false;
    public static volatile boolean isNetworkCallbackRegistered = false;
    public static ConnectivityManager mConnectivityManager = null;
    public static TelephonyManager mTelephonyManager = null;
    public static WifiManager mWifiManager = null;
    public static SubscriptionManager subscriptionManager = null;
    public static ConnectivityManager.NetworkCallback networkCallback = null;
    public static int isVPN = -1;
    public static long lastStatusChangeTime = -1;
    public static long lastSavePowerTime = System.currentTimeMillis();
    public static boolean isSavePower = false;
    public static int lowPowerVal = -1;
    public static String accessPoint = "network_def";
    public static String clientIp = "network_def";
    public static NetworkInfo defNetworkInfo = null;
    public static ConcurrentHashMap<Network, NetworkInfo> networkInfoMap = new ConcurrentHashMap<>();
    public static final Object monitorLock = new Object();
    public static BroadcastReceiver receiver = new BroadcastReceiver() { // from class: anet.channel.status.NetworkStatusMonitor.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, final Intent intent) {
            if (ALog.isPrintLog(1)) {
                ALog.m354d("awcn.NetworkStatusMonitor", "receiver:" + intent.getAction(), null, new Object[0]);
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.NetworkStatusMonitor.3.1
                @Override // java.lang.Runnable
                public void run() {
                    NetworkStatusMonitor.dueToBroadcastReceiver(intent);
                }
            });
        }
    };

    public static void registerNetworkReceiver() {
        if (isRegistered || context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.PROXY_CHANGE");
        try {
            context.registerReceiver(receiver, intentFilter);
        } catch (Exception unused) {
            ALog.m356e("awcn.NetworkStatusMonitor", "registerReceiver failed", null, new Object[0]);
        }
        if (AwcnConfig.isAsyncIpStackDetect()) {
            initNetworkStatus();
        } else {
            checkNetworkStatus();
        }
        isRegistered = true;
    }

    public static void registerNetworkCallback() {
        if (isNetworkCallbackRegistered) {
            return;
        }
        NetworkInfo networkInfo = getNetworkInfo();
        isNetworkAvailable = networkInfo != null && networkInfo.isConnected();
        mConnectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: anet.channel.status.NetworkStatusMonitor.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                super.onLinkPropertiesChanged(network, linkProperties);
                NetworkStatusMonitor.dnsServers = new ArrayList(linkProperties.getDnsServers());
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo]network onLost", null, "network", network.toString());
                NetworkStatusMonitor.isNetworkAvailable = false;
                NetworkStatusMonitor.clearNetworkInfo(null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo]network onAvailable", null, "network", network.toString());
                NetworkStatusMonitor.isNetworkAvailable = true;
                NetworkStatusMonitor.clearNetworkInfo(null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                super.onCapabilitiesChanged(network, networkCapabilities);
                NetworkStatusMonitor.dueToCapabilitiesVpnChanged(networkCapabilities);
            }
        });
        try {
            registerCellularNetworkCallback();
        } catch (Throwable unused) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[registerCellularNetworkCallback]error.", null, new Object[0]);
        }
        isNetworkCallbackRegistered = true;
    }

    @TargetApi(21)
    public static void registerCellularNetworkCallback() {
        if (AwcnConfig.isMultiPathMonitorEnable()) {
            if (Utils.isHarmonyOS() && !AwcnConfig.isInHarmonyWhiteList(Utils.getHarmonyVersion())) {
                ALog.m356e("awcn.NetworkStatusMonitor", "close multi path in harmonyOS system.", null, new Object[0]);
                return;
            }
            ALog.m356e("awcn.NetworkStatusMonitor", "[registerCellularNetworkCallback]", null, new Object[0]);
            mConnectivityManager.requestNetwork(new NetworkRequest.Builder().addTransportType(0).addCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: anet.channel.status.NetworkStatusMonitor.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    Network unused = NetworkStatusMonitor.sCellularNetwork = network;
                    NetworkStatusMonitor.clearNetworkInfo(network);
                    ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo]TRANSPORT_CELLULAR onAvailable", null, "network", network.toString());
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    Network unused = NetworkStatusMonitor.sCellularNetwork = null;
                    NetworkStatusMonitor.clearNetworkInfo(network);
                    ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo]TRANSPORT_CELLULAR onLost", null, "network", network.toString());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0013 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:7:0x0008, B:9:0x000e, B:15:0x0018, B:17:0x001c, B:12:0x0013), top: B:24:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean dueToVpnChange(NetworkCapabilities networkCapabilities, int i) {
        boolean z;
        z = false;
        if (networkCapabilities != null) {
            try {
                if (networkCapabilities.hasTransport(4)) {
                    isVPN = 1;
                } else {
                    isVPN = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i != -1 || isVPN != 0) {
            if (i != isVPN) {
                z = true;
            }
        }
        return z;
    }

    public static synchronized void dueToCapabilitiesVpnChanged(NetworkCapabilities networkCapabilities) {
        try {
            int i = isVPN;
            dueToVpnChanged(dueToVpnChange(networkCapabilities, i), System.currentTimeMillis(), i, NetworkStatusHelper.isProxy());
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[ap][VPN] onReceive error=" + th.toString(), null, new Object[0]);
        }
    }

    public static synchronized void dueToVpnChanged(boolean z, long j, int i, boolean z2) {
        if (z) {
            try {
            } finally {
            }
            if (AwcnConfig.isVpnOptOpened()) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[ap][VPN] onReceive, isVPN=" + isVPN + " ,lastIsVPN=" + i + " ,isProxy=" + NetworkStatusHelper.isProxy() + ", lastIsProxy=" + z2 + ", new proxy " + proxy + " ,curVpnChangeCount =" + NetworkStatusHelper.curVpnChangeCount.get(), null, new Object[0]);
                long j2 = lastStatusChangeTime;
                long j3 = j - j2;
                if (j2 != -1 && j3 <= AwcnConfig.getVpnListenTimeInterval()) {
                    ALog.m356e("awcn.NetworkStatusMonitor", "[ap][VPN] onReceive curStatusChangeTimeInterval <= VpnListenTimeInterval(3s)", null, "timeInterval", Long.valueOf(j3));
                    return;
                }
                lastStatusChangeTime = j;
                if (NetworkStatusHelper.curVpnChangeCount.get() > AwcnConfig.getVpnFgChangeCount()) {
                    ALog.m356e("awcn.NetworkStatusMonitor", "[ap][VPN] onReceive curVpnChangeCount(" + NetworkStatusHelper.curVpnChangeCount.get() + ") > VpnFgChangeCount(5次)", null, new Object[0]);
                    return;
                }
                NetworkStatusHelper.curVpnChangeCount.incrementAndGet();
                Iterator<NetworkStatusHelper.IVpnProxyStatusChangeListener> it = NetworkStatusHelper.statusChangeListeners.iterator();
                while (it.hasNext()) {
                    it.next().onVpnProxyStatusChanged(isVPN(), NetworkStatusHelper.isProxy());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void dueToBroadcastReceiver(Intent intent) {
        try {
            int i = isVPN;
            boolean zIsProxy = NetworkStatusHelper.isProxy();
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = true;
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                checkNetworkStatus();
                for (Network network : mConnectivityManager.getAllNetworks()) {
                    dueToVpnChange(mConnectivityManager.getNetworkCapabilities(network), i);
                }
                boolean z2 = ((i == -1 && isVPN == 0) || i == isVPN) ? false : true;
                if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                    proxy = parseWifiProxy();
                    if (zIsProxy == NetworkStatusHelper.isProxy()) {
                        z = false;
                    }
                    z2 = z;
                }
                dueToVpnChanged(z2, jCurrentTimeMillis, i, zIsProxy);
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[ap][VPN] onReceive error=" + th.toString(), null, new Object[0]);
        }
    }

    public static void initNetworkStatus() {
        NetworkInfo networkInfo;
        boolean z;
        ALog.m354d("awcn.NetworkStatusMonitor", "[initNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = status;
        String str = apn;
        String str2 = ssid;
        String network = formatNetwork();
        boolean z2 = true;
        try {
            try {
                networkInfo = getNetworkInfo();
                z = false;
            } catch (Exception e) {
                ALog.m355e("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e, new Object[0]);
                resetStatus(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                networkInfo = null;
                z = true;
            }
            if (!z) {
                if (networkInfo == null || !networkInfo.isConnected()) {
                    resetStatus(NetworkStatusHelper.NetworkStatus.NO, "no network");
                    ALog.m357i("awcn.NetworkStatusMonitor", "initNetworkStatus", null, "no network");
                } else {
                    ALog.m357i("awcn.NetworkStatusMonitor", "initNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfo.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfo.isAvailable()), "info.getType", Integer.valueOf(networkInfo.getType()));
                    if (networkInfo.getType() == 0) {
                        String subtypeName = networkInfo.getSubtypeName();
                        String strReplace = TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(TextNode.PADDING_TEXT, "");
                        resetStatus(parseNetworkStatus(networkInfo.getSubtype(), strReplace), strReplace);
                        apn = parseExtraInfo(networkInfo.getExtraInfo());
                        parseCarrierInfo();
                        parseMcc();
                    } else if (networkInfo.getType() == 1) {
                        resetStatus(NetworkStatusHelper.NetworkStatus.WIFI, UtilityImpl.NET_TYPE_WIFI);
                        bssid = "02:00:00:00:00:00";
                        ssid = "<unknown ssid>";
                        parseMcc();
                        carrier = UtilityImpl.NET_TYPE_WIFI;
                        simOp = UtilityImpl.NET_TYPE_WIFI;
                        proxy = parseWifiProxy();
                        ICapability capability = NetworkAssist.getAssistManager().getCapability(2);
                        if (capability != null && capability.isEnable()) {
                            ((IDualWifiCapability) capability).request();
                        }
                    } else {
                        resetStatus(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                    }
                    isRoaming = networkInfo.isRoaming();
                    ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.NetworkStatusMonitor.4
                        @Override // java.lang.Runnable
                        public void run() {
                            Inet64Util.startIpStackDetect();
                        }
                    });
                }
            }
            if (status == networkStatus && apn.equalsIgnoreCase(str) && ssid.equalsIgnoreCase(str2)) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                NetworkStatusHelper.printNetworkDetail();
            }
            AnalysisFactory.getV3Instance().recordAppStatus("Network_Changed", network + " -> " + formatNetwork());
            AtomicBoolean atomicBoolean = status.isLastNone;
            NetworkStatusHelper.NetworkStatus networkStatus2 = NetworkStatusHelper.NetworkStatus.NONE;
            atomicBoolean.set(networkStatus == networkStatus2);
            StringBuilder sb = new StringBuilder();
            sb.append("[initNetworkStatus] isLastNone = ");
            if (networkStatus != networkStatus2) {
                z2 = false;
            }
            sb.append(z2);
            ALog.m356e("awcn.NetworkStatusMonitor", sb.toString(), null, new Object[0]);
            NetworkStatusHelper.notifyStatusChanged(status);
        } catch (Exception e2) {
            ALog.m355e("awcn.NetworkStatusMonitor", "initNetworkStatus", null, e2, new Object[0]);
        }
    }

    public static void checkNetworkStatus() {
        NetworkInfo networkInfo;
        boolean z;
        ALog.m354d("awcn.NetworkStatusMonitor", "[checkNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = status;
        String str = apn;
        String str2 = ssid;
        String network = formatNetwork();
        boolean z2 = true;
        try {
            try {
                networkInfo = getNetworkInfo();
                z = false;
            } catch (Exception e) {
                ALog.m355e("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e, new Object[0]);
                resetStatus(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                networkInfo = null;
                z = true;
            }
            if (!z) {
                if (networkInfo == null || !networkInfo.isConnected()) {
                    resetStatus(NetworkStatusHelper.NetworkStatus.NO, "no network");
                    ALog.m357i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "no network");
                } else {
                    ALog.m357i("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfo.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfo.isAvailable()), "info.getType", Integer.valueOf(networkInfo.getType()));
                    if (networkInfo.getType() == 0) {
                        String subtypeName = networkInfo.getSubtypeName();
                        String strReplace = TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(TextNode.PADDING_TEXT, "");
                        resetStatus(parseNetworkStatus(networkInfo.getSubtype(), strReplace), strReplace);
                        apn = parseExtraInfo(networkInfo.getExtraInfo());
                        parseCarrierInfo();
                    } else if (networkInfo.getType() == 1) {
                        resetStatus(NetworkStatusHelper.NetworkStatus.WIFI, UtilityImpl.NET_TYPE_WIFI);
                        bssid = "02:00:00:00:00:00";
                        ssid = "<unknown ssid>";
                        carrier = UtilityImpl.NET_TYPE_WIFI;
                        simOp = UtilityImpl.NET_TYPE_WIFI;
                        proxy = parseWifiProxy();
                        ICapability capability = NetworkAssist.getAssistManager().getCapability(2);
                        if (capability != null && capability.isEnable()) {
                            ((IDualWifiCapability) capability).request();
                        }
                    } else {
                        resetStatus(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                    }
                    isRoaming = networkInfo.isRoaming();
                    Inet64Util.startIpStackDetect();
                }
            }
            if (status == networkStatus && apn.equalsIgnoreCase(str) && ssid.equalsIgnoreCase(str2)) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                NetworkStatusHelper.printNetworkDetail();
            }
            AnalysisFactory.getV3Instance().recordAppStatus("Network_Changed", network + " -> " + formatNetwork());
            AtomicBoolean atomicBoolean = status.isLastNone;
            NetworkStatusHelper.NetworkStatus networkStatus2 = NetworkStatusHelper.NetworkStatus.NONE;
            atomicBoolean.set(networkStatus == networkStatus2);
            StringBuilder sb = new StringBuilder();
            sb.append("[checkNetworkStatus] isLastNone = ");
            if (networkStatus != networkStatus2) {
                z2 = false;
            }
            sb.append(z2);
            ALog.m356e("awcn.NetworkStatusMonitor", sb.toString(), null, new Object[0]);
            NetworkStatusHelper.notifyStatusChanged(status);
        } catch (Exception e2) {
            ALog.m355e("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e2, new Object[0]);
        }
    }

    public static String formatNetwork() {
        StringBuilder sb = new StringBuilder();
        sb.append(status.getType());
        sb.append("_");
        sb.append(subType);
        if (status != NetworkStatusHelper.NetworkStatus.NO && status != NetworkStatusHelper.NetworkStatus.NONE) {
            if (status.isMobile()) {
                sb.append("_");
                sb.append(apn);
                sb.append("_");
                sb.append(carrier);
            } else {
                sb.append("_");
                sb.append(ssid);
                sb.append("_");
                sb.append(bssid);
            }
        }
        return sb.toString();
    }

    public static void resetStatus(NetworkStatusHelper.NetworkStatus networkStatus, String str) {
        status = networkStatus;
        subType = str;
        apn = "";
        ssid = "";
        bssid = "";
        proxy = null;
        carrier = "";
        simOp = "";
    }

    public static NetworkStatusHelper.NetworkStatus parseNetworkStatus(int i, String str) {
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NetworkStatusHelper.NetworkStatus.G2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return NetworkStatusHelper.NetworkStatus.G3;
            case 13:
            case 18:
            case 19:
                return NetworkStatusHelper.NetworkStatus.G4;
            case 20:
                return NetworkStatusHelper.NetworkStatus.G5;
            default:
                if (str.equalsIgnoreCase("TD-SCDMA") || str.equalsIgnoreCase("WCDMA") || str.equalsIgnoreCase("CDMA2000")) {
                    return NetworkStatusHelper.NetworkStatus.G3;
                }
                return NetworkStatusHelper.NetworkStatus.NONE;
        }
    }

    public static String parseExtraInfo(String str) {
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.contains("cmwap")) {
                return "cmwap";
            }
            if (lowerCase.contains("uniwap")) {
                return "uniwap";
            }
            if (lowerCase.contains("3gwap")) {
                return "3gwap";
            }
            if (lowerCase.contains("ctwap")) {
                return "ctwap";
            }
            if (lowerCase.contains("cmnet")) {
                return "cmnet";
            }
            if (lowerCase.contains("uninet")) {
                return "uninet";
            }
            if (lowerCase.contains("3gnet")) {
                return "3gnet";
            }
            if (lowerCase.contains("ctnet")) {
                return "ctnet";
            }
        }
        return "unknown";
    }

    public static void parseCarrierInfo() {
        try {
            if (mTelephonyManager == null) {
                mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
            }
            simOp = mTelephonyManager.getSimOperator();
            if (subscriptionManager == null) {
                SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context);
                subscriptionManager = subscriptionManagerFrom;
                getSubInfoMethod = subscriptionManagerFrom.getClass().getDeclaredMethod("getDefaultDataSubscriptionInfo", new Class[0]);
            }
            Method method = getSubInfoMethod;
            if (method != null) {
                carrier = ((SubscriptionInfo) method.invoke(subscriptionManager, new Object[0])).getCarrierName().toString();
            }
        } catch (Exception unused) {
        }
    }

    public static String parseMcc() {
        try {
            if (mTelephonyManager == null) {
                mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
            }
            mcc = mTelephonyManager.getSimCountryIso();
        } catch (Exception unused) {
        }
        return mcc;
    }

    public static String getMcc() {
        try {
            if ("".equalsIgnoreCase(mcc)) {
                mcc = parseMcc();
            }
        } catch (Exception unused) {
        }
        return mcc;
    }

    public static boolean isInternalAddr() {
        if ("".equalsIgnoreCase(mcc)) {
            mcc = parseMcc();
        }
        return "".equalsIgnoreCase(mcc) || AdvanceSetting.CLEAR_NOTIFICATION.equalsIgnoreCase(mcc);
    }

    public static String getRealMcc() {
        return mcc;
    }

    public static NetworkInfo getNetworkInfo() {
        try {
            initConnectivityManager();
            if (!AwcnConfig.isNetworkInfoEnable()) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo] use old getNetworkInfo", null, new Object[0]);
                return mConnectivityManager.getActiveNetworkInfo();
            }
            if (defNetworkInfo != null) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo][new] defNetworkInfo already exist!", null, new Object[0]);
                return defNetworkInfo;
            }
            synchronized (monitorLock) {
                try {
                    if (defNetworkInfo == null) {
                        defNetworkInfo = mConnectivityManager.getActiveNetworkInfo();
                        ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo][new] defNetworkInfo update finish!", null, new Object[0]);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo] getNetworkInfo 1 fail!", null, "error", th);
        }
        return defNetworkInfo;
    }

    public static NetworkInfo getNetworkInfo(Network network) {
        try {
            if (network == null) {
                return getNetworkInfo();
            }
            initConnectivityManager();
            if (!AwcnConfig.isNetworkInfoEnable()) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo] use old getNetworkInfo 2", null, "network", network.toString());
                return mConnectivityManager.getNetworkInfo(network);
            }
            if (networkInfoMap == null) {
                networkInfoMap = new ConcurrentHashMap<>();
            }
            NetworkInfo networkInfo = networkInfoMap.get(network);
            if (networkInfo != null) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo][new] 2, networkInfo already exist!", null, "network", network.toString());
                return networkInfo;
            }
            synchronized (monitorLock) {
                try {
                    NetworkInfo networkInfo2 = mConnectivityManager.getNetworkInfo(network);
                    if (networkInfo2 != null) {
                        networkInfoMap.put(network, networkInfo2);
                        ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo][new] 2, networkInfo update finish!", null, "network", network.toString());
                        return networkInfo2;
                    }
                    ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo][new] 2, networkInfo update fail, networkInfo get null!", null, "network", network.toString());
                } finally {
                }
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo] getNetworkInfo 2 fail!", null, "error", th);
        }
        return null;
    }

    public static void initConnectivityManager() {
        if (mConnectivityManager == null) {
            synchronized (monitorLock) {
                try {
                    if (mConnectivityManager == null) {
                        mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    }
                } finally {
                }
            }
        }
    }

    public static void clearNetworkInfo(Network network) {
        try {
            synchronized (monitorLock) {
                try {
                    defNetworkInfo = null;
                    ConcurrentHashMap<Network, NetworkInfo> concurrentHashMap = networkInfoMap;
                    if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                        if (network != null) {
                            networkInfoMap.remove(network);
                        } else {
                            networkInfoMap.clear();
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[NetworkInfo] clearNetworkInfo fail!", null, "error", th);
        }
    }

    public static NetworkStatusHelper.NetworkStatus getNetworkStatus(Network network) {
        NetworkInfo networkInfo = getNetworkInfo(network);
        if (networkInfo == null) {
            return null;
        }
        String subtypeName = networkInfo.getSubtypeName();
        return parseNetworkStatus(networkInfo.getSubtype(), TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(TextNode.PADDING_TEXT, ""));
    }

    public static Pair<String, Integer> parseWifiProxy() {
        try {
            String property = System.getProperty("http.proxyHost");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return Pair.create(property, Integer.valueOf(Integer.parseInt(System.getProperty("http.proxyPort"))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int getRestrictBackgroundStatus() {
        if (mConnectivityManager != null) {
            return mConnectivityManager.getRestrictBackgroundStatus();
        }
        return -1;
    }

    public static Network getCellularNetwork() {
        if (status == NetworkStatusHelper.NetworkStatus.WIFI) {
            return sCellularNetwork;
        }
        return null;
    }

    public static boolean isVPN() {
        if (isVPN == -1) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[VPN] isVPN, not registerVPNCallback or this method not support", null, new Object[0]);
        }
        return isVPN == 1;
    }

    public static int getLowPowerVal() {
        try {
            PerformanceWarningInfo performanceInfo = ResourceGuardianApi.getPerformanceInfo(4, 401, 199);
            if (performanceInfo != null && performanceInfo.value != null && !performanceInfo.value.isEmpty()) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[LowPower] getLowPower value=" + performanceInfo.value, null, new Object[0]);
                return Integer.parseInt(performanceInfo.value);
            }
            ALog.m356e("awcn.NetworkStatusMonitor", "[LowPower] getLowPower not ready or not support!!", null, new Object[0]);
            return -1;
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[LowPower] getLowPower fail, e=" + th.toString(), null, new Object[0]);
            return -1;
        }
    }

    public static synchronized void updatePowerMode() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - lastSavePowerTime >= AwcnConfig.getSavePowerTimeInterval()) {
                lastSavePowerTime = jCurrentTimeMillis;
                isSavePower = ApmManager.getAppPreferences().getBoolean("saveMode", false);
                lowPowerVal = getLowPowerVal();
            }
        } finally {
        }
    }

    public static synchronized String getLowPowerMode() {
        updatePowerMode();
        int i = lowPowerVal;
        if (i < 0) {
            return "";
        }
        if (i > 20) {
            return "normal";
        }
        if (i > 10 && i <= 20) {
            return "low";
        }
        return "exlow";
    }

    public static synchronized boolean isSavePower() {
        return isSavePower;
    }

    public static boolean isAccessPointChange(String str, String str2, String str3) {
        boolean zIsStringEqual;
        if (str == null && str2 != null) {
            zIsStringEqual = StringUtils.isStringEqual(clientIp, str2);
        } else {
            zIsStringEqual = StringUtils.isStringEqual(accessPoint, str);
        }
        boolean z = !zIsStringEqual;
        if (z) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[DetectOpt] [amdc_file] AccessPointChange!! newAccessPoint=" + str + " ,accessPoint=" + accessPoint + " ,newClientIp=" + str2 + " ,clientIp=" + clientIp, null, AgooConstants.MESSAGE_FLAG, Boolean.valueOf(z), "uniqueId", str3);
        }
        accessPoint = str;
        clientIp = str2;
        return z;
    }

    public static boolean isNetworkRestricted(int i) {
        try {
            if (mConnectivityManager == null && context != null) {
                mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            }
            Network activeNetwork = mConnectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] active networks null, isNetworkRestricted is false!", null, new Object[0]);
                return false;
            }
            NetworkCapabilities networkCapabilities = mConnectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] networkCapabilities null, isNetworkRestricted is false!", null, new Object[0]);
                return false;
            }
            int i2 = i == 0 ? 0 : 1;
            boolean zHasTransport = networkCapabilities.hasTransport(i2);
            boolean zHasCapability = networkCapabilities.hasCapability(17);
            boolean z = !networkCapabilities.hasCapability(13);
            ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] isNetworkRestricted", null, "hasCaptivePortal", Boolean.valueOf(zHasCapability), "isRestricted", Boolean.valueOf(z), "networkType", Integer.valueOf(i2), "isNetworkType", Boolean.valueOf(zHasTransport));
            if (zHasTransport) {
                return zHasCapability || z;
            }
            return false;
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] isNetworkRestricted error=" + th.toString(), null, new Object[0]);
            return false;
        }
    }

    public static boolean isAirplaneMode() {
        try {
            boolean z = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
            ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] ", null, "isAirplaneMode", Boolean.valueOf(z));
            return z;
        } catch (Throwable th) {
            ALog.m356e("awcn.NetworkStatusMonitor", "[RUM] isAirplaneModeOn error=" + th.toString(), null, new Object[0]);
            return false;
        }
    }
}
