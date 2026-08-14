package com.p1265qm.advlib.trdparty.identifier.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.kuaishou.weapon.p887p0.C12910an;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17345b;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1273t.C17375a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AppInfomation {

    /* JADX INFO: renamed from: a */
    private static final String[] f64456a = {"com.jifen.ac"};

    /* JADX INFO: renamed from: b */
    private static final String[] f64457b = {"com.jifen.ac"};

    /* JADX INFO: renamed from: c */
    private static final String[] f64458c = {"goldfish"};

    /* JADX INFO: renamed from: d */
    private static final String[] f64459d = {"/system/bin/androVM-prop", "/system/bin/microvirt-prop", "/system/lib/libdroid4x.so", "/system/bin/windroyed", "/system/bin/microvirtd", "/system/bin/nox-prop", "/system/bin/ttVM-prop", "/system/bin/droid4x-prop", "/data/.bluestacks.prop"};

    /* JADX INFO: renamed from: e */
    @SuppressLint({"SdCardPath"})
    private static final String[] f64460e = {"/data/app/com.bluestacks.appmart-1.apk", "/data/app/com.bluestacks.BstCommandProcessor-1.apk", "/data/app/com.bluestacks.help-1.apk", "/data/app/com.bluestacks.home-1.apk", "/data/app/com.bluestacks.s2p-1.apk", "/data/app/com.bluestacks.searchapp-1.apk", "/data/bluestacks.prop", "/data/data/com.androVM.vmconfig", "/data/data/com.bluestacks.accelerometerui", "/data/data/com.bluestacks.appfinder", "/data/data/com.bluestacks.appmart", "/data/data/com.bluestacks.appsettings", "/data/data/com.bluestacks.BstCommandProcessor", "/data/data/com.bluestacks.bstfolder", "/data/data/com.bluestacks.help", "/data/data/com.bluestacks.home", "/data/data/com.bluestacks.s2p", "/data/data/com.bluestacks.searchapp", "/data/data/com.bluestacks.settings", "/data/data/com.bluestacks.setup", "/data/data/com.bluestacks.spotlight", "/mnt/prebundledapps/bluestacks.prop.orig"};

    /* JADX INFO: renamed from: f */
    private static final String[] f64461f = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    /* JADX INFO: renamed from: g */
    private static final FileFilter f64462g = new C17354a();

    /* JADX INFO: renamed from: h */
    private static boolean f64463h = false;

    /* JADX INFO: renamed from: i */
    private static boolean f64464i = false;

    /* JADX INFO: renamed from: j */
    private static boolean f64465j = false;

    /* JADX INFO: renamed from: k */
    private static String f64466k = null;

    /* JADX INFO: renamed from: l */
    private static Boolean f64467l = null;

    /* JADX INFO: renamed from: m */
    private static String f64468m = null;

    /* JADX INFO: renamed from: n */
    private static String f64469n = null;

    /* JADX INFO: renamed from: o */
    private static volatile String f64470o;

    /* JADX INFO: renamed from: p */
    private static volatile String f64471p;

    /* JADX INFO: renamed from: q */
    private static volatile String f64472q;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.AppInfomation$a */
    public class C17354a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            try {
                String name = file.getName();
                if (name.startsWith("cpu")) {
                    for (int i = 3; i < name.length(); i++) {
                        if (!Character.isDigit(name.charAt(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: A */
    public static String m75862A() {
        BufferedReader bufferedReader;
        String strM75914u = m75914u();
        if (TextUtils.isEmpty(strM75914u)) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(strM75914u + "name"));
            try {
                return bufferedReader.readLine();
            } catch (Throwable th) {
                th = th;
                try {
                    C17373a.m76069a(th);
                    return null;
                } finally {
                    C17371a.m76054a(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static String m75863B() {
        BufferedReader bufferedReader;
        String strM75914u = m75914u();
        if (TextUtils.isEmpty(strM75914u)) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(strM75914u + "serial"));
            try {
                return bufferedReader.readLine();
            } catch (Throwable th) {
                th = th;
                try {
                    C17373a.m76069a(th);
                    return null;
                } finally {
                    C17371a.m76054a(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static String m75864C() {
        String str;
        String str2 = f64471p;
        if (str2 != null) {
            return str2;
        }
        synchronized (AppInfomation.class) {
            try {
                if (f64471p == null) {
                    try {
                        File rootDirectory = Environment.getRootDirectory();
                        String strReplaceAll = Arrays.toString(rootDirectory.listFiles()).replaceAll(TextNode.PADDING_TEXT + rootDirectory.getAbsolutePath() + "/", "");
                        StringBuilder sb = new StringBuilder();
                        sb.append(rootDirectory.getAbsolutePath());
                        sb.append("/");
                        f64471p = strReplaceAll.replaceAll(sb.toString(), "");
                    } catch (Throwable th) {
                        C17373a.m76069a(th);
                        f64471p = "";
                    }
                }
                str = f64471p;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: D */
    public static int m75865D() {
        Throwable th;
        BufferedReader bufferedReader;
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            FileReader fileReader3 = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader3, 8192);
            } catch (Throwable th2) {
                fileReader = fileReader3;
                th = th2;
                bufferedReader = null;
            }
            try {
                int iIntValue = BigDecimal.valueOf(bufferedReader.readLine().split("\\s+").length > 1 ? Integer.parseInt(r2[1]) : 0.0d).setScale(0, 4).intValue();
                C17371a.m76054a(bufferedReader);
                C17371a.m76054a(fileReader3);
                return iIntValue;
            } catch (Throwable th3) {
                fileReader = fileReader3;
                th = th3;
                fileReader2 = fileReader;
                try {
                    C17373a.m76069a(th);
                    return 0;
                } finally {
                    C17371a.m76054a(bufferedReader);
                    C17371a.m76054a(fileReader2);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m75866E() {
        try {
            if (m75887g() || m75889h()) {
                return true;
            }
            return m75891i();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: F */
    private static String m75867F() {
        String str;
        FileReader fileReader;
        FileReader fileReader2;
        BufferedReader bufferedReader;
        StringBuilder sb;
        String str2 = f64470o;
        if (str2 != null) {
            return str2;
        }
        synchronized (AppInfomation.class) {
            if (f64470o == null) {
                BufferedReader bufferedReader2 = null;
                try {
                    fileReader2 = new FileReader("/proc/cpuinfo");
                    try {
                        bufferedReader = new BufferedReader(fileReader2, 8192);
                    } catch (Throwable th) {
                        fileReader = fileReader2;
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileReader = null;
                }
                try {
                    sb = new StringBuilder();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader2 = bufferedReader;
                    fileReader = fileReader2;
                    try {
                        C17373a.m76069a(th);
                        f64470o = "";
                        C17371a.m76054a(bufferedReader2);
                        fileReader2 = fileReader;
                    } catch (Throwable th4) {
                        C17371a.m76054a(bufferedReader2);
                        C17371a.m76054a(fileReader);
                        throw th4;
                    }
                }
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    C17371a.m76054a(fileReader2);
                }
                f64470o = sb.toString();
                C17371a.m76054a(bufferedReader);
                C17371a.m76054a(fileReader2);
            }
            str = f64470o;
        }
        return str;
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: a */
    public static synchronized String m75871a(Context context) {
        try {
            if (f64466k == null && C17346c.m75778l() != null) {
                f64466k = C17346c.m75778l().getAndroidId();
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
        return f64466k;
    }

    /* JADX INFO: renamed from: b */
    public static String m75875b(Context context) {
        try {
            return context.getResources().getString(context.getApplicationInfo().labelRes);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m75877c(Context context) {
        try {
            return context.getPackageName();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m75879c(String str) {
        return false;
    }

    public static Boolean checkSimulator(Context context) {
        C17361g c17361gM75983a;
        try {
            c17361gM75983a = C17361g.m75983a(context);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        if (!m75884f().booleanValue()) {
            if (!m75880d().booleanValue()) {
                if (!C17367m.m76019a(context).m76021a()) {
                    if (!C17367m.m76019a(context).m76022b()) {
                        if (!C17367m.m76019a(context).m76023c()) {
                            if (!m75878c()) {
                                if (!m75876b()) {
                                    if (!m75883e()) {
                                        if (c17361gM75983a.m75989c()) {
                                        }
                                        return Boolean.FALSE;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: d */
    public static String m75881d(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m75882e(Context context) {
        Throwable th;
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            try {
            } catch (Throwable th2) {
                th = th2;
                C17373a.m76069a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            str = "";
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: f */
    public static String m75885f(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            return String.valueOf(memoryInfo.availMem / 1024);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "0";
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m75886g(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: g */
    private static boolean m75887g() {
        try {
            String str = Build.TAGS;
            if (str != null) {
                return str.contains("test-keys");
            }
            return false;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m75889h() {
        try {
            return new File("/system/app/Superuser.apk").exists();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m75890i(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m75891i() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m75892j(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m75893j() {
        BufferedReader bufferedReader;
        HashSet<String> hashSet;
        try {
            hashSet = new HashSet();
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".so") || line.endsWith(".jar")) {
                    hashSet.add(line.substring(line.lastIndexOf(TextNode.PADDING_TEXT) + 1));
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    C17373a.m76069a(th);
                } finally {
                    C17371a.m76054a(bufferedReader);
                }
            }
            C17371a.m76054a(bufferedReader);
            return false;
        }
        for (String str : hashSet) {
            if (str.contains("com.saurik.substrate")) {
                return true;
            }
            if (str.contains("XposedBridge.jar")) {
                return true;
            }
        }
        C17371a.m76054a(bufferedReader);
        return false;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m75895k() {
        try {
            try {
                new FileReader("innotech_xposed_exception").close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            try {
                int i = 0;
                for (StackTraceElement stackTraceElement : e2.getStackTrace()) {
                    if (stackTraceElement.getClassName().toLowerCase().contains("xposed")) {
                        return true;
                    }
                    if ("com.android.internal.os.ZygoteInit".equals(stackTraceElement.getClassName()) && (i = i + 1) == 2) {
                        return true;
                    }
                    if ("com.saurik.substrate.MS$2".equals(stackTraceElement.getClassName()) && "invoked".equals(stackTraceElement.getMethodName())) {
                        return true;
                    }
                    if (C12910an.f54221b.equals(stackTraceElement.getClassName()) && "main".equals(stackTraceElement.getMethodName())) {
                        return true;
                    }
                    if (C12910an.f54221b.equals(stackTraceElement.getClassName()) && "handleHookedMethod".equals(stackTraceElement.getMethodName())) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
                C17373a.m76069a((Throwable) e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static String m75897l(Context context) {
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: m */
    private static int m75898m() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(f64462g).length;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m75899m(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: n */
    public static String m75901n(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return displayMetrics.widthPixels + SymbolExpUtil.SYMBOL_COMMA + displayMetrics.heightPixels;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m75903o(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager == null) {
            return "";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels + SymbolExpUtil.SYMBOL_COMMA + displayMetrics.heightPixels + SymbolExpUtil.SYMBOL_COMMA + displayMetrics.density;
    }

    /* JADX INFO: renamed from: p */
    public static String m75904p() {
        try {
            String strM75867F = m75867F();
            if (TextUtils.isEmpty(strM75867F)) {
                return "";
            }
            int iIndexOf = strM75867F.indexOf(10);
            if (iIndexOf > 0) {
                strM75867F = strM75867F.substring(0, iIndexOf);
            }
            String[] strArrSplit = strM75867F.split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (int i = 2; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append(TextNode.PADDING_TEXT);
            }
            return sb.toString() + SymbolExpUtil.SYMBOL_COMMA + m75920x() + SymbolExpUtil.SYMBOL_COMMA + m75902o();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m75906q() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return String.valueOf(((((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1024) / 1024);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: r */
    public static String m75908r() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return String.valueOf(((((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize())) / 1024) / 1024);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m75910s() {
        StringBuilder sb = new StringBuilder();
        try {
            if (m75887g()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75889h()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append("0");
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            if (m75891i()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append("0");
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: t */
    public static String m75912t() {
        String str;
        String str2 = f64472q;
        if (str2 != null) {
            return str2;
        }
        synchronized (AppInfomation.class) {
            try {
                if (f64472q == null) {
                    try {
                        File file = new File(Environment.getRootDirectory().getAbsolutePath() + "/framework");
                        String strReplaceAll = Arrays.toString(file.listFiles()).replaceAll(TextNode.PADDING_TEXT + file.getAbsolutePath() + "/", "");
                        StringBuilder sb = new StringBuilder();
                        sb.append(file.getAbsolutePath());
                        sb.append("/");
                        f64472q = strReplaceAll.replaceAll(sb.toString(), "");
                    } catch (Throwable th) {
                        C17373a.m76069a(th);
                        f64472q = "";
                    }
                }
                str = f64472q;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: u */
    private static String m75914u() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String str = "/sys/block/mmcblk0/device/";
        BufferedReader bufferedReader3 = null;
        try {
            if (new File("/sys/block/mmcblk0/device/type").exists()) {
                bufferedReader2 = new BufferedReader(new FileReader("/sys/block/mmcblk0/device/type"));
            } else {
                str = null;
                bufferedReader2 = null;
            }
            C17371a.m76054a(bufferedReader2);
        } catch (Throwable unused) {
            C17371a.m76054a((Closeable) null);
            str = null;
        }
        try {
            if (new File("/sys/block/mmcblk1/device/type").exists()) {
                bufferedReader = new BufferedReader(new FileReader("/sys/block/mmcblk1/device/type"));
                str = "/sys/block/mmcblk1/device/";
            } else {
                bufferedReader = null;
            }
            C17371a.m76054a(bufferedReader);
        } catch (Throwable unused2) {
            C17371a.m76054a((Closeable) null);
        }
        try {
            if (new File("/sys/block/mmcblk2/device/type").exists()) {
                str = "/sys/block/mmcblk2/device/";
                bufferedReader3 = new BufferedReader(new FileReader("/sys/block/mmcblk2/device/type"));
            }
        } catch (Throwable unused3) {
        }
        C17371a.m76054a(bufferedReader3);
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: u */
    public static String m75915u(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static synchronized String m75916v() {
        try {
            if (f64468m == null && C17346c.m75778l() != null) {
                f64468m = C17346c.m75778l().getMac();
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
        return f64468m;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m75919w(Context context) {
        try {
            if (m75893j()) {
                return true;
            }
            return m75895k();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    public static Boolean m75922y(Context context) {
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: z */
    public static String m75924z() {
        BufferedReader bufferedReader;
        String strM75914u = m75914u();
        if (TextUtils.isEmpty(strM75914u)) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(strM75914u + "csd"));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            return bufferedReader.readLine();
        } catch (Throwable th2) {
            th = th2;
            try {
                C17373a.m76069a(th);
                return null;
            } finally {
                C17371a.m76054a(bufferedReader);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static String m75925z(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: l */
    public static long m75896l() {
        try {
            return System.currentTimeMillis() - SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m75923y() {
        BufferedReader bufferedReader;
        String strM75914u = m75914u();
        if (TextUtils.isEmpty(strM75914u)) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(strM75914u + InnoMain.INNO_KEY_CID));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            return bufferedReader.readLine();
        } catch (Throwable th2) {
            th = th2;
            try {
                C17373a.m76069a(th);
                return null;
            } finally {
                C17371a.m76054a(bufferedReader);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m75878c() {
        try {
            String lowerCase = m75867F().toLowerCase();
            if (!lowerCase.contains("intel")) {
                if (!lowerCase.contains("amd")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    public static boolean m75921x(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m75876b() {
        try {
            for (String str : f64460e) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static Boolean m75880d() {
        int i;
        try {
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        for (String str : f64459d) {
            if (new File(str).exists()) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: w */
    public static String m75918w() {
        return NativeUtils.f64474b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m75873a() {
        Boolean bool;
        try {
            if (f64467l == null && C17346c.m75778l() != null) {
                int iDisableBoot = C17346c.m75778l().disableBoot();
                String lowerCase = Build.BRAND.toLowerCase();
                if (iDisableBoot == 2) {
                    f64467l = Boolean.FALSE;
                } else if (iDisableBoot == 1) {
                    f64467l = Boolean.valueOf((lowerCase.equals("xiaomi") || lowerCase.equals("redmi")) ? false : true);
                } else {
                    f64467l = Boolean.TRUE;
                }
            }
            bool = f64467l;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return true;
        }
        return bool != null ? bool.booleanValue() : true;
    }

    /* JADX INFO: renamed from: h */
    public static int m75888h(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m75883e() {
        try {
            for (String str : f64461f) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static String m75907q(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            C17361g c17361gM75983a = C17361g.m75983a(context);
            if (m75884f().booleanValue()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75880d().booleanValue()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (C17367m.m76019a(context).m76021a()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (C17367m.m76019a(context).m76022b()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (C17367m.m76019a(context).m76023c()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75878c()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75876b()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75883e()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (C17375a.m76096o().m76097a(context, null)) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (c17361gM75983a.m75987a()) {
                sb.append("1");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append("0");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (m75922y(context).booleanValue()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    public static String m75909r(Context context) {
        boolean z;
        int intExtra;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
            z = intExtra2 == 2 || intExtra2 == 5;
            intExtra = intentRegisterReceiver.getIntExtra("plugged", -1);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return z ? intExtra == 2 ? "2" : intExtra == 1 ? "3" : "" : "1";
    }

    /* JADX INFO: renamed from: v */
    public static String m75917v(Context context) {
        String strM75744c = C17345b.m75744c();
        NativeUtils.f64474b += "_runtime";
        if (!C17371a.m76059b(strM75744c) || 1 != NativeUtils.m75926a(strM75744c)) {
            String strM75855d = C17351b.m75855d();
            if (C17371a.m76059b(strM75855d) && strM75855d.startsWith("a") && strM75855d.length() == 34) {
                NativeUtils.f64474b = "acid";
                strM75744c = NativeUtils.m75938c(strM75855d);
            }
        }
        if (!C17371a.m76059b(strM75744c) || 1 != NativeUtils.m75926a(strM75744c)) {
            NativeUtils.f64474b = "getFileData";
            strM75744c = C17369o.m76038a(context, "inno_ncuid", "");
        }
        if (!C17371a.m76059b(strM75744c) || 1 != NativeUtils.m75926a(strM75744c)) {
            NativeUtils.f64474b = "getKey";
            strM75744c = C17371a.m76049a("ncuid", context, f64456a, "ncuid", "inno_ncuid");
        }
        if (C17371a.m76059b(strM75744c) && 1 == NativeUtils.m75926a(strM75744c)) {
            return strM75744c;
        }
        String strM75927a = NativeUtils.m75927a();
        C17345b.m75745c(strM75927a);
        C17369o.m76044c(context, "inno_ncuid", strM75927a);
        C17371a.m76056a("ncuid", context, strM75927a, f64456a, "ncuid");
        return strM75927a;
    }

    /* JADX INFO: renamed from: x */
    private static int m75920x() throws Throwable {
        try {
            int iM75868a = m75868a("/sys/devices/system/cpu/possible");
            if (iM75868a == -1) {
                iM75868a = m75868a("/sys/devices/system/cpu/present");
            }
            return iM75868a == -1 ? m75898m() : iM75868a;
        } catch (NullPointerException e) {
            e = e;
            C17373a.m76069a(e);
            return -1;
        } catch (SecurityException e2) {
            e = e2;
            C17373a.m76069a(e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    private static Boolean m75884f() {
        Throwable th;
        InputStream inputStream;
        try {
            File file = new File("/proc/tty/drivers");
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[(int) file.length()];
                try {
                    Constructor constructor = FileInputStream.class.getConstructor(File.class);
                    constructor.setAccessible(true);
                    inputStream = (InputStream) constructor.newInstance(file);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                }
                try {
                    inputStream.read(bArr);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        C17373a.m76069a(th);
                    } finally {
                        C17371a.m76054a(inputStream);
                    }
                }
                String str = new String(bArr);
                for (String str2 : f64458c) {
                    if (str.contains(str2)) {
                        return Boolean.TRUE;
                    }
                }
            }
            String strM75867F = m75867F();
            for (String str3 : f64458c) {
                if (strM75867F.contains(str3)) {
                    return Boolean.TRUE;
                }
            }
        } catch (Throwable th4) {
            C17373a.m76069a(th4);
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: b */
    private static int m75874b(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.matches("0-[\\d]+$")) {
                return Integer.valueOf(str.substring(2)).intValue() + 1;
            }
            return -1;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return 0;
        }
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: p */
    public static String m75905p(Context context) {
        try {
            Point point = new Point();
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (windowManager == null) {
                return "";
            }
            windowManager.getDefaultDisplay().getRealSize(point);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return String.valueOf(BigDecimal.valueOf(Math.sqrt(Math.pow(point.x / displayMetrics.xdpi, 2.0d) + Math.pow(point.y / displayMetrics.ydpi, 2.0d))).setScale(1, 4).doubleValue());
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m75900n() {
        return m75867F().toLowerCase();
    }

    /* JADX INFO: renamed from: o */
    public static int m75902o() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2;
        Throwable th2;
        int i = -1;
        int i2 = 0;
        while (true) {
            try {
                fileInputStream = null;
                if (i2 >= m75920x()) {
                    break;
                }
                File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    try {
                        Constructor constructor = FileInputStream.class.getConstructor(File.class);
                        constructor.setAccessible(true);
                        fileInputStream2 = (FileInputStream) constructor.newInstance(file);
                        try {
                            byte[] bArr = new byte[128];
                            fileInputStream2.read(bArr);
                            int i3 = 0;
                            while (Character.isDigit(bArr[i3]) && i3 < 128) {
                                i3++;
                            }
                            int i4 = Integer.parseInt(new String(bArr, 0, i3));
                            if (i4 > i) {
                                i = i4;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            try {
                                C17373a.m76069a(th2);
                            } finally {
                                C17371a.m76054a(fileInputStream2);
                            }
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        fileInputStream2 = null;
                    }
                    C17371a.m76054a(fileInputStream2);
                }
                i2++;
            } catch (IOException e) {
                C17373a.m76069a((Throwable) e);
                return -1;
            }
        }
        if (i == -1) {
            try {
                FileInputStream fileInputStream3 = new FileInputStream("/proc/cpuinfo");
                try {
                    int iM75869a = m75869a("cpu MHz", fileInputStream3) * 1000;
                    if (iM75869a > i) {
                        i = iM75869a;
                    }
                    C17371a.m76054a(fileInputStream3);
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStream = fileInputStream3;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: t */
    public static String m75913t(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return "";
            }
            sb.append(audioManager.getStreamVolume(0));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(audioManager.getStreamVolume(1));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(audioManager.getStreamVolume(2));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(audioManager.getStreamVolume(3));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(audioManager.getStreamVolume(4));
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static int m75868a(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        BufferedReader bufferedReader;
        IOException iOException;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            } catch (IOException e) {
                fileInputStream2 = fileInputStream;
                iOException = e;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (IOException e2) {
            iOException = e2;
            bufferedReader = null;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            bufferedReader = null;
        }
        try {
            int iM75874b = m75874b(bufferedReader.readLine());
            C17371a.m76054a(bufferedReader);
            C17371a.m76054a(fileInputStream);
            return iM75874b;
        } catch (IOException e3) {
            fileInputStream2 = fileInputStream;
            iOException = e3;
            fileInputStream3 = fileInputStream2;
            try {
                C17373a.m76069a((Throwable) iOException);
                C17371a.m76054a(bufferedReader);
                C17371a.m76054a(fileInputStream3);
                return -1;
            } catch (Throwable th4) {
                fileInputStream = fileInputStream3;
                th = th4;
                C17371a.m76054a(bufferedReader);
                C17371a.m76054a(fileInputStream);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            C17371a.m76054a(bufferedReader);
            C17371a.m76054a(fileInputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m75911s(Context context) {
        String strM75742b = C17345b.m75742b();
        if (!C17371a.m76059b(strM75742b)) {
            try {
                strM75742b = C17371a.m76049a("cuid", context, f64457b, "cuid", "cusc");
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
        if (!C17371a.m76059b(strM75742b)) {
            strM75742b = NativeUtils.m75934b();
        } else if (!C17371a.m76058a(strM75742b)) {
            strM75742b = NativeUtils.m75934b();
            f64464i = false;
        }
        try {
            if (!f64464i) {
                f64464i = true;
                C17345b.m75743b(strM75742b);
                C17371a.m76056a("cuid", context, strM75742b, f64457b, "cuid");
            }
        } catch (Throwable th2) {
            C17373a.m76069a(th2);
        }
        return strM75742b;
    }

    /* JADX INFO: renamed from: a */
    private static int m75869a(String str, FileInputStream fileInputStream) {
        byte[] bArr = new byte[1024];
        try {
            int i = fileInputStream.read(bArr);
            int i2 = 0;
            while (i2 < i) {
                byte b = bArr[i2];
                if (b == 10 || i2 == 0) {
                    if (b == 10) {
                        i2++;
                    }
                    for (int i3 = i2; i3 < i; i3++) {
                        int i4 = i3 - i2;
                        if (bArr[i3] != str.charAt(i4)) {
                            break;
                        }
                        if (i4 == str.length() - 1) {
                            return m75870a(bArr, i3);
                        }
                    }
                }
                i2++;
            }
            return -1;
        } catch (IOException e) {
            C17373a.m76069a((Throwable) e);
            return -1;
        } catch (NumberFormatException e2) {
            C17373a.m76069a((Throwable) e2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m75870a(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            try {
                if (Character.isDigit(b)) {
                    int i2 = i + 1;
                    while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                        i2++;
                    }
                    return Integer.parseInt(new String(bArr, 0, i, i2 - i));
                }
                i++;
            } catch (Throwable th) {
                C17373a.m76069a(th);
                return -1;
            }
        }
        return -1;
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: k */
    public static synchronized String m75894k(Context context) {
        return C17346c.f64373k;
    }

    /* JADX INFO: renamed from: a */
    public static String m75872a(String str, String str2) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                StringBuilder sb = new StringBuilder();
                try {
                    strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA);
                } catch (Throwable th) {
                    C17373a.m76069a(th);
                    strArrSplit = null;
                }
                if (strArrSplit != null && strArrSplit.length != 0) {
                    for (String str3 : strArrSplit) {
                        if (str.contains(str3)) {
                            if (sb.length() != 0) {
                                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            }
                            sb.append(str3);
                        }
                    }
                    return sb.toString();
                }
                return null;
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
            }
        }
        return null;
    }
}
