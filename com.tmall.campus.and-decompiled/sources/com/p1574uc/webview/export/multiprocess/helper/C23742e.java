package com.p1574uc.webview.export.multiprocess.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p075n.C3734a;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23742e {

    /* JADX INFO: renamed from: a */
    private static String f74264a = "u4proc.Utils";

    /* JADX INFO: renamed from: b */
    private static WeakReference<Context> f74265b;

    /* JADX INFO: renamed from: a */
    public static void m81767a(Context context) {
        if (context != null) {
            WeakReference<Context> weakReference = f74265b;
            if (weakReference == null || weakReference.get() == null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                } catch (Throwable unused) {
                }
                f74265b = new WeakReference<>(context);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m81759a() {
        WeakReference<Context> weakReference = f74265b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: a */
    public static String m81763a(String str, String str2) {
        Context contextM81759a = m81759a();
        if (contextM81759a == null) {
            return str2;
        }
        try {
            return contextM81759a.getSharedPreferences("u4app_core", 0).getString(str, str2);
        } catch (Throwable th) {
            C23740c.m81756c(f74264a, "SharedPreferences.getString(%s) failure", str, th);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81772b(String str, String str2) {
        Context contextM81759a = m81759a();
        if (contextM81759a == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextM81759a.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable th) {
            C23740c.m81756c(f74264a, "SharedPreferences.putString(%s, %s) failure", str, str2, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81770a(String str) {
        Context contextM81759a = m81759a();
        if (contextM81759a == null) {
            return false;
        }
        try {
            return contextM81759a.getSharedPreferences("u4app_core", 0).getBoolean(str, false);
        } catch (Throwable th) {
            C23740c.m81756c(f74264a, "SharedPreferences.getBoolean(%s) failure", str, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81769a(String str, boolean z) {
        Context contextM81759a = m81759a();
        if (contextM81759a == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextM81759a.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        } catch (Throwable th) {
            C23740c.m81756c(f74264a, "SharedPreferences.putBoolean(%s, %b) failure", str, Boolean.valueOf(z), th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81773b() {
        String str = Build.VERSION.CODENAME;
        return (str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z') || Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: renamed from: b */
    public static String m81771b(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
        } catch (Throwable unused) {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81768a(String str, ArrayList<String> arrayList, boolean z) {
        C23740c.m81748a(str, "file info:");
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str2)) {
                C23740c.m81754b(str, " %s", str2);
                try {
                    File file = new File(str2);
                    if (!file.exists()) {
                        C23740c.m81755c(str, " | not exists");
                    } else if (file.isDirectory()) {
                        C23740c.m81755c(str, " | is directory");
                    } else if (!file.isFile()) {
                        C23740c.m81755c(str, " | is not file");
                    } else {
                        C23740c.m81754b(str, " | size: %d, last modify time: %s", Long.valueOf(file.length()), m81760a(file.lastModified()));
                        if (z) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                } else {
                                    messageDigest.update(bArr, 0, i);
                                }
                            }
                            C23740c.m81748a(str, " |  md5: " + m81764a(messageDigest.digest()));
                            fileInputStream.close();
                        }
                    }
                } catch (Throwable th) {
                    C23740c.m81753b(str, " | get info exception", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81760a(long j) {
        try {
            return new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j));
        } catch (Throwable unused) {
            return Long.toString(j);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81764a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m81761a(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        if (bundle == null) {
            sb.append("null");
        } else {
            sb.append('[');
            for (String str : bundle.keySet()) {
                sb.append(str);
                sb.append(C3734a.f5362h);
                sb.append(bundle.get(str));
                sb.append(", ");
            }
            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m81765a(ParcelFileDescriptor[] parcelFileDescriptorArr) {
        if (parcelFileDescriptorArr == null) {
            return "null";
        }
        int length = parcelFileDescriptorArr.length - 1;
        if (length == -1) {
            return "[fd: null]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[fd: ");
        int i = 0;
        while (true) {
            sb.append(parcelFileDescriptorArr[i].getFd());
            if (i == length) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81762a(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return "[fd: null]";
        }
        return "[fd: " + parcelFileDescriptor.getFd() + "]";
    }

    /* JADX INFO: renamed from: a */
    public static Method m81766a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        try {
            Method method = cls.getMethod(str, clsArr);
            method.setAccessible(true);
            return method;
        } catch (Throwable unused) {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        }
    }
}
