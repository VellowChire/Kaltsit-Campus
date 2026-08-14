package com.huawei.updatesdk.p874b.p884h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5744bw;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12800d;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p880d.C12837d;
import com.huawei.updatesdk.service.otaupdate.C12888f;
import com.p1574uc.webview.export.extension.UCExtension;
import java.io.File;
import java.lang.Thread;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.h.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12852b {

    /* JADX INFO: renamed from: a */
    private static Integer f54072a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f54073b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f54074c = false;

    /* JADX INFO: renamed from: d */
    private static Field f54075d;

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.h.b$a */
    public static class a implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            C12796a.m57640a(C5744bw.f21354a, thread.getName() + " : " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.h.b$b */
    public enum b {
        NOT_INSTALLED,
        INSTALLED,
        INSTALLED_LOWCODE
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.h.b$c */
    public static class c implements Runnable {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            C12796a.m57640a("PackageManagerRunnable", "PackageManagerRunnable run!!!!");
            AbstractC12800d.m57653a(new File(C12837d.m57845b()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m57884a(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if ((applicationInfo.flags & 1) == 0) {
            return 0;
        }
        return m57889a(applicationInfo) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    public static int m57885a(String str) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageInfo packageInfo = C12810a.m57717c().m57718a().getPackageManager().getPackageInfo(str, 128);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.huawei.maple.flag")) ? 0 : 1;
        } catch (Exception unused) {
            C12796a.m57644d(C5744bw.f21354a, "getMapleStatus not found: " + str);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PackageInfo m57886a(String str, Context context) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64);
        } catch (Exception unused) {
            C12796a.m57644d(C5744bw.f21354a, "not found: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m57887a(Context context, String str) {
        b bVar = b.NOT_INSTALLED;
        if (context == null) {
            return bVar;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return bVar;
            }
            C12793a.m57627b(C5744bw.f21354a, "appmarket info,versioncode = " + packageInfo.versionCode + "versioncode = " + packageInfo.versionName);
            return packageInfo.versionCode < 70203000 ? b.INSTALLED_LOWCODE : b.INSTALLED;
        } catch (Exception e) {
            C12796a.m57644d(C5744bw.f21354a, "isInstallByPackage Exception:" + e.toString());
            return bVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57888a() {
        Thread thread = new Thread(new c(null));
        thread.setName("delete market file task");
        thread.setUncaughtExceptionHandler(new a());
        thread.start();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57889a(ApplicationInfo applicationInfo) {
        StringBuilder sb;
        int i = applicationInfo.flags;
        Integer numM57892c = m57892c();
        if (numM57892c != null && (i & numM57892c.intValue()) != 0) {
            return true;
        }
        Field fieldM57891b = m57891b();
        if (fieldM57891b == null) {
            return false;
        }
        try {
            return (fieldM57891b.getInt(applicationInfo) & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0;
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("can not get hwflags");
            sb.append(e.toString());
            C12796a.m57640a(C5744bw.f21354a, sb.toString());
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("can not get hwflags");
            sb.append(e.toString());
            C12796a.m57640a(C5744bw.f21354a, sb.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m57890b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e) {
            C12796a.m57644d(C5744bw.f21354a, "isInstallByPackage:" + e.toString());
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Field m57891b() {
        if (f54074c) {
            return f54075d;
        }
        try {
            f54075d = ApplicationInfo.class.getField("hwFlags");
        } catch (NoSuchFieldException unused) {
            C12796a.m57640a(C5744bw.f21354a, "can not find hwFlags");
        }
        f54074c = true;
        return f54075d;
    }

    /* JADX INFO: renamed from: c */
    public static Integer m57892c() {
        String string;
        StringBuilder sb;
        String str;
        if (f54073b) {
            return f54072a;
        }
        try {
            Class<?> cls = Class.forName("android.content.pm.PackageParser");
            f54072a = Integer.valueOf(cls.getDeclaredField("PARSE_IS_REMOVABLE_PREINSTALLED_APK").getInt(cls));
        } catch (ClassNotFoundException e) {
            e = e;
            sb = new StringBuilder();
            str = "isDelApp error ClassNotFoundException:";
            sb.append(str);
            sb.append(e.toString());
            string = sb.toString();
            C12796a.m57640a(C5744bw.f21354a, string);
        } catch (IllegalAccessException e2) {
            e = e2;
            sb = new StringBuilder();
            str = "isDelApp error IllegalAccessException:";
            sb.append(str);
            sb.append(e.toString());
            string = sb.toString();
            C12796a.m57640a(C5744bw.f21354a, string);
        } catch (IllegalArgumentException e3) {
            e = e3;
            sb = new StringBuilder();
            str = "isDelApp error IllegalArgumentException:";
            sb.append(str);
            sb.append(e.toString());
            string = sb.toString();
            C12796a.m57640a(C5744bw.f21354a, string);
        } catch (NoSuchFieldException e4) {
            e = e4;
            sb = new StringBuilder();
            str = "isDelApp error NoSuchFieldException:";
            sb.append(str);
            sb.append(e.toString());
            string = sb.toString();
            C12796a.m57640a(C5744bw.f21354a, string);
        } catch (Exception e5) {
            string = e5.toString();
            C12796a.m57640a(C5744bw.f21354a, string);
        }
        f54073b = true;
        return f54072a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57893c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0) != null;
            } catch (Exception e) {
                C12796a.m57644d(C5744bw.f21354a, "isAppInstalled NameNotFoundException:" + e.toString());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57894d(Context context, String str) {
        return C12888f.m58015f().m58024e() || m57890b(context, str) > 90000000;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m57895e(Context context, String str) {
        return C12888f.m58015f().m58024e() || m57890b(context, str) > 100200000;
    }
}
