package com.amap.api.col.p094s;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.br */
/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4161br {

    /* JADX INFO: renamed from: a */
    public static String f8323a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f8324b = false;

    /* JADX INFO: renamed from: c */
    public static String f8325c = "";

    /* JADX INFO: renamed from: d */
    public static String f8326d = "";

    /* JADX INFO: renamed from: e */
    public static String f8327e = "";

    /* JADX INFO: renamed from: f */
    public static String f8328f = "";

    /* JADX INFO: renamed from: b */
    public static boolean m5921b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c : str.toCharArray()) {
            if (('A' > c || c > 'z') && (('0' > c || c > ':') && c != '.')) {
                try {
                    C4198da.m6319b(C4174cd.m6147a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5919a() {
        if (f8324b) {
            return true;
        }
        if (m5921b(f8323a)) {
            f8324b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f8323a)) {
            f8324b = false;
            f8323a = null;
            return false;
        }
        if (m5921b(f8326d)) {
            f8324b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f8326d)) {
            f8324b = false;
            f8326d = null;
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m5917a(Context context) {
        try {
            return m5927h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f8328f;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5920b(Context context) {
        try {
        } catch (Throwable th) {
            C4194cx.m6297a(th, "AI", "gAN");
        }
        if (!"".equals(f8325c)) {
            return f8325c;
        }
        PackageManager packageManager = context.getPackageManager();
        f8325c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f8325c;
    }

    /* JADX INFO: renamed from: c */
    public static String m5922c(Context context) {
        String str;
        try {
            str = f8326d;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return f8326d;
        }
        String packageName = context.getPackageName();
        f8326d = packageName;
        if (!m5921b(packageName)) {
            f8326d = context.getPackageName();
        }
        return f8326d;
    }

    /* JADX INFO: renamed from: d */
    public static String m5923d(Context context) {
        try {
        } catch (Throwable th) {
            C4194cx.m6297a(th, "AI", "gAV");
        }
        if (!"".equals(f8327e)) {
            return f8327e;
        }
        f8327e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f8327e;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    public static String m5924e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(C4174cd.m6167c("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(SymbolExpUtil.SYMBOL_COLON);
            }
            String strM5922c = packageInfo.packageName;
            if (m5921b(strM5922c)) {
                strM5922c = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f8326d)) {
                strM5922c = m5922c(context);
            }
            stringBuffer.append(strM5922c);
            String string = stringBuffer.toString();
            f8323a = string;
            return string;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "AI", "gsp");
            return f8323a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5918a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f8328f = str;
    }

    /* JADX INFO: renamed from: f */
    public static String m5925f(Context context) {
        try {
            C4162bs.m5932a(context);
        } catch (Throwable unused) {
        }
        try {
            return m5927h(context);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "AI", "gKy");
            return f8328f;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m5926g(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(C4195cy.m6310c(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strM6153a = C4174cd.m6153a(bArr);
                String str = strM6153a.length() == 32 ? strM6153a : "";
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return str;
            } catch (Throwable th3) {
                th = th3;
                try {
                    C4194cx.m6297a(th, "AI", "gKe");
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    return "";
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            fileInputStream = null;
            th = th6;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m5927h(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        String str = f8328f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return f8328f;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            f8328f = string;
            if (string == null) {
                f8328f = m5926g(context);
            }
        }
        return f8328f;
    }
}
