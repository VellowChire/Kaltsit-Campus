package com.huawei.updatesdk.p860a.p861a.p866d.p867h;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.C12799c;
import com.huawei.updatesdk.p860a.p861a.p866d.C12801e;
import com.huawei.updatesdk.p874b.p884h.C12851a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12806c {

    /* JADX INFO: renamed from: c */
    private static C12806c f53990c = new C12806c();

    /* JADX INFO: renamed from: d */
    private static String f53991d = null;

    /* JADX INFO: renamed from: a */
    private int f53992a;

    /* JADX INFO: renamed from: b */
    private int f53993b;

    static {
        m57687a("ro.product.brand", "");
    }

    private C12806c() {
        this.f53992a = 0;
        this.f53993b = 0;
        if (m57684a("ro.maple.enable", 0) == 1) {
            this.f53992a = 1;
        }
        this.f53993b = m57684a("ro.build.version.ark", 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m57684a(String str, int i) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            C12796a.m57641a("DeviceUtil", "Exception while getting system property: ", th);
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m57685a(Context context) {
        if (f53991d == null) {
            f53991d = C12801e.m57655a(m57691b(context), SymbolExpUtil.SYMBOL_COMMA);
        }
        return f53991d;
    }

    /* JADX INFO: renamed from: a */
    public static String m57686a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 16).versionName + "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m57687a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            C12796a.m57641a("DeviceUtil", "Exception while getting system property: ", th);
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m57688a(List<String> list, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!m57689a(str, strArr)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57689a(String str, String[] strArr) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (String str2 : strArr) {
            if (str2.startsWith("config.")) {
                i = 1;
            } else if (!str2.contains(".config.")) {
                i2++;
            }
            if (str2.endsWith("config." + str)) {
                i3++;
            }
        }
        return i + i2 == i3;
    }

    /* JADX INFO: renamed from: b */
    public static String m57690b(Context context, String str) {
        String strM57686a = m57686a(context, str);
        int i = 0;
        int i2 = 0;
        while (i < strM57686a.length() && i2 < 3) {
            if (strM57686a.charAt(i) == '.') {
                i2++;
            }
            i++;
        }
        return 3 == i2 ? strM57686a.substring(0, i - 1) : strM57686a;
    }

    /* JADX INFO: renamed from: b */
    private static List<String> m57691b(Context context) {
        ArrayList arrayList = new ArrayList();
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        if (systemAvailableFeatures != null) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                String str = featureInfo.name;
                if (str != null) {
                    arrayList.add(C12799c.m57650a(str));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static DisplayMetrics m57692c(Context context) {
        Display defaultDisplay;
        Object systemService = context.getSystemService(AtomString.ATOM_EXT_window);
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: renamed from: c */
    public static String m57693c() {
        try {
            Object obj = Class.forName("com.huawei.system.BuildEx").getField("DISPLAY").get(null);
            return obj == null ? Build.DISPLAY : obj.toString();
        } catch (ClassNotFoundException unused) {
            return Build.DISPLAY;
        } catch (IllegalAccessException unused2) {
            return Build.DISPLAY;
        } catch (NoSuchFieldException unused3) {
            return Build.DISPLAY;
        } catch (Throwable unused4) {
            return Build.DISPLAY;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C12806c m57694d() {
        return f53990c;
    }

    /* JADX INFO: renamed from: d */
    public static List<String> m57695d(Context context) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        for (int i = 0; i < locales.size(); i++) {
            String language = locales.get(i).getLanguage();
            if (!TextUtils.isEmpty(language) && !arrayList.contains(language)) {
                arrayList.add(language);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static String m57696e() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String variant = locale.getVariant();
        String script = locale.getScript();
        if (TextUtils.isEmpty(script) && TextUtils.isEmpty(variant)) {
            return language + "_" + country;
        }
        return language + "_" + script + "_" + country + "_" + variant;
    }

    /* JADX INFO: renamed from: e */
    public static String m57697e(Context context) {
        DisplayMetrics displayMetricsM57692c = m57692c(context);
        if (displayMetricsM57692c == null) {
            return "";
        }
        return String.valueOf(displayMetricsM57692c.widthPixels) + "_" + String.valueOf(displayMetricsM57692c.heightPixels);
    }

    /* JADX INFO: renamed from: f */
    public static String m57698f(Context context) {
        DisplayMetrics displayMetricsM57692c = m57692c(context);
        return displayMetricsM57692c != null ? String.valueOf(displayMetricsM57692c.densityDpi) : "";
    }

    /* JADX INFO: renamed from: f */
    public static String[] m57699f() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return strArr == null ? new String[0] : strArr;
    }

    /* JADX INFO: renamed from: g */
    public static int m57700g() {
        return m57687a("ro.product.cpu.abi", "").contains("arm64") ? 2 : 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m57701g(Context context) {
        try {
            return Integer.parseInt(context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionCode + "");
        } catch (Exception unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m57702h() {
        String language;
        String script;
        String country;
        Locale locale = Locale.getDefault();
        if (locale != null) {
            language = locale.getLanguage();
            script = locale.getScript();
            country = locale.getCountry();
        } else {
            language = "en";
            script = "";
            country = "US";
        }
        if (TextUtils.isEmpty(script)) {
            return language + "_" + country;
        }
        return language + "_" + script + "_" + country;
    }

    /* JADX INFO: renamed from: h */
    public static String m57703h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName + "";
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m57704i() {
        return C12851a.m57882d().m57883a() > 0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m57705i(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager.getPackageInfo("com.google.android.gsf.login", 16);
            packageManager.getPackageInfo("com.google.android.gsf", 16);
            return (packageManager.getPackageInfo("com.google.android.gms", 16).applicationInfo.flags & 1) != 0;
        } catch (Exception e) {
            C12796a.m57644d("DeviceUtil", e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m57706a() {
        return this.f53992a;
    }

    /* JADX INFO: renamed from: a */
    public void m57707a(Window window) {
        if (C12851a.m57882d().m57883a() < 21 || window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            Class<?> cls = Class.forName("com.huawei.android.view.WindowManagerEx$LayoutParamsEx");
            cls.getMethod("setDisplaySideMode", Integer.TYPE).invoke(cls.getConstructor(WindowManager.LayoutParams.class).newInstance(attributes), 1);
        } catch (Throwable unused) {
            C12796a.m57642b("DeviceUtil", "setWindowDisplaySideMode: exception");
        }
    }

    /* JADX INFO: renamed from: b */
    public int m57708b() {
        return this.f53993b;
    }
}
