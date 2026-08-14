package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.Os;
import android.system.StructStat;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.C15015a;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bt */
/* JADX INFO: loaded from: classes5.dex */
public final class C15594bt {
    private static String bqQ = null;
    private static String bqR = "";
    private static boolean bqS = false;
    private static String bqT = "";
    private static String bqU = "";
    private static int bqV = 0;
    private static boolean bqW = false;
    private static int bqX = 0;
    private static boolean bqY = false;
    private static String brd;
    private static String bre;
    private static int brm;
    private static long brn;
    private static final String[] bqZ = {"", ""};
    private static String bra = "";
    private static String brb = "";
    private static String brc = "";
    private static int brf = -1;
    private static boolean brg = false;
    private static boolean brh = false;
    private static boolean bri = false;
    private static boolean brj = false;
    private static boolean brk = false;
    private static boolean brl = false;
    private static String bro = "";
    private static String brp = "";
    public static String brq = "";
    private static final List<String> brr = Arrays.asList("a5f5faddde9e9f02", "8e17f7422b35fbea", "b88c3c236923d9d9", "cb36bf76cca443d0", "5d4e49ed381836c5", "cffa38e9136f93e9", "62bd2daa59ea0173", "b7aad49a2d5bc5d9", "f2138912c5e5dd5c", "330a1e81a2bf9f31", "59c0f432ccbef844", "521376155e535f39", "aa5ec6ce14abd680", "5522a09bb500d82f", "6dfe4a96800edfb4", "ecc9a2dded8cdf72", "399f868043955b11", "34dc327c00dbff94", "d1b4e3862c309f8b", "68bdbf71f863ccac", "01558dd995085a35", "351174200a06da52", "fa0988506c76ff4b", "8eb8ef823312c61a", "a72e81be65c4638b", "416d15a015c8f324", "474086ea2d737519", "befdddf908c8d749", "780ee58a6f57aab6", "cfe86fa07cae3601", "704ff4d1534f0ff4", "9298b9e9bbd7cdea", "7b634c42f236c6e8", "11eacf22b9ceab7d", "2941a4f39eec5864", "87d134dc5ba45550", "fdd2313bb1750eb9", "6560ef232d8424bb", "5d876286e1064482", "f66fefb916f4962d", "7baf82d0ac49f596", "57748921d8d88ed4", "120cd57f1a50b8f5", "e164f9610ddd9fc8", "6256f0e8da6389de", "bcb22df712476416", "714fa9aff63f7adb", "cb8252e4da7cf610", "e18f649aa80e140c", "966790a9db5ea8d8", "e1769e681af901dd", "d23f2574a60964a4", "d717e6298d3c9cb2", "f5ea5e8ba730864e", "a8a0a223d1a42232", "6675a4f231f5c8db", "3edb7c2103e5c75a", "8ce6a9a216b326c4", "af606153eb3be0a7", "7ae255c3d760c920", "e50e94c40048c5fd", "55009bca30f9dc4c", "c37566487909214a", "891b74f7e534d14a", "726e190aae663525", "df473127d30fb669", "bfbcc646d92dfd48", "a4a1954c44751936", "da4a44a3d7c4d8be", "5ff5bca4a775dd30", "14917461e1917c53", "14ce20d0a80955fa", "a56a63de4d3f3d39", "f780246adc7bd556", "3495a541aea0da72", "f7f205ce47fed2a5", "f52db3f434279c3a", "dca17088c97dee5e", "dd53a8b3a2a4ccc0", "52e07629290d45e4", "cda522b0f8f50d9a", "b85a1c8bcd51d82c", "e344a00cd3f5e93a", "fa59d8a66d7bdd88", "68fb1f1393a216e8", "4c30ab1fb10af181", "b1376e0578099143", "88752f72d8d305fd", "fddf20078d27bf3c", "dab2120bffa2be8c", "c7c8dde481793471", "e4b1bdbcabfc284d");

    /* JADX INFO: renamed from: es */
    public static int m71254es(Context context) {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(512L)) {
            return 0;
        }
        try {
            return ((BatteryManager) context.getApplicationContext().getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: WG */
    public static long m71221WG() {
        return C15326h.m69872L(Environment.getDataDirectory());
    }

    /* JADX INFO: renamed from: WH */
    public static long m71222WH() {
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(1024L)) {
            return 0L;
        }
        return C15326h.m69871K(Environment.getDataDirectory());
    }

    /* JADX INFO: renamed from: WE */
    private static long m71220WE() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        C15320b.closeQuietly(bufferedReader);
                        return 0L;
                    }
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    C15320b.closeQuietly(bufferedReader2);
                    return 0L;
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(bufferedReader);
                    throw th;
                }
            } while (!line.contains("MemTotal"));
            long jLongValue = Long.valueOf(line.split("\\s+")[1]).longValue() << 10;
            C15320b.closeQuietly(bufferedReader);
            return jLongValue;
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: et */
    public static long m71255et(Context context) throws Throwable {
        long j = brn;
        if (j > 0) {
            return j;
        }
        if (context == null) {
            return 0L;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long jM71220WE = memoryInfo.totalMem;
            if (jM71220WE <= 0) {
                jM71220WE = m71220WE();
            }
            brn = jM71220WE;
            return jM71220WE;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: ep */
    public static long m71253ep(Context context) {
        if (context == null || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(1024L)) {
            return 0L;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: WI */
    public static long m71223WI() {
        long jFreeMemory;
        try {
            jFreeMemory = Runtime.getRuntime().freeMemory();
        } catch (Throwable unused) {
        }
        if (jFreeMemory > 0) {
            return jFreeMemory;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: WJ */
    public static int m71224WJ() {
        int i = brm;
        if (i > 0) {
            return i;
        }
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        brm = iAvailableProcessors;
        return iAvailableProcessors;
    }

    /* JADX INFO: renamed from: B */
    public static String m71219B(@Nullable Context context, boolean z) {
        if (C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevImei())) {
            return C15579be.getDevImei();
        }
        String strM71256eu = m71256eu(context);
        return (TextUtils.isEmpty(strM71256eu) && !z && TextUtils.isEmpty(C15015a.getAppOAID(context))) ? ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70131FJ() : strM71256eu;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: eu */
    private static synchronized String m71256eu(@Nullable Context context) {
        boolean zM70674eo;
        if (C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevImei())) {
            return C15579be.getDevImei();
        }
        if (brg) {
            return bqT;
        }
        if (TextUtils.isEmpty(bqT) && context != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                return bqT;
            }
            if (C15579be.usePhoneStateDisable()) {
                return bqT;
            }
            if (!C15632t.m71427UM()) {
                return bqT;
            }
            try {
                zM70674eo = SystemUtil.m70674eo(context);
                if (zM70674eo) {
                    try {
                        String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                        bqT = deviceId;
                        if (TextUtils.isEmpty(deviceId)) {
                            brg = true;
                        }
                    } catch (Exception e) {
                        e = e;
                        C14994c.printStackTrace(e);
                        if (zM70674eo) {
                            brg = true;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                zM70674eo = false;
            }
            return bqT;
        }
        return bqT;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: ev */
    public static synchronized String m71257ev(@Nullable Context context) {
        boolean zM70674eo;
        if (brl) {
            return bqU;
        }
        if (TextUtils.isEmpty(bqU) && context != null) {
            if (C15579be.usePhoneStateDisable()) {
                return bqU;
            }
            if (!C15632t.m71426UL()) {
                return brc;
            }
            try {
                zM70674eo = SystemUtil.m70674eo(context);
                if (zM70674eo) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager != null) {
                            String meid = telephonyManager.getMeid();
                            bqU = meid;
                            if (TextUtils.isEmpty(meid)) {
                                brl = true;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        C14994c.printStackTrace(e);
                        if (zM70674eo) {
                            brl = true;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                zM70674eo = false;
            }
            return bqU;
        }
        return bqU;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: ew */
    public static synchronized String[] m71258ew(@Nullable Context context) {
        if (C15579be.usePhoneStateDisable() && C15579be.getDevImeis() != null) {
            return C15579be.getDevImeis();
        }
        if (brk) {
            return bqZ;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return bqZ;
        }
        String[] strArr = bqZ;
        boolean z = false;
        if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1]) && context != null) {
            if (C15579be.usePhoneStateDisable()) {
                return strArr;
            }
            if (!C15632t.m71427UM()) {
                return strArr;
            }
            try {
                boolean zM70674eo = SystemUtil.m70674eo(context);
                if (zM70674eo) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager != null) {
                            int iMin = Math.min(m71259ex(context), 2);
                            for (int i = 0; i < iMin; i++) {
                                bqZ[i] = telephonyManager.getImei(i);
                            }
                            String[] strArr2 = bqZ;
                            if (TextUtils.isEmpty(strArr2[0]) && TextUtils.isEmpty(strArr2[1])) {
                                brk = true;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        z = zM70674eo;
                        C14994c.printStackTraceOnly(e);
                        if (z) {
                            brk = true;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            return bqZ;
        }
        return strArr;
    }

    /* JADX INFO: renamed from: ex */
    public static synchronized int m71259ex(Context context) {
        if (bqW || bqV > 0 || context == null || C15579be.usePhoneStateDisable()) {
            return bqV;
        }
        try {
            bqV = ((TelephonyManager) context.getSystemService("phone")).getPhoneCount();
        } catch (Exception unused) {
        }
        int i = bqV;
        bqW = i == 0;
        return i;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: ey */
    public static int m71260ey(Context context) {
        if (context == null || bqX > 0 || bqY || !SystemUtil.m70674eo(context) || C15579be.usePhoneStateDisable()) {
            return bqX;
        }
        try {
            bqX = ((SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoCount();
        } catch (Throwable unused) {
        }
        int i = bqX;
        bqY = i != 0;
        return i;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: dT */
    public static synchronized String m71246dT(Context context) {
        if (context != null) {
            if (!brh && TextUtils.isEmpty(bra) && SystemUtil.m70674eo(context) && !C15579be.usePhoneStateDisable() && C15632t.m71428UN()) {
                try {
                    bra = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSubscriberId();
                } catch (Exception unused) {
                }
                brh = TextUtils.isEmpty(bra);
                return bra;
            }
        }
        return bra;
    }

    public static int checkSelfPermission(@NonNull Context context, @NonNull String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: ez */
    public static String m71261ez(Context context) {
        if (!TextUtils.isEmpty(brb) || context == null) {
            return brb;
        }
        if (bri) {
            return brb;
        }
        if (C15579be.usePhoneStateDisable()) {
            return brb;
        }
        if (!C15632t.m71429UO()) {
            return brb;
        }
        try {
            if (SystemUtil.m70674eo(context)) {
                brb = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSimSerialNumber();
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            brb = null;
        }
        if (TextUtils.isEmpty(brb)) {
            bri = true;
        }
        String str = TextUtils.isEmpty(brb) ? "" : brb;
        brb = str;
        return str;
    }

    public static String getLocale() {
        Locale locale = LocaleList.getDefault().get(0);
        if (locale == null) {
            locale = Locale.CHINESE;
        }
        return String.valueOf(locale);
    }

    /* JADX INFO: renamed from: WK */
    public static String m71225WK() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: WL */
    public static synchronized long m71226WL() {
        long j;
        try {
            j = (!C15579be.usePhoneStateDisable() || (TextUtils.isEmpty(C15579be.getDevImei()) && C15579be.getDevImeis() == null)) ? 0L : 1L;
            if (C15579be.readLocationDisable() && C15579be.m71082Wf() != null) {
                j |= 64;
            }
            if (C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevAndroidId())) {
                j |= 2;
            }
            if (C15579be.useMacAddressDisable() && !TextUtils.isEmpty(C15579be.getDevMacAddress())) {
                j |= 4;
            }
            if (C15579be.useOaidDisable() && !TextUtils.isEmpty(C15579be.getDevOaid())) {
                j |= 2048;
            }
            if (C15579be.readInstalledPackagesDisable()) {
                if (C15579be.getDevInstalledPackages() != null) {
                    j |= 16;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    /* JADX INFO: renamed from: WM */
    public static String m71227WM() {
        return Build.BRAND;
    }

    /* JADX INFO: renamed from: WN */
    public static String m71228WN() {
        return Build.CPU_ABI;
    }

    /* JADX INFO: renamed from: eA */
    public static synchronized int m71247eA(Context context) {
        try {
        } catch (Exception unused) {
            return -1;
        }
        return ((AudioManager) context.getSystemService("audio")).getRingerMode();
    }

    /* JADX INFO: renamed from: WO */
    public static synchronized long m71229WO() {
        return SystemClock.elapsedRealtime() / 1000;
    }

    /* JADX INFO: renamed from: WP */
    public static synchronized long m71230WP() {
        return Build.TIME;
    }

    /* JADX INFO: renamed from: WQ */
    public static synchronized String m71231WQ() {
        return Build.FINGERPRINT;
    }

    /* JADX INFO: renamed from: WR */
    public static synchronized String m71232WR() {
        if (!TextUtils.isEmpty(bqQ)) {
            return bqQ;
        }
        String radioVersion = Build.getRadioVersion();
        bqQ = radioVersion;
        return radioVersion;
    }

    /* JADX INFO: renamed from: WS */
    public static synchronized String m71233WS() {
        return C15578bd.getName();
    }

    /* JADX INFO: renamed from: WT */
    public static synchronized String m71234WT() {
        return C15578bd.getVersion();
    }

    /* JADX INFO: renamed from: WU */
    public static String m71235WU() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: WV */
    public static int m71236WV() {
        if (brf == -1) {
            brf = m71248eB(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext()) ? 4 : 3;
        }
        return brf;
    }

    /* JADX INFO: renamed from: WW */
    public static String m71237WW() {
        if (TextUtils.isEmpty(bre)) {
            try {
                bre = System.getProperty("os.arch");
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return bre;
    }

    /* JADX INFO: renamed from: eB */
    private static boolean m71248eB(Context context) {
        return (context == null || context.getResources() == null || context.getResources().getConfiguration() == null || (context.getResources().getConfiguration().screenLayout & 15) < 3) ? false : true;
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: WX */
    public static int m71238WX() {
        return Build.VERSION.SDK_INT;
    }

    public static String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    public static int getScreenWidth(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (Build.VERSION.SDK_INT >= 35) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Rect bounds = currentWindowMetrics.getBounds();
                Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemBars());
                return (bounds.width() - insets.left) - insets.right;
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getScreenHeight(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (Build.VERSION.SDK_INT >= 35) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Rect bounds = currentWindowMetrics.getBounds();
                Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemBars());
                return (bounds.height() - insets.top) - insets.bottom;
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: WY */
    public static String m71239WY() {
        Enumeration<NetworkInterface> networkInterfaces;
        if (C15579be.useNetworkStateDisable() || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(8L)) {
            return "";
        }
        if (TextUtils.isEmpty(brq)) {
            return brq;
        }
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (Throwable unused) {
        }
        while (networkInterfaces.hasMoreElements()) {
            Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLoopbackAddress()) {
                    String hostAddress = inetAddressNextElement.getHostAddress();
                    brq = hostAddress;
                    return hostAddress;
                }
                return "";
            }
        }
        return "";
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: dP */
    public static String m71245dP(Context context) {
        if (!TextUtils.isEmpty(brc) || context == null || brj) {
            return brc;
        }
        if (C15579be.usePhoneStateDisable()) {
            return C15579be.getDevAndroidId();
        }
        if (!C15632t.m71421UG()) {
            return brc;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            brc = string;
            if (!m71264io(string)) {
                brc = "";
            }
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(brc)) {
            brj = true;
        }
        return brc;
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: eC */
    public static synchronized String m71249eC(@Nullable Context context) {
        if (TextUtils.isEmpty(bqR) && context != null && !bqS) {
            if (C15579be.useMacAddressDisable()) {
                String devMacAddress = C15579be.getDevMacAddress();
                bqR = devMacAddress;
                return devMacAddress;
            }
            if (!C15632t.m71422UH()) {
                return bqR;
            }
            try {
                WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)).getConnectionInfo();
                if (connectionInfo != null) {
                    bqR = connectionInfo.getMacAddress();
                }
                if (m71262im(bqR)) {
                    Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NetworkInterface networkInterface = (NetworkInterface) it.next();
                        if (networkInterface != null && "wlan0".equals(networkInterface.getName())) {
                            byte[] hardwareAddress = networkInterface.getHardwareAddress();
                            if (hardwareAddress != null && hardwareAddress.length != 0) {
                                StringBuilder sb = new StringBuilder();
                                for (byte b : hardwareAddress) {
                                    sb.append(String.format("%02X:", Byte.valueOf(b)));
                                }
                                if (sb.length() > 0) {
                                    sb.deleteCharAt(sb.length() - 1);
                                }
                                bqR = sb.toString();
                            }
                        }
                    }
                }
                if (m71262im(bqR)) {
                    bqR = C15326h.m69883c(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream());
                }
                if (!m71262im(bqR)) {
                    bqR = bqR.toUpperCase(Locale.US);
                }
            } catch (Exception unused) {
                bqS = true;
            }
            bqS = m71262im(bqR);
            return bqR;
        }
        return bqR;
    }

    /* JADX INFO: renamed from: im */
    private static boolean m71262im(String str) {
        return TextUtils.isEmpty(str) || str.equals("02:00:00:00:00:00");
    }

    public static String getDeviceId() {
        try {
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        if (!TextUtils.isEmpty(brd)) {
            return brd;
        }
        String strM71242Xb = m71242Xb();
        if (!TextUtils.isEmpty(strM71242Xb)) {
            String str = "ANDROID_" + strM71242Xb;
            brd = str;
            return str;
        }
        String strM71245dP = m71245dP(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext());
        if (!TextUtils.isEmpty(strM71245dP) && !m71263in(strM71245dP) && m71264io(strM71245dP)) {
            String str2 = "ANDROID_" + strM71245dP;
            brd = str2;
            return str2;
        }
        String strM71240WZ = m71240WZ();
        if (!TextUtils.isEmpty(strM71240WZ)) {
            String str3 = "ANDROID_" + strM71240WZ;
            brd = str3;
            return str3;
        }
        return "ANDROID_";
    }

    /* JADX INFO: renamed from: WZ */
    private static String m71240WZ() {
        String strM70953i = C15554ai.m70953i("ksadsdk_pref", "random_android_id", "");
        if (!TextUtils.isEmpty(strM70953i)) {
            return strM70953i;
        }
        String strM71241Xa = m71241Xa();
        if (TextUtils.isEmpty(strM71241Xa)) {
            return "";
        }
        m71265ip(strM71241Xa);
        C15554ai.m70896a("ksadsdk_pref", "random_android_id", strM71241Xa, true);
        return strM71241Xa;
    }

    /* JADX INFO: renamed from: Xa */
    private static String m71241Xa() {
        try {
            return m71243a(Long.toHexString(new Random(System.currentTimeMillis()).nextLong()), 16, '0');
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m71243a(String str, int i, char c) {
        StringBuilder sb = new StringBuilder();
        while (sb.length() + str.length() < 16) {
            sb.append('0');
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: in */
    private static boolean m71263in(String str) {
        return brr.contains(str.toLowerCase(Locale.US));
    }

    /* JADX INFO: renamed from: io */
    private static boolean m71264io(String str) {
        for (int i = 0; i < str.length(); i++) {
            try {
                if (str.charAt(i) != '0') {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ip */
    private static void m71265ip(String str) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        C15554ai.m70896a("ksadsdk_pref", "android_id", str, true);
    }

    /* JADX INFO: renamed from: Xb */
    private static String m71242Xb() {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return null;
        }
        String strM70953i = C15554ai.m70953i("ksadsdk_pref", "android_id", null);
        C15554ai.m70954j(strM70953i, "ksadsdk_pref", "android_id");
        return strM70953i;
    }

    /* JADX INFO: renamed from: cF */
    public static String m71244cF(boolean z) {
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        if (interfaceC15528f == null) {
            return "";
        }
        Context context = interfaceC15528f.getContext();
        String appOAID = C15015a.getAppOAID(context);
        return (TextUtils.isEmpty(appOAID) && !z && TextUtils.isEmpty(m71256eu(context))) ? ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70132FK() : appOAID;
    }

    @Nullable
    /* JADX INFO: renamed from: eD */
    public static List<String> m71250eD(@NonNull Context context) {
        String[] list;
        if (C15615d.m71333cM(context)) {
            return new ArrayList();
        }
        if (!m71251eE(context)) {
            return new ArrayList();
        }
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data");
        if (!file.exists() || !file.isDirectory() || (list = file.list()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && !str.startsWith(".")) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: eE */
    public static boolean m71251eE(@NonNull Context context) {
        try {
            if (context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30) {
                return false;
            }
            if (context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: iq */
    public static String m71266iq(String str) {
        StructStat structStatStat;
        String strValueOf;
        if (!TextUtils.isEmpty(brp) || TextUtils.isEmpty(str)) {
            return brp;
        }
        int i = Build.VERSION.SDK_INT;
        try {
            structStatStat = Os.stat(str);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        if (structStatStat == null) {
            return brp;
        }
        String strValueOf2 = "";
        if (i >= 27) {
            if (structStatStat.st_atim == null) {
                strValueOf = "";
            } else {
                strValueOf2 = String.valueOf(structStatStat.st_atim.tv_sec);
                strValueOf = String.valueOf(structStatStat.st_atim.tv_nsec);
            }
            brp = strValueOf2 + "." + strValueOf;
        } else {
            long j = structStatStat.st_atime;
            if (j != 0) {
                strValueOf2 = String.valueOf(j);
            }
            brp = strValueOf2;
        }
        return brp;
    }

    /* JADX INFO: renamed from: eF */
    public static Pair<Boolean, Boolean> m71252eF(Context context) {
        boolean z;
        boolean z2 = false;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            accessibilityManager.getEnabledAccessibilityServiceList(16);
            boolean zIsEnabled = accessibilityManager.isEnabled();
            try {
                z2 = !accessibilityManager.getEnabledAccessibilityServiceList(16).isEmpty();
                return new Pair<>(Boolean.valueOf(zIsEnabled), Boolean.valueOf(z2));
            } catch (Throwable th) {
                th = th;
                z = z2;
                z2 = zIsEnabled;
                C14994c.printStackTrace(th);
                return new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z));
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }
}
