package com.octopus.p1218ad.p1232d.p1256b;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.huawei.hms.common.PackageConstants;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.utils.OctUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.octopus.ad.d.b.i */
/* JADX INFO: compiled from: SystemUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17180i {

    /* JADX INFO: renamed from: a */
    private static List<String> f63074a;

    /* JADX INFO: renamed from: a */
    public static long m74462a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m74470b(Context context) {
        String strM75143b = C17247o.m75143b(context, "codeList");
        return strM75143b == null ? "" : strM75143b;
    }

    /* JADX INFO: renamed from: c */
    public static long m74472c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m74477d(Context context) {
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: e */
    public static String m74480e(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m74481f(Context context) {
        String strM75642a = OctUtil.m75641a().m75642a(context, 1010);
        return strM75642a == null ? "" : strM75642a;
    }

    /* JADX INFO: renamed from: g */
    public static String m74483g(Context context) {
        String strM75143b = C17247o.m75143b(context, "__GROUPVERSION__");
        return strM75143b == null ? "" : strM75143b;
    }

    /* JADX INFO: renamed from: h */
    public static int m74485h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m74488i(Context context) {
        String str;
        try {
            str = (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            str = "";
        }
        return TextUtils.isEmpty(str) ? m74477d(context) : str;
    }

    /* JADX INFO: renamed from: a */
    public static long m74461a() {
        try {
            ActivityManager activityManager = (ActivityManager) C17306q.m75560a().m75598l().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (Exception unused) {
            return 500000000L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m74469b() {
        return (new File("/system/bin/su").exists() && m74475c("/system/bin/su")) ? BQCCameraParam.VALUE_YES : (new File("/system/xbin/su").exists() && m74475c("/system/xbin/su")) ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m74475c(String str) {
        Process processExec = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec("ls -l " + str);
                String line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                if (line != null && line.length() >= 4) {
                    char cCharAt = line.charAt(3);
                    if (cCharAt == 's' || cCharAt == 'x') {
                        processExec.destroy();
                        return true;
                    }
                }
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                if (processExec == null) {
                    return false;
                }
            }
            processExec.destroy();
            return false;
        } catch (Throwable th) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m74473c() {
        try {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return null;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            return (statFs.getBlockCount() * blockSize) + "";
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m74489j(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem + "";
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m74476d() {
        return System.currentTimeMillis() / 1000;
    }

    /* JADX INFO: renamed from: k */
    public static String m74490k(Context context) {
        String strM74463a = m74463a(context, PackageConstants.SERVICES_PACKAGE_APPMARKET);
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: l */
    public static String m74491l(Context context) {
        String strM74463a = m74463a(context, "com.huawei.hwid");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: m */
    public static String m74492m(Context context) {
        if (!m74482f()) {
            return null;
        }
        String strM74463a = m74463a(context, "com.bbk.appstore");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: n */
    public static String m74493n(Context context) {
        if (!m74482f()) {
            return null;
        }
        String strM74463a = m74463a(context, "com.vivo.browser");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: o */
    public static String m74494o(Context context) {
        if (!m74482f()) {
            return null;
        }
        String strM74463a = m74463a(context, "com.kaixinkan.ugc.video.atom");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: p */
    public static String m74495p(Context context) {
        if (!m74482f()) {
            return null;
        }
        String strM74463a = m74463a(context, "com.vivo.minigamecenter");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: q */
    public static String m74496q(Context context) {
        if (!m74482f()) {
            return null;
        }
        String strM74463a = m74463a(context, "com.android.bbkmusic");
        return strM74463a == null ? "" : strM74463a;
    }

    /* JADX INFO: renamed from: a */
    public static String m74463a(Context context, String str) {
        try {
            PackageInfo packageInfoM74468b = m74468b(context, str);
            if (packageInfoM74468b == null) {
                return null;
            }
            return String.valueOf(packageInfoM74468b.versionCode);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static PackageInfo m74468b(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(str, 128);
            }
            return null;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74474c(Context context, String str) {
        ApplicationInfo applicationInfo;
        if (context == null || str == null || str.isEmpty()) {
            return false;
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return applicationInfo != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74466a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File("data/data/" + str).exists();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m74465a(Context context, String str, boolean z) {
        List<String> list;
        m74464a(context, z);
        if (TextUtils.isEmpty(str) || (list = f63074a) == null) {
            return false;
        }
        return list.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m74464a(Context context, boolean z) {
        try {
            if (f63074a == null) {
                f63074a = new ArrayList();
                if (context == null) {
                    return;
                }
                if (z) {
                    String strM75642a = OctUtil.m75641a().m75642a(context, 1002);
                    if (TextUtils.isEmpty(strM75642a)) {
                        return;
                    }
                    try {
                        JSONArray jSONArray = new JSONArray(new String(m74467a(Base64.decode(strM75642a, 0), "Ots0kza9lq")));
                        for (int i = 0; i < jSONArray.length(); i++) {
                            f63074a.add(jSONArray.getString(i));
                        }
                        return;
                    } catch (Exception e) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                        return;
                    }
                }
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
                while (it.hasNext()) {
                    f63074a.add(it.next().activityInfo.packageName);
                }
            }
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m74478d(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        List<String> list = f63074a;
        if (list == null || list.isEmpty()) {
            if (m74466a(str)) {
                return true;
            }
            return m74474c(context, str);
        }
        return f63074a.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m74467a(byte[] bArr, String str) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) (bArr[i] ^ str.charAt(i % str.length()));
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m74471b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m74479e() {
        if (!m74482f()) {
            return null;
        }
        return m74486h() + m74487i();
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    private static String m74486h() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.vivo.os.name").getInputStream()), 1024);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            bufferedReader = null;
            th = th2;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
            return line;
        } catch (Exception unused2) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e2) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e3) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
                }
            }
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    private static String m74487i() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.vivo.os.version").getInputStream()), 1024);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            bufferedReader = null;
            th = th2;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
            return line;
        } catch (Exception unused2) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e2) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e3) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m74482f() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("bbk") || str.toLowerCase().startsWith("vivo");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m74484g() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if ("tun0".equals(networkInterfaceNextElement.getName()) || "ppp0".equals(networkInterfaceNextElement.getName())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return false;
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m74497r(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0;
    }
}
