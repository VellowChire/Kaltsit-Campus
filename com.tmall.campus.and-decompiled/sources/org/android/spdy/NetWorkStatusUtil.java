package org.android.spdy;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import anet.channel.status.NetworkStatusHelper;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.android.adapter.AppLifecycle;
import org.android.adapter.SwitchConfig;
import org.android.netutil.UtilTool;

/* JADX INFO: loaded from: classes8.dex */
public class NetWorkStatusUtil {
    static final int NETWORK_STATUS_DUAL = 3;
    static final int NETWORK_STATUS_MOBILE = 2;
    static final int NETWORK_STATUS_NONE = 0;
    static final int NETWORK_STATUS_WIFI = 1;
    static final String TAG = "tnetsdk.NetWorkStatusUtil";
    static volatile Network cellularNetwork = null;
    private static ConnectivityManager connectivityManager = null;
    static int initErrCode = -1;
    static String initExceptionMsg = null;
    static boolean init_succ = false;
    private static StringBuilder multiNetEnvTrace;
    static volatile Network wifiNetwork;
    static volatile InterfaceStatus currentInterfaceStatus = InterfaceStatus.ACTIVE_INTERFACE_NONE;
    static CopyOnWriteArraySet<NetworkStatusChangeListener> interfaceListeners = new CopyOnWriteArraySet<>();

    public interface NetworkStatusChangeListener {
        void onNetworkStatusChanged(InterfaceStatus interfaceStatus, boolean z);
    }

    public static boolean isWifi() {
        try {
            return NetworkStatusHelper.getStatus().isWifi();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isMobile() {
        try {
            return NetworkStatusHelper.getStatus().isMobile();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isSupportMultiNetwork() {
        return SwitchConfig.isMultiNetworkEnable() && isInMultiNetworkBrandWhiteList();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void registerNetwork(Context context) {
        if (context != null) {
            try {
                if (isSupportMultiNetwork()) {
                    registerCellularNetworkListen(context);
                    registerWifiNetworkListen(context);
                    init_succ = true;
                    initErrCode = 0;
                } else if (context == null) {
                    initErrCode = 1;
                } else if (!SwitchConfig.isMultiNetworkEnable()) {
                    initErrCode = 2;
                } else if (!isInMultiNetworkBrandWhiteList()) {
                    initErrCode = 4;
                }
            } catch (Exception e) {
                e.printStackTrace();
                spduLog.Tloge(TAG, "", "registerNetwork error", e);
                initExceptionMsg = e.getMessage();
                initErrCode = 5;
            }
        }
        Object[] objArr = new Object[4];
        objArr[0] = "succ";
        objArr[1] = Boolean.valueOf(initErrCode == 0);
        objArr[2] = TLogEventConst.PARAM_ERR_CODE;
        objArr[3] = Integer.valueOf(initErrCode);
        spduLog.Tloge(TAG, "", "[registerNetwork]", objArr);
    }

    public static String getMultiNetEnvTrace() {
        try {
            if (multiNetEnvTrace == null) {
                StringBuilder sb = new StringBuilder(32);
                multiNetEnvTrace = sb;
                sb.append("err=");
                sb.append(initErrCode);
                sb.append(",level=");
                sb.append(Build.VERSION.SDK_INT);
                sb.append(",hmOs=");
                sb.append(UtilTool.isHarmonyOS());
                sb.append(",hmVersin=");
                sb.append(UtilTool.getHarmonyVersion());
                sb.append(",hmWhite=");
                sb.append(SwitchConfig.isInMultiNetworkHarmonyWhiteList(UtilTool.getHarmonyVersion()));
                if (initExceptionMsg != null) {
                    StringBuilder sb2 = multiNetEnvTrace;
                    sb2.append(",exMsg=");
                    sb2.append(initExceptionMsg);
                }
            }
        } catch (Exception unused) {
        }
        StringBuilder sb3 = multiNetEnvTrace;
        return sb3 != null ? sb3.toString() : "null";
    }

    @TargetApi(21)
    public static void registerCellularNetworkListen(Context context) {
        if (connectivityManager == null) {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0).addCapability(12);
        connectivityManager.requestNetwork(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: org.android.spdy.NetWorkStatusUtil.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                NetWorkStatusUtil.cellularNetwork = network;
                NetWorkStatusUtil.updataInterfaceStatus(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, true);
                spduLog.Tloge(NetWorkStatusUtil.TAG, "", "TRANSPORT_CELLULAR onAvailable", "cellularNetwork", network);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                NetWorkStatusUtil.cellularNetwork = null;
                NetWorkStatusUtil.updataInterfaceStatus(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, false);
                spduLog.Tloge(NetWorkStatusUtil.TAG, "", "TRANSPORT_CELLULAR onLost", "cellularNetwork", network);
            }
        });
        spduLog.Tloge(TAG, "", "registerCellularNetwork success", new Object[0]);
    }

    @TargetApi(21)
    public static void registerWifiNetworkListen(Context context) {
        if (connectivityManager == null) {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1).addCapability(12);
        connectivityManager.requestNetwork(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: org.android.spdy.NetWorkStatusUtil.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                NetWorkStatusUtil.wifiNetwork = network;
                NetWorkStatusUtil.updataInterfaceStatus(InterfaceStatus.ACTIVE_INTERFACE_WIFI, true);
                spduLog.Tloge(NetWorkStatusUtil.TAG, "", "TRANSPORT_WIFI onAvailable", "wifiNetwork", network);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                NetWorkStatusUtil.wifiNetwork = null;
                NetWorkStatusUtil.updataInterfaceStatus(InterfaceStatus.ACTIVE_INTERFACE_WIFI, false);
                spduLog.Tloge(NetWorkStatusUtil.TAG, "", "TRANSPORT_WIFI onLost", "wifiNetwork", network);
            }
        });
        spduLog.Tloge(TAG, "", "registerWifiNetwork success", new Object[0]);
    }

    @TargetApi(23)
    public static int bindSocketFdUnderCellularNetwork(int i) {
        try {
            if (cellularNetwork != null && (!AppLifecycle.isLastEnterBackgroundLong() || !SwitchConfig.isInBackgroundMultiNetworkBrandBlockList())) {
                cellularNetwork.bindSocket(ParcelFileDescriptor.fromFd(i).getFileDescriptor());
                spduLog.Tloge(TAG, "", "bind cellular succ", "fd", Integer.valueOf(i), "cellularNetwork", cellularNetwork);
                return 0;
            }
            spduLog.Tloge(TAG, "", "bind Cellular Fail", "cellular", cellularNetwork, "isEnterBgLong", Boolean.valueOf(AppLifecycle.isLastEnterBackgroundLong()), "isBrandBlock", Boolean.valueOf(SwitchConfig.isInBackgroundMultiNetworkBrandBlockList()));
            return -1;
        } catch (Throwable th) {
            spduLog.Tloge(TAG, "", "bind cellular fail", C4541e.f11120a, th);
            return -1;
        }
    }

    @TargetApi(23)
    public static int bindSocketFdUnderWifiNetwork(int i) {
        if (wifiNetwork == null || i <= 0) {
            spduLog.Tloge(TAG, "", "bind Wifi Fail", UtilityImpl.NET_TYPE_WIFI, wifiNetwork, "fd", Integer.valueOf(i));
            return -1;
        }
        try {
            wifiNetwork.bindSocket(ParcelFileDescriptor.fromFd(i).getFileDescriptor());
            spduLog.Tloge(TAG, "", "bind Wifi succ", "fd", Integer.valueOf(i), "wifiNetwork", wifiNetwork);
            return 0;
        } catch (Throwable th) {
            spduLog.Tloge(TAG, "", "bind Wifi fail", C4541e.f11120a, th);
            return -1;
        }
    }

    public static boolean isInMultiNetworkBrandWhiteList() {
        return !UtilTool.isHarmonyOS() || SwitchConfig.isInMultiNetworkHarmonyWhiteList(UtilTool.getHarmonyVersion());
    }

    public static boolean isMultiNetworkAvailable() {
        return currentInterfaceStatus == InterfaceStatus.ACTIVE_INTERFACE_MULTI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int getCurrentNetworkStats() {
        boolean z = init_succ;
        ?? r0 = z;
        if (wifiNetwork != null) {
            r0 = (z ? 1 : 0) | 2;
        }
        return cellularNetwork != null ? r0 | 4 : r0;
    }

    public static void updataInterfaceStatus(InterfaceStatus interfaceStatus, boolean z) {
        int interfaceStatus2;
        int interfaceStatus3;
        int interfaceStatus4 = currentInterfaceStatus.getInterfaceStatus();
        InterfaceStatus interfaceStatus5 = InterfaceStatus.ACTIVE_INTERFACE_WIFI;
        if (interfaceStatus != interfaceStatus5) {
            InterfaceStatus interfaceStatus6 = InterfaceStatus.ACTIVE_INTERFACE_CELLULAR;
            if (interfaceStatus == interfaceStatus6) {
                if (z) {
                    interfaceStatus3 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 |= interfaceStatus3;
                } else {
                    interfaceStatus2 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 &= ~interfaceStatus2;
                }
            }
        } else if (z) {
            interfaceStatus3 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 |= interfaceStatus3;
        } else {
            interfaceStatus2 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 &= ~interfaceStatus2;
        }
        if (currentInterfaceStatus.getInterfaceStatus() != interfaceStatus4) {
            currentInterfaceStatus.setInterfaceStatus(interfaceStatus4);
        }
        Iterator<NetworkStatusChangeListener> it = interfaceListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkStatusChanged(interfaceStatus, z);
            spduLog.Tloge(TAG, "", "onNetworkChanged", "updataType", interfaceStatus, "isAvaiable", Boolean.valueOf(z));
        }
    }

    public static void addInterfaceStatusChangeListener(NetworkStatusChangeListener networkStatusChangeListener) {
        try {
            interfaceListeners.add(networkStatusChangeListener);
        } catch (Throwable unused) {
        }
    }

    public static void removeInterfaceStatusChangeListener(NetworkStatusChangeListener networkStatusChangeListener) {
        try {
            interfaceListeners.remove(networkStatusChangeListener);
        } catch (Throwable unused) {
        }
    }

    public enum InterfaceStatus {
        ACTIVE_INTERFACE_NONE(0),
        ACTIVE_INTERFACE_CELLULAR(1),
        ACTIVE_INTERFACE_WIFI(2),
        ACTIVE_INTERFACE_MULTI(3);

        private int interfaceStatus;

        InterfaceStatus(int i) {
            this.interfaceStatus = i;
        }

        public int getInterfaceStatus() {
            return this.interfaceStatus;
        }

        public void setInterfaceStatus(int i) {
            this.interfaceStatus = i;
        }
    }
}
