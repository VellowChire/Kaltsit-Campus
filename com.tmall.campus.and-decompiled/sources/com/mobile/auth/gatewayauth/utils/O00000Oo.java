package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C12995g;
import com.mobile.auth.O0o0000;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.manager.FeatureManager;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.nirvana.tools.core.SupportJarUtils;
import com.taobao.accs.utl.UtilityImpl;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class O00000Oo {
    private static String O000000o = "";
    private static volatile String O00000Oo;
    private static volatile long O00000o0;

    public static int O000000o(Context context) {
        try {
            return O0o0000.O000000o(context, 4);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1;
            }
        }
    }

    public static String O000000o() {
        try {
            return O000000o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O000000o(Context context, String str, String str2) {
        try {
            int iO000000o = O000000o(context);
            return iO000000o == 4 ? O00000Oo(context, str, str2) : iO000000o != 1 ? iO000000o != 2 ? iO000000o != 3 ? O00000Oo(context, str, str2) : Constant.VENDOR_CTCC : Constant.VENDOR_CUCC : Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O000000o(Context context, boolean z) {
        try {
            if (System.currentTimeMillis() - O00000o0 > 500 || O00000Oo == null || !z) {
                O00000Oo = O0000Ooo(context);
                O00000o0 = System.currentTimeMillis();
            }
            return O00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(String str) {
        byte b;
        if (str == null) {
            return "unknown";
        }
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    b = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (byte) 0 : (byte) -1;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    b = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                b = 2;
            }
            return b != 0 ? b != 1 ? b != 2 ? "unknown" : Constant.CTCC : Constant.CUCC : Constant.CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O00000Oo(Context context) {
        try {
            int iO000000o = O000000o(context);
            return iO000000o == 4 ? O00000o0(context) : iO000000o != 1 ? iO000000o != 2 ? iO000000o != 3 ? O00000o0(context) : Constant.VENDOR_CTCC : Constant.VENDOR_CUCC : Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O00000Oo(Context context, String str, String str2) {
        try {
            String strO00000o0 = O00000o0(context);
            if ("unknown".equals(strO00000o0)) {
                Object obj = FeatureManager.getInstance().get(FeatureManager.FEATURE_KEY_USE_LAST_VENDOR);
                if (Boolean.parseBoolean(obj == null ? "false" : obj.toString())) {
                    return UTSharedPreferencesHelper.readLastVendor(context, str, str2);
                }
            }
            return strO00000o0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O00000Oo(String str) {
        byte b;
        if (str == null) {
            return "unknown";
        }
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    b = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (byte) 0 : (byte) -1;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    b = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                b = 2;
            }
            return b != 0 ? b != 1 ? b != 2 ? "unknown" : "46003" : "46001" : "46000";
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O00000o(Context context) {
        try {
            int iO000000o = O000000o(context);
            return iO000000o == 4 ? "unknown" : iO000000o != 1 ? iO000000o != 2 ? iO000000o != 3 ? "unknown" : Constant.CTCC : Constant.CUCC : Constant.CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O00000o0(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                return "unknown";
            }
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                String simOperatorName = telephonyManager.getSimOperatorName();
                if (!"中国移动".equals(simOperatorName) && !"小米移动".equals(simOperatorName) && !Constant.CMCC.equalsIgnoreCase(simOperatorName) && !"China Mobile".equalsIgnoreCase(simOperatorName)) {
                    if (!"中国联通".equals(simOperatorName) && !Constant.CUCC.equalsIgnoreCase(simOperatorName) && !"CHN-UNICOM".equalsIgnoreCase(simOperatorName) && !"China Unicom".equalsIgnoreCase(simOperatorName)) {
                        return ("中国电信".equals(simOperatorName) || Constant.CTCC.equalsIgnoreCase(simOperatorName) || "China Telecom".equalsIgnoreCase(simOperatorName)) ? Constant.VENDOR_CTCC : "unknown";
                    }
                    return Constant.VENDOR_CUCC;
                }
                return Constant.VENDOR_CMCC;
            }
            if (simOperator.equals("46000") || simOperator.equals("46002") || simOperator.equals("46007") || simOperator.equals("46008")) {
                return Constant.VENDOR_CMCC;
            }
            if (simOperator.equals("46001") || simOperator.equals("46006") || simOperator.equals("46009")) {
                return Constant.VENDOR_CUCC;
            }
            if (simOperator.equals("46003") || simOperator.equals("46005") || simOperator.equals("46011")) {
                return Constant.VENDOR_CTCC;
            }
            String simOperatorName2 = telephonyManager.getSimOperatorName();
            if (!"中国移动".equals(simOperatorName2) && !"小米移动".equals(simOperatorName2) && !Constant.CMCC.equalsIgnoreCase(simOperatorName2) && !"China Mobile".equalsIgnoreCase(simOperatorName2)) {
                if (!"中国联通".equals(simOperatorName2) && !Constant.CUCC.equalsIgnoreCase(simOperatorName2) && !"CHN-UNICOM".equalsIgnoreCase(simOperatorName2) && !"China Unicom".equalsIgnoreCase(simOperatorName2)) {
                    return ("中国电信".equals(simOperatorName2) || Constant.CTCC.equalsIgnoreCase(simOperatorName2) || "China Telecom".equalsIgnoreCase(simOperatorName2)) ? Constant.VENDOR_CTCC : "unknown";
                }
                return Constant.VENDOR_CUCC;
            }
            return Constant.VENDOR_CMCC;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static boolean O00000oO(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkInfo networkInfo;
        NetworkInfo networkInfo2;
        NetworkInfo.State state;
        NetworkInfo.State state2;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable() && (((networkInfo = connectivityManager.getNetworkInfo(1)) == null || (state2 = networkInfo.getState()) == null || (state2 != NetworkInfo.State.CONNECTED && state2 != NetworkInfo.State.CONNECTING)) && (networkInfo2 = connectivityManager.getNetworkInfo(0)) != null && (state = networkInfo2.getState()) != null)) {
                if (state != NetworkInfo.State.CONNECTED) {
                    if (state == NetworkInfo.State.CONNECTING) {
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static boolean O00000oo(Context context) {
        try {
            if (O0000OoO(context)) {
                return false;
            }
            if (O0000Oo(context)) {
                return true;
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
                declaredMethod.setAccessible(true);
                return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
            } catch (Exception e) {
                O0000Oo.O000000o(e);
                return true;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static boolean O0000O0o(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSimState() == 5;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static void O0000OOo(Context context) {
        try {
            O000000o = O0000Oo0(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static boolean O0000Oo(Context context) {
        if (context != null) {
            try {
                NetworkInfo networkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getNetworkInfo(0);
                if (networkInfo == null || !networkInfo.isAvailable()) {
                    return false;
                }
                return networkInfo.isConnected();
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return false;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: all -> 0x002d, Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:2:0x0000, B:3:0x0004, B:5:0x000a, B:7:0x0016, B:9:0x001c, B:21:0x0048, B:22:0x004c, B:24:0x0052, B:26:0x005e, B:28:0x0062, B:16:0x0031, B:18:0x0037), top: B:39:0x0000, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O0000Oo0(Context context) {
        Enumeration<NetworkInterface> networkInterfaces;
        Enumeration<InetAddress> inetAddresses;
        try {
            try {
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
            } catch (Exception e) {
                O0000Oo.O000000o(e);
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (O00000oO(context)) {
                if (networkInterfaceNextElement.getName() == null || networkInterfaceNextElement.getName().toLowerCase().contains("wlan")) {
                    inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            return inetAddressNextElement.getHostAddress();
                        }
                        ExceptionProcessor.processException(th);
                        return null;
                    }
                }
            } else if (networkInterfaceNextElement.getName() == null || networkInterfaceNextElement.getName().toLowerCase().contains("rmnet")) {
                inetAddresses = networkInterfaceNextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                }
            }
        }
        return "";
    }

    public static boolean O0000OoO(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 1;
        } catch (Throwable th) {
            try {
                O0000Oo.O000000o(th);
                return false;
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return false;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return false;
                }
            }
        }
    }

    private static String O0000Ooo(Context context) {
        String strO0000o00;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (SupportJarUtils.checkSelfPermission(context, C12995g.f54641b) != 0) {
                return SupportJarUtils.checkSelfPermission(context, C12995g.f54641b) == 10 ? "NoClass" : "NoInternet";
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkInfo networkInfo = activeNetwork != null ? connectivityManager.getNetworkInfo(activeNetwork) : null;
            if (networkInfo == null || !networkInfo.isConnected()) {
                return "NoInternet";
            }
            String typeName = networkInfo.getTypeName();
            if ("WIFI".equalsIgnoreCase(typeName)) {
                strO0000o00 = O00000oo(context) ? "wifi+mobile" : UtilityImpl.NET_TYPE_WIFI;
            } else {
                if (!"MOBILE".equalsIgnoreCase(typeName)) {
                    return "NoInternet";
                }
                strO0000o00 = TextUtils.isEmpty(Proxy.getDefaultHost()) ? O0000o00(context) : "wap";
            }
            return strO0000o00;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static String O0000o00(Context context) {
        int subtype;
        try {
            subtype = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo().getSubtype();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        if (subtype == 20) {
            return "5g";
        }
        switch (subtype) {
        }
        return null;
    }
}
