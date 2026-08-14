package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.fg */
/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3945fg {

    /* JADX INFO: renamed from: a */
    public static String f6681a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f6682b = false;

    /* JADX INFO: renamed from: c */
    public static String f6683c = "";

    /* JADX INFO: renamed from: d */
    public static String f6684d = "";

    /* JADX INFO: renamed from: e */
    public static String f6685e = "";

    /* JADX INFO: renamed from: f */
    public static String f6686f = "";

    /* JADX INFO: renamed from: b */
    public static boolean m4289b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c : str.toCharArray()) {
            if (('A' > c || c > 'z') && (('0' > c || c > ':') && c != '.')) {
                try {
                    C3987gv.m4788b(C3957fs.m4522a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4287a() {
        if (f6682b) {
            return true;
        }
        if (m4289b(f6681a)) {
            f6682b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f6681a)) {
            f6682b = false;
            f6681a = null;
            return false;
        }
        if (m4289b(f6684d)) {
            f6682b = true;
            return true;
        }
        if (!TextUtils.isEmpty(f6684d)) {
            f6682b = false;
            f6684d = null;
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m4284a(Context context) {
        try {
            return m4295h(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return f6686f;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4288b(Context context) {
        try {
        } catch (Throwable th) {
            C3984gs.m4765a(th, "AI", "gAN");
        }
        if (!"".equals(f6683c)) {
            return f6683c;
        }
        PackageManager packageManager = context.getPackageManager();
        f6683c = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        return f6683c;
    }

    /* JADX INFO: renamed from: a */
    public static void m4286a(String str) {
        f6684d = str;
    }

    /* JADX INFO: renamed from: c */
    public static String m4290c(Context context) {
        String str;
        try {
            str = f6684d;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return f6684d;
        }
        String packageName = context.getPackageName();
        f6684d = packageName;
        if (!m4289b(packageName)) {
            f6684d = context.getPackageName();
        }
        return f6684d;
    }

    /* JADX INFO: renamed from: d */
    public static String m4291d(Context context) {
        try {
        } catch (Throwable th) {
            C3984gs.m4765a(th, "AI", "gAV");
        }
        if (!"".equals(f6685e)) {
            return f6685e;
        }
        f6685e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        String str = f6685e;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    public static String m4292e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(C3957fs.m4543c("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(SymbolExpUtil.SYMBOL_COLON);
            }
            String strM4290c = packageInfo.packageName;
            if (m4289b(strM4290c)) {
                strM4290c = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(f6684d)) {
                strM4290c = m4290c(context);
            }
            stringBuffer.append(strM4290c);
            String string = stringBuffer.toString();
            f6681a = string;
            return string;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "AI", "gsp");
            return f6681a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4285a(final Context context, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f6686f = str;
        if (context != null) {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fg.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    FileOutputStream fileOutputStream;
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        File file = new File(C3985gt.m4778c(context, "k.store"));
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        fileOutputStream.write(C3957fs.m4537a(str));
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        try {
                            C3984gs.m4765a(th, "AI", "stf");
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th4) {
                                    th4.printStackTrace();
                                }
                            }
                        } catch (Throwable th5) {
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th6) {
                                    th6.printStackTrace();
                                }
                            }
                            throw th5;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m4293f(Context context) {
        try {
            C3946fh.m4302a(context);
        } catch (Throwable unused) {
        }
        try {
            return m4295h(context);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "AI", "gKy");
            return f6686f;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m4294g(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(C3985gt.m4778c(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strM4528a = C3957fs.m4528a(bArr);
                String str = strM4528a.length() == 32 ? strM4528a : "";
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return str;
            } catch (Throwable th3) {
                th = th3;
                try {
                    C3984gs.m4765a(th, "AI", "gKe");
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
    public static String m4295h(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        String str = f6686f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return f6686f;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            f6686f = string;
            if (string == null) {
                f6686f = m4294g(context);
            }
        }
        return f6686f;
    }
}
