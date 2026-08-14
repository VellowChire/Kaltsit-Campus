package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.p1107d.C14994c;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.kwad.sdk.utils.aq */
/* JADX INFO: loaded from: classes5.dex */
public final class C15562aq {
    private static int bpI = 0;
    private static boolean bpJ = false;
    private static String bpK = "";

    @Nullable
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: dz */
    public static NetworkInfo m70994dz(Context context) {
        ConnectivityManager connectivityManager;
        if (!SystemUtil.m70673b(context, C12995g.f54641b) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isNetworkConnected(Context context) {
        try {
            NetworkInfo networkInfoM70994dz = m70994dz(context);
            if (networkInfoM70994dz != null) {
                if (networkInfoM70994dz.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isWifiConnected(Context context) {
        try {
            NetworkInfo networkInfoM70994dz = m70994dz(context);
            if (networkInfoM70994dz != null && networkInfoM70994dz.isConnected()) {
                return 1 == networkInfoM70994dz.getType();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean isMobileConnected(Context context) {
        try {
            NetworkInfo networkInfoM70994dz = m70994dz(context);
            if (networkInfoM70994dz != null && networkInfoM70994dz.isConnected()) {
                if (networkInfoM70994dz.getType() == 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int getActiveNetworkType(Context context) {
        try {
            NetworkInfo networkInfoM70994dz = m70994dz(context);
            if (networkInfoM70994dz == null) {
                return -1;
            }
            return networkInfoM70994dz.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: dA */
    public static String m70992dA(Context context) {
        try {
            NetworkInfo networkInfoM70994dz = m70994dz(context);
            if (networkInfoM70994dz != null && networkInfoM70994dz.isConnected()) {
                int type = networkInfoM70994dz.getType();
                if (type == 0) {
                    String subtypeName = networkInfoM70994dz.getSubtypeName();
                    return TextUtils.isEmpty(subtypeName) ? networkInfoM70994dz.getTypeName() : subtypeName;
                }
                if (type == 1) {
                    return networkInfoM70994dz.getTypeName();
                }
            }
        } catch (Exception unused) {
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: dB */
    public static int m70993dB(Context context) {
        if (context != null && SystemUtil.m70673b(context, C12995g.f54641b) && SystemUtil.m70673b(context, "android.permission.READ_PHONE_STATE")) {
            try {
                NetworkInfo networkInfoM70994dz = m70994dz(context);
                if (networkInfoM70994dz != null && networkInfoM70994dz.isConnected()) {
                    if (1 == networkInfoM70994dz.getType()) {
                        return 100;
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
                    if (telephonyManager != null) {
                        int iM70999n = m70999n(context, telephonyManager.getNetworkType());
                        if (iM70999n == 20) {
                            return 5;
                        }
                        switch (iM70999n) {
                        }
                        return 0;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:10:0x001a, B:12:0x0033, B:13:0x0036, B:48:0x009d, B:49:0x00a0, B:54:0x00ae, B:56:0x00b2, B:58:0x00b8, B:60:0x00be, B:63:0x00c5, B:65:0x00cb, B:66:0x00ce, B:68:0x00d4, B:69:0x00d7, B:50:0x00a3, B:51:0x00a6, B:52:0x00a9, B:15:0x003b, B:20:0x0048, B:23:0x0052, B:26:0x005c, B:29:0x0066, B:32:0x0071, B:35:0x0079, B:38:0x0081, B:41:0x0089, B:44:0x0091, B:53:0x00ac), top: B:79:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:10:0x001a, B:12:0x0033, B:13:0x0036, B:48:0x009d, B:49:0x00a0, B:54:0x00ae, B:56:0x00b2, B:58:0x00b8, B:60:0x00be, B:63:0x00c5, B:65:0x00cb, B:66:0x00ce, B:68:0x00d4, B:69:0x00d7, B:50:0x00a3, B:51:0x00a6, B:52:0x00a9, B:15:0x003b, B:20:0x0048, B:23:0x0052, B:26:0x005c, B:29:0x0066, B:32:0x0071, B:35:0x0079, B:38:0x0081, B:41:0x0089, B:44:0x0091, B:53:0x00ac), top: B:79:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:10:0x001a, B:12:0x0033, B:13:0x0036, B:48:0x009d, B:49:0x00a0, B:54:0x00ae, B:56:0x00b2, B:58:0x00b8, B:60:0x00be, B:63:0x00c5, B:65:0x00cb, B:66:0x00ce, B:68:0x00d4, B:69:0x00d7, B:50:0x00a3, B:51:0x00a6, B:52:0x00a9, B:15:0x003b, B:20:0x0048, B:23:0x0052, B:26:0x005c, B:29:0x0066, B:32:0x0071, B:35:0x0079, B:38:0x0081, B:41:0x0089, B:44:0x0091, B:53:0x00ac), top: B:79:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:10:0x001a, B:12:0x0033, B:13:0x0036, B:48:0x009d, B:49:0x00a0, B:54:0x00ae, B:56:0x00b2, B:58:0x00b8, B:60:0x00be, B:63:0x00c5, B:65:0x00cb, B:66:0x00ce, B:68:0x00d4, B:69:0x00d7, B:50:0x00a3, B:51:0x00a6, B:52:0x00a9, B:15:0x003b, B:20:0x0048, B:23:0x0052, B:26:0x005c, B:29:0x0066, B:32:0x0071, B:35:0x0079, B:38:0x0081, B:41:0x0089, B:44:0x0091, B:53:0x00ac), top: B:79:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e1  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m70995e(Context context, String str, boolean z) {
        byte b;
        if (context == null || bpI > 0 || bpJ) {
            return bpI;
        }
        try {
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        if (!z) {
            String simOperator = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSimOperator();
            int iHashCode = simOperator.hashCode();
            if (iHashCode != 49679502) {
                switch (iHashCode) {
                    case 49679470:
                        b = !simOperator.equals("46000") ? (byte) -1 : (byte) 0;
                        break;
                    case 49679471:
                        if (simOperator.equals("46001")) {
                            b = 4;
                            break;
                        }
                        break;
                    case 49679472:
                        if (simOperator.equals("46002")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 49679473:
                        if (simOperator.equals("46003")) {
                            b = 7;
                            break;
                        }
                        break;
                    default:
                        switch (iHashCode) {
                            case 49679475:
                                if (simOperator.equals("46005")) {
                                    b = 8;
                                    break;
                                }
                                break;
                            case 49679476:
                                if (simOperator.equals("46006")) {
                                    b = 5;
                                    break;
                                }
                                break;
                            case 49679477:
                                if (simOperator.equals("46007")) {
                                    b = 2;
                                    break;
                                }
                                break;
                            case 49679478:
                                if (simOperator.equals("46008")) {
                                    b = 3;
                                    break;
                                }
                                break;
                            case 49679479:
                                if (simOperator.equals("46009")) {
                                    b = 6;
                                    break;
                                }
                                break;
                            default:
                                break;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        bpI = 1;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        bpI = 3;
                        break;
                    case 7:
                    case 8:
                    case 9:
                        bpI = 2;
                        break;
                    default:
                        bpI = 0;
                        break;
                }
            } else {
                if (simOperator.equals("46011")) {
                    b = 9;
                }
                switch (b) {
                }
            }
            int i = bpI;
            bpJ = i == 0;
            return i;
        }
        bpI = 0;
        if (bpI == 0 && !TextUtils.isEmpty(str)) {
            if (str.startsWith("46000") || str.startsWith("46002")) {
                bpI = 1;
            } else if (str.startsWith("46001")) {
                bpI = 3;
            } else if (str.startsWith("46003")) {
                bpI = 2;
            }
        }
        int i2 = bpI;
        bpJ = i2 == 0;
        return i2;
    }

    /* JADX INFO: renamed from: h */
    public static String m70996h(Context context, boolean z) {
        if (z) {
            return "";
        }
        if (!TextUtils.isEmpty(bpK)) {
            return bpK;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                bpK = telephonyManager.getSimOperator();
            } catch (Exception unused) {
            }
        }
        return bpK;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: n */
    private static int m70999n(Context context, int i) {
        ServiceState serviceState;
        int i2 = Build.VERSION.SDK_INT;
        if (!SystemUtil.m70673b(context, C12995g.f54641b)) {
            return i;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return i;
            }
            int subId = getSubId();
            if (subId == -1) {
                serviceState = telephonyManager.getServiceState();
            } else if (context.getApplicationInfo().targetSdkVersion >= 29 && i2 >= 29) {
                serviceState = telephonyManager.getServiceState();
            } else {
                try {
                    serviceState = (ServiceState) C15547ab.callMethod(telephonyManager, "getServiceStateForSubscriber", Integer.valueOf(subId));
                } catch (Throwable unused) {
                    serviceState = telephonyManager.getServiceState();
                }
            }
            if (serviceState == null) {
                return i;
            }
            if (C15578bd.m71076Wa()) {
                Integer num = (Integer) C15547ab.m70795a("com.huawei.android.telephony.ServiceStateEx", "getConfigRadioTechnology", serviceState);
                return num != null ? num.intValue() : i;
            }
            if (m70997hS(serviceState.toString())) {
                return 20;
            }
            return i;
        } catch (Exception unused2) {
            return i;
        }
    }

    private static int getSubId() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    /* JADX INFO: renamed from: hS */
    private static boolean m70997hS(@NonNull String str) {
        return str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED");
    }

    @WorkerThread
    /* JADX INFO: renamed from: hT */
    public static boolean m70998hT(String str) {
        return m71000t(str, 3000);
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    private static boolean m71000t(String str, int i) {
        try {
            return InetAddress.getByName(str).isReachable(3000);
        } catch (Throwable unused) {
            return false;
        }
    }
}
