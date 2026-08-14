package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.huawei.hms.hatool.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12626f {

    /* JADX INFO: renamed from: com.huawei.hms.hatool.f$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m56771a(Class cls, String str, Class[] clsArr, Object[] objArr) throws a {
        String str2;
        if (cls == null) {
            throw new a("class is null in invokeStaticFun");
        }
        if (clsArr == null) {
            if (objArr != null) {
                throw new a("paramsType is null, but params is not null");
            }
        } else {
            if (objArr == null) {
                throw new a("paramsType or params should be same");
            }
            if (clsArr.length != objArr.length) {
                throw new a("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
            }
        }
        try {
        } catch (NoSuchMethodException unused) {
            C12672y.m57060f("hmsSdk", "invokeStaticFun(): cls.getMethod(),No Such Method !");
        }
        try {
            return cls.getMethod(str, clsArr).invoke(null, objArr);
        } catch (IllegalAccessException unused2) {
            str2 = "invokeStaticFun(): method invoke Exception!";
            C12672y.m57060f("hmsSdk", str2);
            return null;
        } catch (IllegalArgumentException unused3) {
            str2 = "invokeStaticFun(): Illegal Argument!";
            C12672y.m57060f("hmsSdk", str2);
            return null;
        } catch (InvocationTargetException unused4) {
            str2 = "invokeStaticFun(): Invocation Target Exception!";
            C12672y.m57060f("hmsSdk", str2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m56772a(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        try {
            return m56771a(Class.forName(str), str2, clsArr, objArr);
        } catch (a unused) {
            str3 = "invokeStaticFun(): Static function call Exception ";
            C12672y.m57060f("hmsSdk", str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun() Not found class!";
            C12672y.m57060f("hmsSdk", str3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m56773a() {
        return m56775a(C3657a.f4932a, "");
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: a */
    public static String m56774a(Context context) {
        return context == null ? "" : Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* JADX INFO: renamed from: a */
    public static String m56775a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        String strM56776a = m56776a("android.os.SystemProperties", str, str2);
        return TextUtils.isEmpty(strM56776a) ? m56776a("com.huawei.android.os.SystemPropertiesEx", str, str2) : strM56776a;
    }

    /* JADX INFO: renamed from: a */
    public static String m56776a(String str, String str2, String str3) {
        Object objM56772a = m56772a(str, "get", new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return objM56772a != null ? (String) objM56772a : str3;
    }

    /* JADX INFO: renamed from: b */
    public static String m56777b() {
        String strM56776a = m56776a("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id", "");
        C12672y.m57055c("hmsSdk", "SystemPropertiesEx: get rom_ver: " + strM56776a);
        if (!TextUtils.isEmpty(strM56776a)) {
            return strM56776a;
        }
        String str = Build.DISPLAY;
        C12672y.m57055c("hmsSdk", "SystemProperties: get rom_ver: " + str);
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static String m56778b(Context context) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("CHANNEL")) == null) {
                return "Unknown";
            }
            String string = obj.toString();
            return string.length() > 256 ? "Unknown" : string;
        } catch (PackageManager.NameNotFoundException unused) {
            C12672y.m57060f("hmsSdk", "getChannel(): The packageName is not correct!");
            return "Unknown";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m56779c(Context context) {
        return context == null ? "" : context.getPackageName();
    }

    /* JADX INFO: renamed from: d */
    public static String m56780d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(m56779c(context), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            C12672y.m57060f("hmsSdk", "getVersion(): The package name is not correct!");
            return "";
        }
    }
}
