package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.kwad.sdk.collector.AppStatusRules;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.i */
/* JADX INFO: loaded from: classes8.dex */
public class C24372i {

    /* JADX INFO: renamed from: a */
    public static String f77384a = null;

    /* JADX INFO: renamed from: b */
    public static String f77387b = null;

    /* JADX INFO: renamed from: c */
    public static String f77388c = "";

    /* JADX INFO: renamed from: d */
    public static String f77389d;

    /* JADX INFO: renamed from: e */
    public static String f77390e;

    /* JADX INFO: renamed from: f */
    public static final String f77391f = String.valueOf((char) 2);

    /* JADX INFO: renamed from: a */
    public static final String[] f77386a = {"--", "a-", "u-", "v-", "o-", "g-"};

    /* JADX INFO: renamed from: g */
    public static String f77392g = null;

    /* JADX INFO: renamed from: a */
    public static volatile boolean f77385a = false;

    /* JADX INFO: renamed from: a */
    public static double m85412a(double d) {
        int i = 1;
        while (true) {
            double d2 = i;
            if (d2 >= d) {
                return d2;
            }
            i <<= 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m85413a(int i) {
        float f = (((((i + AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE) / 524288) + 1) * 524288) / 1024.0f) / 1024.0f;
        double d = f;
        return d > 0.5d ? (float) Math.ceil(d) : f;
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: a */
    public static int m85414a() {
        Object objM84167a = C24199bi.m84167a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objM84167a == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objM84167a)).intValue();
    }

    /* JADX INFO: renamed from: a */
    public static int m85415a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int length = str.length();
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt * 31) + str.charAt(i);
        }
        return iCharAt;
    }

    /* JADX INFO: renamed from: a */
    public static long m85416a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* JADX INFO: renamed from: a */
    public static String m85417a() {
        return m85413a(m85426b()) + "GB";
    }

    /* JADX INFO: renamed from: a */
    public static String m85418a(int i) {
        if (i > 0) {
            String[] strArr = f77386a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f77386a[0];
    }

    /* JADX INFO: renamed from: a */
    public static String m85419a(Context context) {
        try {
            return C24399j.m85827a(context).m85828a();
        } catch (Exception e) {
            AbstractC24090b.m83710a("failure to get gaid:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m85420a(Context context, boolean z) throws Throwable {
        int i;
        if (f77389d == null) {
            String strM85440e = m85440e(context);
            String strM85441f = !C24414l.m85860d() ? z ? m85441f(context) : m85450o(context) : "";
            String strM85438d = m85438d(context);
            if (m85431b(strM85441f) && m85431b(strM85438d)) {
                String strMo84065a = C24188ay.m84091a(context).mo84065a();
                if (TextUtils.isEmpty(strMo84065a)) {
                    String strM85449n = m85449n(context);
                    if (TextUtils.isEmpty(strM85449n)) {
                        String strMo84069b = C24188ay.m84091a(context).mo84069b();
                        if (TextUtils.isEmpty(strMo84069b)) {
                            i = 5;
                        } else {
                            strM85440e = strMo84069b;
                            i = 4;
                        }
                    } else {
                        strM85440e = strM85449n;
                        i = 3;
                    }
                } else {
                    strM85440e = strMo84065a + strM85440e;
                    i = 2;
                }
            } else {
                strM85440e = strM85441f + strM85440e + strM85438d;
                i = 1;
            }
            AbstractC24090b.m83716b("devid rule select:" + i);
            if (i == 3) {
                f77389d = strM85440e;
            } else {
                f77389d = m85418a(i) + C24204bn.m84203b(strM85440e);
            }
            m85429b(context, f77389d);
        }
        return f77389d;
    }

    /* JADX INFO: renamed from: a */
    public static void m85421a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f77392g = str;
        C24528v c24528vM86363a = null;
        try {
            try {
                if (m85435c(context)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                    File file2 = new File(file, ".vdevid");
                    c24528vM86363a = C24528v.m86363a(context, file2);
                    C24532z.m86370a(file2);
                    C24532z.m86372a(file2, f77392g);
                }
                C24532z.m86372a(new File(context.getFilesDir(), ".vdevid"), f77392g);
                if (c24528vM86363a == null) {
                    return;
                }
            } catch (IOException unused) {
                AbstractC24090b.m83710a("update vdevid failure.");
                if (c24528vM86363a == null) {
                    return;
                }
            }
            c24528vM86363a.m86364a();
        } catch (Throwable th) {
            if (c24528vM86363a != null) {
                c24528vM86363a.m86364a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85422a(Context context, Map<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        String strM85449n = m85449n(context);
        if (TextUtils.isEmpty(strM85449n)) {
            return;
        }
        map.put("local_virt_devid", strM85449n);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85423a(int i) {
        Integer num = (Integer) C24199bi.m84167a("android.os.UserHandle", "getUserId", Integer.valueOf(i));
        return num != null && num.intValue() == 999;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85424a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85425a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f77386a;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m85426b() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String[] strArrSplit;
        int i = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
                try {
                    String line = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2 && TextUtils.isDigitsOnly(strArrSplit[1])) {
                        i = Integer.parseInt(strArrSplit[1]);
                    }
                    bufferedReader.close();
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static String m85427b() {
        return m85412a(((m85416a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    /* JADX INFO: renamed from: b */
    public static String m85428b(Context context) throws Throwable {
        C24528v c24528vM86363a = null;
        if (!m85435c(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(f77392g)) {
            return f77392g;
        }
        String strM86368a = C24532z.m86368a(new File(context.getFilesDir(), ".vdevid"));
        f77392g = strM86368a;
        if (!TextUtils.isEmpty(strM86368a)) {
            return f77392g;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
                c24528vM86363a = C24528v.m86363a(context, file);
                f77392g = "";
                String strM86368a2 = C24532z.m86368a(file);
                if (strM86368a2 != null) {
                    f77392g = strM86368a2;
                }
                String str = f77392g;
                if (c24528vM86363a != null) {
                    c24528vM86363a.m86364a();
                }
                return str;
            } catch (IOException unused) {
                AbstractC24090b.m83710a("getVDevID failure.");
                if (c24528vM86363a != null) {
                    c24528vM86363a.m86364a();
                }
                return f77392g;
            }
        } catch (Throwable th) {
            if (c24528vM86363a != null) {
                c24528vM86363a.m86364a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m85429b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C24528v c24528vM86363a = null;
        try {
            try {
                if (m85435c(context)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                    File file2 = new File(file, ".vdevidlocal");
                    if (file2.exists() && file2.isFile()) {
                        AbstractC24090b.m83716b("vdr exists, not rewrite.");
                        return;
                    }
                    c24528vM86363a = C24528v.m86363a(context, file2);
                    C24532z.m86370a(file2);
                    C24532z.m86372a(file2, f77389d + f77391f + m85415a(f77389d));
                    AbstractC24090b.m83716b("lvdd write succ.");
                } else {
                    AbstractC24090b.m83710a("not support write lvdd.");
                }
                if (c24528vM86363a == null) {
                    return;
                }
            } catch (IOException unused) {
                AbstractC24090b.m83710a("write lvdd failure.");
                if (0 == 0) {
                    return;
                }
            }
            c24528vM86363a.m86364a();
        } catch (Throwable th) {
            if (0 != 0) {
                c24528vM86363a.m86364a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85430b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85431b(String str) {
        if (str == null) {
            return true;
        }
        String strTrim = str.trim();
        return strTrim.length() == 0 || strTrim.equalsIgnoreCase("null") || strTrim.equalsIgnoreCase("unknown");
    }

    /* JADX INFO: renamed from: c */
    public static int m85432c() {
        return Build.VERSION.SDK_INT < 29 ? 10 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m85433c() {
        return m85426b() + "KB";
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m85434c(Context context) throws Throwable {
        C24528v c24528vM86363a;
        String strM86368a;
        C24528v c24528v = null;
        if (!m85435c(context) || f77385a) {
            return null;
        }
        f77385a = true;
        String strM86368a2 = C24532z.m86368a(new File(context.getFilesDir(), ".vdevid"));
        try {
            File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
            c24528vM86363a = C24528v.m86363a(context, file);
            try {
                try {
                    strM86368a = C24532z.m86368a(file);
                    if (c24528vM86363a != null) {
                        c24528vM86363a.m86364a();
                    }
                } catch (IOException unused) {
                    AbstractC24090b.m83710a("check id failure.");
                    if (c24528vM86363a != null) {
                        c24528vM86363a.m86364a();
                    }
                    strM86368a = null;
                }
            } catch (Throwable th) {
                th = th;
                c24528v = c24528vM86363a;
                if (c24528v != null) {
                    c24528v.m86364a();
                }
                throw th;
            }
        } catch (IOException unused2) {
            c24528vM86363a = null;
        } catch (Throwable th2) {
            th = th2;
            if (c24528v != null) {
            }
            throw th;
        }
        if (TextUtils.isEmpty(strM86368a2)) {
            AbstractC24090b.m83710a("empty local vid");
            return "F*";
        }
        f77392g = strM86368a2;
        if (TextUtils.isEmpty(strM86368a) || strM86368a.length() > 128) {
            m85421a(context, strM86368a2);
        } else if (!TextUtils.equals(strM86368a2, strM86368a)) {
            AbstractC24090b.m83710a("vid changed, need sync");
            return strM86368a;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85435c(Context context) {
        return (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && C24415m.m85861a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && !C24414l.m85850a();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85436c(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && C24204bn.m84204b(str) && !C24204bn.m84205c(str);
    }

    /* JADX INFO: renamed from: d */
    public static String m85437d() {
        return (m85416a(Environment.getDataDirectory()) / 1024) + "KB";
    }

    /* JADX INFO: renamed from: d */
    public static String m85438d(Context context) {
        if (m85439d(context)) {
            return (String) C24199bi.m84167a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m85439d(Context context) {
        String packageName = context.getPackageName();
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", packageName) == 0 || context.getPackageManager().checkPermission("android.permission.READ_PRIVILEGED_PHONE_STATE", packageName) == 0;
    }

    /* JADX INFO: renamed from: e */
    public static String m85440e(Context context) {
        String str = f77387b;
        if (str != null) {
            return str;
        }
        try {
            f77387b = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            AbstractC24090b.m83710a("failure to get androidId: " + th);
        }
        return f77387b;
    }

    /* JADX INFO: renamed from: f */
    public static String m85441f(Context context) {
        int iM85432c = m85432c();
        String strM85442g = m85442g(context);
        while (strM85442g == null) {
            int i = iM85432c - 1;
            if (iM85432c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strM85442g = m85442g(context);
            iM85432c = i;
        }
        return strM85442g;
    }

    /* JADX INFO: renamed from: g */
    public static String m85442g(Context context) {
        String str;
        Object objM84165a;
        Object objM84167a;
        Object objM84165a2;
        if (C24414l.m85860d()) {
            return "";
        }
        String str2 = f77384a;
        if (str2 != null) {
            return str2;
        }
        try {
            if (m85439d(context)) {
                str = (!C24414l.m85850a() || (objM84167a = C24199bi.m84167a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (objM84165a2 = C24199bi.m84165a(objM84167a, "getMiuiDeviceId", new Object[0])) == null || !(objM84165a2 instanceof String)) ? null : (String) String.class.cast(objM84165a2);
                if (str == null) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (1 == telephonyManager.getPhoneType()) {
                        objM84165a = C24199bi.m84165a((Object) telephonyManager, "getImei", (Object[]) null);
                    } else if (2 == telephonyManager.getPhoneType()) {
                        objM84165a = C24199bi.m84165a((Object) telephonyManager, "getMeid", (Object[]) null);
                    }
                    str = (String) objM84165a;
                }
            } else {
                str = null;
            }
            if (!m85436c(str)) {
                return "";
            }
            f77384a = str;
            return str;
        } catch (Throwable th) {
            AbstractC24090b.m83710a("failure to get id:" + th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m85443h(Context context) {
        int iM85432c = m85432c();
        String strM85445j = m85445j(context);
        while (strM85445j == null) {
            int i = iM85432c - 1;
            if (iM85432c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strM85445j = m85445j(context);
            iM85432c = i;
        }
        return strM85445j;
    }

    /* JADX INFO: renamed from: i */
    public static String m85444i(Context context) {
        Object objM84165a;
        if (C24414l.m85860d()) {
            return "";
        }
        if (!TextUtils.isEmpty(f77388c)) {
            return f77388c;
        }
        m85442g(context);
        if (TextUtils.isEmpty(f77384a)) {
            return "";
        }
        try {
            if (m85439d(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                Integer num = (Integer) C24199bi.m84165a((Object) telephonyManager, "getPhoneCount", new Object[0]);
                if (num != null && num.intValue() > 1) {
                    String str = null;
                    for (int i = 0; i < num.intValue(); i++) {
                        if (1 == telephonyManager.getPhoneType()) {
                            objM84165a = C24199bi.m84165a((Object) telephonyManager, "getImei", Integer.valueOf(i));
                        } else {
                            if (2 == telephonyManager.getPhoneType()) {
                                objM84165a = C24199bi.m84165a((Object) telephonyManager, "getMeid", Integer.valueOf(i));
                            }
                            if (TextUtils.isEmpty(str) && !TextUtils.equals(f77384a, str) && m85436c(str)) {
                                f77388c += str + SymbolExpUtil.SYMBOL_COMMA;
                            }
                        }
                        str = (String) objM84165a;
                        if (TextUtils.isEmpty(str)) {
                        }
                    }
                    int length = f77388c.length();
                    if (length > 0) {
                        f77388c = f77388c.substring(0, length - 1);
                    }
                    return f77388c;
                }
            }
            return "";
        } catch (Exception e) {
            AbstractC24090b.m83710a("failure to get ids: " + e);
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m85445j(Context context) {
        m85444i(context);
        String str = "";
        if (TextUtils.isEmpty(f77388c)) {
            return "";
        }
        for (String str2 : f77388c.split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (m85436c(str2)) {
                str = str + C24204bn.m84194a(str2) + SymbolExpUtil.SYMBOL_COMMA;
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized String m85446k(Context context) {
        String str = f77390e;
        if (str != null) {
            return str;
        }
        String strM84203b = C24204bn.m84203b(m85440e(context) + m85438d(context));
        f77390e = strM84203b;
        return strM84203b;
    }

    /* JADX INFO: renamed from: l */
    public static synchronized String m85447l(Context context) {
        return C24204bn.m84203b(m85440e(context) + ((String) null));
    }

    /* JADX INFO: renamed from: m */
    public static String m85448m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    /* JADX INFO: renamed from: n */
    public static String m85449n(Context context) throws Throwable {
        String str;
        C24528v c24528v = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        c24528v = null;
        C24528v c24528v2 = null;
        if (!m85435c(context)) {
            AbstractC24090b.m83710a("not support read lvdd.");
            return null;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevidlocal");
                if (file.exists() && file.isFile()) {
                    C24528v c24528vM86363a = C24528v.m86363a(context, file);
                    try {
                        try {
                            String strM86368a = C24532z.m86368a(file);
                            if (!TextUtils.isEmpty(strM86368a)) {
                                String[] strArrSplit = strM86368a.split(f77391f);
                                if (strArrSplit.length == 2) {
                                    String str3 = strArrSplit[0];
                                    try {
                                        if (m85415a(str3) == Integer.parseInt(strArrSplit[1])) {
                                            str2 = str3;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                C24532z.m86370a(file);
                                AbstractC24090b.m83716b("lvdd content invalid, remove it.");
                            }
                            String str4 = str2;
                            c24528v2 = c24528vM86363a;
                            str = str4;
                        } catch (IOException unused2) {
                            String str5 = str2;
                            c24528v2 = c24528vM86363a;
                            str = str5;
                            AbstractC24090b.m83710a("get lvdd failure.");
                            if (c24528v2 != null) {
                            }
                            return str;
                        }
                    } catch (Throwable th) {
                        th = th;
                        c24528v = c24528vM86363a;
                        if (c24528v != null) {
                            c24528v.m86364a();
                        }
                        throw th;
                    }
                } else {
                    AbstractC24090b.m83716b("lvdf not exists");
                    str = null;
                }
            } catch (IOException unused3) {
                str = null;
            }
            if (c24528v2 != null) {
                c24528v2.m86364a();
            }
            return str;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m85450o(Context context) {
        int iM85432c = m85432c();
        String strM85442g = m85442g(context);
        while (TextUtils.isEmpty(strM85442g)) {
            int i = iM85432c - 1;
            if (iM85432c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strM85442g = m85442g(context);
            iM85432c = i;
        }
        return strM85442g;
    }
}
