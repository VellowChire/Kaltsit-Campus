package com.ubixnow.ooooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.core.api.UbixDefaultConstants;
import com.ubixnow.utils.BaseUtils;
import java.util.UUID;

/* JADX INFO: renamed from: com.ubixnow.ooooo.w */
/* JADX INFO: compiled from: ParamsUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23662w {
    public static String OooO = "";
    private static String OooO00o = "----ParamsUtils";
    private static Context OooO0O0 = null;
    public static C23662w OooO0OO = null;
    public static final String OooO0Oo = "";
    public static String OooO0o = "";
    public static final String OooO0o0 = "UNKNOWN";
    public static String OooO0oO = "";
    public static int OooO0oo = 0;
    public static float OooOO0 = 0.0f;
    public static String OooOO0O = null;
    public static int OooOO0o = 0;
    public static int OooOOO = 0;
    public static String OooOOO0 = "";
    public static int OooOOOO = 0;
    public static int OooOOOo = 0;
    public static long OooOOo = 0;
    public static long OooOOo0 = 0;
    public static boolean OooOOoo = false;
    public static String OooOo = "";
    public static boolean OooOo0 = false;
    public static boolean OooOo00 = false;
    public static boolean OooOo0O = false;
    public static String OooOo0o = "";
    private static String OooOoO = "";
    private static final String OooOoO0 = "device_info";

    public static int OooO() {
        try {
            DisplayMetrics displayMetrics = OooO0O0.getApplicationContext().getResources().getDisplayMetrics();
            return displayMetrics.widthPixels > displayMetrics.heightPixels ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String OooO0O0(boolean z) {
        try {
            if (!TextUtils.isEmpty(OooO0o)) {
                return OooO0o;
            }
            String str = TextUtils.isEmpty(C23663x.OooOOOO) ? "" : C23663x.OooOOOO;
            OooO0o = str;
            if (!TextUtils.isEmpty(str)) {
                return OooO0o;
            }
            String strOooO0o0 = oO00OOOo.OooO0o0("oaid");
            if (TextUtils.isEmpty(strOooO0o0)) {
                if (!z) {
                    return OooO0o;
                }
                if (C23663x.OooO0Oo && System.currentTimeMillis() - OooOOo0 >= UbixDefaultConstants.adParamsReloadTime) {
                    OooOOo0 = System.currentTimeMillis();
                    synchronized (C23662w.class) {
                        OooO0O0(OooO0o);
                    }
                }
                return OooO0o;
            }
            if (System.currentTimeMillis() - oO00OOOo.OooO0Oo(oO00OOOo.OooO0Oo) < 604800000) {
                OooO0o = strOooO0o0;
                return strOooO0o0;
            }
            if (!z) {
                return strOooO0o0;
            }
            if (!C23663x.OooO0Oo) {
                OooO0o = strOooO0o0;
                return strOooO0o0;
            }
            if (System.currentTimeMillis() - OooOOo0 < UbixDefaultConstants.adParamsReloadTime) {
                OooO0o = strOooO0o0;
                return strOooO0o0;
            }
            OooOOo0 = System.currentTimeMillis();
            synchronized (C23662w.class) {
                OooO0O0(strOooO0o0);
            }
            if (TextUtils.isEmpty(OooO0o) || OooO0o.startsWith("000")) {
                OooO0o = "";
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return OooO0o;
    }

    public static String OooO0OO() {
        SharedPreferences sharedPreferences;
        String string;
        try {
            sharedPreferences = OooO0O0.getSharedPreferences(OooOoO0, 0);
            string = sharedPreferences.getString(oO00OOOo.OooO0o, null);
            OooOO0O = string;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        if (!TextUtils.isEmpty(string)) {
            return OooOO0O;
        }
        String strOooO0o0 = oO00OOOo.OooO0o0(oO00OOOo.OooO0o);
        OooOO0O = strOooO0o0;
        if (!TextUtils.isEmpty(strOooO0o0)) {
            return OooOO0O;
        }
        String str = "o." + OooO0O0(false);
        OooOO0O = str;
        if (str.length() < 3) {
            OooOO0O = "a." + OooO00o(false);
        }
        if (OooOO0O.length() < 7) {
            OooOO0O = "u." + UUID.randomUUID().toString().replace("-", "");
        }
        sharedPreferences.edit().putString(oO00OOOo.OooO0o, OooOO0O).apply();
        oO00OOOo.OooO00o(oO00OOOo.OooO0o, OooOO0O);
        return OooOO0O;
    }

    public static float OooO0Oo() {
        try {
            if (OooOo0O) {
                return OooOO0;
            }
            OooOo0O = true;
            WindowManager windowManager = (WindowManager) OooO0O0.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            float f = displayMetrics.densityDpi;
            OooOO0 = f;
            return f;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static String OooO0o() {
        try {
            if (TextUtils.isEmpty(OooOoO)) {
                OooOoO = BaseUtils.getExternalDir().getParentFile().lastModified() + "";
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return OooOoO;
    }

    public static String OooO0o0() {
        OooO00o(C3657a.f4933b);
        return (OooOOOo() != 3 || TextUtils.isEmpty(OooOOO0) || OooOOO0.equals("0")) ? "" : OooOOO0;
    }

    public static C23662w OooO0oO() {
        if (OooO0OO == null) {
            synchronized (C23662w.class) {
                try {
                    if (OooO0OO == null) {
                        OooO0OO = new C23662w();
                    }
                } finally {
                }
            }
        }
        return OooO0OO;
    }

    @SuppressLint({"MissingPermission"})
    public static int OooO0oo() {
        try {
            if (System.currentTimeMillis() - OooOOo < 5000) {
                return OooOOOo;
            }
            OooOOo = System.currentTimeMillis();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) OooO0O0.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                OooOOOo = 1;
                return 1;
            }
            if (!C23663x.OooO0O0) {
                return OooOOOo;
            }
            switch (oOO0000.OooO00o(OooO0O0)) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    OooOOOo = 2;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    OooOOOo = 3;
                    break;
                case 13:
                case 18:
                    OooOOOo = 4;
                    break;
                case 19:
                default:
                    return 0;
                case 20:
                    OooOOOo = 5;
                    break;
            }
            return OooOOOo;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return 0;
        }
    }

    public static PackageInfo OooOO0() {
        Context context = OooO0O0;
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(OooO0O0.getPackageName(), 0);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static int OooOO0O() {
        try {
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            OooO0oo = 0;
        }
        if (OooOo00) {
            return OooO0oo;
        }
        OooOo00 = true;
        if ((OooO0O0.getResources().getConfiguration().screenLayout & 15) >= 3) {
            OooO0oo = 2;
        } else {
            OooO0oo = 1;
        }
        return OooO0oo;
    }

    public static void OooOO0o() {
        if (OooOOO != 0) {
            return;
        }
        try {
            WindowManager windowManager = (WindowManager) BaseUtils.getContext().getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            OooOOO = displayMetrics.widthPixels;
            OooOOOO = displayMetrics.heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int OooOOO() {
        try {
            WindowManager windowManager = (WindowManager) BaseUtils.getContext().getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            OooOOO = displayMetrics.heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return OooOOO;
    }

    public static String OooOOO0() {
        try {
            if (OooOo0) {
                return OooO;
            }
            OooOo0 = true;
            DisplayMetrics displayMetrics = OooO0O0.getResources().getDisplayMetrics();
            int[] iArr = {displayMetrics.widthPixels, displayMetrics.heightPixels};
            String str = iArr[0] + "x" + iArr[1];
            OooO = str;
            return str;
        } catch (Exception unused) {
            return "0x0";
        }
    }

    public static String OooOOOO() {
        return OooOO0() == null ? "" : OooOO0().versionName;
    }

    public static int OooOOOo() {
        try {
            int i = OooOO0o;
            if (i != 0) {
                return i;
            }
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            if ("harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]).toString())) {
                OooOO0o = 3;
                return 3;
            }
        } catch (Throwable unused) {
        }
        OooOO0o = 1;
        return 1;
    }

    public static void OooOOo0() {
        OooO00o(true);
        OooO0O0(true);
    }

    public static void OooO00o(Context context) {
        OooO0O0 = context;
        oO000o00.OooO00o();
        OooOo0o = o0000O0O.OooO00o;
        OooOo = o0000O0.OooO0O0;
        OooOOOo();
        OooO0o0();
        OooOOO0();
        OooO0Oo();
        OooO0OO();
        OooOO0o();
    }

    /* JADX INFO: renamed from: com.ubixnow.ooooo.w$OooO00o */
    /* JADX INFO: compiled from: ParamsUtils.java */
    public static class OooO00o implements oOO0O000 {
        @Override // com.ubixnow.ooooo.oOO0O000
        public void OooO00o(String str) {
            if (TextUtils.isEmpty(str) || str.startsWith("000")) {
                return;
            }
            oO00OOOo.OooO00o("oaid", str);
            oO00OOOo.OooO00o(oO00OOOo.OooO0Oo, System.currentTimeMillis());
            C23662w.OooO0o = str;
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0(C23662w.OooO00o, "oaid:" + str);
            }
        }

        @Override // com.ubixnow.ooooo.oOO0O000
        public void OooO00o(Throwable th) {
            C23662w.OooO0o = "";
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0(C23662w.OooO00o, "--------oaid get oaid error: " + th.toString());
            }
        }
    }

    private static void OooO00o(String str) {
        String str2;
        try {
            str2 = OooOOO0;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (str2 != "0") {
            if (str2 == "0" || str2 == "") {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                String str3 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
                if (TextUtils.isEmpty(str3)) {
                    OooOOO0 = "0";
                    OooOOO0 = "0";
                } else {
                    OooOOO0 = str3;
                }
            }
        }
    }

    public static String OooO00o(boolean z) {
        try {
            if (!TextUtils.isEmpty(OooO0oO)) {
                return OooO0oO;
            }
            String str = TextUtils.isEmpty(C23663x.OooOOO) ? "" : C23663x.OooOOO;
            OooO0oO = str;
            if (!TextUtils.isEmpty(str)) {
                return OooO0oO;
            }
            String strOooO0o0 = oO00OOOo.OooO0o0(oO00OOOo.OooO0OO);
            if (!TextUtils.isEmpty(strOooO0o0)) {
                if (System.currentTimeMillis() - oO00OOOo.OooO0Oo(oO00OOOo.OooO0o0) < 604800000) {
                    OooO0oO = strOooO0o0;
                    return strOooO0o0;
                }
                if (!z) {
                    return strOooO0o0;
                }
                if (!C23663x.OooO0OO) {
                    OooO0oO = strOooO0o0;
                    return strOooO0o0;
                }
                synchronized (C23662w.class) {
                    oO00o00O.OooO0O0(OooO00o, "获取Android Id");
                    String string = Settings.Secure.getString(OooO0O0.getContentResolver(), "android_id");
                    OooO0oO = string;
                    oO00OOOo.OooO00o(oO00OOOo.OooO0OO, string);
                    oO00OOOo.OooO00o(oO00OOOo.OooO0o0, System.currentTimeMillis());
                }
            } else {
                if (!z) {
                    return OooO0oO;
                }
                if (!C23663x.OooO0OO) {
                    return OooO0oO;
                }
                synchronized (C23662w.class) {
                    oO00o00O.OooO0O0(OooO00o, "获取Android Id");
                    String string2 = Settings.Secure.getString(OooO0O0.getContentResolver(), "android_id");
                    OooO0oO = string2;
                    oO00OOOo.OooO00o(oO00OOOo.OooO0OO, string2);
                    oO00OOOo.OooO00o(oO00OOOo.OooO0o0, System.currentTimeMillis());
                }
            }
            if (TextUtils.isEmpty(OooO0oO)) {
                OooO0oO = "";
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        return OooO0oO;
    }

    public static void OooO0O0(String str) {
        if ("".equals(OooO0o)) {
            oO00o00O.OooO0O0("---调用系统方法获取：", "oaid");
            if (OooO0o.length() == 0) {
                OooO0o = str;
                oOO0.OooO00o(OooO0O0, new OooO00o());
            }
        }
    }

    public static String OooO0O0() {
        try {
            PackageManager packageManager = OooO0O0.getPackageManager();
            return packageManager.getApplicationInfo(OooO0O0.getPackageName(), 128).loadLabel(packageManager).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
