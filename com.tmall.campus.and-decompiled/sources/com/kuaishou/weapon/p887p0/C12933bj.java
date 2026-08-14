package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.webkit.WebSettings;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bj */
/* JADX INFO: loaded from: classes5.dex */
public class C12933bj {
    /* JADX INFO: renamed from: a */
    public static String m58279a() {
        try {
            String str = Build.MANUFACTURER;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m58278a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return -1;
            }
            return telephonyManager.getPhoneType();
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58281b() {
        try {
            String str = Build.BRAND;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m58283c() {
        try {
            String str = Build.MODEL;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m58285d() {
        try {
            String str = Build.HARDWARE;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m58287e() {
        try {
            String str = Build.PRODUCT;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m58289f() {
        try {
            String str = Build.DEVICE;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m58292g() {
        try {
            String str = Build.BOARD;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m58294h() {
        try {
            String str = Build.HOST;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m58296i() {
        try {
            String str = Build.USER;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m58298j() {
        try {
            String str = Build.TYPE;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m58299k() {
        try {
            String str = Build.TAGS;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m58300l() {
        try {
            String str = Build.BOOTLOADER;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m58301m() {
        try {
            String str = Build.ID;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m58302n() {
        try {
            String str = Build.DISPLAY;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m58303o() {
        try {
            String str = Build.VERSION.CODENAME;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m58304p() {
        try {
            String strM58212a = C12929bf.m58212a("rild.libpath");
            return TextUtils.isEmpty(strM58212a) ? C12930bg.f54263c : strM58212a;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m58305q() {
        try {
            String str = Build.VERSION.RELEASE;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m58306r() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m58307s() {
        try {
            String str = Build.FINGERPRINT;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58282b(Context context) {
        String property;
        try {
            try {
                property = WebSettings.getDefaultUserAgent(context);
            } catch (Throwable unused) {
                property = System.getProperty("http.agent");
            }
            return TextUtils.isEmpty(property) ? C12930bg.f54263c : property;
        } catch (Throwable unused2) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m58308t() {
        try {
            String property = System.getProperty("http.agent");
            return TextUtils.isEmpty(property) ? C12930bg.f54263c : property;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m58309u() {
        Process processExec;
        InputStream errorStream;
        BufferedReader bufferedReader = null;
        try {
            processExec = Runtime.getRuntime().exec("uname -a");
            try {
                if (processExec.waitFor() == 0) {
                    errorStream = processExec.getInputStream();
                } else {
                    errorStream = processExec.getErrorStream();
                }
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream), 512);
                    try {
                        String line = bufferedReader2.readLine();
                        try {
                            bufferedReader2.close();
                        } catch (Throwable unused) {
                        }
                        if (errorStream != null) {
                            try {
                                errorStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        processExec.destroy();
                        return line;
                    } catch (Throwable unused3) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (errorStream != null) {
                            try {
                                errorStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (processExec != null) {
                            processExec.destroy();
                            return C12930bg.f54264d;
                        }
                        return C12930bg.f54264d;
                    }
                } catch (Throwable unused6) {
                }
            } catch (Throwable unused7) {
                errorStream = null;
            }
        } catch (Throwable unused8) {
            processExec = null;
            errorStream = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static String m58310v() {
        try {
            String str = Build.RADIO;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m58284c(Context context) {
        int iWidth;
        int iHeight;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            if (Build.VERSION.SDK_INT >= 31) {
                WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                iWidth = maximumWindowMetrics.getBounds().width();
                iHeight = maximumWindowMetrics.getBounds().height();
            } else {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                iWidth = point.x;
                iHeight = point.y;
            }
            float fM58277a = m58277a(m58297j(context));
            float fM58280b = m58280b(m58297j(context));
            if (fM58277a != 0.0f && fM58280b != 0.0f) {
                int iRound = Math.round((iWidth / fM58277a) * 2.54f) * 10;
                int iRound2 = Math.round((iHeight / fM58280b) * 2.54f) * 10;
                if (iRound > iRound2) {
                    return iRound2 + "mm * " + iRound + "mm";
                }
                return iRound + "mm * " + iRound2 + "mm";
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public static String m58286d(Context context) {
        int iWidth;
        int iHeight;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            if (Build.VERSION.SDK_INT >= 31) {
                WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                iWidth = maximumWindowMetrics.getBounds().width();
                iHeight = maximumWindowMetrics.getBounds().height();
            } else {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                iWidth = point.x;
                iHeight = point.y;
            }
            if (iWidth > iHeight) {
                return iHeight + AtomString.ATOM__star_ + iWidth;
            }
            return iWidth + AtomString.ATOM__star_ + iHeight;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m58288e(Context context) {
        DisplayMetrics displayMetricsM58297j = m58297j(context);
        if (displayMetricsM58297j != null) {
            return Integer.toString(displayMetricsM58297j.densityDpi);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static DisplayMetrics m58297j(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static float m58277a(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return 0.0f;
        }
        try {
            return displayMetrics.xdpi;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: b */
    private static float m58280b(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return 0.0f;
        }
        try {
            return displayMetrics.ydpi;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m58290f(Context context) {
        Process processExec;
        InputStream inputStream = null;
        str = null;
        String str = null;
        inputStream = null;
        try {
            processExec = Runtime.getRuntime().exec("cat /proc/version");
            try {
                InputStream inputStream2 = processExec.getInputStream();
                try {
                    byte[] bArr = new byte[1024];
                    int i = inputStream2.read(bArr);
                    if (i <= 0) {
                        try {
                            inputStream2.close();
                        } catch (Throwable unused) {
                        }
                        processExec.destroy();
                        return C12930bg.f54263c;
                    }
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    String str2 = new String(bArr2, SymbolExpUtil.CHARSET_UTF8);
                    int iIndexOf = str2.indexOf("version");
                    if (iIndexOf != -1) {
                        String[] strArrSplit = str2.substring(iIndexOf).split(TextNode.PADDING_TEXT);
                        if (1 < strArrSplit.length) {
                            str = strArrSplit[1];
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        try {
                            inputStream2.close();
                        } catch (Throwable unused2) {
                        }
                        processExec.destroy();
                        return C12930bg.f54263c;
                    }
                    try {
                        inputStream2.close();
                    } catch (Throwable unused3) {
                    }
                    processExec.destroy();
                    return str;
                } catch (Throwable unused4) {
                    inputStream = inputStream2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (processExec == null) {
                        return C12930bg.f54264d;
                    }
                    processExec.destroy();
                    return C12930bg.f54264d;
                }
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
            processExec = null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m58311w() {
        try {
            String strM58212a = C12929bf.m58212a("ro.build.description");
            return TextUtils.isEmpty(strM58212a) ? C12930bg.f54263c : strM58212a;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m58312x() {
        try {
            String str = Build.VERSION.INCREMENTAL;
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m58313y() {
        try {
            String strM58212a = C12929bf.m58212a("ro.product.name");
            return TextUtils.isEmpty(strM58212a) ? C12930bg.f54263c : strM58212a;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: z */
    public static String m58314z() {
        try {
            String strM58212a = C12929bf.m58212a("dalvik.vm.heapgrowthlimit");
            return TextUtils.isEmpty(strM58212a) ? C12930bg.f54263c : strM58212a;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: A */
    public static String m58265A() {
        try {
            String strM58212a = C12929bf.m58212a("persist.service.bdroid.bdaddr");
            return TextUtils.isEmpty(strM58212a) ? C12930bg.f54263c : strM58212a;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: B */
    public static String m58266B() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "gsm.version.baseband");
            return TextUtils.isEmpty(str) ? C12930bg.f54263c : str;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: C */
    public static String m58267C() {
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            StringBuilder sb = new StringBuilder();
            sb.append(numberOfCameras);
            return sb.toString();
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: D */
    public static String m58268D() {
        try {
            return BigDecimal.valueOf((new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() >> 20) / 1024.0f).setScale(2, 4).toString();
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: E */
    public static String m58269E() {
        try {
            return BigDecimal.valueOf((new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes() >> 20) / 1024.0f).setScale(2, 4).toString();
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: F */
    public static String m58270F() {
        return C12930bg.f54264d;
    }

    /* JADX INFO: renamed from: G */
    public static String m58271G() {
        return C12930bg.f54264d;
    }

    /* JADX INFO: renamed from: H */
    public static long m58272H() {
        BufferedReader bufferedReader;
        String line;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        do {
            try {
                line = bufferedReader.readLine();
                if (line != null) {
                }
            } catch (Throwable unused2) {
                if (bufferedReader == null) {
                    return 0L;
                }
            }
            try {
                bufferedReader.close();
                return 0L;
            } catch (IOException unused3) {
                return 0L;
            }
        } while (!line.contains("MemTotal"));
        long jLongValue = Long.valueOf(line.split("\\s+")[1]).longValue();
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: I */
    public static String m58273I() {
        try {
            return C12994f.m58582a(new File("/system/bin/app_process"));
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: J */
    public static String m58274J() {
        try {
            File file = new File("/system/bin/servicemanager");
            if (file.exists() && file.canRead()) {
                return C12994f.m58582a(file);
            }
            return C12930bg.f54264d;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m58291g(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_off_timeout");
        } catch (Exception unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m58293h(Context context) {
        try {
            return ((AudioManager) context.getSystemService("audio")).getRingerMode();
        } catch (Exception unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m58295i(Context context) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke((ConnectivityManager) context.getSystemService("connectivity"), new Object[0])).booleanValue() ? 0 : 1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: K */
    public static String m58275K() {
        try {
            File file = new File("/system/framework/framework.jar");
            if (file.exists() && file.canRead()) {
                return C12994f.m58582a(file);
            }
            return C12930bg.f54264d;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: L */
    public static String m58276L() {
        return Build.getRadioVersion();
    }
}
