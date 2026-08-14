package com.alibaba.wireless.security.framework.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.utils.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3506e {

    /* JADX INFO: renamed from: a */
    private static String[] f4555a = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};

    /* JADX INFO: renamed from: b */
    private static boolean f4556b = true;

    /* JADX INFO: renamed from: c */
    private static boolean f4557c = false;

    /* JADX INFO: renamed from: d */
    private static boolean f4558d = true;

    /* JADX INFO: renamed from: e */
    private static boolean f4559e = false;

    /* JADX INFO: renamed from: f */
    private static boolean f4560f = true;

    /* JADX INFO: renamed from: g */
    private static boolean f4561g = false;

    /* JADX INFO: renamed from: a */
    public static String m2085a(Context context) {
        try {
            int iMyPid = Process.myPid();
            if (context == null) {
                return "";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    return str != null ? str : "";
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2086a(ClassLoader classLoader, String str) {
        if (classLoader == null || str == null || "".equals(str)) {
            return null;
        }
        String strM2087a = m2087a(classLoader, str, true);
        return strM2087a == null ? m2087a(classLoader, str, false) : strM2087a;
    }

    /* JADX INFO: renamed from: a */
    private static String m2087a(ClassLoader classLoader, String str, boolean z) {
        if (classLoader != null) {
            try {
                Method method = z ? classLoader.getClass().getMethod("findLibrary", String.class) : classLoader.getClass().getDeclaredMethod("findLibrary", String.class);
                if (method != null) {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    Object objInvoke = method.invoke(classLoader, str);
                    if (objInvoke != null && (objInvoke instanceof String)) {
                        return (String) objInvoke;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2088a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2089a(String str, String str2, File file) throws Throwable {
        boolean zM2090a;
        ZipFile zipFile;
        boolean z = false;
        z = false;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                zM2090a = false;
                for (String str3 : f4555a) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append("lib");
                        String str4 = File.separator;
                        sb.append(str4);
                        sb.append(str3);
                        sb.append(str4);
                        sb.append(str2);
                        ZipEntry entry = zipFile.getEntry(sb.toString());
                        if (entry != null && entry.getSize() != 0 && C3502a.m2069a(entry.getName())) {
                            zM2090a = m2090a(zipFile, entry, file);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        z = zM2090a;
                        zipFile2 = zipFile;
                        FLOG.m2063w("", e);
                        if (zipFile2 == null) {
                            return z;
                        }
                        zM2090a = z;
                        zipFile = zipFile2;
                        zipFile.close();
                        return zM2090a;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
            return zM2090a;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:7|94|8|84|9|(2:88|11)|15|92|16|17|96|18|(8:19|(1:21)(1:100)|44|46|(2:86|59)|(2:90|61)|62|(2:71|72)(1:101))|25|98|26|27|(2:34|(1:38))(1:31)|62|(1:64)|71|72) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        r10 = null;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0099, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2090a(ZipFile zipFile, ZipEntry zipEntry, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2;
        FileOutputStream fileOutputStream2;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream3;
        byte[] bArr;
        boolean zRenameTo = false;
        if (zipFile == null || zipEntry == null || file == null) {
            return false;
        }
        InputStream inputStream3 = null;
        fileOutputStream = null;
        fileOutputStream = null;
        inputStream3 = null;
        FileOutputStream fileOutputStream4 = null;
        FileOutputStream fileOutputStream5 = null;
        InputStream inputStream4 = null;
        try {
            file2 = new File(file.getAbsolutePath() + ".tmp." + Process.myPid());
            try {
                try {
                    if (file2.exists()) {
                        try {
                            file2.delete();
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = null;
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            file2.delete();
                            throw th;
                        }
                    }
                    inputStream2 = zipFile.getInputStream(zipEntry);
                    try {
                        fileOutputStream3 = new FileOutputStream(file2);
                    } catch (Exception unused3) {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception unused4) {
                    inputStream2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Exception unused5) {
            fileOutputStream2 = null;
            file2 = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            file2 = null;
        }
        try {
            bArr = new byte[8192];
        } catch (Exception unused6) {
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream5 = fileOutputStream3;
            Throwable th6 = th;
            inputStream = inputStream2;
            th = th6;
            FileOutputStream fileOutputStream6 = fileOutputStream5;
            inputStream3 = inputStream;
            fileOutputStream = fileOutputStream6;
            if (inputStream3 != null) {
            }
            if (fileOutputStream != null) {
            }
            file2.delete();
            throw th;
        }
        while (true) {
            int i = inputStream2.read(bArr);
            if (i == -1) {
                break;
            }
            fileOutputStream3.write(bArr, 0, i);
            fileOutputStream4 = fileOutputStream3;
            FileOutputStream fileOutputStream7 = fileOutputStream4;
            inputStream4 = inputStream2;
            fileOutputStream2 = fileOutputStream7;
            if (inputStream4 != null) {
                try {
                    inputStream4.close();
                } catch (Exception unused7) {
                }
            }
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused8) {
                }
            }
            file2.delete();
            if (zRenameTo && file.exists() && file.length() > 0 && file.length() == zipEntry.getSize()) {
                return true;
            }
            return zRenameTo;
        }
        inputStream2.close();
        fileOutputStream3.flush();
        fileOutputStream3.close();
        if (file.exists() && file.length() == zipEntry.getSize()) {
            zRenameTo = true;
        } else if (file2.exists() && file2.length() == zipEntry.getSize()) {
            file.delete();
            zRenameTo = file2.renameTo(file);
        }
        file2.delete();
        if (zRenameTo) {
        }
        return zRenameTo;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2091b(Context context) {
        if (f4560f) {
            try {
                String strM2085a = m2085a(context);
                String packageName = context.getPackageName();
                if ("com.ali.money.shield".equals(packageName)) {
                    packageName = packageName + ":fore";
                }
                f4561g = strM2085a.equals(packageName);
                f4560f = false;
            } catch (Exception unused) {
            }
        }
        return f4561g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2092c(Context context) {
        PackageInfo packageInfo;
        if (f4556b) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (Throwable unused) {
            }
            if (packageInfo != null) {
                int i = packageInfo.applicationInfo.flags;
                boolean z = (i & 1) != 0 && (i & 128) == 0;
                f4557c = z;
                f4556b = false;
            }
        }
        return f4557c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2093d(Context context) {
        PackageInfo packageInfo;
        if (f4558d) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (Throwable unused) {
            }
            if (packageInfo != null) {
                boolean z = (packageInfo.applicationInfo.flags & 128) != 0;
                f4559e = z;
                f4558d = false;
            }
        }
        return f4559e;
    }
}
