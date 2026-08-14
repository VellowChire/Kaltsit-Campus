package com.alibaba.analytics.core.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.analytics.utils.UTMCDevice;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkUtil {
    public static NetWorkStatusChecker netStatusChecker;
    public static NetworkStatusReceiver netStatusReceiver;
    public static String[] arrayOfString = {"Unknown", "Unknown"};
    public static boolean mHaveNetworkStatus = false;
    public static boolean bCheck5GSupported = false;
    public static boolean b5GSupported = false;

    static {
        netStatusReceiver = new NetworkStatusReceiver();
        netStatusChecker = new NetWorkStatusChecker();
    }

    public static String getNetworkType() {
        NetworkInfo activeNetworkInfo;
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "Unknown";
        }
        try {
            if (context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) == 0 && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "Wi-Fi";
                }
                if (activeNetworkInfo.getType() == 0) {
                    return getNetworkClass(activeNetworkInfo.getSubtype());
                }
            }
        } catch (Throwable unused) {
        }
        return "Unknown";
    }

    public static String getNetworkClass(int i) {
        if (i != 20) {
            switch (i) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "Unknown";
            }
        }
        return "4G";
    }

    public static boolean isConnectInternet(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) != 0) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static String[] getNetworkState(Context context) {
        if (!mHaveNetworkStatus) {
            getNetworkStatus(context);
        }
        return arrayOfString;
    }

    public static String getAccess(Context context) {
        try {
            return getNetworkState(context)[0];
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static String getAccsssSubType(Context context) {
        String[] networkState;
        try {
            networkState = getNetworkState(context);
        } catch (Exception unused) {
        }
        if (networkState[0].equals("2G/3G")) {
            return networkState[1];
        }
        return networkState[1].equals("5G") ? "5G" : "Unknown";
    }

    public static boolean isMobile(Context context) {
        if (context != null) {
            try {
                String str = getNetworkState(context)[0];
                if (str.equals("2G") || str.equals("3G") || str.equals("4G") || str.equals("2G/3G")) {
                    Logger.m1865d("NetworkUtil", "isMobile");
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean isWifi(Context context) {
        if (context != null) {
            try {
                if (getNetworkState(context)[0].equals("Wi-Fi")) {
                    Logger.m1865d("NetworkUtil", "isWifi");
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void register(Context context) {
        if (context == null) {
            return;
        }
        context.registerReceiver(netStatusReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        try {
            NetworkOperatorUtil.registerSIMCardChangedInHandler(context);
        } catch (Exception unused) {
        }
        TaskExecutor.getInstance().submit(netStatusChecker.setContext(context));
    }

    public static void unRegister(Context context) {
        NetworkStatusReceiver networkStatusReceiver;
        if (context == null || (networkStatusReceiver = netStatusReceiver) == null) {
            return;
        }
        context.unregisterReceiver(networkStatusReceiver);
    }

    public static class NetworkStatusReceiver extends BroadcastReceiver {
        public NetworkStatusReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            TaskExecutor.getInstance().submit(NetworkUtil.netStatusChecker.setContext(context));
        }
    }

    public static class NetWorkStatusChecker implements Runnable {
        public Context context;

        public NetWorkStatusChecker() {
        }

        public NetWorkStatusChecker setContext(Context context) {
            this.context = context;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.context;
            if (context == null) {
                return;
            }
            NetworkUtil.getNetworkStatus(context);
            NetworkOperatorUtil.updateNetworkOperatorName(this.context);
            UTMCDevice.updateUTMCDeviceNetworkStatus(this.context);
        }
    }

    public static synchronized void getNetworkStatus(Context context) {
        if (context == null) {
            return;
        }
        try {
        } catch (Exception e) {
            Logger.m1865d("NetworkUtil", e);
        }
        if (context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) != 0) {
            String[] strArr = arrayOfString;
            strArr[0] = "Unknown";
            strArr[1] = "Unknown";
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            String[] strArr2 = arrayOfString;
            strArr2[0] = "Unknown";
            strArr2[1] = "Unknown";
            return;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (1 == activeNetworkInfo.getType()) {
                String[] strArr3 = arrayOfString;
                strArr3[0] = "Wi-Fi";
                strArr3[1] = "Unknown";
            } else if (activeNetworkInfo.getType() == 0) {
                String[] strArr4 = arrayOfString;
                strArr4[0] = "2G/3G";
                strArr4[1] = activeNetworkInfo.getSubtypeName();
            }
        } else {
            String[] strArr5 = arrayOfString;
            strArr5[0] = "Unknown";
            strArr5[1] = "Unknown";
        }
        if (!mHaveNetworkStatus) {
            mHaveNetworkStatus = true;
        }
    }

    public static boolean isDevice5GSupported(Context context) {
        if (bCheck5GSupported) {
            return b5GSupported;
        }
        try {
            try {
                boolean zIs5GHzBandSupported = ((WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)).is5GHzBandSupported();
                b5GSupported = zIs5GHzBandSupported;
                return zIs5GHzBandSupported;
            } finally {
                bCheck5GSupported = true;
            }
        } catch (Throwable unused) {
            return b5GSupported;
        }
    }
}
