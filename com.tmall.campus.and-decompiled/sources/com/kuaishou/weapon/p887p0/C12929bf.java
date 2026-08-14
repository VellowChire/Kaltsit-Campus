package com.kuaishou.weapon.p887p0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.kwad.sdk.p1147e.C15333b;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bf */
/* JADX INFO: loaded from: classes5.dex */
public class C12929bf {

    /* JADX INFO: renamed from: a */
    private static String f54248a;

    /* JADX INFO: renamed from: b */
    private static String f54249b;

    /* JADX INFO: renamed from: a */
    public static String m58208a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m58212a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58210a(Context context) {
        try {
            return m58223c(C15333b.m69903QY().getIMEI());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58218b(Context context) {
        try {
            return m58223c(C15333b.m69903QY().getIMEI());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m58222c(Context context) {
        try {
            return m58223c(C15333b.m69903QY().getIMEI());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58211a(Context context, int i) {
        try {
            if (i == 1) {
                return m58223c(C15333b.m69903QY().mo69894QP());
            }
            return m58223c(C15333b.m69903QY().getIMEI());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58219b(Context context, int i) {
        try {
            if (i == 1) {
                return m58223c(C15333b.m69903QY().mo69894QP());
            }
            return m58223c(C15333b.m69903QY().getIMEI());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m58225d(Context context) {
        try {
            return m58223c(C15333b.m69903QY().mo69896QR());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m58227e(Context context) {
        try {
            return m58223c(C15333b.m69903QY().getIccId());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m58228f(Context context) {
        try {
            return m58223c(C15333b.m69903QY().mo69893QO());
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method m58213a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method methodM58220b = m58220b(cls, str, clsArr);
            try {
                methodM58220b.setAccessible(true);
                return methodM58220b;
            } catch (Throwable unused) {
                return methodM58220b;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Method m58220b(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        try {
            Method method = cls.getMethod(str, clsArr);
            if (method != null) {
                return method;
            }
        } catch (Throwable unused) {
        }
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused2) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m58231g(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m58233h(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m58235i(Context context) {
        return C12930bg.f54264d;
    }

    /* JADX INFO: renamed from: j */
    public static String m58237j(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: k */
    public static String m58239k(Context context) {
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) != 1) {
                return C12930bg.f54265e;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            return TextUtils.isEmpty(string) ? C12930bg.f54263c : string;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m58241l(Context context) {
        StringBuilder sb;
        List<AccessibilityServiceInfo> installedAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager == null) {
            return null;
        }
        try {
            installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
        } catch (Exception unused) {
        }
        if (installedAccessibilityServiceList == null || installedAccessibilityServiceList.size() <= 0) {
            sb = null;
        } else {
            sb = new StringBuilder();
            try {
                Iterator<AccessibilityServiceInfo> it = installedAccessibilityServiceList.iterator();
                while (it.hasNext()) {
                    String strM58209a = m58209a(it.next());
                    if (sb.indexOf(strM58209a) == -1) {
                        sb.append(strM58209a);
                        sb.append("|");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (sb == null) {
            return null;
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m58243m(Context context) {
        StringBuilder sb;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        StringBuilder sb2 = null;
        if (accessibilityManager == null) {
            return null;
        }
        try {
            if (!accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) == null || enabledAccessibilityServiceList.size() <= 0) {
                sb = null;
            } else {
                sb = new StringBuilder();
                try {
                    Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
                    while (it.hasNext()) {
                        String strM58209a = m58209a(it.next());
                        if (sb.indexOf(strM58209a) == -1) {
                            sb.append(strM58209a);
                            sb.append("|");
                        }
                    }
                } catch (Exception unused) {
                    sb2 = sb;
                    sb = sb2;
                }
            }
        } catch (Exception unused2) {
        }
        if (sb == null) {
            return null;
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '|') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m58209a(AccessibilityServiceInfo accessibilityServiceInfo) {
        String id = accessibilityServiceInfo.getId();
        int iLastIndexOf = id.lastIndexOf("/");
        return iLastIndexOf > 0 ? id.substring(0, iLastIndexOf) : id;
    }

    /* JADX INFO: renamed from: n */
    public static String m58244n(Context context) {
        return C12930bg.f54264d;
    }

    /* JADX INFO: renamed from: o */
    public static String m58245o(Context context) {
        return C12930bg.f54263c;
    }

    /* JADX INFO: renamed from: p */
    public static String m58246p(Context context) {
        return C12930bg.f54261a;
    }

    /* JADX INFO: renamed from: b */
    public static double m58216b() {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().getLocation());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                return new JSONObject(strM58223c).getDouble("latitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static double m58221c() {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().getLocation());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                return new JSONObject(strM58223c).getDouble("longitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m58224d() {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().mo69899QU());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                JSONObject jSONObject = new JSONObject(strM58223c);
                return jSONObject.getString("cellId") + ", " + jSONObject.getString("lac");
            }
            return strM58223c;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m58226e() {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().mo69901QW());
            if (!TextUtils.isEmpty(strM58223c)) {
                strM58223c.startsWith("RISK");
            }
            return strM58223c;
        } catch (Throwable unused) {
            return C12930bg.f54264d;
        }
    }

    /* JADX INFO: renamed from: f */
    public static JSONArray m58229f() {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().mo69900QV());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray(strM58223c);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i).getString("ssid"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i).getString("bssid"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static String m58230g() {
        try {
            return m58223c(C15333b.m69903QY().getIp());
        } catch (Throwable unused) {
            return C12930bg.f54263c;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m58232h() {
        try {
            return m58223c(C15333b.m69903QY().getMac());
        } catch (Throwable unused) {
            return C12930bg.f54263c;
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m58247q(Context context) {
        try {
            if (TextUtils.isEmpty(f54248a)) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                f54249b = (String) packageInfo.applicationInfo.loadLabel(context.getPackageManager());
                f54248a = packageInfo.versionName;
            }
        } catch (Throwable unused) {
        }
        return f54248a;
    }

    /* JADX INFO: renamed from: r */
    public static String m58248r(Context context) {
        return f54249b;
    }

    /* JADX INFO: renamed from: s */
    public static String m58249s(Context context) {
        try {
            return context.getPackageName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m58234i() {
        try {
            Locale locale = Locale.getDefault();
            return locale.getLanguage() + "-" + locale.getCountry();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m58236j() {
        Locale locale = LocaleList.getDefault().get(0);
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    /* JADX INFO: renamed from: a */
    public static void m58214a(final Context context, String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str) || C12996h.m58591a(context, "re_po_rt").m58607c(C12981dd.f54583br, 1) == 0) {
            return;
        }
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(context);
            if (map == null || map.size() <= 0) {
                jSONObjectM58402a.put("module_section", new JSONObject());
            } else {
                jSONObjectM58402a.put("module_section", new JSONObject((Map<?, ?>) map));
            }
            final String string = jSONObjectM58402a.toString();
            C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.bf.1
                @Override // java.lang.Runnable
                public final void run() {
                    C12964cn.m58431a(context, string);
                }
            });
        } catch (Throwable unused) {
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: t */
    public static int m58250t(Context context) {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().mo69897QS());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                return Integer.parseInt(strM58223c);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    @TargetApi(22)
    /* JADX INFO: renamed from: u */
    public static int m58251u(Context context) {
        try {
            String strM58223c = m58223c(C15333b.m69903QY().mo69898QT());
            if (!TextUtils.isEmpty(strM58223c) && !strM58223c.startsWith("RISK")) {
                return Integer.parseInt(strM58223c);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: v */
    public static String m58252v(Context context) {
        return C12930bg.f54263c;
    }

    /* JADX INFO: renamed from: b */
    public static int m58217b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return new JSONObject(str).getBoolean("userSet") ? 1 : 0;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m58223c(String str) {
        String string = "";
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("errorCode");
            if (i == 0) {
                string = jSONObject.getString("value");
                return string;
            }
            if (i == 3) {
                return C12930bg.f54263c;
            }
            if (i == 1) {
                return C12930bg.f54261a;
            }
            return C12930bg.f54264d;
        } catch (Throwable unused) {
            return string;
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m58253w(Context context) {
        try {
            return m58223c(C15333b.m69903QY().getOaid());
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m58254x(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            PackageManager packageManager = context.getPackageManager();
            String[] strArr = {"android.hardware.camera", "android.hardware.camera.autofocus", "android.hardware.camera.flash", "android.hardware.location", "android.hardware.location.gps", "android.hardware.location.network", "android.hardware.microphone", "android.hardware.sensor.compass", "android.hardware.sensor.accelerometer", "android.hardware.sensor.light", "android.hardware.sensor.proximity", "android.hardware.telephony", "android.hardware.telephony.cdma", "android.hardware.telephony.gsm", "android.hardware.touchscreen", "android.hardware.touchscreen.multitouch", "android.hardware.touchscreen.multitouch.distinct", "android.hardware.camera.front", "android.hardware.wifi", "android.hardware.bluetooth", "android.hardware.nfc", "android.hardware.fingerprint", "android.hardware.biometrics.face", "android.hardware.screen.portrait", "android.hardware.screen.landscape", "android.hardware.faketouch", "android.hardware.audio.output"};
            for (int i = 0; i < 27; i++) {
                if (packageManager.hasSystemFeature(strArr[i])) {
                    sb.append("1");
                } else {
                    sb.append("0");
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: y */
    public static String m58255y(Context context) {
        Iterator<String> itKeys;
        try {
            StringBuilder sb = new StringBuilder();
            JSONObject jSONObjectM58256z = m58256z(context);
            if (jSONObjectM58256z != null && (itKeys = jSONObjectM58256z.keys()) != null) {
                String str = "";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObjectM58256z.getString(next);
                    sb.append(str);
                    str = ";";
                    sb.append(next);
                    sb.append("=");
                    sb.append(string);
                }
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: m */
    private static String m58242m() {
        return "ANDROID_PHONE";
    }

    /* JADX INFO: renamed from: k */
    public static String m58238k() {
        return "ANDROID_" + Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: l */
    public static String m58240l() {
        return Build.MANUFACTURER + "(" + Build.MODEL + ")";
    }

    /* JADX INFO: renamed from: z */
    private static JSONObject m58256z(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = WeaponHI.sUserId;
            String strM58242m = m58242m();
            String str2 = WeaponHI.sChannel;
            String strM58240l = m58240l();
            String strM58238k = m58238k();
            String strEncode = "";
            jSONObject.put("userId", TextUtils.isEmpty(str) ? "" : URLEncoder.encode(str, "UTF-8"));
            jSONObject.put("platform", TextUtils.isEmpty(strM58242m) ? "" : URLEncoder.encode(strM58242m, "UTF-8"));
            jSONObject.put("channel", TextUtils.isEmpty(str2) ? "" : URLEncoder.encode(str2, "UTF-8"));
            try {
                if (C12996h.m58591a(context, "re_po_rt").m58613e("a1_p_s_p_s")) {
                    jSONObject.put("mod", TextUtils.isEmpty(strM58240l) ? "" : URLEncoder.encode(strM58240l, "UTF-8"));
                    if (!TextUtils.isEmpty(strM58238k)) {
                        strEncode = URLEncoder.encode(strM58238k, "UTF-8");
                    }
                    jSONObject.put("sysver", strEncode);
                } else {
                    jSONObject.put("mod", "");
                    jSONObject.put("sysver", "");
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58215a(Context context, String str) {
        try {
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
